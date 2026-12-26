package com.bytedance.crash.runtime.assembly;

import android.content.Context;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.runtime.assembly.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: CrashContextAssembly.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static volatile d f2028a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f2029b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<CrashType, b> f2030c = new HashMap();
    private a d;
    private BatteryWatcher e;

    private d(Context context) {
        this.f2029b = context;
        try {
            this.d = a.getInstance();
            this.e = new BatteryWatcher(context);
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
    }

    public static d getInstance() {
        if (f2028a == null) {
            Context applicationContext = NpthBus.getApplicationContext();
            if (applicationContext == null) {
                throw new IllegalArgumentException("NpthBus not init");
            }
            f2028a = new d(applicationContext);
        }
        return f2028a;
    }

    private b a(CrashType crashType) {
        b bVar = this.f2030c.get(crashType);
        if (bVar != null) {
            return bVar;
        }
        switch (AnonymousClass2.f2031a[crashType.ordinal()]) {
            case 1:
                bVar = new e(this.f2029b, this.d, this.e, false);
                break;
            case 2:
                bVar = new e(this.f2029b, this.d, this.e, true);
                break;
            case 3:
                bVar = new f(this.f2029b, this.d, this.e);
                break;
            case 4:
                bVar = new c(CrashType.ANR, this.f2029b, this.d, this.e);
                break;
            case 5:
                bVar = new c(CrashType.DART, this.f2029b, this.d, this.e);
                break;
            case 6:
                bVar = new c(CrashType.GAME, this.f2029b, this.d, this.e);
                break;
            case 7:
                bVar = new c(CrashType.CUSTOM_JAVA, this.f2029b, this.d, this.e);
                break;
            case 8:
                bVar = new b(CrashType.ENSURE, this.f2029b, this.d, this.e) { // from class: com.bytedance.crash.runtime.assembly.d.1
                };
                break;
        }
        if (bVar != null) {
            this.f2030c.put(crashType, bVar);
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CrashContextAssembly.java */
    /* renamed from: com.bytedance.crash.runtime.assembly.d$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2031a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f2031a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2031a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2031a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2031a[CrashType.ANR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2031a[CrashType.DART.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2031a[CrashType.GAME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2031a[CrashType.CUSTOM_JAVA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2031a[CrashType.ENSURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public com.bytedance.crash.entity.b assemblyCrash(CrashType crashType, com.bytedance.crash.entity.b bVar, b.a aVar, boolean z) {
        b a2;
        return (crashType == null || (a2 = a(crashType)) == null) ? bVar : a2.assemblyCrashBody(bVar, aVar, z);
    }

    public com.bytedance.crash.entity.b assemblyCrash(CrashType crashType, com.bytedance.crash.entity.b bVar) {
        return assemblyCrash(crashType, bVar, null, false);
    }

    public com.bytedance.crash.entity.b assemblyCrash(List<com.bytedance.crash.entity.b> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        com.bytedance.crash.entity.b bVar = new com.bytedance.crash.entity.b();
        JSONArray jSONArray = new JSONArray();
        Iterator<com.bytedance.crash.entity.b> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getJson());
        }
        bVar.put("data", jSONArray);
        Header createHeader = Header.createHeader(this.f2029b);
        Header.addRuntimeHeader(createHeader);
        createHeader.expandCommonParams();
        createHeader.setDeviceId();
        createHeader.setUserId();
        Header.addOtherHeader(createHeader);
        bVar.setHeader(createHeader);
        return bVar;
    }
}
