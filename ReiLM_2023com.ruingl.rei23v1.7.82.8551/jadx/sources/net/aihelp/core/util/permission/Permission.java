package net.aihelp.core.util.permission;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface Permission {

    /* loaded from: classes3.dex */
    public enum Result {
        GRANTED,
        DENIED,
        RATIONAL,
        GO_SETTING,
        NONE
    }

    /* loaded from: classes3.dex */
    public enum State {
        AVAILABLE,
        UNAVAILABLE,
        ASKABLE,
        RATIONAL
    }

    int requestCode() default 0;
}
