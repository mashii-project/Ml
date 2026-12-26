package a.g.g.g.g.r;

import a.g.g.g.g.g;
import a.r.g.m;
import android.content.Context;
import android.util.Log;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboCallback;
import com.bytedance.frameworks.gpm.gameturbo.IGameTurbo;
import com.facebook.internal.ServerProtocol;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a implements IGameTurbo {

    /* renamed from: g, reason: collision with root package name */
    public a.r.g.g f100g = null;

    /* renamed from: a, reason: collision with root package name */
    public g f99a = null;
    public boolean m = false;
    public int e = 0;
    public int t = 0;
    public boolean u = false;

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void endGame() {
        boolean z;
        if (this.m) {
            a.r.g.g gVar = this.f100g;
            g gVar2 = this.f99a;
            if (gVar.g()) {
                g.g.g.a aVar = gVar.e;
                aVar.getClass();
                if (g.g.g.a.f4017g.get(1).isAssignableFrom(gVar2.getClass())) {
                    if (aVar.u) {
                        synchronized (aVar.e) {
                            ArrayList<g.g.g.e.g> arrayList = aVar.m.get(1);
                            if (arrayList != null && arrayList.contains(gVar2)) {
                                arrayList.remove(gVar2);
                                if (arrayList.isEmpty()) {
                                    aVar.t &= -2;
                                    aVar.m.remove(1);
                                    aVar.u = aVar.m.size() == 0 ? g.g.g.g.g(aVar) : g.g.g.g.g(aVar.t, aVar);
                                }
                            }
                        }
                    }
                    z = aVar.u;
                } else {
                    Log.e("GameHelper", "unregister unknown event[1]!");
                    z = false;
                }
                if (z) {
                    return;
                }
                Log.e("GameHelper", "unregister thermal changed listener failed!");
            }
        }
    }

    public final void g(int sceneID) {
        if (this.m) {
            if (sceneID != 2) {
                if (sceneID == 3) {
                    if (this.f100g.g()) {
                        g.g.g.g.g(4, "false");
                        return;
                    }
                    return;
                } else if (sceneID != 4) {
                    if (sceneID != 5) {
                        if (sceneID != 6) {
                            switch (sceneID) {
                                case 11:
                                    if (this.f100g.g()) {
                                        g.g.g.g.g(5, "false");
                                    }
                                    this.u = false;
                                    return;
                                case 12:
                                case 14:
                                    this.f100g.g(false, 0);
                                    return;
                                case 13:
                                    break;
                                default:
                                    return;
                            }
                        }
                    }
                    this.f100g.a(false, 0);
                    return;
                }
            }
            if (this.f100g.g()) {
                g.g.g.g.g(3, "false");
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void getSystemStatus() {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public String getVersion() {
        if (!this.m) {
            return "";
        }
        this.f100g.getClass();
        return "1.03";
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void init(Context context, GameTurboCallback callback) {
        if (a.r.g.g.f140g == null) {
            synchronized (a.r.g.g.class) {
                if (a.r.g.g.f140g == null) {
                    a.r.g.g.f140g = new a.r.g.g();
                }
            }
        }
        a.r.g.g gVar = a.r.g.g.f140g;
        this.f100g = gVar;
        boolean z = false;
        if (gVar.g()) {
            a.r.g.g.m = g.g.g.g.g();
        } else {
            a.r.g.g.m = false;
        }
        this.m = a.r.g.g.m;
        this.f99a = new g();
        a.g.g.g.g.g gVar2 = g.C0006g.f94g;
        gVar2.g(callback);
        a.r.g.g gVar3 = this.f100g;
        if (gVar3 != null && this.m) {
            g gVar4 = this.f99a;
            if (gVar3.g()) {
                g.g.g.a aVar = gVar3.e;
                aVar.getClass();
                if (g.g.g.a.f4017g.get(1).isAssignableFrom(gVar4.getClass())) {
                    if (aVar.u) {
                        synchronized (aVar.e) {
                            if (aVar.m.get(1) == null) {
                                boolean g2 = g.g.g.g.g(aVar.t | 1, aVar);
                                aVar.u = g2;
                                if (g2) {
                                    aVar.t |= 1;
                                    aVar.m.put(1, new ArrayList<>());
                                }
                            }
                            if (aVar.u && !aVar.m.get(1).contains(gVar4)) {
                                aVar.m.get(1).add(gVar4);
                            }
                        }
                    }
                    z = aVar.u;
                } else {
                    Log.e("GameHelper", "register unknown event[1]!");
                }
                if (!z) {
                    Log.e("GameHelper", "register thermal changed listener failed!");
                }
            }
        }
        if (callback != null) {
            gVar2.onSuccess(this.m);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public boolean isSupported() {
        return this.m;
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void registerCallback(GameTurboCallback callback) {
        boolean z;
        g.C0006g.f94g.g(callback);
        a.r.g.g gVar = this.f100g;
        if (gVar == null || !this.m) {
            return;
        }
        g gVar2 = this.f99a;
        if (gVar.g()) {
            g.g.g.a aVar = gVar.e;
            aVar.getClass();
            if (g.g.g.a.f4017g.get(1).isAssignableFrom(gVar2.getClass())) {
                if (aVar.u) {
                    synchronized (aVar.e) {
                        if (aVar.m.get(1) == null) {
                            boolean g2 = g.g.g.g.g(aVar.t | 1, aVar);
                            aVar.u = g2;
                            if (g2) {
                                aVar.t |= 1;
                                aVar.m.put(1, new ArrayList<>());
                            }
                        }
                        if (aVar.u && !aVar.m.get(1).contains(gVar2)) {
                            aVar.m.get(1).add(gVar2);
                        }
                    }
                }
                z = aVar.u;
            } else {
                Log.e("GameHelper", "register unknown event[1]!");
                z = false;
            }
            if (z) {
                return;
            }
            Log.e("GameHelper", "register thermal changed listener failed!");
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setCoreThreadID(int threadID) {
        if (this.m) {
            a.r.g.g gVar = this.f100g;
            a.r.g.a aVar = a.r.g.a.CPU;
            m mVar = m.LEVEL_HIGH;
            gVar.g(aVar, mVar);
            this.f100g.g(a.r.g.a.GPU, mVar);
            this.f100g.g(a.r.g.a.MEM, mVar);
            this.f100g.g(a.r.g.a.IO, mVar);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNetworkLatency(int networkLatency) {
        if (this.m) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("net_delay", networkLatency);
                this.f100g.g(jSONObject.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNonCoreThreadId(int threadID) {
        if (this.m) {
            a.r.g.g gVar = this.f100g;
            a.r.g.a aVar = a.r.g.a.CPU;
            m mVar = m.LEVEL_NORMAL;
            gVar.g(aVar, mVar);
            this.f100g.g(a.r.g.a.GPU, mVar);
            this.f100g.g(a.r.g.a.MEM, mVar);
            this.f100g.g(a.r.g.a.IO, mVar);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNumberOfPlayersOnScreen(int playerNum) {
        if (this.m) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("player_num", playerNum);
                this.f100g.g(jSONObject.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setQualityLevel(int qualityLevel) {
        if (this.m) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("painting_quality", qualityLevel);
                this.f100g.g(jSONObject.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setResolutionLevel(int resolutionLevel) {
        if (this.m) {
            JSONObject jSONObject = new JSONObject();
            int i = 2;
            if (resolutionLevel == 1) {
                i = 0;
            } else if (resolutionLevel == 2 || resolutionLevel != 3) {
                i = 1;
            }
            try {
                jSONObject.put("resolution", i);
                this.f100g.g(jSONObject.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setTargetFPS(int targetFPS) {
        if (this.m) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("fps_level", targetFPS);
                this.f100g.g(jSONObject.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void startGame() {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void startScene(int sceneID) {
        int i;
        if (this.m) {
            if (sceneID == 16) {
                sceneID = 11;
            } else if (sceneID == 17 || sceneID == 18) {
                sceneID = 12;
            }
            int i2 = this.e;
            this.t = i2;
            this.e = sceneID;
            if (i2 != 11) {
                g(i2);
            }
            if (this.u && (i = this.e) != 11 && i != 13 && i != 12) {
                g(11);
            }
            int i3 = this.e;
            if (i3 != 2) {
                if (i3 == 3) {
                    if (this.f100g.g()) {
                        g.g.g.g.g(4, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                        return;
                    }
                    return;
                } else if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            switch (i3) {
                                case 11:
                                    if (!this.u && this.f100g.g()) {
                                        g.g.g.g.g(5, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                                    }
                                    this.u = true;
                                    return;
                                case 12:
                                case 14:
                                    this.f100g.g(true, 20000);
                                    return;
                                case 13:
                                    break;
                                default:
                                    return;
                            }
                        }
                    }
                    this.f100g.a(true, 20000);
                    return;
                }
            }
            if (this.f100g.g()) {
                g.g.g.g.g(3, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void updateBespokeStatus(String value) {
    }
}
