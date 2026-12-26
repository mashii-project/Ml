package com.bytedance.applog.monitor;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.bytedance.applog.monitor.e;
import java.util.HashMap;
import java.util.List;

/* compiled from: Monitor.java */
/* loaded from: classes.dex */
public class c implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    static final long f1601a = -1;

    /* renamed from: b, reason: collision with root package name */
    static final int f1602b = a.values().length;

    /* renamed from: c, reason: collision with root package name */
    static final int f1603c = 1;
    static final int d = 4;
    private static final int e = 2;
    private static final int f = 3;

    /* renamed from: g, reason: collision with root package name */
    private static final int f1604g = 5;
    private static final long h = 10000;
    private static final long i = 86400000;
    private static final String j = "Monitor";
    private static final int s = 3;
    private long k;
    private boolean l;
    private final Handler m;
    private volatile com.bytedance.applog.monitor.b n;
    private Context o;
    private HashMap[] p;
    private e q;
    private final String r;
    private long t;

    /* compiled from: Monitor.java */
    /* loaded from: classes.dex */
    public enum a {
        monitor_default,
        event,
        event_v3,
        log_data,
        item_impression,
        launch,
        terminate,
        real_event,
        pack,
        database,
        register,
        active,
        config,
        ab_config,
        engine
    }

    /* compiled from: Monitor.java */
    /* renamed from: com.bytedance.applog.monitor.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0066c {
        monitor_default,
        init,
        f_block,
        f_cache,
        f_filter,
        f_sampling,
        f_db_insert,
        f_db_delete,
        f_to_pack,
        success,
        f_net,
        f_to_bytes,
        f_to_bytes_null,
        f_to_bytes_compress,
        f_to_bytes_encrypt,
        f_send_check,
        f_split_terminate,
        f_filter_terminate,
        f_congestion_control,
        f_backoff_ratio,
        f_device_none,
        f_resp_error,
        f_load,
        f_not_init,
        f_no_session,
        s_rt_net,
        f_rt_to_bytes,
        f_size_limit,
        f_log_size_limit,
        f_overflow,
        f_log_overflow,
        f_stop,
        f_expire,
        f_no_network,
        f_exception,
        f_lost_impression,
        total_success,
        before_send,
        f_net_minus,
        f_net_zero,
        f_net_10,
        f_net_11,
        f_net_12,
        f_net_13,
        f_net_14,
        f_net_1xx,
        f_net_2xx,
        f_net_3xx,
        f_net_4xx,
        f_net_5xx,
        init_middle1,
        init_middle2,
        init_middle3,
        init_today,
        success_today,
        init_old,
        success_old,
        init_drop,
        success_drop,
        is_first_launch,
        repeat_first_launch,
        increase_cursor_window_size,
        cursor_window_size_overflow,
        bdinstall_lost_header_ready_callback,
        engine_event_cache_overflow,
        break_pack_misc_other_exception;


        /* renamed from: a, reason: collision with root package name */
        private static HashMap<String, EnumC0066c> f1609a = new HashMap<>();

        /* renamed from: b, reason: collision with root package name */
        private static HashMap<Integer, EnumC0066c> f1610b = new HashMap<>();

        static {
            for (EnumC0066c enumC0066c : values()) {
                f1609a.put(enumC0066c.name(), enumC0066c);
                f1610b.put(Integer.valueOf(enumC0066c.ordinal()), enumC0066c);
            }
        }

        public static EnumC0066c getOldState(EnumC0066c enumC0066c) {
            if (enumC0066c == null) {
                return null;
            }
            return getStateByName(enumC0066c.name() + "_old");
        }

        public static EnumC0066c getDropState(EnumC0066c enumC0066c) {
            if (enumC0066c == null) {
                return null;
            }
            return getStateByName(enumC0066c.name() + "_drop");
        }

        public static EnumC0066c getTodayState(EnumC0066c enumC0066c) {
            if (enumC0066c == null) {
                return null;
            }
            return getStateByName(enumC0066c.name() + "_today");
        }

        public static EnumC0066c getStateById(int i) {
            return f1610b.get(Integer.valueOf(i));
        }

        public static EnumC0066c getStateByName(String str) {
            return f1609a.get(str);
        }
    }

    public c(Looper looper, com.bytedance.applog.monitor.b bVar) {
        this(looper, bVar, "bdtracker_");
    }

    public c(Looper looper, com.bytedance.applog.monitor.b bVar, String str) {
        this.p = new HashMap[f1602b];
        this.t = 0L;
        this.r = str;
        this.n = bVar;
        if (looper == null) {
            HandlerThread handlerThread = new HandlerThread("bd_monitor_wt");
            handlerThread.start();
            looper = handlerThread.getLooper();
        }
        this.m = new Handler(looper, this);
    }

    public void setContext(Context context) {
        this.o = context;
        this.m.sendEmptyMessage(1);
    }

    public void setMonitorUploader(com.bytedance.applog.monitor.b bVar) {
        this.n = bVar;
    }

    public void record(a aVar, EnumC0066c enumC0066c) {
        recordCount(aVar, enumC0066c, 1);
    }

    public void recordCount(a aVar, EnumC0066c enumC0066c, int i2) {
        if (aVar == null || enumC0066c == null || i2 <= 0) {
            return;
        }
        this.m.obtainMessage(2, aVar.ordinal(), enumC0066c.ordinal(), Integer.valueOf(i2)).sendToTarget();
    }

    public void recordCountWithTime(a aVar, EnumC0066c enumC0066c, int i2, long j2) {
        EnumC0066c oldState;
        EnumC0066c dropState;
        if (aVar == null || enumC0066c == null || i2 <= 0) {
            return;
        }
        boolean z = false;
        if (j2 > 0 && j2 < this.t && (dropState = EnumC0066c.getDropState(enumC0066c)) != null) {
            this.m.obtainMessage(5, aVar.ordinal(), dropState.ordinal(), Integer.valueOf(i2)).sendToTarget();
            return;
        }
        if (j2 > 0 && !f.isToday(j2) && (oldState = EnumC0066c.getOldState(enumC0066c)) != null) {
            z = true;
            this.m.obtainMessage(5, aVar.ordinal(), oldState.ordinal(), Integer.valueOf(i2)).sendToTarget();
        }
        if (z) {
            this.m.obtainMessage(5, aVar.ordinal(), enumC0066c.ordinal(), Integer.valueOf(i2)).sendToTarget();
        } else {
            this.m.obtainMessage(2, aVar.ordinal(), enumC0066c.ordinal(), Integer.valueOf(i2)).sendToTarget();
        }
    }

    public void recordTime(a aVar, EnumC0066c enumC0066c, long j2) {
        if (aVar == null || enumC0066c == null || j2 <= 0) {
            return;
        }
        this.m.obtainMessage(3, aVar.ordinal(), enumC0066c.ordinal(), Long.valueOf(j2)).sendToTarget();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i2 = message.what;
        if (i2 == 1) {
            a();
        } else if (i2 == 2 || i2 == 3) {
            a(message, false);
        } else if (i2 == 4) {
            c();
        } else if (i2 == 5) {
            a(message, true);
        }
        return true;
    }

    private void a() {
        if (this.o == null) {
            return;
        }
        if (this.q == null) {
            this.q = new e(this.o, this.r);
        }
        e.a b2 = this.q.b();
        this.p = g.a(g.a(b2.f1617b), this.p);
        this.k = b2.f1616a;
        b();
    }

    private void b() {
        SharedPreferences sharedPreferences = this.o.getSharedPreferences(this.r + "monitor", 0);
        long j2 = sharedPreferences.getLong("monitor_install_time3", 0L);
        this.t = j2;
        if (j2 <= 0 || j2 > System.currentTimeMillis()) {
            this.t = System.currentTimeMillis();
            sharedPreferences.edit().putLong("monitor_install_time3", this.t).apply();
        }
        Log.d(j, "loadInstallTimeOrSaveNow[:296]: mInstallTime = " + this.t);
    }

    private void c() {
        if (this.o == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (Math.abs(currentTimeMillis - this.k) >= 86400000 && e()) {
            this.k = currentTimeMillis;
            this.p = new HashMap[f1602b];
        }
        this.l = false;
        d();
    }

    private void d() {
        if (this.q == null) {
            this.q = new e(this.o, this.r);
        }
        this.q.a();
        this.q.a(this.k, g.a(this.p));
    }

    private boolean e() {
        List<d> b2 = g.b(this.p);
        if (this.n == null || b2.size() == 0) {
            return false;
        }
        Log.i(j, "[report]: reportDataLists:" + b2.size());
        return this.n.onUpload(b2);
    }

    private void a(Message message, boolean z) {
        if (this.o != null && !this.l) {
            this.l = true;
            this.m.removeMessages(4);
            this.m.sendEmptyMessageDelayed(4, h);
        }
        int i2 = message.arg1;
        int i3 = message.arg2;
        HashMap<Integer, b> hashMap = this.p[i2];
        if (hashMap == null) {
            hashMap = new HashMap<>(4);
            this.p[i2] = hashMap;
        }
        b bVar = hashMap.get(Integer.valueOf(i3));
        if (bVar == null) {
            bVar = new b();
        }
        if (!z) {
            a(i3, hashMap, message);
        }
        if (message.what == 2) {
            bVar.f1606a += ((Integer) message.obj).intValue();
            bVar.f1607b = -1L;
        } else if (message.what == 3) {
            bVar.f1607b += ((Long) message.obj).longValue();
            bVar.f1606a++;
        }
        hashMap.put(Integer.valueOf(i3), bVar);
    }

    private void a(int i2, HashMap<Integer, b> hashMap, Message message) {
        EnumC0066c stateById = EnumC0066c.getStateById(i2);
        EnumC0066c todayState = EnumC0066c.getTodayState(stateById);
        EnumC0066c oldState = EnumC0066c.getOldState(stateById);
        if (todayState == null || oldState == null) {
            return;
        }
        b bVar = hashMap.get(Integer.valueOf(todayState.ordinal()));
        if (bVar == null) {
            bVar = new b();
        }
        if (!f.isToday(bVar.f1608c)) {
            f();
            bVar = new b();
        }
        if (message.what == 2) {
            bVar.f1606a += ((Integer) message.obj).intValue();
            bVar.f1607b = -1L;
        } else if (message.what == 3) {
            bVar.f1607b += ((Long) message.obj).longValue();
            bVar.f1606a++;
        }
        hashMap.put(Integer.valueOf(todayState.ordinal()), bVar);
    }

    private void f() {
        a[] values = a.values();
        EnumC0066c[] enumC0066cArr = {EnumC0066c.init, EnumC0066c.success};
        for (a aVar : values) {
            HashMap hashMap = this.p[aVar.ordinal()];
            if (hashMap != null) {
                for (int i2 = 0; i2 < 2; i2++) {
                    EnumC0066c enumC0066c = enumC0066cArr[i2];
                    EnumC0066c todayState = EnumC0066c.getTodayState(enumC0066c);
                    EnumC0066c oldState = EnumC0066c.getOldState(enumC0066c);
                    if (todayState != null && oldState != null) {
                        b bVar = (b) hashMap.get(Integer.valueOf(todayState.ordinal()));
                        b bVar2 = (b) hashMap.get(Integer.valueOf(oldState.ordinal()));
                        if (bVar != null && !f.isToday(bVar.f1608c)) {
                            hashMap.put(Integer.valueOf(oldState.ordinal()), g.a(bVar, bVar2));
                            hashMap.put(Integer.valueOf(todayState.ordinal()), new b());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Monitor.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        int f1606a;

        /* renamed from: b, reason: collision with root package name */
        long f1607b;

        /* renamed from: c, reason: collision with root package name */
        long f1608c;

        public b(long j) {
            this.f1608c = j;
        }

        public b() {
            this.f1608c = System.currentTimeMillis();
        }

        public b(b bVar) {
            this.f1606a = bVar.f1606a;
            this.f1607b = bVar.f1607b;
            this.f1608c = bVar.f1608c;
        }
    }
}
