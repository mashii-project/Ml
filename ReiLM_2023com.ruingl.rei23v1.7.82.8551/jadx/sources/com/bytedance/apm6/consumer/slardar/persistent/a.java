package com.bytedance.apm6.consumer.slardar.persistent;

import com.bytedance.apm6.util.d;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LogFile.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private long f1293a;

    /* renamed from: b, reason: collision with root package name */
    private int f1294b;

    /* renamed from: c, reason: collision with root package name */
    private int f1295c;
    private File d;
    private List<b> e;

    public a(long j, int i, int i2, List<b> list) {
        this.f1293a = j;
        this.f1294b = i;
        this.f1295c = i2;
        this.e = list;
    }

    public long getStartID() {
        return this.f1293a;
    }

    public int getTotalCount() {
        return this.f1294b;
    }

    public int getTotalBytes() {
        return this.f1295c;
    }

    public List<b> getLogList() {
        return this.e;
    }

    public File getSource() {
        return this.d;
    }

    public static a fromMemory(ByteBuffer byteBuffer) {
        try {
            if (byteBuffer.getShort() != 2082) {
                return null;
            }
            long j = byteBuffer.getLong();
            int i = byteBuffer.getInt();
            int i2 = byteBuffer.getInt();
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = byteBuffer.getInt();
                i3 += i5;
                if (i3 > i2) {
                    return null;
                }
                byte[] bArr = new byte[i5];
                byteBuffer.get(bArr);
                arrayList.add(new b(bArr));
            }
            return new a(j, i, i2, arrayList);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static a fromFile(File file) {
        try {
            byte[] readFileToByteArray = d.readFileToByteArray(file);
            if (readFileToByteArray != null) {
                a fromMemory = fromMemory(ByteBuffer.wrap(readFileToByteArray));
                if (fromMemory != null) {
                    fromMemory.d = file;
                } else {
                    com.bytedance.apm6.util.log.b.e(com.bytedance.apm6.consumer.slardar.b.TAG, "fromMemory bytes is null");
                }
                return fromMemory;
            }
            com.bytedance.apm6.util.log.b.e(com.bytedance.apm6.consumer.slardar.b.TAG, "fromFile bytes is null");
            return null;
        } catch (Throwable th) {
            com.bytedance.apm6.util.log.b.e(com.bytedance.apm6.consumer.slardar.b.TAG, "fromFile", th);
            return null;
        }
    }

    public String toString() {
        return "LogFile{startID=" + this.f1293a + ", totalCount=" + this.f1294b + ", totalBytes=" + this.f1295c + ", source=" + this.d + ", logList=" + this.e + '}';
    }
}
