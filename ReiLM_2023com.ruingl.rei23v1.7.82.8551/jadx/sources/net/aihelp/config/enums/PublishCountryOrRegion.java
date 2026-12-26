package net.aihelp.config.enums;

/* loaded from: classes3.dex */
public enum PublishCountryOrRegion {
    CN,
    IN;

    public static PublishCountryOrRegion fromValue(int i) {
        if (i == 1) {
            return CN;
        }
        if (i != 2) {
            return null;
        }
        return IN;
    }
}
