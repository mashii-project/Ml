package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.facebook.internal.NativeProtocol;
import com.google.android.gms.drive.DriveFile;
import com.google.android.play.core.common.LocalTestingException;
import com.google.android.play.core.tasks.Task;
import com.google.android.play.core.tasks.Tasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class cj implements t {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.play.core.internal.ag f3085a = new com.google.android.play.core.internal.ag("FakeAssetPackService");
    private static final AtomicInteger h = new AtomicInteger(1);

    /* renamed from: b, reason: collision with root package name */
    private final String f3086b;

    /* renamed from: c, reason: collision with root package name */
    private final ar f3087c;
    private final bo d;
    private final Context e;
    private final cv f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.play.core.internal.ca<Executor> f3088g;
    private final Handler i = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: package-private */
    public cj(File file, ar arVar, bo boVar, Context context, cv cvVar, com.google.android.play.core.internal.ca<Executor> caVar) {
        this.f3086b = file.getAbsolutePath();
        this.f3087c = arVar;
        this.d = boVar;
        this.e = context;
        this.f = cvVar;
        this.f3088g = caVar;
    }

    static long k(int i, long j) {
        if (i == 2) {
            return j / 2;
        }
        if (i == 3 || i == 4) {
            return j;
        }
        return 0L;
    }

    private final AssetPackState p(String str, int i) throws LocalTestingException {
        long j = 0;
        for (File file : q(str)) {
            j += file.length();
        }
        return AssetPackState.c(str, i, 0, k(i, j), j, this.d.b(str), 1, "");
    }

    private final File[] q(final String str) throws LocalTestingException {
        File file = new File(this.f3086b);
        if (!file.isDirectory()) {
            throw new LocalTestingException(String.format("Local testing directory '%s' not found.", file));
        }
        File[] listFiles = file.listFiles(new FilenameFilter(str) { // from class: com.google.android.play.core.assetpacks.ch

            /* renamed from: a, reason: collision with root package name */
            private final String f3082a;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f3082a = str;
            }

            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str2) {
                return str2.startsWith(String.valueOf(this.f3082a).concat("-")) && str2.endsWith(".apk");
            }
        });
        if (listFiles == null) {
            throw new LocalTestingException(String.format("Failed fetching APKs for pack '%s'.", str));
        }
        if (listFiles.length == 0) {
            throw new LocalTestingException(String.format("No APKs available for pack '%s'.", str));
        }
        for (File file2 : listFiles) {
            if (com.google.android.play.core.internal.ax.b(file2).equals(str)) {
                return listFiles;
            }
        }
        throw new LocalTestingException(String.format("No master slice available for pack '%s'.", str));
    }

    private static String r(File file) throws LocalTestingException {
        try {
            return ck.a(Arrays.asList(file));
        } catch (IOException e) {
            throw new LocalTestingException(String.format("Could not digest file: %s.", file), e);
        } catch (NoSuchAlgorithmException e2) {
            throw new LocalTestingException("SHA256 algorithm not supported.", e2);
        }
    }

    private final void s(int i, String str, int i2) throws LocalTestingException {
        Bundle bundle = new Bundle();
        bundle.putInt("app_version_code", this.f.a());
        bundle.putInt("session_id", i);
        File[] q = q(str);
        ArrayList<String> arrayList = new ArrayList<>();
        long j = 0;
        for (File file : q) {
            j += file.length();
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            arrayList2.add(i2 == 3 ? new Intent().setData(Uri.EMPTY) : null);
            String b2 = com.google.android.play.core.internal.ax.b(file);
            bundle.putParcelableArrayList(com.google.android.play.core.internal.i.f("chunk_intents", str, b2), arrayList2);
            bundle.putString(com.google.android.play.core.internal.i.f("uncompressed_hash_sha256", str, b2), r(file));
            bundle.putLong(com.google.android.play.core.internal.i.f("uncompressed_size", str, b2), file.length());
            arrayList.add(b2);
        }
        bundle.putStringArrayList(com.google.android.play.core.internal.i.e("slice_ids", str), arrayList);
        bundle.putLong(com.google.android.play.core.internal.i.e("pack_version", str), this.f.a());
        bundle.putInt(com.google.android.play.core.internal.i.e("status", str), i2);
        bundle.putInt(com.google.android.play.core.internal.i.e(NativeProtocol.BRIDGE_ARG_ERROR_CODE, str), 0);
        bundle.putLong(com.google.android.play.core.internal.i.e("bytes_downloaded", str), k(i2, j));
        bundle.putLong(com.google.android.play.core.internal.i.e("total_bytes_to_download", str), j);
        bundle.putStringArrayList("pack_names", new ArrayList<>(Arrays.asList(str)));
        bundle.putLong("bytes_downloaded", k(i2, j));
        bundle.putLong("total_bytes_to_download", j);
        final Intent putExtra = new Intent("com.google.android.play.core.assetpacks.receiver.ACTION_SESSION_UPDATE").putExtra("com.google.android.play.core.assetpacks.receiver.EXTRA_SESSION_STATE", bundle);
        this.i.post(new Runnable(this, putExtra) { // from class: com.google.android.play.core.assetpacks.ci

            /* renamed from: a, reason: collision with root package name */
            private final cj f3083a;

            /* renamed from: b, reason: collision with root package name */
            private final Intent f3084b;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f3083a = this;
                this.f3084b = putExtra;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f3083a.l(this.f3084b);
            }
        });
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final Task<AssetPackStates> a(final List<String> list, final List<String> list2, Map<String, Long> map) {
        f3085a.d("startDownload(%s)", list2);
        final com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
        this.f3088g.a().execute(new Runnable(this, list2, iVar, list) { // from class: com.google.android.play.core.assetpacks.ce

            /* renamed from: a, reason: collision with root package name */
            private final cj f3073a;

            /* renamed from: b, reason: collision with root package name */
            private final List f3074b;

            /* renamed from: c, reason: collision with root package name */
            private final com.google.android.play.core.tasks.i f3075c;
            private final List d;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f3073a = this;
                this.f3074b = list2;
                this.f3075c = iVar;
                this.d = list;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f3073a.o(this.f3074b, this.f3075c, this.d);
            }
        });
        return iVar.c();
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final void b(List<String> list) {
        f3085a.d("cancelDownload(%s)", list);
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final Task<List<String>> c(Map<String, Long> map) {
        f3085a.d("syncPacks()", new Object[0]);
        return Tasks.a(new ArrayList());
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final Task<AssetPackStates> d(final List<String> list, final as asVar, Map<String, Long> map) {
        f3085a.d("getPackStates(%s)", list);
        final com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
        this.f3088g.a().execute(new Runnable(this, list, asVar, iVar) { // from class: com.google.android.play.core.assetpacks.cf

            /* renamed from: a, reason: collision with root package name */
            private final cj f3076a;

            /* renamed from: b, reason: collision with root package name */
            private final List f3077b;

            /* renamed from: c, reason: collision with root package name */
            private final as f3078c;
            private final com.google.android.play.core.tasks.i d;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f3076a = this;
                this.f3077b = list;
                this.f3078c = asVar;
                this.d = iVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f3076a.n(this.f3077b, this.f3078c, this.d);
            }
        });
        return iVar.c();
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final void e(int i, String str, String str2, int i2) {
        f3085a.d("notifyChunkTransferred", new Object[0]);
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final void f(final int i, final String str) {
        f3085a.d("notifyModuleCompleted", new Object[0]);
        this.f3088g.a().execute(new Runnable(this, i, str) { // from class: com.google.android.play.core.assetpacks.cg

            /* renamed from: a, reason: collision with root package name */
            private final cj f3079a;

            /* renamed from: b, reason: collision with root package name */
            private final int f3080b;

            /* renamed from: c, reason: collision with root package name */
            private final String f3081c;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f3079a = this;
                this.f3080b = i;
                this.f3081c = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f3079a.m(this.f3080b, this.f3081c);
            }
        });
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final void g(int i) {
        f3085a.d("notifySessionFailed", new Object[0]);
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final Task<ParcelFileDescriptor> h(int i, String str, String str2, int i2) {
        int i3;
        f3085a.d("getChunkFileDescriptor(session=%d, %s, %s, %d)", Integer.valueOf(i), str, str2, Integer.valueOf(i2));
        com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
        try {
        } catch (LocalTestingException e) {
            f3085a.e("getChunkFileDescriptor failed", e);
            iVar.b(e);
        } catch (FileNotFoundException e2) {
            f3085a.e("getChunkFileDescriptor failed", e2);
            iVar.b(new LocalTestingException("Asset Slice file not found.", e2));
        }
        for (File file : q(str)) {
            if (com.google.android.play.core.internal.ax.b(file).equals(str2)) {
                iVar.a(ParcelFileDescriptor.open(file, DriveFile.MODE_READ_ONLY));
                return iVar.c();
            }
        }
        throw new LocalTestingException(String.format("Local testing slice for '%s' not found.", str2));
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final void i(String str) {
        f3085a.d("removePack(%s)", str);
    }

    @Override // com.google.android.play.core.assetpacks.t
    public final void j() {
        f3085a.d("keepAlive", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(Intent intent) {
        this.f3087c.a(this.e, intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(int i, String str) {
        try {
            s(i, str, 4);
        } catch (LocalTestingException e) {
            f3085a.e("notifyModuleCompleted failed", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(List list, as asVar, com.google.android.play.core.tasks.i iVar) {
        HashMap hashMap = new HashMap();
        Iterator it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                AssetPackState p = p(str, asVar.a(8, str));
                j += p.totalBytesToDownload();
                hashMap.put(str, p);
            } catch (LocalTestingException e) {
                iVar.b(e);
                return;
            }
        }
        iVar.a(AssetPackStates.a(j, hashMap));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(List list, com.google.android.play.core.tasks.i iVar, List list2) {
        HashMap hashMap = new HashMap();
        Iterator it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                AssetPackState p = p(str, 1);
                j += p.totalBytesToDownload();
                hashMap.put(str, p);
            } catch (LocalTestingException e) {
                iVar.b(e);
                return;
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            try {
                int andIncrement = h.getAndIncrement();
                s(andIncrement, str2, 1);
                s(andIncrement, str2, 2);
                s(andIncrement, str2, 3);
            } catch (LocalTestingException e2) {
                iVar.b(e2);
                return;
            }
        }
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            String str3 = (String) it3.next();
            hashMap.put(str3, AssetPackState.c(str3, 4, 0, 0L, 0L, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1, ""));
        }
        iVar.a(AssetPackStates.a(j, hashMap));
    }
}
