package com.bytedance.tracing.internal.utils;

import java.util.Random;

/* compiled from: RandomUtil.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<Random> f2711a = new ThreadLocal<Random>() { // from class: com.bytedance.tracing.internal.utils.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    };

    public static long uniqueId() {
        long j = 0;
        while (j == 0) {
            j = current().nextLong();
        }
        return Math.abs(j);
    }

    public static Random current() {
        return f2711a.get();
    }
}
