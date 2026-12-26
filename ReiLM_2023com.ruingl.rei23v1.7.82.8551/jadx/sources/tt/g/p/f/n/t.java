package tt.g.p.f.n;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;

/* loaded from: classes3.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public static int f4297a;

    /* renamed from: b, reason: collision with root package name */
    public static int f4298b;

    /* renamed from: c, reason: collision with root package name */
    public static int f4299c;

    private static void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            f4299c = context.getResources().getDisplayMetrics().densityDpi;
        } catch (Throwable unused) {
        }
    }

    private static void b(Context context) {
        int height;
        int i;
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            if (Build.VERSION.SDK_INT >= 17) {
                defaultDisplay.getRealSize(point);
                i = point.x;
            } else {
                if (Build.VERSION.SDK_INT < 13) {
                    f4297a = defaultDisplay.getWidth();
                    height = defaultDisplay.getHeight();
                    f4298b = height;
                }
                defaultDisplay.getSize(point);
                i = point.x;
            }
            f4297a = i;
            height = point.y;
            f4298b = height;
        } catch (Throwable unused) {
        }
    }

    public static String c(Context context) {
        try {
            b(context);
            a(context);
        } catch (Throwable unused) {
        }
        return "" + f4299c + "-" + f4297a + "*" + f4298b;
    }
}
