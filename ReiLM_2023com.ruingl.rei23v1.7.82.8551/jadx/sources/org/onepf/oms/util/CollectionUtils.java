package org.onepf.oms.util;

import java.util.Collection;
import java.util.Map;

/* loaded from: classes3.dex */
public final class CollectionUtils {
    public static boolean isEmpty(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    public static boolean isEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static boolean isEmpty(Object[] objArr) {
        return objArr == null || objArr.length == 0;
    }

    private CollectionUtils() {
    }
}
