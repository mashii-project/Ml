package tt.g.p.f.n;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private String f4263a;

    /* renamed from: b, reason: collision with root package name */
    private String f4264b;

    /* renamed from: c, reason: collision with root package name */
    private byte[] f4265c;
    private String d;
    private Map<String, String> e;
    private h f;

    /* renamed from: g, reason: collision with root package name */
    private HttpURLConnection f4266g;

    private void a() {
        String str = this.d;
        if (str == null) {
            throw new Exception("No method");
        }
        if (!str.equals("GET") && !this.d.equals("POST")) {
            throw new Exception("Unknown http method");
        }
    }

    private byte[] a(int i) {
        HttpURLConnection httpURLConnection = this.f4266g;
        if (httpURLConnection == null) {
            throw new Exception("no connection");
        }
        InputStream inputStream = (i == 200 || i == 201 || i == 202) ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
        if (inputStream == null) {
            throw new Exception("error get input stream");
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = bufferedInputStream.read(bArr);
            if (read <= 0) {
                bufferedInputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    private void b() {
        HttpURLConnection httpURLConnection = this.f4266g;
        if (httpURLConnection == null) {
            throw new Exception("no connection");
        }
        int responseCode = httpURLConnection.getResponseCode();
        this.f = new h(responseCode, a(responseCode), d());
    }

    private HashMap<String, String> d() {
        if (this.f4266g == null) {
            throw new Exception("no connection");
        }
        HashMap<String, String> hashMap = new HashMap<>();
        for (Map.Entry<String, List<String>> entry : this.f4266g.getHeaderFields().entrySet()) {
            hashMap.put(entry.getKey(), this.f4266g.getHeaderField(entry.getKey()));
        }
        return hashMap;
    }

    private void e() {
        if (this.f4266g != null) {
            throw new Exception("already connected");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f4264b).openConnection();
        this.f4266g = httpURLConnection;
        httpURLConnection.setRequestMethod(this.d);
        this.f4266g.setConnectTimeout(i.a());
        this.f4266g.setReadTimeout(i.b());
        this.f4266g.setInstanceFollowRedirects(false);
        this.f4266g.setUseCaches(false);
        Map<String, String> map = this.e;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : this.e.entrySet()) {
                this.f4266g.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        if (this.d.equals("POST")) {
            this.f4266g.setDoOutput(true);
            this.f4266g.setDoInput(true);
            if (this.f4265c != null) {
                this.f4266g.setRequestProperty("Content-Type", "application/octet-stream");
                this.f4266g.setFixedLengthStreamingMode(this.f4265c.length);
                OutputStream outputStream = this.f4266g.getOutputStream();
                outputStream.write(this.f4265c);
                outputStream.flush();
                outputStream.close();
            }
        }
    }

    private void g() {
        if (this.d.equals("GET")) {
            com.bytedance.gameprotect.n.a(this.f4264b, this.e);
        } else {
            if (!this.d.equals("POST")) {
                throw new RuntimeException("Unsupported http method");
            }
            com.bytedance.gameprotect.n.a(this.f4264b, this.e, this.f4265c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3) {
        this.f4263a = str2;
        this.d = str;
        this.e = j.b(map3);
        a();
        this.f4264b = j.a(this.f4263a, map);
        this.f4265c = j.a(map2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, byte[] bArr, Map<String, Object> map, Map<String, Object> map2) {
        this.f4263a = str;
        this.d = "POST";
        this.f4265c = bArr;
        this.e = j.b(map2);
        this.f4264b = j.a(this.f4263a, map);
    }

    public h c() {
        return this.f;
    }

    public void f() {
        g();
        e();
        this.f4266g.connect();
        b();
    }
}
