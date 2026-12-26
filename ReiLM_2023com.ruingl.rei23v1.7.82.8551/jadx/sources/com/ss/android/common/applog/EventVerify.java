package com.ss.android.common.applog;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.utility.concurrent.e;
import com.bytedance.common.utility.k;
import com.facebook.internal.NativeProtocol;
import com.qiniu.android.common.Constants;
import com.ss.android.common.lib.AppLogNewUtils;
import com.ss.android.common.util.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class EventVerify implements Runnable {
    private static final String FILE_TEST_INFO = "AutomationTestInfo.json";
    private static final String KEY_LOGIN_ET_APP_ID = "app_id";
    private static final String KEY_LOGIN_ET_DEVICE_ID = "device_id";
    private static final String KEY_LOGIN_ET_DEVICE_MODEL = "device_model";
    private static final String KEY_SCHEME_CALLBACK_URL = "callback_url";
    private static final String KEY_SCHEME_REPORT_INTERVAL = "report_interval";
    private static final String KEY_SCHEME_SCREENSHOT_ENABLE = "screenshot";
    private static final String KEY_SCHEME_SCREENSHOT_INTERVAL = "screenshot_interval";
    private static final String PATH_APP_LOG_VERIFY = "/service/2/app_log_test/";
    private static final String PATH_TEST_INFO = "/sdcard/Android/data/";
    private static final String TAG = "EventVerify";
    public static final String TYPE_EVENT_V1 = "event";
    public static final String TYPE_EVENT_V3 = "event_v3";
    public static final String TYPE_ITEM_IMPRESSION = "item_impression";
    public static final String TYPE_LAUNCH = "launch";
    public static final String TYPE_LOG_DATA = "log_data";
    public static final String TYPE_TERMINATE = "terminate";
    private static volatile EventVerify sInstance;
    private volatile Context mContext;
    private String mEventVerifyUrl;
    private e mThreadPlus;
    private volatile boolean mEnable = false;
    private volatile long mEventVerifyInterval = 200;
    private final Map<String, String> mTestInfoMap = new HashMap();
    private BlockingQueue<EventItem> mEventQueue = new LinkedBlockingQueue();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class EventItem {
        JSONArray mEventJsonArray;
        String mEventType;

        public EventItem(String str, JSONArray jSONArray) {
            this.mEventType = str;
            this.mEventJsonArray = jSONArray;
        }
    }

    private EventVerify() {
    }

    public static EventVerify inst() {
        if (sInstance == null) {
            synchronized (EventVerify.class) {
                if (sInstance == null) {
                    sInstance = new EventVerify();
                }
            }
        }
        return sInstance;
    }

    public void putEvent(String str, JSONArray jSONArray) {
        if (!this.mEnable || TextUtils.isEmpty(str) || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.mEventQueue.add(new EventItem(str, jSONArray));
    }

    public void putEvent(String str, String str2, String str3, long j, long j2, long j3, long j4, JSONObject jSONObject) {
        JSONObject jSONObject2;
        String str4;
        if (this.mEnable) {
            JSONObject jSONObject3 = null;
            if (jSONObject != null) {
                try {
                    jSONObject3 = new JSONObject(jSONObject.toString());
                } catch (JSONException unused) {
                }
            }
            if (jSONObject3 == null) {
                jSONObject3 = new JSONObject();
            }
            if ("event_v3".equals(str)) {
                jSONObject2 = new JSONObject();
                str4 = "event_v3";
            } else {
                jSONObject2 = jSONObject3;
                str4 = "event";
            }
            try {
                if ("event_v3".equals(str)) {
                    if (jSONObject3.has("nt")) {
                        jSONObject2.put("nt", jSONObject3.optInt("nt"));
                    }
                    jSONObject3.remove("nt");
                    jSONObject3.remove(AppLogNewUtils.EVENT_SIGN);
                    if (jSONObject3.has(AppLog.KEY_AB_SDK_VERSION)) {
                        jSONObject2.put(AppLog.KEY_AB_SDK_VERSION, jSONObject3.optString(AppLog.KEY_AB_SDK_VERSION));
                        jSONObject3.remove(AppLog.KEY_AB_SDK_VERSION);
                    }
                    jSONObject2.put("event", str2);
                    jSONObject2.put(NativeProtocol.WEB_DIALOG_PARAMS, jSONObject3);
                    jSONObject2.put(AppLog.KEY_LOCAL_TIME_MS, j4);
                } else {
                    jSONObject2.put("category", str);
                    jSONObject2.put("tag", str2);
                    if (!TextUtils.isEmpty(str3)) {
                        jSONObject2.put("label", str3);
                    }
                    if (j != 0) {
                        jSONObject2.put("value", j);
                    }
                    if (j2 != 0) {
                        jSONObject2.put(AppLog.KEY_EXT_VALUE, j2);
                    }
                }
                if (j3 > 0) {
                    jSONObject2.put("user_id", j3);
                }
                String userUniqueId = AppLog.getUserUniqueId();
                if (!TextUtils.isEmpty(userUniqueId)) {
                    jSONObject2.put(AppLog.KEY_USER_UNIQUE_ID, userUniqueId);
                }
                jSONObject2.put("session_id", AppLog.getCurrentSessionId());
                jSONObject2.put(AppLog.KEY_DATETIME, AppLog.formatDate(j4));
            } catch (JSONException unused2) {
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            this.mEventQueue.add(new EventItem(str4, jSONArray));
        }
    }

    public boolean isEnable() {
        return this.mEnable;
    }

    public void setEventVerifyUrl(String str) {
        this.mEventVerifyUrl = str + PATH_APP_LOG_VERIFY;
    }

    public synchronized void setEnable(boolean z, Context context) {
        if (context != null) {
            if (this.mContext == null) {
                this.mContext = context.getApplicationContext();
            }
        }
        if (this.mEnable == z) {
            return;
        }
        this.mEnable = z;
        if (this.mEnable && sInstance != null) {
            e eVar = new e(sInstance, TAG, true);
            this.mThreadPlus = eVar;
            eVar.start();
        } else {
            this.mThreadPlus = null;
        }
    }

    public synchronized void setEnable(boolean z) {
        setEnable(z, null);
    }

    public void loginEtWithScheme(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Uri parse = Uri.parse(str);
                String queryParameter = parse.getQueryParameter(KEY_SCHEME_REPORT_INTERVAL);
                if (!TextUtils.isEmpty(queryParameter)) {
                    try {
                        setEventVerifyInterval(Long.parseLong(queryParameter));
                    } catch (NumberFormatException unused) {
                    }
                }
                Uri.Builder buildUpon = Uri.parse(parse.getQueryParameter(KEY_SCHEME_CALLBACK_URL)).buildUpon();
                buildUpon.appendQueryParameter("app_id", String.valueOf(AppLog.getAppId()));
                buildUpon.appendQueryParameter("device_id", AppLog.getServerDeviceId());
                buildUpon.appendQueryParameter("device_model", Build.MODEL);
                final String uri = buildUpon.build().toString();
                new e(new Runnable() { // from class: com.ss.android.common.applog.EventVerify.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String str2;
                        JSONObject jSONObject = null;
                        try {
                            str2 = k.getDefault().get(uri, null, null);
                        } catch (Exception e) {
                            b.e("login et", e);
                            str2 = null;
                        }
                        b.d("login et resp: " + str2);
                        if (TextUtils.isEmpty(str2)) {
                            return;
                        }
                        try {
                            jSONObject = new JSONObject(str2);
                        } catch (JSONException unused2) {
                        }
                        if (jSONObject == null || jSONObject.optInt("status") != 200) {
                            return;
                        }
                        EventVerify.this.setEnable(true);
                    }
                }, TAG, true).start();
                return;
            } catch (Throwable th) {
                b.e("login et", th);
                return;
            }
        }
        b.e("login et", new RuntimeException("scheme is null"));
    }

    private void setEventVerifyInterval(long j) {
        if (j >= 0) {
            this.mEventVerifyInterval = j;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:8|(15:16|17|(4:20|(1:65)(5:22|23|(3:27|(4:30|(3:32|(4:35|(3:40|41|(5:46|47|48|49|51))|52|33)|58)(1:60)|59|28)|61)|62|63)|64|18)|66|67|(4:70|(3:72|73|74)(1:76)|75|68)|77|78|(6:80|(1:82)|83|(4:86|(3:88|89|(3:94|95|96))(1:100)|97|84)|101|102)|103|(1:105)(1:118)|106|107|(3:109|110|112)(1:117)|113)|122|123|125|113) */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01e4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01e6, code lost:
    
        com.ss.android.common.util.b.e("check header/did/url exception", r0);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        try {
            initTestInfo();
            while (!Thread.interrupted()) {
                if (!this.mEnable) {
                    return;
                }
                JSONObject headerCopy = AppLog.getHeaderCopy();
                if (headerCopy != null && !headerCopy.isNull("device_id") && !TextUtils.isEmpty(this.mEventVerifyUrl)) {
                    EventItem take = this.mEventQueue.take();
                    ArrayList<EventItem> arrayList = new ArrayList();
                    arrayList.add(take);
                    this.mEventQueue.drainTo(arrayList);
                    HashMap hashMap = new HashMap();
                    for (EventItem eventItem : arrayList) {
                        if (eventItem != null) {
                            JSONArray jSONArray = eventItem.mEventJsonArray;
                            if (jSONArray != null && jSONArray.length() > 0) {
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                                    if (optJSONObject != null) {
                                        Iterator<String> keys = optJSONObject.keys();
                                        while (keys.hasNext()) {
                                            String next = keys.next();
                                            if (!TextUtils.isEmpty(next) && next.contains("url")) {
                                                String optString = optJSONObject.optString(next);
                                                if (!TextUtils.isEmpty(optString) && optString.contains("?")) {
                                                    b.d("original value = " + optString);
                                                    String encode = Uri.encode(optString);
                                                    b.d("encode value = " + encode);
                                                    try {
                                                        optJSONObject.put(next, encode);
                                                    } catch (JSONException unused) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            hashMap.put(eventItem.mEventType, appendJsonArray((JSONArray) hashMap.get(eventItem.mEventType), jSONArray));
                        }
                    }
                    try {
                        String addCommonParams = NetUtil.addCommonParams(Uri.parse(this.mEventVerifyUrl).buildUpon().toString(), true);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("header", headerCopy);
                        jSONObject.put("local_time", System.currentTimeMillis() / 1000);
                        jSONObject.put("magic_tag", "ss_app_log");
                        jSONObject.put("time_sync", AppLog.getInstance(null).getTimeSync());
                        for (Map.Entry entry : hashMap.entrySet()) {
                            if (entry != null) {
                                jSONObject.put((String) entry.getKey(), entry.getValue());
                            }
                        }
                        if (!this.mTestInfoMap.isEmpty()) {
                            JSONObject optJSONObject2 = headerCopy.optJSONObject("custom");
                            if (optJSONObject2 == null) {
                                optJSONObject2 = new JSONObject();
                            }
                            for (Map.Entry<String, String> entry2 : this.mTestInfoMap.entrySet()) {
                                if (entry2 != null) {
                                    String key = entry2.getKey();
                                    String value = entry2.getValue();
                                    if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                                        optJSONObject2.put(key, value);
                                    }
                                }
                            }
                            headerCopy.put("custom", optJSONObject2);
                        }
                        byte[] bytes = jSONObject.toString().getBytes("UTF-8");
                        Map<String, String> logHttpHeader = AppLog.getLogHttpHeader();
                        if (AppLog.getLogEncryptSwitch()) {
                            NetUtil.sendEncryptLog(addCommonParams, bytes, null, false, null, null, logHttpHeader, false, false);
                        } else {
                            NetUtil.sendRawLog(addCommonParams, bytes, false, "application/octet-stream;tt-data=b", false, logHttpHeader, false, false);
                        }
                    } catch (Throwable th) {
                        b.e("send event verify", th);
                    }
                    if (this.mEventVerifyInterval > 0) {
                        try {
                            Thread.sleep(this.mEventVerifyInterval);
                        } catch (InterruptedException e) {
                            b.e("wait next event verify exception", e);
                        }
                    }
                }
                Thread.sleep(1000L);
            }
            b.d("interrupted");
        } catch (Throwable th2) {
            b.e("out exception =", th2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0080, code lost:
    
        if (r0 == null) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void initTestInfo() {
        Throwable th;
        InputStreamReader inputStreamReader;
        String str = null;
        String packageName = this.mContext != null ? this.mContext.getPackageName() : null;
        if (TextUtils.isEmpty(packageName)) {
            return;
        }
        ?? r0 = PATH_TEST_INFO + packageName + File.separator + FILE_TEST_INFO;
        try {
            try {
                inputStreamReader = new InputStreamReader(new FileInputStream(new File((String) r0)), Constants.UTF_8);
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        int read = inputStreamReader.read();
                        if (read == -1) {
                            break;
                        } else {
                            sb.append((char) read);
                        }
                    }
                    str = sb.toString();
                } catch (FileNotFoundException e) {
                    e = e;
                    b.e("initTestInfo FileNotFoundException=", e);
                } catch (UnsupportedEncodingException e2) {
                    e = e2;
                    b.e("initTestInfo UnsupportedEncodingException=", e);
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    this.mTestInfoMap.clear();
                    if (TextUtils.isEmpty(str)) {
                    }
                } catch (IOException e3) {
                    e = e3;
                    b.e("initTestInfo IOException=", e);
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    this.mTestInfoMap.clear();
                    if (TextUtils.isEmpty(str)) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (r0 != 0) {
                    try {
                        r0.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e4) {
            e = e4;
            inputStreamReader = null;
        } catch (UnsupportedEncodingException e5) {
            e = e5;
            inputStreamReader = null;
        } catch (IOException e6) {
            e = e6;
            inputStreamReader = null;
        } catch (Throwable th3) {
            th = th3;
            r0 = 0;
            if (r0 != 0) {
            }
            throw th;
        }
        try {
            inputStreamReader.close();
        } catch (IOException unused2) {
        }
        this.mTestInfoMap.clear();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!TextUtils.isEmpty(next)) {
                    Object opt = jSONObject.opt(next);
                    if (opt instanceof String) {
                        this.mTestInfoMap.put(next, (String) opt);
                    }
                }
            }
        } catch (JSONException e7) {
            b.e("initTestInfo JSONException=", e7);
        }
    }

    private JSONArray appendJsonArray(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray2 == null || jSONArray2.length() <= 0) {
            return jSONArray;
        }
        if (jSONArray == null || jSONArray.length() <= 0) {
            return jSONArray2;
        }
        for (int i = 0; i < jSONArray2.length(); i++) {
            jSONArray.put(jSONArray2.optJSONObject(i));
        }
        return jSONArray;
    }
}
