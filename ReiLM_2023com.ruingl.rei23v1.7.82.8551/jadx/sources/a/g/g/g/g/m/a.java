package a.g.g.g.g.m;

import a.e.a.g.e;
import a.e.a.g.u;
import a.g.g.g.g.g;
import android.content.Context;
import android.util.Log;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboCallback;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboInstance;
import com.bytedance.frameworks.gpm.gameturbo.IGameTurbo;
import com.oplus.ocs.base.common.ConnectionResult;
import com.oplus.ocs.base.common.api.OnConnectionFailedListener;
import com.oplus.ocs.base.common.api.OnConnectionSucceedListener;

/* loaded from: classes.dex */
public class a implements IGameTurbo {

    /* renamed from: a, reason: collision with root package name */
    public boolean f95a = false;

    /* renamed from: g, reason: collision with root package name */
    public e f96g;

    /* renamed from: a.g.g.g.g.m.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0007a implements OnConnectionFailedListener {
        public C0007a(final a this$0) {
        }

        @Override // com.oplus.ocs.base.common.api.OnConnectionFailedListener
        public void onConnectionFailed(ConnectionResult connectionResult) {
            Log.d(GameTurboInstance.TAG, "oppo authentication failed:" + connectionResult.getErrorCode());
            g.C0006g.f94g.onSuccess(false);
        }
    }

    /* loaded from: classes.dex */
    public class g implements OnConnectionSucceedListener {

        /* renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Context f98g;

        public g(final Context val$context) {
            this.f98g = val$context;
        }

        @Override // com.oplus.ocs.base.common.api.OnConnectionSucceedListener
        public void onConnectionSucceed() {
            a.this.f95a = true;
            g.g.g.g.g(this.f98g).getClass();
            u uVar = e.o;
            if (uVar != null) {
                uVar.a();
                g.C0006g.f94g.onSuccess(true);
                return;
            }
            throw new RuntimeException("mHyperBoostUnitInterface has already destroyed, call it before destroy() ");
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void endGame() {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void getSystemStatus() {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public String getVersion() {
        return "";
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void init(Context context, GameTurboCallback callback) {
        this.f96g = g.g.g.g.g(context);
        g.C0006g.f94g.g(callback);
        if (this.f96g != null) {
            a.g.g.g.g.m.g gVar = new a.g.g.g.g.m.g();
            u uVar = e.o;
            if (uVar != null) {
                uVar.g(gVar);
            } else {
                throw new RuntimeException("mHyperBoostUnitInterface has already destroyed, call it before destroy() ");
            }
        }
        this.f96g.addOnConnectionSucceedListener(new g(context));
        this.f96g.addOnConnectionFailedListener(new C0007a(this));
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public boolean isSupported() {
        return this.f95a;
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void registerCallback(GameTurboCallback callback) {
        g.C0006g.f94g.g(callback);
        e eVar = this.f96g;
        if (eVar != null) {
            a.g.g.g.g.m.g gVar = new a.g.g.g.g.m.g();
            eVar.getClass();
            u uVar = e.o;
            if (uVar != null) {
                uVar.g(gVar);
                return;
            }
            throw new RuntimeException("mHyperBoostUnitInterface has already destroyed, call it before destroy() ");
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setCoreThreadID(int threadID) {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNetworkLatency(int networkLatency) {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNonCoreThreadId(int threadId) {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNumberOfPlayersOnScreen(int playerNum) {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setQualityLevel(int qualityLevel) {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setResolutionLevel(int resolutionLevel) {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setTargetFPS(int targetFPS) {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void startGame() {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void startScene(int sceneID) {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void updateBespokeStatus(String value) {
    }
}
