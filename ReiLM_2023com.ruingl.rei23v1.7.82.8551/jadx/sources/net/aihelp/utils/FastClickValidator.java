package net.aihelp.utils;

/* loaded from: classes3.dex */
public class FastClickValidator {
    private static long lastClickTime;

    public static boolean validate(float f) {
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = ((float) (currentTimeMillis - lastClickTime)) > f * 1000.0f;
        lastClickTime = currentTimeMillis;
        return z;
    }

    public static boolean validate() {
        return validate(1.0f);
    }
}
