package com.bytedance.ttgame.perfsight;

import com.bytedance.ttgame.perfsight.adapter.IMonitor;
import com.bytedance.ttgame.perfsight.core.Logger;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: AppLogMonitorImpl.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0002J\u001c\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/ttgame/perfsight/AppLogMonitorImpl;", "Lcom/bytedance/ttgame/perfsight/adapter/IMonitor;", "flush", "", "cn", "(ZZ)V", "getParamsBeforeUpload", "Lorg/json/JSONObject;", "requestTrackSDKEvent", "", "data", "upload", "header", "Companion", "perfsight_monitor_applog_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class AppLogMonitorImpl implements IMonitor {
    private static final String TAG = "AppLogMonitorImpl";
    private final boolean cn;
    private final boolean flush;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AppLogMonitorImpl() {
        this(r0, r0, 3, null);
        boolean z = false;
    }

    public AppLogMonitorImpl(boolean z, boolean z2) {
        this.flush = z;
        this.cn = z2;
    }

    private final void requestTrackSDKEvent(JSONObject data) {
        try {
            if (this.cn) {
                data.put("params_for_special", "xuanwu");
            } else {
                data.put("params_for_special", "xuanwu_overseas");
            }
            Method declaredMethod = Class.forName("com.ss.android.common.lib.AppLogNewUtils").getDeclaredMethod("onEventV3", String.class, JSONObject.class);
            Intrinsics.checkNotNullExpressionValue(declaredMethod, "appLogClazz.getDeclaredM…:class.java\n            )");
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, "mgame_perfsight", data);
        } catch (Throwable th) {
            Logger.INSTANCE.e(TAG, "call applog failed");
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.IMonitor
    public JSONObject getParamsBeforeUpload() {
        return null;
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.IMonitor
    public boolean upload(JSONObject header, JSONObject data) {
        if (data != null) {
            data.put("header", header);
            requestTrackSDKEvent(data);
            Logger.INSTANCE.d(TAG, "submit");
            try {
                if (this.flush) {
                    Method declaredMethod = Class.forName("com.ss.android.common.applog.AppLog").getDeclaredMethod("flush", new Class[0]);
                    Intrinsics.checkNotNullExpressionValue(declaredMethod, "appLogClazz.getDeclaredMethod(\"flush\")");
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(null, new Object[0]);
                }
            } catch (Throwable th) {
                Logger.INSTANCE.e(TAG, "log flush error");
                th.printStackTrace();
            }
        }
        return true;
    }

    public /* synthetic */ AppLogMonitorImpl(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }
}
