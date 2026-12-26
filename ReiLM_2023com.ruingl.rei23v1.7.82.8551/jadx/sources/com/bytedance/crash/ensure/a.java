package com.bytedance.crash.ensure;

import com.bytedance.crash.Ensure;
import com.bytedance.crash.upload.i;
import com.bytedance.news.common.service.manager.e;
import com.bytedance.services.apm.api.IEnsure;
import com.bytedance.services.apm.api.b;
import java.util.Collection;
import java.util.Map;

/* compiled from: EnsureInitInner.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f1879a;

    public static void init() {
        if (f1879a) {
            return;
        }
        f1879a = true;
        try {
            IEnsure iEnsure = new IEnsure() { // from class: com.bytedance.crash.ensure.EnsureInitInner$1
                @Override // com.bytedance.services.apm.api.IEnsure
                public boolean ensureTrue(boolean z) {
                    if (!z) {
                        Ensure.getInstance().report(null, Ensure.ENSURE_TRUE, null);
                    }
                    return z;
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public boolean ensureTrue(boolean z, String str) {
                    if (!z) {
                        Ensure.getInstance().report(str, Ensure.ENSURE_TRUE, null);
                    }
                    return z;
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public boolean ensureTrue(boolean z, String str, Map<String, String> map) {
                    if (!z) {
                        Ensure.getInstance().report(str, Ensure.ENSURE_TRUE, map);
                    }
                    return z;
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public boolean ensureFalse(boolean z) {
                    if (z) {
                        Ensure.getInstance().report(null, Ensure.ENSURE_FALSE, null);
                    }
                    return z;
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public boolean ensureFalse(boolean z, String str) {
                    if (z) {
                        Ensure.getInstance().report(str, Ensure.ENSURE_FALSE, null);
                    }
                    return z;
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public boolean ensureFalse(boolean z, String str, Map<String, String> map) {
                    if (z) {
                        Ensure.getInstance().report(str, Ensure.ENSURE_FALSE, map);
                    }
                    return z;
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public void ensureNotReachHere() {
                    Ensure.getInstance().report(null, Ensure.ENSURE_NOT_REACH_HERE, null);
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public void ensureNotReachHere(String str) {
                    Ensure.getInstance().report(str, Ensure.ENSURE_NOT_REACH_HERE, null);
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public void ensureNotReachHere(String str, Map<String, String> map) {
                    Ensure.getInstance().report(str, Ensure.ENSURE_NOT_REACH_HERE, map);
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public void ensureNotReachHere(Throwable th) {
                    if (Ensure.getInstance().needReport(th)) {
                        i.reportException(th, null, true);
                    }
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public void ensureNotReachHere(Throwable th, String str) {
                    if (Ensure.getInstance().needReport(th)) {
                        i.reportException(th, str, true);
                    }
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public void ensureNotReachHere(Throwable th, String str, Map<String, String> map) {
                    if (Ensure.getInstance().needReport(th)) {
                        i.reportException(th, str, true, map, "core_exception_monitor");
                    }
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public boolean ensureNotEmpty(Collection collection) {
                    boolean z = (collection == null || collection.size() == 0) ? false : true;
                    if (!z) {
                        Ensure.getInstance().report(null, Ensure.ENSURE_NOT_EMPTY, null);
                    }
                    return z;
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public boolean ensureNotNull(Object obj) {
                    boolean z = obj != null;
                    if (!z) {
                        Ensure.getInstance().report(null, Ensure.ENSURE_NOT_NULL, null);
                    }
                    return z;
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public boolean ensureNotNull(Object obj, String str) {
                    boolean z = obj != null;
                    if (!z) {
                        Ensure.getInstance().report(str, Ensure.ENSURE_NOT_NULL, null);
                    }
                    return z;
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public void reportLogException(int i, Throwable th, String str) {
                    Ensure.getInstance().reportLogE(i, th, str);
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public void reportLogException(Throwable th) {
                    ensureNotReachHere(th);
                }

                @Override // com.bytedance.services.apm.api.IEnsure
                public void reportLogException(Throwable th, String str) {
                    ensureNotReachHere(th, str);
                }
            };
            e.registerService((Class<IEnsure>) IEnsure.class, iEnsure);
            b.setEnsureImpl(iEnsure);
        } catch (Throwable unused) {
        }
    }
}
