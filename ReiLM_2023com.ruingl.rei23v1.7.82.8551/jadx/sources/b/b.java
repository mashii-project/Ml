package b;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import kotlin.UByte;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static final List<String> f165a;

    static {
        ArrayList arrayList = new ArrayList();
        f165a = arrayList;
        arrayList.add("23B50334CC6C1186718E1873568D81B7");
        arrayList.add("470BDE50141C32653D2048A5C1ACB66E");
        arrayList.add("1CDB12DACE4E59818482A7D55439CF23");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:5|(4:7|8|9|(3:11|12|(13:14|(6:17|(1:19)|20|(2:22|23)(1:25)|24|15)|26|27|28|(1:30)|31|32|33|34|(1:36)(4:40|(3:42|(2:44|45)(1:47)|46)|48|49)|37|38)))|62|28|(0)|31|32|33|34|(0)(0)|37|38) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d7, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d8, code lost:
    
        r8.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c0, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c1, code lost:
    
        r8.printStackTrace();
        r8 = r1.toString().getBytes();
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6 A[LOOP:1: B:29:0x00a4->B:30:0x00a6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(Context context, String str) {
        String str2;
        int length;
        int i;
        String sb;
        byte[] byteArray;
        byte[] bArr;
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        byte[] bArr2 = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                byteArray = context.getPackageManager().getPackageInfo(str, 64).signatures[0].toByteArray();
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
            if (byteArray != null) {
                try {
                    bArr = MessageDigest.getInstance("SHA1").digest(byteArray);
                } catch (NoSuchAlgorithmException e2) {
                    e2.printStackTrace();
                    bArr = null;
                }
                if (bArr != null) {
                    StringBuilder sb2 = new StringBuilder();
                    for (int i2 = 0; i2 < bArr.length; i2++) {
                        String hexString = Integer.toHexString(bArr[i2] & UByte.MAX_VALUE);
                        if (hexString.length() == 1) {
                            hexString = "0" + hexString;
                        }
                        sb2.append(hexString.toUpperCase());
                        if (i2 != bArr.length - 1) {
                            sb2.append(":");
                        }
                    }
                    str2 = sb2.toString();
                    String upperCase = (str + ">>SDKShare<<" + str2).toUpperCase();
                    length = upperCase.length();
                    StringBuilder sb3 = new StringBuilder();
                    for (i = 0; i < length; i++) {
                        sb3.append(String.valueOf(upperCase.charAt(0) + i));
                    }
                    byte[] bytes = sb3.toString().getBytes("UTF-8");
                    bArr2 = MessageDigest.getInstance("md5").digest(bytes);
                    if (bArr2 != null) {
                        sb = "";
                    } else {
                        StringBuilder sb4 = new StringBuilder();
                        for (byte b2 : bArr2) {
                            String hexString2 = Integer.toHexString(b2 & UByte.MAX_VALUE);
                            if (hexString2.length() == 1) {
                                hexString2 = "0" + hexString2;
                            }
                            sb4.append(hexString2.toUpperCase());
                        }
                        sb = sb4.toString();
                    }
                    return ((ArrayList) f165a).contains(sb);
                }
            }
        }
        str2 = null;
        String upperCase2 = (str + ">>SDKShare<<" + str2).toUpperCase();
        length = upperCase2.length();
        StringBuilder sb32 = new StringBuilder();
        while (i < length) {
        }
        byte[] bytes2 = sb32.toString().getBytes("UTF-8");
        bArr2 = MessageDigest.getInstance("md5").digest(bytes2);
        if (bArr2 != null) {
        }
        return ((ArrayList) f165a).contains(sb);
    }
}
