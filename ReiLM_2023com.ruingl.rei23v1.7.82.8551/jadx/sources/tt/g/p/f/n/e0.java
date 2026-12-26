package tt.g.p.f.n;

import android.os.IBinder;
import android.os.Parcel;
import com.bytedance.JProtect;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

@JProtect
/* loaded from: classes.dex */
public class e0 implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    IBinder f4261a;

    public e0(IBinder iBinder) {
        this.f4261a = iBinder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.os.Parcel] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(Object obj, Method method, Object[] objArr) {
        ?? r4;
        if ("transact".equals(method.getName())) {
            String str = null;
            int intValue = ((Integer) objArr[0]).intValue();
            ?? r2 = (Parcel) objArr[1];
            try {
                try {
                    if (intValue == 1) {
                        intValue = r2.dataSize();
                        r2.setDataPosition(0);
                        r2.enforceInterface(x.d);
                        str = r2.readString();
                    } else if (intValue == 9) {
                        intValue = r2.dataSize();
                        r2.setDataPosition(0);
                        r2.enforceInterface(x.d);
                        str = r2.readString();
                    }
                    b0.a(str, m0.a());
                    r2.setDataPosition(intValue);
                } catch (Throwable unused) {
                    r4 = str;
                    if (r4 > 0) {
                        r2.setDataPosition(r4);
                    }
                    return method.invoke(this.f4261a, objArr);
                }
            } catch (Throwable unused2) {
                r4 = intValue;
                if (r4 > 0) {
                }
                return method.invoke(this.f4261a, objArr);
            }
        }
        return method.invoke(this.f4261a, objArr);
    }
}
