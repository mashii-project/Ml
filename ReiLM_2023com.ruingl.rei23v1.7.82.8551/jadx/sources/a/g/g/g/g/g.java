package a.g.g.g.g;

import com.bytedance.frameworks.gpm.gameturbo.GameTurboCallback;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class g implements GameTurboCallback {

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList<GameTurboCallback> f93g = new ArrayList<>();

    /* renamed from: a.g.g.g.g.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0006g {

        /* renamed from: g, reason: collision with root package name */
        public static final g f94g = new g();
    }

    public void g(GameTurboCallback callback) {
        synchronized (this.f93g) {
            if (callback != null) {
                this.f93g.add(callback);
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.GameTurboCallback
    public void notifyFrequency(int frequency) {
        Object[] g2 = g();
        if (g2 != null) {
            for (Object obj : g2) {
                ((GameTurboCallback) obj).notifyFrequency(frequency);
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.GameTurboCallback
    public void notifyTemperature(String temperature) {
        Object[] g2 = g();
        if (g2 != null) {
            for (Object obj : g2) {
                ((GameTurboCallback) obj).notifyTemperature(temperature);
            }
        }
    }

    @Override // com.bytedance.frameworks.gpm.gameturbo.GameTurboCallback
    public void onSuccess(boolean success) {
        Object[] g2 = g();
        if (g2 != null) {
            for (Object obj : g2) {
                ((GameTurboCallback) obj).onSuccess(success);
            }
        }
    }

    public final Object[] g() {
        Object[] array;
        synchronized (this.f93g) {
            array = this.f93g.size() > 0 ? this.f93g.toArray() : null;
        }
        return array;
    }
}
