package com.unity3d.player;

import android.content.Context;
import com.unity3d.player.a;

/* loaded from: classes3.dex */
public class AudioVolumeHandler implements a.b {

    /* renamed from: a, reason: collision with root package name */
    private a f3832a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioVolumeHandler(Context context) {
        a aVar = new a(context);
        this.f3832a = aVar;
        aVar.a(this);
    }

    public final void a() {
        this.f3832a.a();
        this.f3832a = null;
    }

    @Override // com.unity3d.player.a.b
    public final native void onAudioVolumeChanged(int i);
}
