package com.google.android.play.core.splitinstall.testing;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.apm.constant.r;
import com.google.android.play.core.common.IntentSenderForResultStarter;
import com.google.android.play.core.internal.af;
import com.google.android.play.core.internal.ax;
import com.google.android.play.core.internal.bo;
import com.google.android.play.core.splitinstall.SplitInstallException;
import com.google.android.play.core.splitinstall.SplitInstallManager;
import com.google.android.play.core.splitinstall.SplitInstallRequest;
import com.google.android.play.core.splitinstall.SplitInstallSessionState;
import com.google.android.play.core.splitinstall.SplitInstallStateUpdatedListener;
import com.google.android.play.core.splitinstall.l;
import com.google.android.play.core.splitinstall.p;
import com.google.android.play.core.tasks.Task;
import com.google.android.play.core.tasks.Tasks;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public class FakeSplitInstallManager implements SplitInstallManager {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f3395a = 0;

    /* renamed from: c, reason: collision with root package name */
    private static final long f3396c = TimeUnit.SECONDS.toMillis(1);

    /* renamed from: b, reason: collision with root package name */
    private final Handler f3397b;
    private final Context d;
    private final p e;
    private final bo f;

    /* renamed from: g, reason: collision with root package name */
    private final af<SplitInstallSessionState> f3398g;
    private final af<SplitInstallSessionState> h;
    private final Executor i;
    private final com.google.android.play.core.splitinstall.e j;
    private final File k;
    private final AtomicReference<SplitInstallSessionState> l;
    private final Set<String> m;
    private final Set<String> n;
    private final AtomicBoolean o;
    private final a p;

    @Deprecated
    public FakeSplitInstallManager(Context context, File file) {
        this(context, file, new p(context, context.getPackageName()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FakeSplitInstallManager(Context context, File file, p pVar) {
        Executor a2 = com.google.android.play.core.splitcompat.p.a();
        bo boVar = new bo(context);
        a aVar = a.f3400a;
        this.f3397b = new Handler(Looper.getMainLooper());
        this.l = new AtomicReference<>();
        this.m = Collections.synchronizedSet(new HashSet());
        this.n = Collections.synchronizedSet(new HashSet());
        this.o = new AtomicBoolean(false);
        this.d = context;
        this.k = file;
        this.e = pVar;
        this.i = a2;
        this.f = boVar;
        this.p = aVar;
        this.h = new af<>();
        this.f3398g = new af<>();
        this.j = l.f3378a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ SplitInstallSessionState g(int i, SplitInstallSessionState splitInstallSessionState) {
        int status;
        if (splitInstallSessionState != null && i == splitInstallSessionState.sessionId() && ((status = splitInstallSessionState.status()) == 1 || status == 2 || status == 8 || status == 9 || status == 7)) {
            return SplitInstallSessionState.create(i, 7, splitInstallSessionState.errorCode(), splitInstallSessionState.bytesDownloaded(), splitInstallSessionState.totalBytesToDownload(), splitInstallSessionState.moduleNames(), splitInstallSessionState.languages());
        }
        throw new SplitInstallException(-3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ SplitInstallSessionState i(Integer num, int i, int i2, Long l, Long l2, List list, List list2, SplitInstallSessionState splitInstallSessionState) {
        SplitInstallSessionState create = splitInstallSessionState == null ? SplitInstallSessionState.create(0, 0, 0, 0L, 0L, new ArrayList(), new ArrayList()) : splitInstallSessionState;
        return SplitInstallSessionState.create(num == null ? create.sessionId() : num.intValue(), i, i2, l == null ? create.bytesDownloaded() : l.longValue(), l2 == null ? create.totalBytesToDownload() : l2.longValue(), list == null ? create.moduleNames() : list, list2 == null ? create.languages() : list2);
    }

    static final /* synthetic */ void j() {
        SystemClock.sleep(f3396c);
    }

    private final SplitInstallSessionState n() {
        return this.l.get();
    }

    private final synchronized SplitInstallSessionState o(i iVar) {
        SplitInstallSessionState n = n();
        SplitInstallSessionState a2 = iVar.a(n);
        if (this.l.compareAndSet(n, a2)) {
            return a2;
        }
        return null;
    }

    private final boolean p(final int i, final int i2, final Long l, final Long l2, final List<String> list, final Integer num, final List<String> list2) {
        SplitInstallSessionState o = o(new i(num, i, i2, l, l2, list, list2) { // from class: com.google.android.play.core.splitinstall.testing.b

            /* renamed from: a, reason: collision with root package name */
            private final Integer f3401a;

            /* renamed from: b, reason: collision with root package name */
            private final int f3402b;

            /* renamed from: c, reason: collision with root package name */
            private final int f3403c;
            private final Long d;
            private final Long e;
            private final List f;

            /* renamed from: g, reason: collision with root package name */
            private final List f3404g;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f3401a = num;
                this.f3402b = i;
                this.f3403c = i2;
                this.d = l;
                this.e = l2;
                this.f = list;
                this.f3404g = list2;
            }

            @Override // com.google.android.play.core.splitinstall.testing.i
            public final SplitInstallSessionState a(SplitInstallSessionState splitInstallSessionState) {
                return FakeSplitInstallManager.i(this.f3401a, this.f3402b, this.f3403c, this.d, this.e, this.f, this.f3404g, splitInstallSessionState);
            }
        });
        if (o == null) {
            return false;
        }
        t(o);
        return true;
    }

    private final Task<Integer> q(int i) {
        o(new e(i, null));
        return Tasks.b(new SplitInstallException(i));
    }

    private static String r(String str) {
        return str.split("\\.config\\.", 2)[0];
    }

    private final com.google.android.play.core.splitinstall.h s() {
        com.google.android.play.core.splitinstall.h c2 = this.e.c();
        if (c2 != null) {
            return c2;
        }
        throw new IllegalStateException("Language information could not be found. Make sure you are using the target application context, not the tests context, and the app is built as a bundle.");
    }

    private final void t(final SplitInstallSessionState splitInstallSessionState) {
        this.f3397b.post(new Runnable(this, splitInstallSessionState) { // from class: com.google.android.play.core.splitinstall.testing.f

            /* renamed from: a, reason: collision with root package name */
            private final FakeSplitInstallManager f3411a;

            /* renamed from: b, reason: collision with root package name */
            private final SplitInstallSessionState f3412b;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f3411a = this;
                this.f3412b = splitInstallSessionState;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f3411a.f(this.f3412b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(List<Intent> list, List<String> list2, List<String> list3, long j, boolean z) {
        this.j.a().a(list, new h(this, list2, list3, j, z, list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(List<String> list, List<String> list2, long j) {
        this.m.addAll(list);
        this.n.addAll(list2);
        Long valueOf = Long.valueOf(j);
        p(5, 0, valueOf, valueOf, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean w(int i) {
        return p(6, i, null, null, null, null, null);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void a(SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        this.f3398g.a(splitInstallStateUpdatedListener);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void b(SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        this.f3398g.b(splitInstallStateUpdatedListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final File c() {
        return this.k;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> cancelInstall(int i) {
        try {
            SplitInstallSessionState o = o(new e(i));
            if (o != null) {
                t(o);
            }
            return Tasks.a(null);
        } catch (SplitInstallException e) {
            return Tasks.b(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(List list, List list2, List list3, long j) {
        if (this.o.get()) {
            w(-6);
        } else if (this.j.a() != null) {
            u(list, list2, list3, j, false);
        } else {
            v(list2, list3, j);
        }
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> deferredInstall(List<String> list) {
        return Tasks.b(new SplitInstallException(-5));
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> deferredLanguageInstall(List<Locale> list) {
        return Tasks.b(new SplitInstallException(-5));
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> deferredLanguageUninstall(List<Locale> list) {
        return Tasks.b(new SplitInstallException(-5));
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> deferredUninstall(List<String> list) {
        return Tasks.b(new SplitInstallException(-5));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(long j, List list, List list2, List list3) {
        long j2 = j / 3;
        long j3 = 0;
        for (int i = 0; i < 3; i++) {
            j3 = Math.min(j, j3 + j2);
            p(2, 0, Long.valueOf(j3), Long.valueOf(j), null, null, null);
            j();
            SplitInstallSessionState n = n();
            if (n.status() == 9 || n.status() == 7 || n.status() == 6) {
                return;
            }
        }
        this.i.execute(new g(this, list, list2, list3, j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(SplitInstallSessionState splitInstallSessionState) {
        this.f3398g.c(splitInstallSessionState);
        this.h.c(splitInstallSessionState);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Set<String> getInstalledLanguages() {
        HashSet hashSet = new HashSet();
        if (this.e.b() != null) {
            hashSet.addAll(this.e.b());
        }
        hashSet.addAll(this.n);
        return hashSet;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Set<String> getInstalledModules() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.e.a());
        hashSet.addAll(this.m);
        return hashSet;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<SplitInstallSessionState> getSessionState(int i) {
        SplitInstallSessionState n = n();
        return (n == null || n.sessionId() != i) ? Tasks.b(new SplitInstallException(-4)) : Tasks.a(n);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<List<SplitInstallSessionState>> getSessionStates() {
        SplitInstallSessionState n = n();
        return Tasks.a(n != null ? Collections.singletonList(n) : Collections.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            String b2 = ax.b(file);
            Uri fromFile = Uri.fromFile(file);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(fromFile, this.d.getContentResolver().getType(fromFile));
            intent.addFlags(1);
            intent.putExtra(r.STATS_KEY_MODULE_NAME, r(b2));
            intent.putExtra("split_id", b2);
            arrayList.add(intent);
            arrayList2.add(r(ax.b(file)));
        }
        SplitInstallSessionState n = n();
        if (n == null) {
            return;
        }
        this.i.execute(new g(this, n.totalBytesToDownload(), arrayList, arrayList2, list2));
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void registerListener(SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        this.h.a(splitInstallStateUpdatedListener);
    }

    public void setShouldNetworkError(boolean z) {
        this.o.set(z);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final boolean startConfirmationDialogForResult(SplitInstallSessionState splitInstallSessionState, Activity activity, int i) throws IntentSender.SendIntentException {
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final boolean startConfirmationDialogForResult(SplitInstallSessionState splitInstallSessionState, IntentSenderForResultStarter intentSenderForResultStarter, int i) throws IntentSender.SendIntentException {
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Integer> startInstall(final SplitInstallRequest splitInstallRequest) {
        int i;
        File[] fileArr;
        int i2;
        int i3;
        try {
            SplitInstallSessionState o = o(new i(splitInstallRequest) { // from class: com.google.android.play.core.splitinstall.testing.d

                /* renamed from: a, reason: collision with root package name */
                private final SplitInstallRequest f3408a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f3408a = splitInstallRequest;
                }

                @Override // com.google.android.play.core.splitinstall.testing.i
                public final SplitInstallSessionState a(SplitInstallSessionState splitInstallSessionState) {
                    SplitInstallRequest splitInstallRequest2 = this.f3408a;
                    int i4 = FakeSplitInstallManager.f3395a;
                    if (splitInstallSessionState == null || splitInstallSessionState.hasTerminalStatus()) {
                        return SplitInstallSessionState.create(splitInstallSessionState == null ? 1 : 1 + splitInstallSessionState.sessionId(), 1, 0, 0L, 0L, splitInstallRequest2.getModuleNames(), new ArrayList());
                    }
                    throw new SplitInstallException(-1);
                }
            });
            if (o == null) {
                return q(-100);
            }
            int sessionId = o.sessionId();
            final ArrayList arrayList = new ArrayList();
            Iterator<Locale> it = splitInstallRequest.getLanguages().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getLanguage());
            }
            HashSet hashSet = new HashSet();
            final ArrayList arrayList2 = new ArrayList();
            File[] listFiles = this.k.listFiles();
            if (listFiles == null) {
                Log.w("FakeSplitInstallManager", "Specified splits directory does not exist.");
                return q(-5);
            }
            int length = listFiles.length;
            int i4 = 0;
            long j = 0;
            while (i4 < length) {
                File file = listFiles[i4];
                String b2 = ax.b(file);
                String r = r(b2);
                hashSet.add(b2);
                if (splitInstallRequest.getModuleNames().contains(r)) {
                    String r2 = r(b2);
                    HashSet hashSet2 = new HashSet(this.f.a());
                    fileArr = listFiles;
                    i2 = length;
                    Map<String, Set<String>> a2 = s().a(Arrays.asList(r2));
                    HashSet hashSet3 = new HashSet();
                    Iterator<Set<String>> it2 = a2.values().iterator();
                    while (it2.hasNext()) {
                        hashSet3.addAll(it2.next());
                    }
                    HashSet hashSet4 = new HashSet();
                    Iterator it3 = hashSet2.iterator();
                    while (it3.hasNext()) {
                        String str = (String) it3.next();
                        Iterator it4 = it3;
                        if (str.contains("_")) {
                            i3 = sessionId;
                            str = str.split("_", -1)[0];
                        } else {
                            i3 = sessionId;
                        }
                        hashSet4.add(str);
                        it3 = it4;
                        sessionId = i3;
                    }
                    i = sessionId;
                    hashSet4.addAll(this.n);
                    hashSet4.addAll(arrayList);
                    HashSet hashSet5 = new HashSet();
                    for (Map.Entry<String, Set<String>> entry : a2.entrySet()) {
                        if (hashSet4.contains(entry.getKey())) {
                            hashSet5.addAll(entry.getValue());
                        }
                    }
                    if (!hashSet3.contains(b2) || hashSet5.contains(b2)) {
                        j += file.length();
                        arrayList2.add(file);
                        break;
                        i4++;
                        listFiles = fileArr;
                        length = i2;
                        sessionId = i;
                    }
                } else {
                    i = sessionId;
                    fileArr = listFiles;
                    i2 = length;
                }
                List<Locale> languages = splitInstallRequest.getLanguages();
                ArrayList arrayList3 = new ArrayList(this.m);
                arrayList3.addAll(Arrays.asList("", r.STATS_BASE_MODULE));
                Map<String, Set<String>> a3 = s().a(arrayList3);
                for (Locale locale : languages) {
                    if (a3.containsKey(locale.getLanguage()) && a3.get(locale.getLanguage()).contains(b2)) {
                        j += file.length();
                        arrayList2.add(file);
                        break;
                    }
                }
                i4++;
                listFiles = fileArr;
                length = i2;
                sessionId = i;
            }
            int i5 = sessionId;
            String valueOf = String.valueOf(hashSet);
            String valueOf2 = String.valueOf(splitInstallRequest.getModuleNames());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22 + String.valueOf(valueOf2).length());
            sb.append("availableSplits ");
            sb.append(valueOf);
            sb.append(" want ");
            sb.append(valueOf2);
            Log.i("FakeSplitInstallManager", sb.toString());
            if (!hashSet.containsAll(new HashSet(splitInstallRequest.getModuleNames()))) {
                return q(-2);
            }
            Long valueOf3 = Long.valueOf(j);
            List<String> moduleNames = splitInstallRequest.getModuleNames();
            Integer valueOf4 = Integer.valueOf(i5);
            p(1, 0, 0L, valueOf3, moduleNames, valueOf4, arrayList);
            this.i.execute(new Runnable(this, arrayList2, arrayList) { // from class: com.google.android.play.core.splitinstall.testing.c

                /* renamed from: a, reason: collision with root package name */
                private final FakeSplitInstallManager f3405a;

                /* renamed from: b, reason: collision with root package name */
                private final List f3406b;

                /* renamed from: c, reason: collision with root package name */
                private final List f3407c;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f3405a = this;
                    this.f3406b = arrayList2;
                    this.f3407c = arrayList;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f3405a.h(this.f3406b, this.f3407c);
                }
            });
            return Tasks.a(valueOf4);
        } catch (SplitInstallException e) {
            return q(e.getErrorCode());
        }
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void unregisterListener(SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        this.h.b(splitInstallStateUpdatedListener);
    }
}
