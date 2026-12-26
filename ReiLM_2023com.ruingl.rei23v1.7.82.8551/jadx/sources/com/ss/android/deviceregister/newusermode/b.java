package com.ss.android.deviceregister.newusermode;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.ss.android.deviceregister.base.e;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NewUserModeManager.java */
/* loaded from: classes3.dex */
public class b {
    private static volatile b f;

    /* renamed from: a, reason: collision with root package name */
    private boolean f3754a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3755b = false;

    /* renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, String> f3756c = new ConcurrentHashMap<>();
    private WeakReference<Context> d;
    private String e;

    public static b getInstance(Context context) {
        if (f == null) {
            synchronized (b.class) {
                if (f == null) {
                    f = new b(context);
                }
            }
        }
        return f;
    }

    private b(Context context) {
        this.d = new WeakReference<>(context);
        if (a()) {
            b();
        }
    }

    private boolean a() {
        if (TextUtils.isEmpty(this.e)) {
            this.e = e.getChannel();
        }
        return "local_test".equals(this.e);
    }

    private void b() {
        String c2 = c();
        if (TextUtils.isEmpty(c2)) {
            c2 = c.getData(this.d.get());
        }
        try {
            b(c2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        a(c2);
    }

    private void a(String str) {
        SharedPreferences.Editor edit = this.d.get().getSharedPreferences(a.SP_FILE, 0).edit();
        edit.putString(a.KEY_NEW_USER_MODE_JSON_STRING, str);
        edit.apply();
    }

    private String c() {
        return this.d.get().getSharedPreferences(a.SP_FILE, 0).getString(a.KEY_NEW_USER_MODE_JSON_STRING, "");
    }

    private void b(String str) {
        JSONObject jSONObject = new JSONObject(str);
        this.f3754a = jSONObject.optBoolean(a.KEY_IS_NEW_USER_MODE, false);
        this.f3755b = jSONObject.optBoolean(a.KEY_AUTO_MODE, false);
        JSONObject jSONObject2 = new JSONObject(jSONObject.optString(a.KEY_CUSTOM_PARAM, ""));
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            this.f3756c.put(next, jSONObject2.optString(next));
        }
    }

    private String d() {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : this.f3756c.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(a.KEY_IS_NEW_USER_MODE, this.f3754a);
        jSONObject2.put(a.KEY_AUTO_MODE, this.f3755b);
        jSONObject2.put(a.KEY_CUSTOM_PARAM, jSONObject.toString());
        return jSONObject2.toString();
    }

    public boolean isNewUserMode() {
        return this.f3754a;
    }

    public b setNewUserMode(boolean z) {
        this.f3754a = z;
        return this;
    }

    public boolean isAutoMode() {
        return this.f3755b;
    }

    public b setAutoMode(boolean z) {
        this.f3755b = z;
        return this;
    }

    public b addCustomParam(String str, String str2) {
        if (str != null && str2 != null) {
            this.f3756c.put(str, str2);
            if (this.f3754a) {
                try {
                    a(d());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        return this;
    }

    public String getCustomParam(String str, String str2) {
        if (str == null) {
            return "";
        }
        String str3 = this.f3756c.get(str);
        return TextUtils.isEmpty(str3) ? str2 : str3;
    }

    public void mapCustomParams(Map<String, String> map) {
        map.putAll(this.f3756c);
    }

    public void done() {
        String str;
        if (a()) {
            try {
                str = d();
            } catch (JSONException e) {
                e.printStackTrace();
                str = "";
            }
            c.setData(this.d.get(), str);
        }
    }

    public void clearCache() {
        if (a()) {
            SharedPreferences.Editor edit = this.d.get().getSharedPreferences("device_param_fake", 0).edit();
            edit.clear();
            edit.apply();
            if (Build.VERSION.SDK_INT >= 21) {
                CookieManager.getInstance().removeAllCookies(null);
            }
            SharedPreferences.Editor edit2 = this.d.get().getSharedPreferences("cookieStore", 0).edit();
            edit2.clear();
            edit2.apply();
            SharedPreferences.Editor edit3 = this.d.get().getSharedPreferences("tt_new_token_save_sp", 0).edit();
            edit3.putString("X-Tt-Token", "");
            edit3.apply();
            SharedPreferences.Editor edit4 = this.d.get().getSharedPreferences("com.ss.android.deviceregister.utils.Cdid", 0).edit();
            edit4.putString(e.KEY_CDID, "");
            edit4.apply();
        }
    }
}
