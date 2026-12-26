package com.bytedance.crash;

import com.bytedance.crash.ensure.a;
import com.bytedance.crash.runtime.m;
import com.bytedance.crash.upload.i;
import com.bytedance.crash.util.n;
import com.bytedance.crash.util.y;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes.dex */
public class EnsureImpl {
    public static final String NPTH_CATCH = "NPTH_CATCH";

    /* renamed from: a, reason: collision with root package name */
    private static final int f1798a = 5;

    public EnsureImpl() {
        a.init();
    }

    public boolean ensureTrue(boolean z) {
        if (!z) {
            report(null, Ensure.ENSURE_TRUE, null);
        }
        return z;
    }

    public boolean ensureTrue(boolean z, String str) {
        if (!z) {
            report(str, Ensure.ENSURE_TRUE, null);
        }
        return z;
    }

    public boolean ensureTrue(boolean z, String str, Map<String, String> map) {
        if (!z) {
            report(str, Ensure.ENSURE_TRUE, map);
        }
        return z;
    }

    public boolean ensureFalse(boolean z) {
        if (z) {
            report(null, Ensure.ENSURE_FALSE, null);
        }
        return z;
    }

    public boolean ensureFalse(boolean z, String str) {
        if (z) {
            report(str, Ensure.ENSURE_FALSE, null);
        }
        return z;
    }

    public boolean ensureFalse(boolean z, String str, Map<String, String> map) {
        if (z) {
            report(str, Ensure.ENSURE_FALSE, map);
        }
        return z;
    }

    public void ensureNotReachHere() {
        report(null, Ensure.ENSURE_NOT_REACH_HERE, null);
    }

    public void ensureNotReachHere(String str) {
        report(str, Ensure.ENSURE_NOT_REACH_HERE, null);
    }

    public void ensureNotReachHereForce(String str, Throwable th) {
        y.e(th);
        m.reportErr(th, str);
    }

    public void ensureNotReachHere(String str, Map<String, String> map) {
        report(str, Ensure.ENSURE_NOT_REACH_HERE, map);
    }

    public void ensureNotReachHere(Throwable th) {
        if (needReport(th)) {
            i.reportException(th, null, true);
        }
    }

    public void ensureNotReachHere(Throwable th, String str) {
        if (needReport(th)) {
            i.reportException(th, str, true);
        }
    }

    public void a(Thread thread, Throwable th) {
        i.a(thread, th);
    }

    public void ensureNotReachHere(Throwable th, String str, Map<String, String> map) {
        if (needReport(th)) {
            i.reportException(th, str, true, map, "core_exception_monitor");
        }
    }

    public void ensureNotReachHere(Throwable th, String str, String str2) {
        if (n.filterException(th)) {
            return;
        }
        i.reportException(th, str, true, str2);
    }

    public boolean ensureNotEmpty(Collection collection) {
        boolean z = (collection == null || collection.size() == 0) ? false : true;
        if (!z) {
            report(null, Ensure.ENSURE_NOT_EMPTY, null);
        }
        return z;
    }

    public boolean ensureNotNull(Object obj) {
        boolean z = obj != null;
        if (!z) {
            report(null, Ensure.ENSURE_NOT_NULL, null);
        }
        return z;
    }

    public boolean ensureNotNull(Object obj, String str) {
        boolean z = obj != null;
        if (!z) {
            report(str, Ensure.ENSURE_NOT_NULL, null);
        }
        return z;
    }

    public void reportLogE(int i, Throwable th, String str) {
        if (needReport(th)) {
            i.reportException(th, str, false);
        }
    }

    public void reportLogException(int i, Throwable th, String str) {
        reportLogE(i, th, str);
    }

    public void reportLogException(Throwable th) {
        ensureNotReachHere(th);
    }

    public void reportLogException(Throwable th, String str) {
        ensureNotReachHere(th, str);
    }

    public boolean needReport(Throwable th) {
        return NpthBus.getConfigManager().isEnsureEnable() && !n.filterException(th);
    }

    public void report(String str, String str2, Map<String, String> map) {
        if (NpthBus.getConfigManager().isEnsureEnable()) {
            i.report(Thread.currentThread().getStackTrace(), 5, str, str2, map);
        }
    }
}
