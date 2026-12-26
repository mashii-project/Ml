package a.g.g.g.g.e;

import a.g.g.g.g.g;
import a.t.g.g.g.a;
import a.t.g.g.g.e;
import a.t.g.g.g.m;
import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.apm.constant.d;
import com.bytedance.frameworks.gpm.gameturbo.CloudConfig;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboCallback;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboInstance;
import com.bytedance.frameworks.gpm.gameturbo.IGameTurbo;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import net.aihelp.ui.helper.LogoutMqttHelper;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g implements IGameTurbo {

    /* renamed from: g, reason: collision with root package name */
    public boolean f90g = false;

    /* renamed from: a, reason: collision with root package name */
    public a.t.g.g.g.a f88a = null;
    public a.m m = null;
    public e e = null;
    public e.m t = null;
    public WeakReference<Context> u = null;
    public int r = -1;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f89b = new AtomicBoolean(false);
    public boolean o = false;

    /* loaded from: classes.dex */
    public class a implements e.m {
        public a() {
        }
    }

    /* renamed from: a.g.g.g.g.e.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0005g implements a.m {
        public C0005g() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        Log.d(GameTurboInstance.TAG, "samsung bind success and init");
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        Log.d(GameTurboInstance.TAG, "samsung bind success and init");
        g();
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void endGame() {
        Context context;
        Context context2;
        if (!this.o) {
            a.t.g.g.g.a aVar = this.f88a;
            if (aVar == null || (context2 = aVar.f146g) == null || aVar.f145a == null) {
                return;
            }
            aVar.f145a = null;
            try {
                context2.unbindService(aVar.t);
                return;
            } catch (IllegalArgumentException e) {
                Log.w("GameServiceHelper", "unbind can't be called. Error: " + e.getMessage());
                return;
            }
        }
        e eVar = this.e;
        if (eVar == null || (context = eVar.f149g) == null || eVar.f148a == null) {
            return;
        }
        eVar.f148a = null;
        try {
            context.unbindService(eVar.t);
        } catch (IllegalArgumentException e2) {
            Log.w("GameServiceHelper2", "unbind can't be called. Error: " + e2.getMessage());
        }
    }

    public final void g(Context context) {
        Log.d(GameTurboInstance.TAG, "do second try");
        this.e = new e();
        e.a aVar = new e.a() { // from class: a.g.g.g.g.e.g$$ExternalSyntheticLambda1
            @Override // a.t.g.g.g.e.a
            public final void g() {
                g.this.a();
            }
        };
        e eVar = this.e;
        eVar.m = aVar;
        boolean g2 = eVar.g(context);
        Log.d(GameTurboInstance.TAG, "bind result: " + g2);
        if (!g2) {
            g.C0006g.f94g.onSuccess(false);
        } else {
            this.o = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void getSystemStatus() {
        String g2;
        String str = "ERROR";
        if (!this.o) {
            a.t.g.g.m.g gVar = this.f88a.f145a;
            if (gVar == null) {
                Log.d("GameServiceHelper", "game service is not available");
            } else {
                try {
                    g2 = gVar.g();
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                int optInt = new JSONObject(str).optInt("game_overheat");
                if (optInt == 1) {
                    g.C0006g.f94g.notifyFrequency(2);
                    this.r = optInt;
                } else {
                    g.C0006g.f94g.notifyFrequency(0);
                    this.r = optInt;
                }
                return;
            } catch (Throwable th) {
                Log.e(GameTurboInstance.TAG, "get tgpa failed" + th);
                return;
            }
        }
        a.t.g.g.a.g gVar2 = this.e.f148a;
        if (gVar2 == null) {
            Log.d("GameServiceHelper2", "game service is not available");
        } else {
            try {
                g2 = gVar2.g();
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
        if (TextUtils.isEmpty(str)) {
        }
        str = g2;
        if (TextUtils.isEmpty(str)) {
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public String getVersion() {
        if (!this.f90g) {
            return "";
        }
        float f = 0.0f;
        if (!this.o) {
            a.t.g.g.g.a aVar = this.f88a;
            if (aVar != null) {
                if (aVar.f145a == null) {
                    Log.d("GameServiceHelper", "game service is not available");
                } else {
                    try {
                        Log.d("GameServiceHelper", "call get version");
                        f = aVar.f145a.getVersion();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                return String.valueOf(f);
            }
        } else {
            e eVar = this.e;
            if (eVar != null) {
                if (eVar.f148a == null) {
                    Log.d("GameServiceHelper2", "game service is not available");
                } else {
                    try {
                        Log.d("GameServiceHelper2", "call get version");
                        f = eVar.f148a.getVersion();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                return String.valueOf(f);
            }
        }
        return "";
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void init(Context context, GameTurboCallback callback) {
        if (context != null) {
            g.C0006g.f94g.g(callback);
            if (this.f89b.compareAndSet(false, true)) {
                this.f88a = new a.t.g.g.g.a();
                this.f88a.m = new a.InterfaceC0017a() { // from class: a.g.g.g.g.e.g$$ExternalSyntheticLambda0
                    @Override // a.t.g.g.g.a.InterfaceC0017a
                    public final void g() {
                        g.this.m();
                    }
                };
                try {
                    Log.d(GameTurboInstance.TAG, "samsung bind start");
                    boolean g2 = this.f88a.g(context);
                    Log.d(GameTurboInstance.TAG, "bind result: " + g2);
                    if (!g2) {
                        this.f88a.m = null;
                        g(context);
                    }
                } catch (Throwable th) {
                    Log.e(GameTurboInstance.TAG, "samsung bind error");
                    th.printStackTrace();
                    g.C0006g.f94g.onSuccess(false);
                }
            }
            if (this.u == null) {
                this.u = new WeakReference<>(context);
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public boolean isSupported() {
        return this.f90g;
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void registerCallback(GameTurboCallback callback) {
        g.C0006g.f94g.g(callback);
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setCoreThreadID(int threadID) {
        if (this.f90g) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("51", threadID);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            g(jSONObject);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNetworkLatency(int networkLatency) {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNonCoreThreadId(int threadId) {
        if (this.f90g) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("50", threadId);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            g(jSONObject);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNumberOfPlayersOnScreen(int playerNum) {
        if (this.f90g) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(d.CRONET_ERROR_CODE_CANCEL, playerNum);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            g(jSONObject);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setQualityLevel(int qualityLevel) {
        if (this.f90g) {
            int i = 0;
            if (qualityLevel == 2) {
                i = 3;
            } else if (qualityLevel == 3) {
                i = 5;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(LogoutMqttHelper.LOGOUT_TYPE_FORM_SUBMIT, i);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            g(jSONObject);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setResolutionLevel(int resolutionLevel) {
        if (this.f90g) {
            int i = resolutionLevel == 3 ? 1 : 0;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("10", i);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            g(jSONObject);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setTargetFPS(int targetFPS) {
        if (this.f90g) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(LogoutMqttHelper.LOGOUT_TYPE_FORM_GOTO_PAGE, targetFPS);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            g(jSONObject);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void startGame() {
        Context context;
        if (this.f90g) {
            WeakReference<Context> weakReference = this.u;
            if (weakReference != null && (context = weakReference.get()) != null) {
                try {
                    int i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("1", i);
                    g(jSONObject);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(LogoutMqttHelper.LOGOUT_TYPE_FORM_DISPLAY, 0);
                jSONObject2.put("83", 1);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            g(jSONObject2);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void startScene(int sceneID) {
        int optInt;
        int optInt2;
        if (this.f90g) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject data = CloudConfig.getInstance().getData();
                JSONObject optJSONObject = data != null ? data.optJSONObject(com.bytedance.common.utility.e.ROM_SAMSUNG) : null;
                boolean z = optJSONObject != null;
                int optInt3 = z ? optJSONObject.optInt("scene_common", 0) : 0;
                int optInt4 = z ? optJSONObject.optInt("importance_common", 1) : 1;
                if (sceneID == 2 || sceneID == 4) {
                    r3 = optInt4;
                    optInt3 = 3;
                } else if (sceneID != 6) {
                    switch (sceneID) {
                        case 11:
                        case 14:
                            if (z) {
                                optInt = optJSONObject.optInt("importance_battle", 1);
                                r3 = optInt;
                            }
                            optInt3 = 7;
                            break;
                        case 12:
                            if (!z) {
                                optInt3 = 10;
                                r3 = 4;
                                break;
                            } else {
                                optInt2 = optJSONObject.optInt("importance_tf", 4);
                                r3 = optInt2;
                                optInt3 = 10;
                                break;
                            }
                        case 13:
                            r3 = z ? optJSONObject.optInt("importance_hangup", 1) : 1;
                            optInt3 = 4;
                            break;
                        case 15:
                            optInt3 = 3;
                            r3 = 2;
                            break;
                        case 16:
                            if (!z) {
                                optInt3 = 7;
                                r3 = 2;
                                break;
                            } else {
                                optInt = optJSONObject.optInt("importance_farm", 2);
                                r3 = optInt;
                                optInt3 = 7;
                                break;
                            }
                        case 17:
                            if (!z) {
                                optInt3 = 10;
                                r3 = 3;
                                break;
                            } else {
                                optInt2 = optJSONObject.optInt("importance_small_tf", 3);
                                r3 = optInt2;
                                optInt3 = 10;
                                break;
                            }
                        case 18:
                            if (!z) {
                                optInt3 = 10;
                                r3 = 5;
                                break;
                            } else {
                                optInt2 = optJSONObject.optInt("importance_extreme_tf", 5);
                                r3 = optInt2;
                                optInt3 = 10;
                                break;
                            }
                        default:
                            r3 = optInt4;
                            break;
                    }
                } else if (z) {
                    r3 = optJSONObject.optInt("importance_loading", 2);
                    optInt3 = 5;
                } else {
                    optInt3 = 5;
                    r3 = 2;
                }
                jSONObject.put(LogoutMqttHelper.LOGOUT_TYPE_FORM_DISPLAY, optInt3);
                jSONObject.put("83", r3);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            Log.d("cht", jSONObject.toString());
            g(jSONObject);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void updateBespokeStatus(String value) {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        boolean e;
        boolean e2;
        int i = -1;
        if (!this.o) {
            a.t.g.g.g.a aVar = this.f88a;
            if (aVar != null) {
                a.t.g.g.m.g gVar = aVar.f145a;
                if (gVar == null) {
                    Log.d("GameServiceHelper", "game service is not available");
                } else {
                    try {
                        e2 = gVar.e();
                    } catch (RemoteException e3) {
                        e3.printStackTrace();
                    }
                    this.f90g = e2;
                    Log.d(GameTurboInstance.TAG, "init result: " + this.f90g);
                    if (!this.f90g) {
                        g.C0006g.f94g.onSuccess(true);
                        if (this.m == null) {
                            C0005g c0005g = new C0005g();
                            this.m = c0005g;
                            a.t.g.g.g.a aVar2 = this.f88a;
                            aVar2.e = c0005g;
                            if (aVar2.f145a == null) {
                                Log.d("GameServiceHelper", "game service is not available");
                            } else {
                                try {
                                    i = aVar2.f145a.g(new a.t.g.g.g.g(aVar2), 15.0f);
                                } catch (RemoteException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            Log.d(GameTurboInstance.TAG, "register result: " + i);
                        }
                    } else {
                        g.C0006g.f94g.onSuccess(false);
                    }
                }
                e2 = false;
                this.f90g = e2;
                Log.d(GameTurboInstance.TAG, "init result: " + this.f90g);
                if (!this.f90g) {
                }
            }
        } else {
            e eVar = this.e;
            if (eVar != null) {
                a.t.g.g.a.g gVar2 = eVar.f148a;
                if (gVar2 == null) {
                    Log.d("GameServiceHelper2", "game service is not available");
                } else {
                    try {
                        e = gVar2.e();
                    } catch (RemoteException e5) {
                        e5.printStackTrace();
                    }
                    this.f90g = e;
                    Log.d(GameTurboInstance.TAG, "init result: " + this.f90g);
                    if (!this.f90g) {
                        g.C0006g.f94g.onSuccess(true);
                        if (this.t == null) {
                            a aVar3 = new a();
                            this.t = aVar3;
                            e eVar2 = this.e;
                            eVar2.e = aVar3;
                            if (eVar2.f148a == null) {
                                Log.d("GameServiceHelper2", "game service is not available");
                            } else {
                                try {
                                    i = eVar2.f148a.g(new m(eVar2), 15.0f);
                                } catch (RemoteException e6) {
                                    e6.printStackTrace();
                                }
                            }
                            Log.d(GameTurboInstance.TAG, "register result: " + i);
                        }
                    } else {
                        g.C0006g.f94g.onSuccess(false);
                    }
                }
                e = false;
                this.f90g = e;
                Log.d(GameTurboInstance.TAG, "init result: " + this.f90g);
                if (!this.f90g) {
                }
            }
        }
        if (this.f90g) {
            CloudConfig.getInstance().request();
        }
    }

    public final void g(JSONObject data) {
        if (!this.o) {
            a.t.g.g.g.a aVar = this.f88a;
            if (aVar != null) {
                String jSONObject = data.toString();
                if (aVar.f145a == null) {
                    Log.d("GameServiceHelper", "game service is not available");
                    return;
                }
                try {
                    Log.d("GameServiceHelper", "call updateGameInfo");
                    aVar.f145a.g(jSONObject);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            return;
        }
        e eVar = this.e;
        if (eVar != null) {
            String jSONObject2 = data.toString();
            if (eVar.f148a == null) {
                Log.d("GameServiceHelper2", "game service is not available");
                return;
            }
            try {
                Log.d("GameServiceHelper2", "call updateGameInfo");
                eVar.f148a.g(jSONObject2);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }
}
