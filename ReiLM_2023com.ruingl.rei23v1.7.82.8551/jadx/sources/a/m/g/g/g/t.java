package a.m.g.g.g;

import a.m.g.g.g.g;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class t extends a.m.g.g.g.g {
    public static t m;
    public a r;
    public HandlerThread u;

    /* renamed from: g, reason: collision with root package name */
    public static final Object f127g = new Object();

    /* renamed from: a, reason: collision with root package name */
    public static final Lock f126a = new ReentrantLock();
    public String e = "";
    public boolean t = false;

    /* renamed from: b, reason: collision with root package name */
    public e f128b = null;
    public g.InterfaceC0013g o = null;

    /* renamed from: c, reason: collision with root package name */
    public int f129c = 0;
    public int d = 0;
    public HashMap<String, String> f = new HashMap<>();
    public g.InterfaceC0013g h = new g();

    /* loaded from: classes.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                Object obj = message.obj;
                if (obj instanceof String) {
                    String str = (String) obj;
                    g.InterfaceC0013g interfaceC0013g = t.this.o;
                    if (interfaceC0013g != null) {
                        ((g) interfaceC0013g).g(str);
                        return;
                    }
                    return;
                }
                return;
            }
            Lock lock = t.f126a;
            lock.lock();
            try {
                if (t.this.f.size() != 0) {
                    t.this.f128b.g(new JSONObject(t.this.f).toString());
                    t.this.f.toString();
                    t.this.f.clear();
                    sendEmptyMessageDelayed(0, 2L);
                } else {
                    t.this.d = 0;
                }
                lock.unlock();
            } catch (Throwable th) {
                t.f126a.unlock();
                throw th;
            }
        }
    }

    /* loaded from: classes.dex */
    public class g implements g.InterfaceC0013g {
        public g() {
        }

        public final void g(String str) {
            Log.i("GameKit", "onPhoneInfoUpdated info=".concat(String.valueOf(str)));
            t tVar = t.this;
            tVar.e = str;
            a aVar = tVar.r;
            if (aVar != null) {
                Message obtainMessage = aVar.obtainMessage(1);
                t tVar2 = t.this;
                obtainMessage.obj = tVar2.e;
                tVar2.r.sendMessage(obtainMessage);
                return;
            }
            Log.e("GameKit", "sendMessage failed: handler is null");
        }
    }

    public t() {
        HandlerThread handlerThread = new HandlerThread("GameKitWorkThread");
        this.u = handlerThread;
        handlerThread.start();
        Looper looper = this.u.getLooper();
        if (looper != null) {
            this.r = new a(looper);
        } else {
            a.m.g.g.g.m.g.g("GameKit", "GameKitWorkThread got null looper!");
        }
    }

    @Override // a.m.g.g.g.g
    public final void a(Bundle bundle) {
        if (this.t) {
            Bundle bundle2 = new Bundle();
            bundle2.putBundle("updateGameStatus", bundle);
            if (this.f128b != null) {
                g(bundle2.toString());
            } else {
                Log.w("GameKit", "updateGameStatus failed: did not register game");
            }
        }
    }

    public final void g(String str) {
        Lock lock;
        boolean tryLock;
        if (this.f == null) {
            Log.e("GameKit", "delaymsg is null");
            return;
        }
        boolean z = false;
        try {
            try {
                lock = f126a;
                tryLock = lock.tryLock(50L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                th = th;
            }
        } catch (InterruptedException unused) {
        }
        try {
            if (!tryLock) {
                this.t = false;
                this.f.clear();
                Log.e("GameKit", "msg time out");
            } else {
                if (this.f.size() > 10) {
                    this.t = false;
                    Log.e("GameKit", "msg too intensive,unregister");
                    this.f.clear();
                    if (tryLock) {
                        lock.unlock();
                        return;
                    }
                    return;
                }
                this.f.put("pkgmsg" + this.f.size(), str);
                t$$ExternalSyntheticToStringIfNotNull0.m(this.f);
                if (this.d == 0 && this.r != null) {
                    this.d = 1;
                    Log.i("GameKit", "start send msg");
                    this.r.sendEmptyMessage(0);
                }
            }
            if (tryLock) {
                lock.unlock();
            }
        } catch (InterruptedException unused2) {
            z = tryLock;
            Log.e("GameKit", "has InterruptedException");
            if (z) {
                f126a.unlock();
            }
        } catch (Throwable th2) {
            th = th2;
            z = tryLock;
            if (z) {
                f126a.unlock();
            }
            throw th;
        }
    }

    @Override // a.m.g.g.g.g
    public final boolean g(String str, String str2) {
        boolean z;
        u uVar;
        int myPid = Process.myPid();
        this.f129c = myPid;
        String num = Integer.toString(myPid);
        g.InterfaceC0013g interfaceC0013g = this.o;
        Log.i("GameKit", "registerGame, packageName:" + num + " gameCallback:" + interfaceC0013g);
        if (TextUtils.isEmpty(num)) {
            Log.w("GameKit", "register failed: invalid params: packageName:".concat(String.valueOf(num)));
            z = false;
        } else {
            if (interfaceC0013g != null) {
                this.o = interfaceC0013g;
            }
            if (this.f128b == null) {
                synchronized (u.class) {
                    if (u.f133g == null) {
                        u.f133g = new u();
                    }
                    uVar = u.f133g;
                }
                this.f128b = uVar;
                Log.i("GameKit", "It is the first time calling registerGame");
            }
            if (this.t) {
                a aVar = this.r;
                if (aVar != null) {
                    Message obtainMessage = aVar.obtainMessage(1);
                    obtainMessage.obj = this.e;
                    this.r.sendMessage(obtainMessage);
                } else {
                    Log.e("GameKit", "sendMessage failed: handler is null");
                }
            } else {
                this.t = this.f128b.g(num, this.h);
            }
            z = this.t;
        }
        if (z && this.f128b != null) {
            Bundle bundle = new Bundle();
            bundle.putString("majorVersion", str);
            bundle.putString("minVersion", str2);
            Bundle bundle2 = new Bundle();
            bundle2.putBundle("registerGame", bundle);
            g(bundle2.toString());
        }
        return z;
    }

    @Override // a.m.g.g.g.g
    public final void g(int i, int i2, int i3) {
        if (this.t) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("gameSceneType", i);
                jSONObject.put("gameSceneScene", i2);
                jSONObject.put("gameSceneStatus", i3);
            } catch (JSONException unused) {
                Log.i("GameKit", "gameSceneStatus error");
            }
            if (this.f128b != null) {
                g(jSONObject.toString());
            } else {
                Log.w("GameKit", "updateGameSceneInfo failed: did not register game");
            }
        }
    }

    @Override // a.m.g.g.g.g
    public final void g(Bundle bundle) {
        if (this.t) {
            Bundle bundle2 = new Bundle();
            bundle2.putBundle("updateGameSetting", bundle);
            if (this.f128b != null) {
                g(bundle2.toString());
            } else {
                Log.w("GameKit", "updateGameSceneInfo failed: did not register game");
            }
        }
    }
}
