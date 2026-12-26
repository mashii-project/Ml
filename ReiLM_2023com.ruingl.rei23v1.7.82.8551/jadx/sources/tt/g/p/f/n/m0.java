package tt.g.p.f.n;

import com.bytedance.JProtect;
import com.bytedance.librarian.c;

@JProtect
/* loaded from: classes.dex */
public class m0 {
    public static String a() {
        String str = "";
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            int i = 0;
            String str2 = "";
            String str3 = str2;
            for (int i2 = 5; i2 < stackTrace.length; i2++) {
                try {
                    str2 = stackTrace[i2].getClassName();
                    str3 = stackTrace[i2].getMethodName();
                    i = stackTrace[i2].getLineNumber();
                } catch (Throwable unused) {
                }
                str = str + str2 + c.a.DOT + str3 + ":" + i + "\n";
            }
        } catch (Throwable unused2) {
        }
        return str;
    }
}
