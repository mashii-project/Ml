package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.play.core.tasks.OnSuccessListener;
import com.google.android.play.core.tasks.Task;
import com.google.android.play.core.tasks.Tasks;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class an implements t {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.play.core.internal.ag f2964a = new com.google.android.play.core.internal.ag("AssetPackServiceImpl");

    /* renamed from: b, reason: collision with root package name */
    private static final Intent f2965b = new Intent("com.google.android.play.core.assetmoduleservice.BIND_ASSET_MODULE_SERVICE").setPackage("com.android.vending");

    /* renamed from: c, reason: collision with root package name */
    private final String f2966c;
    private final bo d;
    private com.google.android.play.core.internal.aq<com.google.android.play.core.internal.t> e;
    private com.google.android.play.core.internal.aq<com.google.android.play.core.internal.t> f;

    /* renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f2967g = new AtomicBoolean();

    /* JADX INFO: Access modifiers changed from: package-private */
    public an(Context context, bo boVar) {
        this.f2966c = context.getPackageName();
        this.d = boVar;
        if (com.google.android.play.core.internal.bp.a(context)) {
            Context c2 = com.google.android.play.core.splitcompat.p.c(context);
            com.google.android.play.core.internal.ag agVar = f2964a;
            Intent intent = f2965b;
            this.e = new com.google.android.play.core.internal.aq<>(c2, agVar, "AssetPackService", intent, u.f3177b);
            this.f = new com.google.android.play.core.internal.aq<>(com.google.android.play.core.splitcompat.p.c(context), agVar, "AssetPackService-keepAlive", intent, u.f3176a);
        }
        f2964a.a("AssetPackService initiated.", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle A(int i, String str) {
        Bundle B = B(i);
        B.putString(com.bytedance.apm.constant.r.STATS_KEY_MODULE_NAME, str);
        return B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle B(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("session_id", i);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle C() {
        Bundle bundle = new Bundle();
        bundle.putInt("playcore_version_code", 11000);
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(0);
        arrayList.add(1);
        bundle.putIntegerArrayList("supported_compression_formats", arrayList);
        bundle.putIntegerArrayList("supported_patch_formats", new ArrayList<>());
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ ArrayList k(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putString(com.bytedance.apm.constant.r.STATS_KEY_MODULE_NAME, str);
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Bundle m(Map map) {
        Bundle C = C();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (Map.Entry entry : map.entrySet()) {
            Bundle bundle = new Bundle();
            bundle.putString("installed_asset_module_name", (String) entry.getKey());
            bundle.putLong("installed_asset_module_version", ((Long) entry.getValue()).longValue());
            arrayList.add(bundle);
        }
        C.putParcelableArrayList("installed_asset_module", arrayList);
        return C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Bundle r(int i, String str, String str2, int i2) {
        Bundle A = A(i, str);
        A.putString("slice_id", str2);
        A.putInt("chunk_number", i2);
        return A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ List v(an anVar, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AssetPackState next = AssetPackStates.b((Bundle) it.next(), anVar.d).packStates().values().iterator().next();
            if (next == null) {
                f2964a.b("onGetSessionStates: Bundle contained no pack.", new Object[0]);
            }
            if (ck.f(next.status())) {
                arrayList.add(next.name());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(int i, String str, int i2) {
        if (this.e == null) {
            throw new bk("The Play Store app is not installed or is an unofficial version.", i);
        }
        f2964a.d("notifyModuleCompleted", new Object[0]);
        com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
        this.e.a(new ac(this, iVar, i, str, iVar, i2));
    }

    private static <T> Task<T> z() {
        f2964a.b("onError(%d)", -11);
        return Tasks.b(new AssetPackException(-11));
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final Task<AssetPackStates> a(List<String> list, List<String> list2, Map<String, Long> map) {
        if (this.e == null) {
            return z();
        }
        f2964a.d("startDownload(%s)", list2);
        com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
        this.e.a(new x(this, iVar, list2, map, iVar, list));
        iVar.c().addOnSuccessListener(new OnSuccessListener(this) { // from class: com.google.android.play.core.assetpacks.v

            /* renamed from: a, reason: collision with root package name */
            private final an f3179a;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f3179a = this;
            }

            @Override // com.google.android.play.core.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.f3179a.j();
            }
        });
        return iVar.c();
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final void b(List<String> list) {
        if (this.e == null) {
            return;
        }
        f2964a.d("cancelDownloads(%s)", list);
        com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
        this.e.a(new y(this, iVar, list, iVar));
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final Task<List<String>> c(Map<String, Long> map) {
        if (this.e == null) {
            return z();
        }
        f2964a.d("syncPacks", new Object[0]);
        com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
        this.e.a(new z(this, iVar, map, iVar));
        return iVar.c();
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final Task<AssetPackStates> d(List<String> list, as asVar, Map<String, Long> map) {
        if (this.e == null) {
            return z();
        }
        f2964a.d("getPackStates(%s)", list);
        com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
        this.e.a(new aa(this, iVar, list, map, iVar, asVar));
        return iVar.c();
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final void e(int i, String str, String str2, int i2) {
        if (this.e == null) {
            throw new bk("The Play Store app is not installed or is an unofficial version.", i);
        }
        f2964a.d("notifyChunkTransferred", new Object[0]);
        com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
        this.e.a(new ab(this, iVar, i, str, str2, i2, iVar));
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final void f(int i, String str) {
        y(i, str, 10);
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final void g(int i) {
        if (this.e == null) {
            throw new bk("The Play Store app is not installed or is an unofficial version.", i);
        }
        f2964a.d("notifySessionFailed", new Object[0]);
        com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
        this.e.a(new ad(this, iVar, i, iVar));
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final Task<ParcelFileDescriptor> h(int i, String str, String str2, int i2) {
        if (this.e == null) {
            return z();
        }
        f2964a.d("getChunkFileDescriptor(%s, %s, %d, session=%d)", str, str2, Integer.valueOf(i2), Integer.valueOf(i));
        com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
        this.e.a(new ae(this, iVar, i, str, str2, i2, iVar));
        return iVar.c();
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final void i(String str) {
        if (this.e == null) {
            return;
        }
        f2964a.d("removePack(%s)", str);
        com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
        this.e.a(new w(this, iVar, str, iVar));
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final synchronized void j() {
        if (this.f == null) {
            f2964a.e("Keep alive connection manager is not initialized.", new Object[0]);
            return;
        }
        com.google.android.play.core.internal.ag agVar = f2964a;
        agVar.d("keepAlive", new Object[0]);
        if (!this.f2967g.compareAndSet(false, true)) {
            agVar.d("Service is already kept alive.", new Object[0]);
        } else {
            com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
            this.f.a(new af(this, iVar, iVar));
        }
    }
}
