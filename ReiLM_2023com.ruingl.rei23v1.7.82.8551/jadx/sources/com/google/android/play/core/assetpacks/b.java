package com.google.android.play.core.assetpacks;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import com.facebook.share.internal.ShareConstants;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class b extends com.google.android.play.core.internal.w {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.internal.ag f2998a = new com.google.android.play.core.internal.ag("AssetPackExtractionService");

    /* renamed from: b, reason: collision with root package name */
    private final Context f2999b;

    /* renamed from: c, reason: collision with root package name */
    private final au f3000c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, au auVar) {
        this.f2999b = context;
        this.f3000c = auVar;
    }

    private final synchronized void d(Bundle bundle) {
        ComponentName componentName;
        Intent intent = new Intent(this.f2999b, (Class<?>) ExtractionForegroundService.class);
        int i = bundle.getInt(ShareConstants.WEB_DIALOG_PARAM_ACTION_TYPE);
        intent.putExtra(ShareConstants.WEB_DIALOG_PARAM_ACTION_TYPE, i);
        if (i == 1) {
            intent.putExtra("notification_channel_name", bundle.getString("notification_channel_name"));
            intent.putExtra("notification_title", bundle.getString("notification_title"));
            intent.putExtra("notification_subtext", bundle.getString("notification_subtext"));
            intent.putExtra("notification_timeout", bundle.getLong("notification_timeout"));
            Parcelable parcelable = bundle.getParcelable("notification_on_click_intent");
            if (parcelable instanceof PendingIntent) {
                intent.putExtra("notification_on_click_intent", parcelable);
            }
            intent.putExtra("notification_color", bundle.getInt("notification_color"));
        }
        try {
            componentName = Build.VERSION.SDK_INT >= 26 ? this.f2999b.startForegroundService(intent) : this.f2999b.startService(intent);
        } catch (IllegalStateException | SecurityException e) {
            this.f2998a.c(e, "Failed starting installation service.", new Object[0]);
            componentName = null;
        }
        if (componentName == null) {
            this.f2998a.b("Failed starting installation service.", new Object[0]);
        }
    }

    @Override // com.google.android.play.core.internal.x
    public final void b(Bundle bundle, com.google.android.play.core.internal.z zVar) throws RemoteException {
        this.f2998a.a("updateServiceState AIDL call", new Object[0]);
        if (!com.google.android.play.core.internal.bp.a(this.f2999b) || !com.google.android.play.core.internal.bp.b(this.f2999b)) {
            zVar.d(new Bundle());
        } else {
            d(bundle);
            zVar.c(new Bundle(), new Bundle());
        }
    }

    @Override // com.google.android.play.core.internal.x
    public final void c(com.google.android.play.core.internal.z zVar) throws RemoteException {
        this.f2998a.a("clearAssetPackStorage AIDL call", new Object[0]);
        if (!com.google.android.play.core.internal.bp.a(this.f2999b) || !com.google.android.play.core.internal.bp.b(this.f2999b)) {
            zVar.d(new Bundle());
        } else {
            this.f3000c.x();
            zVar.e(new Bundle());
        }
    }
}
