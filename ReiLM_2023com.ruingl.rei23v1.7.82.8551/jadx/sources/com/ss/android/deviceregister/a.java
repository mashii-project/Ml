package com.ss.android.deviceregister;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.common.applog.NetUtil;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AbsDeviceParamsProvider.java */
/* loaded from: classes3.dex */
public abstract class a implements com.ss.android.deviceregister.core.cache.a {
    private static final String d = "_local";

    /* renamed from: g, reason: collision with root package name */
    private static String f3694g;
    private static String h;
    private static volatile String i;

    /* renamed from: a, reason: collision with root package name */
    protected final Context f3695a;

    /* renamed from: b, reason: collision with root package name */
    protected final boolean f3696b;

    /* renamed from: c, reason: collision with root package name */
    protected final String f3697c;
    private com.ss.android.deviceregister.core.cache.internal.b e;
    private final com.ss.android.deviceregister.core.cache.internal.a f;

    private String a(boolean z) {
        return z ? d : "";
    }

    protected void a(com.ss.android.deviceregister.core.cache.internal.b bVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, boolean z) {
        this.f3697c = a(z);
        this.f3696b = z;
        Context applicationContext = context.getApplicationContext();
        this.f3695a = applicationContext;
        this.e = new com.ss.android.deviceregister.core.cache.internal.d(applicationContext);
        com.ss.android.deviceregister.core.cache.internal.a aVar = new com.ss.android.deviceregister.core.cache.internal.a(applicationContext);
        this.f = aVar;
        this.e.setSuccessor(aVar);
        if (!(com.ss.android.deviceregister.utils.e.isAndroidROrHigher() && com.ss.android.deviceregister.utils.e.isTargetROrHigher(context)) && DeviceRegisterManager.isNeedSharedStorage()) {
            a(aVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0023, code lost:
    
        if (r0.length() >= 13) goto L27;
     */
    @Override // com.ss.android.deviceregister.core.cache.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getOpenUdid(boolean z) {
        if (!com.bytedance.common.utility.o.isEmpty(f3694g)) {
            return f3694g;
        }
        String secureAndroidId = com.ss.android.deviceregister.utils.d.getSecureAndroidId(this.f3695a);
        if (secureAndroidId != null) {
            try {
                if (!secureAndroidId.equals("9774d56d682e549c")) {
                }
            } catch (Exception e) {
                com.ss.android.common.util.b.e("exception when making openudid: ", e);
            }
        }
        SharedPreferences sharedPreferences = this.f3695a.getSharedPreferences(com.ss.android.deviceregister.base.a.getDeviceParamsSpName(), 0);
        String string = sharedPreferences.getString("openudid", null);
        if (!com.ss.android.deviceregister.utils.b.isValidUDID(string)) {
            string = new BigInteger(80, new SecureRandom()).toString(16);
            if (string.charAt(0) == '-') {
                string = string.substring(1);
            }
            int length = 13 - string.length();
            if (length > 0) {
                StringBuilder sb = new StringBuilder();
                while (length > 0) {
                    sb.append('F');
                    length--;
                }
                sb.append(string);
                string = sb.toString();
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString("openudid", string);
            edit.commit();
        }
        secureAndroidId = string;
        if (!com.bytedance.common.utility.o.isEmpty(secureAndroidId)) {
            secureAndroidId = secureAndroidId + this.f3697c;
        }
        if (!com.bytedance.common.utility.o.isEmpty(secureAndroidId)) {
            f3694g = secureAndroidId;
        }
        return secureAndroidId;
    }

    @Override // com.ss.android.deviceregister.core.cache.a
    public String getClientUDID() {
        if (!TextUtils.isEmpty(h)) {
            return h;
        }
        try {
            SharedPreferences sharedPreferences = this.f3695a.getSharedPreferences(com.ss.android.deviceregister.base.a.getDeviceParamsSpName(), 0);
            String string = sharedPreferences.getString("clientudid", null);
            if (!com.ss.android.deviceregister.utils.b.isValidUDID(string)) {
                string = UUID.randomUUID().toString();
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putString("clientudid", string);
                edit.commit();
            }
            if (!com.bytedance.common.utility.o.isEmpty(string)) {
                string = string + this.f3697c;
            }
            h = string;
            return string;
        } catch (Exception e) {
            com.ss.android.common.util.b.e("exception when making client_udid: ", e);
            e.printStackTrace();
            return "";
        }
    }

    protected void a(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i2);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("id");
                if (!TextUtils.isEmpty(optString)) {
                    optJSONObject.remove("id");
                    optJSONObject.put("id", optString + str);
                }
            }
        }
    }

    @Override // com.ss.android.deviceregister.core.cache.a
    public String getDeviceId() {
        synchronized (this) {
            if (!com.bytedance.common.utility.o.isEmpty(i)) {
                return i;
            }
            i = this.e.loadDeviceId("", "");
            return i;
        }
    }

    @Override // com.ss.android.deviceregister.core.cache.a
    public void updateDeviceId(String str) {
        if (NetUtil.isBadId(str) || com.bytedance.common.utility.o.equal(str, i)) {
            return;
        }
        i = this.e.loadDeviceId(str, i);
    }

    @Override // com.ss.android.deviceregister.core.cache.a
    public void clear(String str) {
        if (TextUtils.equals(str, "device_id")) {
            i = null;
        }
        if (TextUtils.equals(str, "openudid")) {
            f3694g = null;
        }
        if (TextUtils.equals(str, "clientudid")) {
            h = null;
        }
        this.e.clear(str);
    }

    public void setAccount(Account account) {
        this.f.setAccount(account);
    }

    public void clearDidAndIid(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        i = null;
        String str2 = com.ss.android.deviceregister.base.a.KEY_CLEAR_KEY_PREFIX + str;
        SharedPreferences applogStatsSp = com.ss.android.deviceregister.base.a.getApplogStatsSp(context);
        if (!applogStatsSp.getBoolean(str2, false)) {
            SharedPreferences.Editor edit = applogStatsSp.edit();
            edit.putBoolean(str2, true);
            if (applogStatsSp.contains("device_id")) {
                edit.remove("device_id");
            }
            if (applogStatsSp.contains("install_id")) {
                edit.remove("install_id");
            }
            edit.commit();
            this.e.clear("device_id");
            com.ss.android.common.util.b.d("clearKey : " + str + " :clear installId and deviceId finish");
        } else {
            com.ss.android.common.util.b.d("clearKey : " + str + " : is already cleared");
        }
        com.ss.android.common.util.b.d("DeviceParamsProvider#clear mCacheHandler.loadDeviceId()=" + this.e.loadDeviceId("", ""));
    }

    static String a(Context context) {
        String str = context.getString(R.string.key_external_derectory_device_parameter) + com.ss.android.deviceregister.core.cache.internal.c.getBytedanceString();
        return new String(new char[]{str.charAt(1), str.charAt(3), str.charAt(1), str.charAt(11), str.charAt(15), str.charAt(10), str.charAt(8), str.charAt(17), str.charAt(9), str.charAt(9), str.charAt(12), str.charAt(13), str.charAt(13), str.charAt(5), str.charAt(18), str.charAt(13), str.charAt(14), str.charAt(11), str.charAt(4), str.charAt(19), str.charAt(7)}).substring(2, 18);
    }
}
