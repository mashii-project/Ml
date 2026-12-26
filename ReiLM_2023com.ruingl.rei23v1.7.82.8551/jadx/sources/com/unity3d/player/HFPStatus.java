package com.unity3d.player;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.google.android.exoplayer2.util.MimeTypes;

/* loaded from: classes3.dex */
public class HFPStatus {

    /* renamed from: a, reason: collision with root package name */
    private Context f3850a;
    private AudioManager e;

    /* renamed from: b, reason: collision with root package name */
    private BroadcastReceiver f3851b = null;

    /* renamed from: c, reason: collision with root package name */
    private Intent f3852c = null;
    private boolean d = false;
    private int f = a.f3854a;

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: classes3.dex */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final int f3854a = 1;

        /* renamed from: b, reason: collision with root package name */
        public static final int f3855b = 2;

        /* renamed from: c, reason: collision with root package name */
        public static final int f3856c = 3;
        private static final /* synthetic */ int[] d = {1, 2, 3};
    }

    public HFPStatus(Context context) {
        this.e = null;
        this.f3850a = context;
        this.e = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        initHFPStatusJni();
    }

    private final native void deinitHFPStatusJni();

    private final native void initHFPStatusJni();

    public final void a() {
        deinitHFPStatusJni();
    }

    protected boolean getHFPStat() {
        return this.f == a.f3855b;
    }

    protected void requestHFPStat() {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.unity3d.player.HFPStatus.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
                if (intExtra == 0) {
                    if (HFPStatus.this.d) {
                        HFPStatus.this.e.setMode(0);
                    }
                    HFPStatus.this.d = false;
                    return;
                }
                if (intExtra == 1) {
                    HFPStatus.this.f = a.f3855b;
                    if (HFPStatus.this.d) {
                        HFPStatus.this.e.setMode(3);
                        return;
                    } else {
                        HFPStatus.this.e.stopBluetoothSco();
                        return;
                    }
                }
                if (intExtra != 2) {
                    return;
                }
                if (HFPStatus.this.f == a.f3855b) {
                    HFPStatus.this.d = true;
                } else {
                    HFPStatus.this.f = a.f3856c;
                }
            }
        };
        this.f3851b = broadcastReceiver;
        this.f3852c = this.f3850a.registerReceiver(broadcastReceiver, new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"));
        try {
            this.e.startBluetoothSco();
        } catch (NullPointerException unused) {
            g.Log(5, "startBluetoothSco() failed. no bluetooth device connected.");
        }
    }
}
