package com.bytedance.gameprotect;

import android.content.Context;
import com.facebook.internal.ServerProtocol;
import java.util.Map;
import tt.g.p.f.n.u;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private static Context f2441a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object a(int i, long j, Object... objArr) {
        switch (i) {
            case 0:
                return "Hello";
            case 1:
                return e(objArr);
            case 2:
                return b(-1L, objArr);
            case 3:
                return c(-1L, objArr);
            case 4:
                j.c();
                return 0;
            case 5:
                return f(objArr);
            case 6:
                return b(objArr);
            case 7:
                return b(j, objArr);
            case 8:
                return c(j, objArr);
            case 9:
                h(objArr);
                return 0;
            case 10:
                return c(objArr);
            case 11:
                return a(objArr);
            case 12:
                p.a();
                return 0;
            case 13:
                return k(objArr);
            case 14:
                return i(objArr);
            case 15:
                return a(j, objArr);
            case 16:
                return g(objArr);
            case 17:
                return e(j, objArr);
            case 18:
            case 19:
            case 20:
            case 21:
            case 29:
            default:
                return "Unknown action";
            case 22:
                return tt.g.p.f.n.t.c(f2441a);
            case 23:
                return tt.g.p.f.n.s.c(f2441a);
            case 24:
                return u.a();
            case 25:
                return tt.g.p.f.n.s.a(f2441a);
            case 26:
                return d(j, objArr);
            case 27:
                j(objArr);
                return 0;
            case 28:
                return d(objArr);
            case 30:
                return a();
            case 31:
                return s.a();
            case 32:
                return s.b();
            case 33:
                return tt.g.p.f.n.s.d(f2441a);
            case 34:
                return u.b(f2441a);
            case 35:
                return u.a(f2441a);
            case 36:
                return tt.g.p.f.n.s.e(f2441a);
            case 37:
                return c.b();
        }
    }

    private static Object a(long j, Object... objArr) {
        return "ok";
    }

    private static String a() {
        return String.valueOf(tt.g.p.f.n.s.f(f2441a));
    }

    private static String a(Object... objArr) {
        return objArr.length == 0 ? "Invalid argument" : !q.a((String) objArr[0]) ? "false" : ServerProtocol.DIALOG_RETURN_SCOPES_TRUE;
    }

    public static void a(Context context) {
        f2441a = context.getApplicationContext();
    }

    private static Object b(long j, Object... objArr) {
        if (objArr.length < 1 || objArr.length > 3) {
            return "Invalid argument";
        }
        String str = (String) objArr[0];
        Map map = objArr.length > 1 ? (Map) objArr[1] : null;
        Map map2 = objArr.length > 2 ? (Map) objArr[2] : null;
        return j == -1 ? k.a(str, map, map2) : k.a(j, str, (Map<String, Object>) map, (Map<String, Object>) map2);
    }

    private static Object b(Object... objArr) {
        return objArr.length != 3 ? "Invalid argument" : c.a((String) objArr[0], (String) objArr[1], (String) objArr[2]);
    }

    private static Object c(long j, Object... objArr) {
        if (objArr.length < 2 || objArr.length > 4) {
            return "Invalid argument";
        }
        String str = (String) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        Map map = objArr.length > 2 ? (Map) objArr[2] : null;
        Map map2 = objArr.length > 3 ? (Map) objArr[3] : null;
        return j == -1 ? k.a(str, bArr, (Map<String, Object>) map, (Map<String, Object>) map2) : k.a(j, str, bArr, map, map2);
    }

    private static Object c(Object... objArr) {
        return objArr.length == 0 ? "Invalid argument" : a.a((String) objArr[0]);
    }

    private static Object d(Object... objArr) {
        return objArr.length == 0 ? "Invalid argument" : a.b((String) objArr[0]);
    }

    private static String d(long j, Object... objArr) {
        return objArr.length == 0 ? "Invalid argument" : tt.g.p.f.n.s.a(j, (String) objArr[0], f2441a);
    }

    private static Object e(long j, Object... objArr) {
        if (j == 1) {
            return t.b().c();
        }
        t b2 = t.b();
        return j == 2 ? b2.d() : b2.a();
    }

    private static String e(Object... objArr) {
        return objArr.length != 1 ? "Invalid argument" : objArr[0].getClass().getName();
    }

    private static Object f(Object... objArr) {
        return objArr.length == 0 ? "Invalid argument" : i.a(Boolean.valueOf((String) objArr[0]).booleanValue());
    }

    private static Object g(Object... objArr) {
        if (objArr.length != 8) {
            return "Invalid argument";
        }
        return t.b().a((String) objArr[0], (String) objArr[1], (String) objArr[2], (String) objArr[3], Integer.valueOf((String) objArr[4]).intValue(), Integer.valueOf((String) objArr[5]).intValue(), Integer.valueOf((String) objArr[6]).intValue(), Boolean.valueOf((String) objArr[7]).booleanValue()) ? "ok" : "fail";
    }

    private static void h(Object... objArr) {
        if (objArr.length != 3) {
            return;
        }
        h.a(Integer.valueOf((String) objArr[0]).intValue(), Integer.valueOf((String) objArr[1]).intValue(), (String) objArr[2]);
    }

    private static Object i(Object... objArr) {
        return "ok";
    }

    private static void j(Object... objArr) {
        tt.g.p.f.n.n.a().a((byte[]) objArr[0]);
    }

    private static Object k(Object... objArr) {
        return objArr.length != 1 ? "Invalid argument" : f.b((String) objArr[0]);
    }
}
