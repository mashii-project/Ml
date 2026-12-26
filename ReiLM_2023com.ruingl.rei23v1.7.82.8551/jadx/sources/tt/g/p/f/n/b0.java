package tt.g.p.f.n;

import android.content.Intent;
import android.os.AsyncTask;
import com.bytedance.JProtect;
import org.json.JSONObject;

@JProtect
/* loaded from: classes.dex */
public class b0 extends AsyncTask<Void, Void, Void> {

    /* renamed from: a, reason: collision with root package name */
    private i0 f4255a;

    public b0(i0 i0Var) {
        this.f4255a = i0Var;
    }

    public static void a(Intent intent, String str) {
        i0 a2 = j0.a(intent, str);
        if (a2 == null) {
            a2 = h0.a(intent, str);
        }
        if (a2 != null) {
            new b0(a2).execute(new Void[0]);
        }
    }

    public static void a(String str, String str2) {
        h0 a2 = h0.a(str, str2);
        if (a2 != null) {
            new b0(a2).execute(new Void[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(Void... voidArr) {
        a(this.f4255a.a(), this.f4255a.b());
        return null;
    }

    public void a(int i, JSONObject jSONObject) {
        z zVar = a0.f4252a;
        if (zVar != null) {
            zVar.a(i, jSONObject);
        }
    }
}
