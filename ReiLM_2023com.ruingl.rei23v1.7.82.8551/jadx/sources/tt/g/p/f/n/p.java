package tt.g.p.f.n;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.facebook.share.internal.ShareConstants;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import org.apache.http.HttpHeaders;
import org.apache.http.cookie.SM;

/* loaded from: classes3.dex */
public abstract class p {
    private static HostnameVerifier o = new q();

    /* renamed from: a, reason: collision with root package name */
    private String f4289a;

    /* renamed from: c, reason: collision with root package name */
    private int f4291c;
    private int d;
    private byte[] e;
    private HandlerThread l;
    private Handler m;

    /* renamed from: b, reason: collision with root package name */
    public String f4290b = "";
    private int f = -1;

    /* renamed from: g, reason: collision with root package name */
    private byte[] f4292g = null;
    private int h = 10000;
    private int i = 1;
    private int j = 0;
    private boolean k = false;
    private HttpURLConnection n = null;

    /* loaded from: classes3.dex */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (p.this.j >= p.this.i) {
                p.this.k = false;
                p.this.j = 0;
                p.this.l.quit();
                return false;
            }
            if (!p.this.a()) {
                p.this.m.sendEmptyMessageDelayed(1, p.this.h * 1);
                p.b(p.this);
                return false;
            }
            p.this.k = false;
            p.this.j = 0;
            p.this.l.quit();
            return true;
        }
    }

    public p(Context context, String str) {
        this.f4289a = (str == null || str.length() <= 0) ? "" : str;
    }

    private void a(int i) {
        this.n.setRequestMethod(i != 1 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? "GET" : "TRACE" : "HEAD" : "DELETE" : "PUT" : "POST");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0078, code lost:
    
        if (r2 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0083, code lost:
    
        r2 = r4.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
    
        if (r2 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0096, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0098, code lost:
    
        a(r4.f, r4.f4292g);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009f, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        if (r2 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a() {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        boolean z = true;
        try {
            URL url = new URL(this.f4290b);
            this.n = (HttpURLConnection) url.openConnection();
            if ("https".equals(url.getProtocol().toLowerCase())) {
                ((HttpsURLConnection) this.n).setHostnameVerifier(o);
            }
            this.n.setConnectTimeout(this.h);
            this.n.setReadTimeout(this.h);
            a(this.f4291c);
            b(this.d);
            byte[] bArr = this.e;
            if (bArr != null && bArr.length > 0) {
                this.n.setDoOutput(true);
                OutputStream outputStream = this.n.getOutputStream();
                outputStream.write(this.e);
                outputStream.flush();
                outputStream.close();
            }
            this.n.connect();
            try {
                this.f = this.n.getResponseCode();
                inputStream = this.n.getInputStream();
                try {
                    this.f4292g = a(inputStream);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                inputStream = null;
            }
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                z = false;
            } finally {
                httpURLConnection = this.n;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                    this.n = null;
                }
            }
        }
    }

    private byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr, 0, 1024);
            if (read <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    static /* synthetic */ int b(p pVar) {
        int i = pVar.j;
        pVar.j = i + 1;
        return i;
    }

    private void b(int i) {
        HttpURLConnection httpURLConnection;
        StringBuilder sb;
        String str;
        String str2 = i != 1 ? i != 2 ? "" : "application/octet-stream" : "application/json; charset=utf-8";
        if (str2.length() > 0) {
            this.n.addRequestProperty("Content-Type", str2);
        }
        this.n.addRequestProperty(SM.COOKIE, "sessionid=" + this.f4289a);
        try {
            String language = Locale.getDefault().getLanguage();
            if (language.equalsIgnoreCase("zh")) {
                httpURLConnection = this.n;
                sb = new StringBuilder();
                sb.append(Locale.getDefault().toString());
                sb.append(",");
                sb.append(language);
                str = ";q=0.9";
            } else {
                httpURLConnection = this.n;
                sb = new StringBuilder();
                sb.append(Locale.getDefault().toString());
                sb.append(",");
                sb.append(language);
                str = ";q=0.9,en-US;q=0.6,en;q=0.4";
            }
            sb.append(str);
            httpURLConnection.addRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, sb.toString());
        } catch (Throwable unused) {
        }
    }

    private void b(int i, int i2, byte[] bArr) {
        this.f4291c = i;
        this.d = i2;
        this.e = bArr;
    }

    public synchronized void a(int i, int i2, byte[] bArr) {
        if (this.k) {
            return;
        }
        this.i = 1;
        b(i, i2, bArr);
        this.k = true;
        this.j = 0;
        HandlerThread handlerThread = new HandlerThread(ShareConstants.WEB_DIALOG_RESULT_PARAM_REQUEST_ID);
        this.l = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.l.getLooper(), new a());
        this.m = handler;
        handler.sendEmptyMessage(1);
    }

    public abstract boolean a(int i, byte[] bArr);
}
