package a.g.g.g.g.u;

import a.g.g.g.g.g;
import android.content.Context;
import com.bytedance.apm.constant.d;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboCallback;
import com.bytedance.frameworks.gpm.gameturbo.IGameTurbo;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;
import net.aihelp.ui.helper.LogoutMqttHelper;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class t implements IGameTurbo {

    /* renamed from: g, reason: collision with root package name */
    public final a.g.g.g.g.u.g f110g = new a.g.g.g.g.u.g();

    /* loaded from: classes.dex */
    public class g extends TimerTask {
        public g() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            g.C0006g.f94g.onSuccess(t.this.f110g.f106g.m);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void endGame() {
        a.g.g.g.g.u.g gVar = this.f110g;
        gVar.getClass();
        try {
            gVar.f106g.f109g.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        gVar.e = false;
    }

    public final void g(String key, String value) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(key, value);
            a.g.g.g.g.u.g gVar = this.f110g;
            if (gVar.e) {
                gVar.m.sendMessage(gVar.m.obtainMessage(1, jSONObject));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void getSystemStatus() {
        g("10", "1");
        g("10", LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL);
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public String getVersion() {
        return "0.00";
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void init(Context context, GameTurboCallback callback) {
        a.g.g.g.g.u.g gVar = this.f110g;
        if (!gVar.e) {
            gVar.m.sendEmptyMessage(0);
            gVar.e = true;
        }
        g.C0006g.f94g.g(callback);
        this.f110g.f106g.f108a = new e();
        g("10", "1");
        g("10", LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL);
        new Timer().schedule(new g(), 1000L);
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public boolean isSupported() {
        return this.f110g.f106g.m;
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void registerCallback(GameTurboCallback callback) {
        g.C0006g.f94g.g(callback);
        this.f110g.f106g.f108a = new e();
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setCoreThreadID(int threadID) {
        g("14", String.valueOf(threadID));
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNetworkLatency(int networkLatency) {
        g(LogoutMqttHelper.LOGOUT_TYPE_FORM_SUBMIT, String.valueOf(networkLatency));
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNonCoreThreadId(int threadId) {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNumberOfPlayersOnScreen(int playerNum) {
        g(LogoutMqttHelper.LOGOUT_TYPE_FORM_GOTO_PAGE, String.valueOf(playerNum));
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setQualityLevel(int qualityLevel) {
        String str = "0";
        if (qualityLevel == 1) {
            str = LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL;
        } else if (qualityLevel == 2) {
            str = "1";
        }
        g("12", str);
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setResolutionLevel(int resolutionLevel) {
        String str = "0";
        if (resolutionLevel == 1) {
            str = LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL;
        } else if (resolutionLevel == 2) {
            str = "1";
        }
        g("12", str);
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setTargetFPS(int targetFPS) {
        g(d.CRONET_ERROR_CODE_CANCEL, String.valueOf(targetFPS));
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void startGame() {
        g(LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL, "0");
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void startScene(int sceneID) {
        String str = "0";
        switch (sceneID) {
            case 2:
                str = "1";
                break;
            case 3:
                str = LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL;
                break;
            case 4:
                str = LogoutMqttHelper.LOGOUT_TYPE_BOT_STUPID;
                break;
            case 5:
                str = LogoutMqttHelper.LOGOUT_TYPE_FORM_DISPLAY;
                break;
            case 6:
                str = LogoutMqttHelper.LOGOUT_TYPE_FAQ_DISPLAY;
                break;
            case 11:
            case 16:
                str = LogoutMqttHelper.LOGOUT_TYPE_FORM_GOTO_PAGE;
                break;
            case 12:
            case 17:
            case 18:
                str = LogoutMqttHelper.LOGOUT_TYPE_FORM_SUBMIT;
                break;
            case 13:
                str = "21";
                break;
            case 14:
                str = "20";
                break;
        }
        g(LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL, str);
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void updateBespokeStatus(String value) {
    }
}
