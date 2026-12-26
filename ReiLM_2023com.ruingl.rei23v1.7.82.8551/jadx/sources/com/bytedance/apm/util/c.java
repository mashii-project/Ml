package com.bytedance.apm.util;

/* compiled from: ArrayUtils.java */
/* loaded from: classes.dex */
public class c {
    public static int indexOfFirst(Object[] objArr, Class<?> cls) {
        if (objArr != null && objArr.length != 0) {
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                if (objArr[i] != null && objArr[i].getClass().equals(cls)) {
                    return i;
                }
            }
        }
        return -1;
    }
}
