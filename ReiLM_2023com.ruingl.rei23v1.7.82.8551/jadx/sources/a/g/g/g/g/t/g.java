package a.g.g.g.g.t;

import a.g.g.g.g.g;
import a.u.g.g.e.g;
import android.content.Context;
import android.util.Log;
import com.bytedance.apm.constant.d;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboCallback;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboInstance;
import com.bytedance.frameworks.gpm.gameturbo.IGameTurbo;
import net.aihelp.ui.helper.LogoutMqttHelper;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g implements IGameTurbo {

    /* renamed from: g, reason: collision with root package name */
    public a.u.g.g.a f102g = null;

    /* renamed from: a, reason: collision with root package name */
    public a.u.g.g.e.g f101a = null;
    public boolean m = false;

    /* loaded from: classes.dex */
    public class a implements a.u.g.g.g {
        public a() {
        }
    }

    /* renamed from: a.g.g.g.g.t.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class BinderC0008g extends g.AbstractBinderC0022g {
        public BinderC0008g(final g this$0) {
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void endGame() {
        if (this.m) {
            a.u.g.g.a aVar = this.f102g;
            if (aVar.e == null || aVar.u != 1) {
                return;
            }
            aVar.e = null;
            aVar.u = 0;
            aVar.f156a.unbindService(aVar.t);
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
        this.f102g.getClass();
        return "1.1.3";
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void init(Context context, GameTurboCallback callback) {
        g.C0006g.f94g.g(callback);
        this.f101a = new BinderC0008g(this);
        a aVar = new a();
        try {
            if (a.u.g.g.a.f155g == null) {
                synchronized (a.u.g.g.a.class) {
                    if (a.u.g.g.a.f155g == null) {
                        a.u.g.g.a.f155g = new a.u.g.g.a(context);
                    }
                }
            }
            a.u.g.g.a aVar2 = a.u.g.g.a.f155g;
            this.f102g = aVar2;
            aVar2.m = aVar;
        } catch (Throwable th) {
            g.C0006g.f94g.onSuccess(false);
            Log.e(GameTurboInstance.TAG, "transsion init error");
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public boolean isSupported() {
        return this.m;
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void registerCallback(GameTurboCallback callback) {
        g.C0006g.f94g.g(callback);
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setCoreThreadID(int threadID) {
        if (this.m) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("51", threadID);
                this.f102g.g(jSONObject.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNetworkLatency(int networkLatency) {
        if (this.m) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("12", networkLatency);
                this.f102g.g(jSONObject.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNonCoreThreadId(int threadId) {
        if (this.m) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("50", threadId);
                this.f102g.g(jSONObject.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNumberOfPlayersOnScreen(int playerNum) {
        if (this.m) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(d.CRONET_ERROR_CODE_CANCEL, playerNum);
                this.f102g.g(jSONObject.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setQualityLevel(int qualityLevel) {
        if (this.m) {
            int i = 2;
            if (qualityLevel == 1) {
                i = 0;
            } else if (qualityLevel == 2 || qualityLevel != 3) {
                i = 1;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(LogoutMqttHelper.LOGOUT_TYPE_FORM_SUBMIT, i);
                this.f102g.g(jSONObject.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setResolutionLevel(int resolutionLevel) {
        if (this.m) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("9", resolutionLevel);
                this.f102g.g(jSONObject.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setTargetFPS(int targetFPS) {
        if (this.m) {
            int i = targetFPS > 30 ? 60 : 30;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(LogoutMqttHelper.LOGOUT_TYPE_FORM_GOTO_PAGE, i);
                this.f102g.g(jSONObject.toString());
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
        if (this.m) {
            int i = 0;
            switch (sceneID) {
                case 2:
                    i = 1;
                    break;
                case 3:
                    i = 2;
                    break;
                case 4:
                    i = 3;
                    break;
                case 5:
                    i = 4;
                    break;
                case 6:
                    i = 5;
                    break;
                case 11:
                case 16:
                    i = 7;
                    break;
                case 12:
                case 17:
                case 18:
                    i = 8;
                    break;
                case 13:
                    i = 9;
                    break;
                case 14:
                    i = 10;
                    break;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(LogoutMqttHelper.LOGOUT_TYPE_FORM_DISPLAY, i);
                this.f102g.g(jSONObject.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void updateBespokeStatus(String value) {
        if (this.m) {
            this.f102g.g(value);
        }
    }
}
