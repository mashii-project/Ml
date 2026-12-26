package a.m.g.g.a;

import a.m.g.g.a.a;
import android.os.Parcel;
import android.os.Process;
import android.rms.iaware.IAwareSdkCore;
import android.util.Log;
import java.util.Arrays;

/* loaded from: classes.dex */
public class g {

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f115g = {1, 2, 11, 12};

    /* renamed from: a, reason: collision with root package name */
    public int f116a = -1;
    public a m = null;

    /* renamed from: a.m.g.g.a.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0010g {
    }

    public int g(InterfaceC0010g interfaceC0010g) {
        if (this.f116a == 0) {
            Log.w("Scheduling", "register already");
            return 0;
        }
        if (this.m == null) {
            this.m = new a();
        }
        a aVar = this.m;
        aVar.getClass();
        aVar.m = Process.myPid();
        if (aVar.f112a == null) {
            aVar.f112a = new a.g();
        }
        aVar.f113g = interfaceC0010g;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        obtain.writeString("1.0.0.300");
        obtain.writeStrongBinder(aVar.f112a);
        IAwareSdkCore.handleEvent(11, obtain, obtain2);
        int readInt = obtain2.readInt();
        StringBuilder sb = new StringBuilder();
        sb.append("registerSdkCallback ret: ");
        sb.append(readInt > 0);
        Log.d("SchedulingAdapter", sb.toString());
        obtain.recycle();
        obtain2.recycle();
        int i = readInt <= 0 ? -1 : 0;
        aVar.e = i;
        this.f116a = i;
        return i;
    }

    public int g(int i, int i2, int i3) {
        if (this.f116a == -1) {
            Log.e("Scheduling", "FAIL: setThreadSchedHint package, client not register");
            return -3;
        }
        if (i < 0 || i2 < 1 || i2 > 12 || i3 < 0 || i3 > 5) {
            Log.e("Scheduling", "invaild input");
            return -2;
        }
        if (Arrays.binarySearch(f115g, i2) < 0) {
            Log.e("Scheduling", "not support");
            return -4;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\"IFID\":1003,\"Thread\":[");
        sb.append(Integer.toString(i) + "]");
        String num = Integer.toString(i2);
        String num2 = Integer.toString(i3);
        sb.append(",\"type\":");
        sb.append(num);
        sb.append(",\"level\":");
        sb.append(num2);
        Log.d("Scheduling", "add Threads, json: " + sb.toString());
        if (this.m == null) {
            this.m = new a();
        }
        a aVar = this.m;
        String sb2 = sb.toString();
        if (aVar.f112a == null) {
            aVar.f112a = new a.g();
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        String str = String.valueOf(1) + "&&" + aVar.m + "&&" + sb2;
        obtain.writeInt(3010);
        obtain.writeLong(0L);
        obtain.writeString(str);
        obtain.writeStrongBinder(aVar.f112a);
        IAwareSdkCore.handleEvent(13, obtain, obtain2, 3010);
        int readInt = obtain2.readInt();
        obtain.recycle();
        obtain2.recycle();
        return readInt > 0 ? 0 : -1;
    }
}
