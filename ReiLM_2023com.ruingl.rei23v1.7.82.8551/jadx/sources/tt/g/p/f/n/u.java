package tt.g.p.f.n;

import android.content.Context;
import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import com.bytedance.librarian.c;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class u {
    public static String a() {
        return "";
    }

    private static String a(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(i & 255);
        sb.append(c.a.DOT);
        int i2 = i >>> 8;
        sb.append(i2 & 255);
        sb.append(c.a.DOT);
        int i3 = i2 >>> 8;
        sb.append(i3 & 255);
        sb.append(c.a.DOT);
        sb.append((i3 >>> 8) & 255);
        return sb.toString();
    }

    public static Map<String, String> a(Context context) {
        return new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map<String, String> b(Context context) {
        String str;
        String str2;
        WifiManager wifiManager;
        HashMap hashMap = new HashMap();
        String str3 = null;
        if (com.bytedance.gameprotect.q.b()) {
            try {
                wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            } catch (Exception unused) {
                str = null;
            }
            if (wifiManager != null) {
                DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
                str = a(dhcpInfo.dns1);
                try {
                    str3 = a(dhcpInfo.dns2);
                } catch (Exception unused2) {
                }
                str2 = str3;
                str3 = str;
                if (str3 == null) {
                    str3 = "";
                }
                hashMap.put("dns1", str3);
                if (str2 == null) {
                    str2 = "";
                }
                hashMap.put("dns2", str2);
                return hashMap;
            }
        }
        str2 = null;
        if (str3 == null) {
        }
        hashMap.put("dns1", str3);
        if (str2 == null) {
        }
        hashMap.put("dns2", str2);
        return hashMap;
    }
}
