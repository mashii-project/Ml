package a;

import com.benchmark.port.BTCFeatureKey;
import com.ushareit.sdkshare.ShareCallback;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static ShareCallback f71a;

    /* renamed from: b, reason: collision with root package name */
    public static Field f72b;

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedList<String> f73c;

    static {
        LinkedList<String> linkedList = new LinkedList<>();
        f73c = linkedList;
        linkedList.add("tmp");
        linkedList.add(BTCFeatureKey.RUNTIME_TEMPERATURE);
        linkedList.add("hotfix");
    }

    public static boolean a() {
        boolean z;
        synchronized (b.class) {
            if (f72b == null) {
                try {
                    f72b = Class.forName("com.unity3d.player.UnityPlayer").getDeclaredField("currentActivity");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            z = true;
            try {
                if (f72b.get(null) == null) {
                    z = false;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return z;
    }
}
