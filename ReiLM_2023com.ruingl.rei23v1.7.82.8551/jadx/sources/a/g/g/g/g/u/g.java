package a.g.g.g.g.u;

import android.net.LocalSocketAddress;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboInstance;
import java.io.IOException;
import java.io.OutputStream;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final HandlerThread f105a;
    public final Handler m;

    /* renamed from: g, reason: collision with root package name */
    public final m f106g = new m();
    public boolean e = false;

    /* renamed from: a.g.g.g.g.u.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class HandlerC0009g extends Handler {
        public HandlerC0009g(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            g gVar = g.this;
            gVar.getClass();
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                try {
                    m mVar = gVar.f106g;
                    JSONObject jSONObject = (JSONObject) message.obj;
                    OutputStream outputStream = mVar.f109g.getOutputStream();
                    outputStream.write(jSONObject.toString().getBytes());
                    outputStream.flush();
                    return;
                } catch (IOException e) {
                    e.printStackTrace();
                    return;
                }
            }
            m mVar2 = gVar.f106g;
            mVar2.getClass();
            for (int i2 = 0; i2 < 3; i2++) {
                try {
                    mVar2.f109g.connect(new LocalSocketAddress("perfsdkmon"));
                    break;
                } catch (IOException e2) {
                    Log.d(GameTurboInstance.TAG, "vivo socket connect failed");
                    e2.printStackTrace();
                    try {
                        Thread.sleep(1000L);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            }
            new Thread(new a(mVar2)).start();
        }
    }

    public g() {
        HandlerThread handlerThread = new HandlerThread("GameTurbo");
        this.f105a = handlerThread;
        handlerThread.start();
        this.m = new HandlerC0009g(handlerThread.getLooper());
    }
}
