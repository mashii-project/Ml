package com.unity3d.player;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import com.google.android.exoplayer2.util.MimeTypes;

/* loaded from: classes3.dex */
final class a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f3931a;

    /* renamed from: b, reason: collision with root package name */
    private final AudioManager f3932b;

    /* renamed from: c, reason: collision with root package name */
    private C0140a f3933c;

    /* renamed from: com.unity3d.player.a$a, reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private class C0140a extends ContentObserver {

        /* renamed from: b, reason: collision with root package name */
        private final b f3935b;

        /* renamed from: c, reason: collision with root package name */
        private final AudioManager f3936c;
        private final int d;
        private int e;

        public C0140a(Handler handler, AudioManager audioManager, int i, b bVar) {
            super(handler);
            this.f3936c = audioManager;
            this.d = 3;
            this.f3935b = bVar;
            this.e = audioManager.getStreamVolume(3);
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return super.deliverSelfNotifications();
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            int streamVolume;
            AudioManager audioManager = this.f3936c;
            if (audioManager == null || this.f3935b == null || (streamVolume = audioManager.getStreamVolume(this.d)) == this.e) {
                return;
            }
            this.e = streamVolume;
            this.f3935b.onAudioVolumeChanged(streamVolume);
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void onAudioVolumeChanged(int i);
    }

    public a(Context context) {
        this.f3931a = context;
        this.f3932b = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
    }

    public final void a() {
        if (this.f3933c != null) {
            this.f3931a.getContentResolver().unregisterContentObserver(this.f3933c);
            this.f3933c = null;
        }
    }

    public final void a(b bVar) {
        this.f3933c = new C0140a(new Handler(), this.f3932b, 3, bVar);
        this.f3931a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.f3933c);
    }
}
