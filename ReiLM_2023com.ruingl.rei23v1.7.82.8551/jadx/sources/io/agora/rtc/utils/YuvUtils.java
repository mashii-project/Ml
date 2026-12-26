package io.agora.rtc.utils;

import android.graphics.Bitmap;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.util.Log;
import io.agora.rtc.gl.JavaI420Buffer;
import io.agora.rtc.gl.VideoFrame;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class YuvUtils {
    public static final int I420 = 35;
    public static final int NV21 = 17;
    private static final String TAG = "YuvUtils";

    public static boolean supportedImageFormat(Image image) {
        int format = image.getFormat();
        return format == 17 || format == 35 || format == 842094169;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] getImageData(Image image, int i) {
        int i2;
        int i3;
        Rect rect;
        int i4;
        int i5 = i;
        int i6 = 17;
        int i7 = 35;
        if (i5 != 35 && i5 != 17) {
            throw new IllegalArgumentException("only support COLOR_FormatI420 and COLOR_FormatNV21");
        }
        if (!supportedImageFormat(image)) {
            throw new RuntimeException("can't convert Image to byte array, format " + image.getFormat());
        }
        Rect cropRect = image.getCropRect();
        int format = image.getFormat();
        int width = cropRect.width();
        int height = cropRect.height();
        Image.Plane[] planes = image.getPlanes();
        int i8 = width * height;
        byte[] bArr = new byte[(ImageFormat.getBitsPerPixel(format) * i8) / 8];
        byte[] bArr2 = new byte[planes[0].getRowStride()];
        int i9 = 1;
        int i10 = 0;
        int i11 = 0;
        int i12 = 1;
        while (i10 < planes.length) {
            if (i10 == 0) {
                i11 = 0;
            } else if (i10 != i9) {
                if (i10 == 2) {
                    if (i5 == i7) {
                        double d = i8;
                        Double.isNaN(d);
                        i11 = (int) (d * 1.25d);
                    } else if (i5 == i6) {
                        i11 = i8;
                        i12 = 2;
                    }
                }
                ByteBuffer buffer = planes[i10].getBuffer();
                int rowStride = planes[i10].getRowStride();
                int pixelStride = planes[i10].getPixelStride();
                int i13 = i10 == 0 ? 0 : 1;
                int i14 = width >> i13;
                i2 = height >> i13;
                buffer.position(((cropRect.top >> i13) * rowStride) + ((cropRect.left >> i13) * pixelStride));
                i3 = 0;
                while (i3 < i2) {
                    if (pixelStride == 1 && i12 == 1) {
                        buffer.get(bArr, i11, i14);
                        i11 += i14;
                        rect = cropRect;
                        i4 = i14;
                    } else {
                        rect = cropRect;
                        i4 = ((i14 - 1) * pixelStride) + 1;
                        buffer.get(bArr2, 0, i4);
                        for (int i15 = 0; i15 < i14; i15++) {
                            bArr[i11] = bArr2[i15 * pixelStride];
                            i11 += i12;
                        }
                    }
                    if (i3 < i2 - 1) {
                        buffer.position((buffer.position() + rowStride) - i4);
                    }
                    i3++;
                    cropRect = rect;
                }
                i10++;
                i5 = i;
                i6 = 17;
                i7 = 35;
                i9 = 1;
            } else if (i5 == i7) {
                i11 = i8;
            } else {
                if (i5 == i6) {
                    i11 = i8 + 1;
                    i12 = 2;
                }
                ByteBuffer buffer2 = planes[i10].getBuffer();
                int rowStride2 = planes[i10].getRowStride();
                int pixelStride2 = planes[i10].getPixelStride();
                if (i10 == 0) {
                }
                int i142 = width >> i13;
                i2 = height >> i13;
                buffer2.position(((cropRect.top >> i13) * rowStride2) + ((cropRect.left >> i13) * pixelStride2));
                i3 = 0;
                while (i3 < i2) {
                }
                i10++;
                i5 = i;
                i6 = 17;
                i7 = 35;
                i9 = 1;
            }
            i12 = 1;
            ByteBuffer buffer22 = planes[i10].getBuffer();
            int rowStride22 = planes[i10].getRowStride();
            int pixelStride22 = planes[i10].getPixelStride();
            if (i10 == 0) {
            }
            int i1422 = width >> i13;
            i2 = height >> i13;
            buffer22.position(((cropRect.top >> i13) * rowStride22) + ((cropRect.left >> i13) * pixelStride22));
            i3 = 0;
            while (i3 < i2) {
            }
            i10++;
            i5 = i;
            i6 = 17;
            i7 = 35;
            i9 = 1;
        }
        return bArr;
    }

    public static boolean writeNV21ToFile(byte[] bArr, int i, int i2, String str) {
        YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
        Rect rect = new Rect(0, 0, i, i2);
        try {
            File file = new File(str);
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            yuvImage.compressToJpeg(rect, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (IOException e) {
            Log.e(TAG, e.toString());
            return false;
        }
    }

    public static void writeRawData(byte[] bArr, String str) {
        if (bArr != null) {
            if (bArr.length == 0) {
                return;
            }
            try {
                File file = new File(str);
                file.createNewFile();
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                bufferedOutputStream.write(bArr);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
            } catch (IOException e) {
                Log.e(TAG, e.toString());
            }
        }
    }

    public static void write420ImageToFile(Image image, String str) {
        if (image == null) {
            return;
        }
        try {
            YuvImage yuvImage = new YuvImage(yuv420toNV21(image), 17, image.getWidth(), image.getHeight(), null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            yuvImage.compressToJpeg(new Rect(0, 0, image.getWidth(), image.getHeight()), 100, byteArrayOutputStream);
            File file = new File(str);
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            Log.e(TAG, e.toString());
        }
    }

    public static byte[] yuv420toNV21(Image image) {
        int i;
        Rect cropRect = image.getCropRect();
        int format = image.getFormat();
        int width = cropRect.width();
        int height = cropRect.height();
        Image.Plane[] planes = image.getPlanes();
        int i2 = width * height;
        byte[] bArr = new byte[(ImageFormat.getBitsPerPixel(format) * i2) / 8];
        byte[] bArr2 = new byte[planes[0].getRowStride()];
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1;
        while (i4 < planes.length) {
            if (i4 != 0) {
                if (i4 == i3) {
                    i5 = i2 + 1;
                } else if (i4 == 2) {
                    i5 = i2;
                }
                i6 = 2;
            } else {
                i5 = 0;
                i6 = 1;
            }
            ByteBuffer buffer = planes[i4].getBuffer();
            int rowStride = planes[i4].getRowStride();
            int pixelStride = planes[i4].getPixelStride();
            int i7 = i4 == 0 ? 0 : 1;
            int i8 = width >> i7;
            int i9 = height >> i7;
            int i10 = width;
            int i11 = height;
            buffer.position(((cropRect.top >> i7) * rowStride) + ((cropRect.left >> i7) * pixelStride));
            for (int i12 = 0; i12 < i9; i12++) {
                if (pixelStride == 1 && i6 == 1) {
                    buffer.get(bArr, i5, i8);
                    i5 += i8;
                    i = i8;
                } else {
                    i = ((i8 - 1) * pixelStride) + 1;
                    buffer.get(bArr2, 0, i);
                    for (int i13 = 0; i13 < i8; i13++) {
                        bArr[i5] = bArr2[i13 * pixelStride];
                        i5 += i6;
                    }
                }
                if (i12 < i9 - 1) {
                    buffer.position((buffer.position() + rowStride) - i);
                }
            }
            i4++;
            width = i10;
            height = i11;
            i3 = 1;
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class Plane {
        private ByteBuffer buffer;
        private int pixelStride;
        private int rowStride;

        public Plane(ByteBuffer byteBuffer, int i, int i2) {
            this.buffer = byteBuffer;
            this.rowStride = i;
            this.pixelStride = i2;
        }

        public ByteBuffer getBuffer() {
            return this.buffer;
        }

        public int getRowStride() {
            return this.rowStride;
        }

        public int getPixelStride() {
            return this.pixelStride;
        }
    }

    public static byte[] yuv420toNV21(byte[] bArr, int i, int i2) {
        return yuv420toNV21(JavaI420Buffer.createYUV(bArr, i, i2), i, i2);
    }

    public static byte[] yuv420toNV21(VideoFrame.I420Buffer i420Buffer, int i, int i2) {
        int i3;
        int i4 = i;
        int i5 = i2;
        Rect rect = new Rect(0, 0, i4, i5);
        int i6 = 3;
        int i7 = 1;
        int i8 = 2;
        Plane[] planeArr = {new Plane(i420Buffer.getDataY(), i420Buffer.getStrideY(), 1), new Plane(i420Buffer.getDataU(), i420Buffer.getStrideU(), 1), new Plane(i420Buffer.getDataV(), i420Buffer.getStrideV(), 1)};
        int i9 = i4 * i5;
        byte[] bArr = new byte[(ImageFormat.getBitsPerPixel(35) * i9) / 8];
        byte[] bArr2 = new byte[planeArr[0].getRowStride()];
        int i10 = 0;
        int i11 = 0;
        int i12 = 1;
        while (i10 < i6) {
            if (i10 != 0) {
                if (i10 == i7) {
                    i11 = i9 + 1;
                } else if (i10 == i8) {
                    i11 = i9;
                }
                i12 = 2;
            } else {
                i11 = 0;
                i12 = 1;
            }
            ByteBuffer buffer = planeArr[i10].getBuffer();
            int rowStride = planeArr[i10].getRowStride();
            int pixelStride = planeArr[i10].getPixelStride();
            int i13 = i10 == 0 ? 0 : 1;
            int i14 = i4 >> i13;
            int i15 = i5 >> i13;
            buffer.position(((rect.top >> i13) * rowStride) + ((rect.left >> i13) * pixelStride));
            for (int i16 = 0; i16 < i15; i16++) {
                if (pixelStride == 1 && i12 == 1) {
                    buffer.get(bArr, i11, i14);
                    i11 += i14;
                    i3 = i14;
                } else {
                    i3 = ((i14 - 1) * pixelStride) + 1;
                    buffer.get(bArr2, 0, i3);
                    for (int i17 = 0; i17 < i14; i17++) {
                        bArr[i11] = bArr2[i17 * pixelStride];
                        i11 += i12;
                    }
                }
                if (i16 < i15 - 1) {
                    buffer.position((buffer.position() + rowStride) - i3);
                }
            }
            i10++;
            i4 = i;
            i5 = i2;
            i6 = 3;
            i8 = 2;
            i7 = 1;
        }
        return bArr;
    }

    public static void writeRgbaToFile(Buffer buffer, int i, int i2, String str) {
        try {
            File file = new File(str);
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            createBitmap.copyPixelsFromBuffer(buffer);
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 50, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            Log.e(TAG, e.toString());
        }
    }
}
