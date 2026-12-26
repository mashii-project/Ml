package com.ss.android.deviceregister;

/* compiled from: IAdIdConfig.java */
/* loaded from: classes3.dex */
public interface k {
    boolean enablePrefetchAdId();

    long getAdIdWaitTime();

    /* compiled from: IAdIdConfig.java */
    /* loaded from: classes3.dex */
    public static class a implements k {
        @Override // com.ss.android.deviceregister.k
        public long getAdIdWaitTime() {
            return 100L;
        }

        @Override // com.ss.android.deviceregister.k
        public boolean enablePrefetchAdId() {
            return !com.ss.android.deviceregister.utils.e.isMeizu();
        }
    }
}
