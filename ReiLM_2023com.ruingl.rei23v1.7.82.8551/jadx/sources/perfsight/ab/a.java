package perfsight.ab;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.text.TextUtils;
import com.bytedance.apm.battery.config.c;
import com.bytedance.common.utility.e;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: Utils.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u000e\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u0007\u001a\u00020\u000bJ\u0006\u0010\b\u001a\u00020\u000bJ\u0006\u0010\t\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/ttgame/perfsight/Utils;", "", "()V", "FALSE", "", "TRUE", "UNKNOWN", "isOppo", "isSamsung", "isSihi", "isDeviceOnDozeMode", "", "context", "Landroid/content/Context;", "isDeviceOnPowerSave", "perfsight_battery_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    private static final int f4200b = 1;

    /* renamed from: c, reason: collision with root package name */
    private static final int f4201c = 2;
    private static final int d = 3;

    /* renamed from: a, reason: collision with root package name */
    public static final a f4199a = new a();
    private static int e = 3;
    private static int f = 3;

    /* renamed from: g, reason: collision with root package name */
    private static int f4202g = 3;

    private a() {
    }

    public final boolean a() {
        int i = e;
        if (i != 3) {
            return i == 1;
        }
        String a2 = Build.BRAND;
        int i2 = 2;
        if (!TextUtils.isEmpty(a2)) {
            Intrinsics.checkNotNullExpressionValue(a2, "a");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String lowerCase = a2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "oppo", false, 2, (Object) null)) {
                i2 = 1;
            }
        }
        e = i2;
        return i2 == 1;
    }

    public final boolean b() {
        int i = f4202g;
        if (i != 3) {
            return i == 1;
        }
        String a2 = Build.BRAND;
        int i2 = 2;
        if (!TextUtils.isEmpty(a2)) {
            Intrinsics.checkNotNullExpressionValue(a2, "a");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String lowerCase = a2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) e.ROM_SAMSUNG, false, 2, (Object) null)) {
                i2 = 1;
            }
        }
        f4202g = i2;
        return i2 == 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) r0, (java.lang.CharSequence) "kirin", false, 2, (java.lang.Object) null) != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c() {
        int i = f;
        if (i != 3) {
            return i == 1;
        }
        String a2 = Build.HARDWARE;
        int i2 = 2;
        if (!TextUtils.isEmpty(a2)) {
            Intrinsics.checkNotNullExpressionValue(a2, "a");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String lowerCase = a2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "hi", false, 2, (Object) null)) {
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault()");
                String lowerCase2 = a2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            }
            i2 = 1;
        }
        f = i2;
        return i2 == 1;
    }

    public final boolean a(Context context) {
        if (context == null || Build.VERSION.SDK_INT < 23) {
            return false;
        }
        try {
            Object systemService = context.getSystemService(c.BATTERY_POWER_LOCK);
            if (systemService != null) {
                return ((PowerManager) systemService).isDeviceIdleMode();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean b(Context context) {
        if (context == null || Build.VERSION.SDK_INT < 21) {
            return false;
        }
        try {
            Object systemService = context.getSystemService(c.BATTERY_POWER_LOCK);
            if (systemService != null) {
                return ((PowerManager) systemService).isPowerSaveMode();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
