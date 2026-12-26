package a.g.g.g.g.u;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public class a implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f104g;

    public a(final m this$0) {
        this.f104g = this$0;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f104g;
        mVar.getClass();
        try {
            InputStream inputStream = mVar.f109g.getInputStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[502];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return;
                }
                byteArrayOutputStream.write(bArr, 0, read);
                mVar.g(byteArrayOutputStream.toString());
                byteArrayOutputStream.reset();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
