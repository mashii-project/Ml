package com.bytedance.common.utility.collection;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: MaxSizeLinkedHashMap.java */
/* loaded from: classes.dex */
public class c<K, V> extends LinkedHashMap<K, V> {

    /* renamed from: b, reason: collision with root package name */
    private static final long f1701b = 3805937866184666407L;

    /* renamed from: c, reason: collision with root package name */
    private static final float f1702c = 0.75f;

    /* renamed from: a, reason: collision with root package name */
    final int f1703a;

    public c(int i, int i2) {
        this(i, i2, false);
    }

    public c(int i, int i2, boolean z) {
        super(i2, 0.75f, true);
        this.f1703a = i;
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry<K, V> entry) {
        return size() > this.f1703a;
    }
}
