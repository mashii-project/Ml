package com.bytedance.crash.game;

import android.text.TextUtils;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.entity.b;
import com.bytedance.crash.runtime.assembly.d;
import com.bytedance.crash.runtime.n;
import com.bytedance.crash.upload.f;
import com.bytedance.crash.upload.t;
import com.bytedance.crash.util.y;

/* compiled from: GameCrash.java */
/* loaded from: classes.dex */
public class a {
    public static void reportError(final String str, final String str2, final String str3) {
        if ((TextUtils.isEmpty(str3) && TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || t.a((String) null, CrashType.GAME)) {
            return;
        }
        n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.game.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    f.getInstance().uploadGame(d.getInstance().assemblyCrash(CrashType.GAME, b.wrapGame(NpthBus.getApplicationContext(), str, str2, str3)).getJson());
                } catch (Throwable th) {
                    y.e(th);
                }
            }
        });
    }
}
