package a.g.g.g.g.a;

import a.g.g.g.g.g;
import a.m.g.g.a.g;
import a.m.g.g.g.e;
import a.m.g.g.g.t;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.rms.iaware.IAwareSdkCore;
import android.util.Log;
import com.bytedance.frameworks.gpm.gameturbo.GameTurbo;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboCallback;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboInstance;
import com.bytedance.frameworks.gpm.gameturbo.IGameTurbo;

/* loaded from: classes.dex */
public class g implements IGameTurbo {

    /* renamed from: g, reason: collision with root package name */
    public a.m.g.g.g.g f87g = null;

    /* renamed from: a, reason: collision with root package name */
    public a.m.g.g.a.g f86a = null;
    public boolean m = false;

    /* renamed from: a.g.g.g.g.a.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0004g implements g.InterfaceC0010g {
        public C0004g(final g this$0) {
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void endGame() {
        a.m.g.g.g.g gVar = this.f87g;
        if (gVar != null) {
            t tVar = (t) gVar;
            if (tVar.t) {
                tVar.t = false;
                e eVar = tVar.f128b;
                if (eVar != null) {
                    eVar.g("unregisterGame:" + tVar.f129c);
                }
            }
        }
        a.m.g.g.a.g gVar2 = this.f86a;
        if (gVar2 != null) {
            if (gVar2.f116a == -1) {
                Log.e("Scheduling", "need register first!");
                return;
            }
            if (gVar2.m == null) {
                gVar2.m = new a.m.g.g.a.a();
            }
            gVar2.f116a = -1;
            a.m.g.g.a.a aVar = gVar2.m;
            aVar.getClass();
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            IAwareSdkCore.handleEvent(12, obtain, obtain2);
            aVar.e = -1;
            obtain.recycle();
            obtain2.recycle();
            Log.d("SchedulingAdapter", "unregisterApp!");
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void getSystemStatus() {
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public String getVersion() {
        return "0.00";
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void init(Context context, GameTurboCallback callback) {
        t tVar;
        synchronized (t.f127g) {
            if (t.m == null) {
                t.m = new t();
            }
            tVar = t.m;
        }
        this.f87g = tVar;
        this.f86a = new a.m.g.g.a.g();
        a.g.g.g.g.g gVar = g.C0006g.f94g;
        gVar.g(callback);
        try {
            boolean z = this.f87g.g(GameTurbo.GameTurboVersion, "0.0.0") && this.f86a.g(new C0004g(this)) == 0;
            this.m = z;
            gVar.onSuccess(z);
        } catch (Exception e) {
            e.printStackTrace();
            g.C0006g.f94g.onSuccess(false);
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
        int g2;
        if (this.m && (g2 = this.f86a.g(threadID, 1, 5)) != 0) {
            Log.d(GameTurboInstance.TAG, "honor scheduling kit core thread setting failed, res code: " + g2);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNetworkLatency(int networkLatency) {
        if (this.m) {
            Bundle bundle = new Bundle();
            bundle.putInt("latency", networkLatency);
            this.f87g.a(bundle);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNonCoreThreadId(int threadID) {
        int g2;
        if (this.m && (g2 = this.f86a.g(threadID, 12, 1)) != 0) {
            Log.d(GameTurboInstance.TAG, "honor scheduling kit non core thread setting failed, res code: " + g2);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setNumberOfPlayersOnScreen(int playerNum) {
        if (this.m) {
            Bundle bundle = new Bundle();
            bundle.putInt("playerCount", playerNum);
            this.f87g.a(bundle);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setQualityLevel(int qualityLevel) {
        if (this.m) {
            int i = 0;
            if (qualityLevel == 1) {
                i = 1;
            } else if (qualityLevel == 2) {
                i = 3;
            } else if (qualityLevel == 3) {
                i = 5;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("picQuality", i);
            this.f87g.g(bundle);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setResolutionLevel(int resolutionLevel) {
        if (this.m) {
            int i = 0;
            if (resolutionLevel == 1) {
                i = 1;
            } else if (resolutionLevel == 2) {
                i = 3;
            } else if (resolutionLevel == 3) {
                i = 5;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("resolution", i);
            this.f87g.g(bundle);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void setTargetFPS(int targetFPS) {
        if (this.m) {
            int[] iArr = a.f85g;
            int i = 0;
            int i2 = iArr[0];
            if (targetFPS <= iArr[iArr.length - 2]) {
                while (true) {
                    int[] iArr2 = a.f85g;
                    if (i >= iArr2.length - 1) {
                        break;
                    }
                    if (targetFPS <= iArr2[i]) {
                        i2 = iArr2[i];
                        break;
                    }
                    i++;
                }
            } else {
                i2 = iArr[iArr.length - 1];
            }
            Bundle bundle = new Bundle();
            bundle.putInt("fps", i2);
            this.f87g.g(bundle);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void startGame() {
        if (this.m) {
            this.f87g.g(0, 0, 0);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void startScene(int sceneID) {
        int i;
        if (this.m) {
            int i2 = 1;
            switch (sceneID) {
                case 1:
                case 7:
                case 8:
                case 9:
                case 10:
                case 15:
                default:
                    i = 0;
                    i2 = 0;
                    break;
                case 2:
                    i = 1;
                    i2 = 0;
                    break;
                case 3:
                    i = 2;
                    i2 = 0;
                    break;
                case 4:
                    i = 3;
                    i2 = 0;
                    break;
                case 5:
                    i = 4;
                    i2 = 0;
                    break;
                case 6:
                    i = 5;
                    i2 = 0;
                    break;
                case 11:
                case 16:
                    i = 7;
                    i2 = 0;
                    break;
                case 12:
                case 17:
                case 18:
                    i = 1;
                    break;
                case 13:
                    i = 9;
                    i2 = 0;
                    break;
                case 14:
                    i = 100;
                    break;
            }
            this.f87g.g(i2, i, 0);
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.IGameTurbo
    public void updateBespokeStatus(String value) {
    }
}
