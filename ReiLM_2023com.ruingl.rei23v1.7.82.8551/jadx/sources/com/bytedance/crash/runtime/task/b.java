package com.bytedance.crash.runtime.task;

import android.content.Context;
import android.os.Handler;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.runtime.d;
import com.bytedance.crash.runtime.n;
import com.bytedance.crash.runtime.q;
import java.util.Map;

/* compiled from: CommonParamsTask.java */
/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: a, reason: collision with root package name */
    private static b f2119a;

    @Override // com.bytedance.crash.runtime.task.a
    public /* bridge */ /* synthetic */ Handler getHandler() {
        return super.getHandler();
    }

    public static b get() {
        if (f2119a == null) {
            f2119a = new b(n.getDefaultHandler().getHandler(), 0L, 30000L, NpthBus.getApplicationContext());
        }
        return f2119a;
    }

    private b(Handler handler, long j, long j2, Context context) {
        super(handler, j, j2);
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, Object> map;
        n.getDefaultHandler().getHandler().removeCallbacks(this);
        try {
            map = NpthBus.getCommonParams().getParamsMapRaw();
        } catch (Throwable unused) {
            map = null;
        }
        if (map != null) {
            try {
                if (d.unavailableParams(map)) {
                    a(a());
                }
            } catch (Throwable unused2) {
                return;
            }
        }
        q.getInstance().update(map, com.bytedance.crash.entity.c.getAllData());
    }

    public static void updateWhenChange() {
        n.getDefaultHandler().postDelayed(get(), 1000L);
    }
}
