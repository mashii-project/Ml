package com.benchmark.btc_annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.CLASS)
/* loaded from: classes.dex */
public @interface BTCStrategy {
    String dec();

    boolean isDynamic() default true;

    boolean isSticky() default false;

    String key();

    String owner();
}
