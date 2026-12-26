package com.moba.unityplugin;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.TaskStackBuilder;
import com.facebook.internal.NativeProtocol;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.drive.DriveFile;
import com.moonton.sdk.Util;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class PushNotification {
    public static final String EXTRA_MESSAGE = "message";
    static final String JSON_TAG_HASHCODE = "hashCode";
    static final String JSON_TAG_NAME = "name";
    static final String JSON_TAG_PRIORITY = "priority";
    static final String JSON_TAG_WHEN = "when";
    static final String REMOTE_TAG = "__REMOTE_PushNotifacation__";
    static final String TAG = "PushNotification";
    static final String TAG_JSON = "__PushNotifacation_JSON__";
    private static String channelId = null;
    protected static final String groupId = "_NOTIFACATIONS_";
    private static PushNotification mInstance = null;
    private static int notifacationId = 2048;
    private static HashMap<String, String> pendingIntentExtras;
    private Context mContext = null;
    private AlarmManager mAlarmManager = null;
    private String mLaunchNotification = "";
    private String mLaunchExtras = "";
    private String mRemoteId = "";

    public static PushNotification getInstance() {
        if (mInstance == null) {
            mInstance = new PushNotification();
        }
        return mInstance;
    }

    private PushNotification() {
    }

    public static void setHandleNotificationPendingIntentExtras(HashMap<String, String> hashMap) {
        if (hashMap != null) {
            pendingIntentExtras = hashMap;
        }
    }

    public static PendingIntent getHandleNotificationPendingIntent(Context context, String str) {
        if (Build.VERSION.SDK_INT < 31) {
            Intent intent = new Intent(context, (Class<?>) NotificationClickReceiver.class);
            intent.setAction("notification_clicked");
            intent.putExtra("type", 1024);
            Bundle bundle = new Bundle();
            bundle.putString("name", str);
            HashMap<String, String> hashMap = pendingIntentExtras;
            if (hashMap != null) {
                if (hashMap.containsKey("end_time")) {
                    bundle.putString("end_time", pendingIntentExtras.get("end_time"));
                }
                if (pendingIntentExtras.containsKey("test_id")) {
                    bundle.putString("test_id", pendingIntentExtras.get("test_id"));
                }
                if (pendingIntentExtras.containsKey("usr_label")) {
                    bundle.putString("usr_label", pendingIntentExtras.get("usr_label"));
                }
                pendingIntentExtras = null;
            }
            intent.putExtra(NotificationClickReceiver.BUNDLE, bundle);
            return PendingIntent.getBroadcast(context, 0, intent, Build.VERSION.SDK_INT < 23 ? 134217728 : 201326592);
        }
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        String className = applicationContext.getPackageManager().getLaunchIntentForPackage(packageName).getComponent().getClassName();
        Intent intent2 = new Intent("android.intent.action.MAIN");
        intent2.addCategory("android.intent.category.LAUNCHER");
        intent2.setFlags(270532608);
        intent2.setComponent(new ComponentName(packageName, className));
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        HashMap<String, String> hashMap2 = pendingIntentExtras;
        if (hashMap2 != null) {
            if (hashMap2.containsKey("end_time")) {
                bundle2.putString("end_time", pendingIntentExtras.get("end_time"));
            }
            if (pendingIntentExtras.containsKey("test_id")) {
                bundle2.putString("test_id", pendingIntentExtras.get("test_id"));
            }
            if (pendingIntentExtras.containsKey("usr_label")) {
                bundle2.putString("usr_label", pendingIntentExtras.get("usr_label"));
            }
            pendingIntentExtras = null;
        }
        intent2.putExtra(NotificationClickReceiver.BUNDLE, bundle2);
        TaskStackBuilder create = TaskStackBuilder.create(context);
        create.addNextIntentWithParentStack(intent2);
        return create.getPendingIntent(0, 201326592);
    }

    private String getValueFromHashmap(HashMap<String, String> hashMap, String str) {
        if (hashMap == null) {
            return "";
        }
        try {
            return hashMap.containsKey(str) ? hashMap.get(str) : "";
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return "";
            }
            Utile.LogError(TAG, "getValueFromHashmap, Throwable: " + th.toString());
            return "";
        }
    }

    public void init(Context context) {
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "init, context: " + context);
        }
        this.mContext = context;
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            this.mAlarmManager = alarmManager;
            if (alarmManager == null && Utile.isDebug()) {
                Utile.LogError(TAG, "init: AlarmManager is null");
            }
            createNotificationChannel(context);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "init, Throwable: " + th.toString());
            }
        }
    }

    public void initRemote(String str) {
        this.mRemoteId = str;
        String token = MyInstanceIdInterface.getToken();
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "initRemote, remoteId: " + str + ", pushToken: " + token);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v7, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void createPushNotifacation(HashMap<String, String> hashMap) {
        String str;
        String str2;
        String str3;
        String valueFromHashmap;
        String valueFromHashmap2;
        String valueFromHashmap3;
        int i;
        String str4;
        int i2;
        int i3;
        if (this.mAlarmManager == null) {
            try {
                str = "end_time";
                this.mAlarmManager = (AlarmManager) this.mContext.getSystemService("alarm");
            } catch (Throwable th) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "createPushNotifacation, Throwable: " + th.toString());
                    return;
                }
                return;
            }
        } else {
            str = "end_time";
        }
        if (this.mAlarmManager == null) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "createPushNotifacation, error: AlarmManager is null");
                return;
            }
            return;
        }
        try {
            Intent alarmReceiverClazz = getAlarmReceiverClazz();
            if (alarmReceiverClazz == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "createPushNotifacation, alarmIntent is null");
                    return;
                }
                return;
            }
            if (Utile.isDebug()) {
                try {
                    StringBuilder sb = new StringBuilder();
                    str2 = "createPushNotifacation, Throwable: ";
                    try {
                        sb.append("createPushNotifacation, parameters: ");
                        sb.append(hashMap.toString());
                        Utile.LogDebug(TAG, sb.toString());
                    } catch (Throwable th2) {
                        th = th2;
                        str3 = TAG;
                        if (Utile.isDebug()) {
                            return;
                        }
                        Utile.LogError(str3, str2 + th.toString());
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str2 = "createPushNotifacation, Throwable: ";
                    str3 = TAG;
                    if (Utile.isDebug()) {
                    }
                }
            } else {
                str2 = "createPushNotifacation, Throwable: ";
            }
            String valueFromHashmap4 = getValueFromHashmap(hashMap, "name");
            String valueFromHashmap5 = getValueFromHashmap(hashMap, "title");
            try {
                String valueFromHashmap6 = getValueFromHashmap(hashMap, TtmlNode.TAG_BODY);
                valueFromHashmap = getValueFromHashmap(hashMap, "priority");
                valueFromHashmap2 = getValueFromHashmap(hashMap, "delay");
                valueFromHashmap3 = getValueFromHashmap(hashMap, "repeat");
                String valueFromHashmap7 = getValueFromHashmap(hashMap, "sound");
                String valueFromHashmap8 = getValueFromHashmap(hashMap, "badge");
                String valueFromHashmap9 = getValueFromHashmap(hashMap, "pic_addr");
                String valueFromHashmap10 = getValueFromHashmap(hashMap, "pic_addr_local");
                String str5 = str;
                String valueFromHashmap11 = getValueFromHashmap(hashMap, str5);
                String valueFromHashmap12 = getValueFromHashmap(hashMap, "test_id");
                String valueFromHashmap13 = getValueFromHashmap(hashMap, "usr_label");
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("name", valueFromHashmap4);
                    bundle.putString("title", valueFromHashmap5);
                    bundle.putString(TtmlNode.TAG_BODY, valueFromHashmap6);
                    bundle.putString("priority", valueFromHashmap);
                    bundle.putString("delay", valueFromHashmap2);
                    bundle.putString("repeat", valueFromHashmap3);
                    bundle.putString("sound", valueFromHashmap7);
                    bundle.putString("badge", valueFromHashmap8);
                    bundle.putString("pic_addr", valueFromHashmap9);
                    bundle.putString("pic_addr_local", valueFromHashmap10);
                    bundle.putString(str5, valueFromHashmap11);
                    bundle.putString("test_id", valueFromHashmap12);
                    bundle.putString("usr_label", valueFromHashmap13);
                    alarmReceiverClazz.putExtras(bundle);
                    i = Build.VERSION.SDK_INT >= 23 ? 67108864 : 0;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            try {
                str3 = this.mContext;
                PendingIntent broadcast = PendingIntent.getBroadcast(str3, stringHashCode(valueFromHashmap4), alarmReceiverClazz, i);
                try {
                    try {
                        i2 = (int) Float.parseFloat(valueFromHashmap2);
                        str3 = TAG;
                    } catch (Throwable th6) {
                        th = th6;
                        if (Utile.isDebug()) {
                        }
                    }
                } catch (Throwable th7) {
                    if (Utile.isDebug()) {
                        String str6 = "createPushNotifacation, delay, Throwable: " + th7.toString();
                        String str7 = TAG;
                        Utile.LogError(str7, str6);
                        str4 = str7;
                    } else {
                        str4 = TAG;
                    }
                    i2 = 0;
                    str3 = str4;
                }
                Calendar calendar = Calendar.getInstance();
                calendar.add(13, i2);
                long timeInMillis = calendar.getTimeInMillis();
                boolean parseBoolean = Boolean.parseBoolean(valueFromHashmap3);
                try {
                    try {
                        i3 = (int) Double.parseDouble(valueFromHashmap);
                    } catch (Throwable unused) {
                        i3 = Integer.parseInt(valueFromHashmap);
                    }
                } catch (Throwable th8) {
                    if (Utile.isDebug()) {
                        Utile.LogError(str3, "createPushNotifacation, priority, Throwable: " + th8.toString());
                    }
                    i3 = 0;
                }
                if (true == parseBoolean) {
                    this.mAlarmManager.setRepeating(0, timeInMillis, 86400000L, broadcast);
                } else {
                    this.mAlarmManager.set(0, timeInMillis, broadcast);
                }
                addPush(valueFromHashmap4, timeInMillis, i3);
                cacheBaseInfoIfNeed();
            } catch (Throwable th9) {
                th = th9;
                str3 = TAG;
                if (Utile.isDebug()) {
                }
            }
        } catch (Throwable th10) {
            th = th10;
            str2 = "createPushNotifacation, Throwable: ";
        }
    }

    private int stringHashCode(String str) {
        int hashCode = str.hashCode();
        return hashCode <= 0 ? hashCode * (-1) : hashCode;
    }

    private String pushDataToString(String str, long j, int i) {
        try {
            int stringHashCode = stringHashCode(str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_TAG_HASHCODE, stringHashCode);
            jSONObject.put(JSON_TAG_WHEN, j);
            jSONObject.put("priority", i);
            jSONObject.put("name", str);
            return jSONObject.toString();
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return "";
            }
            Utile.LogError(TAG, "pushDataToString, Throwable: " + th.toString());
            return "";
        }
    }

    private void addPush(String str, long j, int i) {
        JSONObject jSONObject;
        JSONArray jSONArray;
        try {
            int stringHashCode = stringHashCode(str);
            SharedPreferences preferences = ((Activity) this.mContext).getPreferences(0);
            try {
                jSONObject = new JSONObject(preferences.getString("PushNotifacationManager", ""));
            } catch (Throwable unused) {
                jSONObject = new JSONObject();
            }
            try {
                if (jSONObject.has(TAG_JSON)) {
                    jSONArray = jSONObject.getJSONArray(TAG_JSON);
                } else {
                    jSONArray = new JSONArray();
                }
            } catch (Throwable unused2) {
                jSONArray = new JSONArray();
            }
            if (jSONArray != null) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                    if (jSONObject2 != null && jSONObject2.get(JSON_TAG_HASHCODE).equals(Integer.valueOf(stringHashCode))) {
                        return;
                    }
                }
            } else {
                jSONArray = new JSONArray();
            }
            jSONArray.put(new JSONObject(pushDataToString(str, j, i)));
            SharedPreferences.Editor edit = preferences.edit();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(TAG_JSON, jSONArray);
            edit.putString("PushNotifacationManager", jSONObject3.toString());
            edit.apply();
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "addPush, name: " + str + ", when: " + j + ", priority: " + i);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "addPush, Throwable: " + th.toString());
            }
        }
    }

    private void removePush(int i) {
        JSONObject jSONObject;
        JSONArray jSONArray;
        try {
            SharedPreferences preferences = ((Activity) this.mContext).getPreferences(0);
            try {
                jSONObject = new JSONObject(preferences.getString("PushNotifacationManager", ""));
            } catch (Throwable unused) {
                jSONObject = new JSONObject();
            }
            try {
                if (jSONObject.has(TAG_JSON)) {
                    jSONArray = jSONObject.getJSONArray(TAG_JSON);
                } else {
                    jSONArray = new JSONArray(TAG_JSON);
                }
            } catch (Throwable unused2) {
                jSONArray = new JSONArray(TAG_JSON);
            }
            JSONArray jSONArray2 = new JSONArray();
            if (jSONArray != null) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                    if (jSONObject2 != null && !jSONObject2.get(JSON_TAG_HASHCODE).equals(Integer.valueOf(i))) {
                        jSONArray2.put(jSONObject2);
                    }
                }
            }
            SharedPreferences.Editor edit = preferences.edit();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(TAG_JSON, jSONArray2);
            edit.putString("PushNotifacationManager", jSONObject3.toString());
            edit.apply();
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "removePush: " + i);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "removePush, Throwable: " + th.toString());
            }
        }
    }

    private void removePush(String str) {
        removePush(stringHashCode(str));
    }

    private ArrayList<Integer> getAllPushes() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONObject(((Activity) this.mContext).getPreferences(0).getString("PushNotifacationManager", "")).getJSONArray(TAG_JSON);
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (jSONObject != null) {
                        arrayList.add(Integer.valueOf(jSONObject.getInt(JSON_TAG_HASHCODE)));
                    }
                }
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "getAllPushes, Throwable: " + th.toString());
            }
        }
        return arrayList;
    }

    private Intent getAlarmReceiverClazz() {
        if (Build.VERSION.SDK_INT >= 26) {
            return new Intent(this.mContext, (Class<?>) PushNotifacationJobReceiver.class);
        }
        return new Intent(this.mContext, (Class<?>) PushNotifacationAlarmReceiver.class);
    }

    public void removePushNotifacation(int i) {
        Intent alarmReceiverClazz;
        if (this.mAlarmManager == null || (alarmReceiverClazz = getAlarmReceiverClazz()) == null) {
            return;
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "removePushNotifacation: " + i);
        }
        int i2 = DriveFile.MODE_WRITE_ONLY;
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                i2 = 603979776;
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(this.mContext, i, alarmReceiverClazz, i2);
            if (broadcast != null) {
                this.mAlarmManager.cancel(broadcast);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "removePushNotifacation, Throwable: " + th.toString());
            }
        }
        removePush(i);
    }

    public void removePushNotifacation(String str) {
        Intent alarmReceiverClazz;
        if (this.mAlarmManager == null || (alarmReceiverClazz = getAlarmReceiverClazz()) == null) {
            return;
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "removePushNotifacation: " + str);
        }
        int i = DriveFile.MODE_WRITE_ONLY;
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                i = 603979776;
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(this.mContext, stringHashCode(str), alarmReceiverClazz, i);
            if (broadcast != null) {
                this.mAlarmManager.cancel(broadcast);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "removePushNotifacation, Throwable: " + th.toString());
            }
        }
        removePush(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int incNotifacationId() {
        int i = notifacationId + 1;
        notifacationId = i;
        return i;
    }

    public void refreshLocalNotifacationBadgeNumber() {
        if (Utile.isDebug()) {
            Utile.LogWarn(TAG, "refreshLocalNotifacationBadgeNumber, not implemented");
        }
    }

    public void removeTimecloseNotifacation(int i) {
        if (i == 0) {
            return;
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "removeTimecloseNotifacation, second: " + i);
        }
        try {
            JSONArray jSONArray = new JSONObject(((Activity) this.mContext).getPreferences(0).getString("PushNotifacationManager", "")).getJSONArray(TAG_JSON);
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    if (jSONObject != null) {
                        arrayList.add(jSONObject);
                    }
                }
            }
            Collections.sort(arrayList, new Comparator<JSONObject>() { // from class: com.moba.unityplugin.PushNotification.1ByWeightComparator
                @Override // java.util.Comparator
                public int compare(JSONObject jSONObject2, JSONObject jSONObject3) {
                    try {
                        return Integer.valueOf(jSONObject2.getInt("priority")).compareTo(Integer.valueOf(jSONObject3.getInt("priority")));
                    } catch (Throwable th) {
                        if (!Utile.isDebug()) {
                            return 0;
                        }
                        Utile.LogError(PushNotification.TAG, "removeTimecloseNotifacation, Throwable: " + th.toString());
                        return 0;
                    }
                }
            });
            ArrayList arrayList2 = new ArrayList();
            int i3 = 0;
            while (i3 < arrayList.size()) {
                int i4 = i3 + 1;
                for (int i5 = i4; i5 < arrayList.size(); i5++) {
                    JSONObject jSONObject2 = (JSONObject) arrayList.get(i3);
                    JSONObject jSONObject3 = (JSONObject) arrayList.get(i5);
                    if (Math.abs(jSONObject2.getInt(JSON_TAG_WHEN) - jSONObject3.getInt(JSON_TAG_WHEN)) <= i * 1000) {
                        boolean z = true;
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            if (((JSONObject) arrayList2.get(i6)).getInt(JSON_TAG_HASHCODE) == jSONObject3.getInt(JSON_TAG_HASHCODE)) {
                                z = false;
                            }
                        }
                        if (true == z) {
                            arrayList2.add(jSONObject3);
                        }
                    }
                }
                i3 = i4;
            }
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                removePushNotifacation(((JSONObject) arrayList2.get(i7)).getInt(JSON_TAG_HASHCODE));
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "removeTimecloseNotifacation, Throwable: " + th.toString());
            }
        }
    }

    public void removeAllNotifacation() {
        ArrayList<Integer> allPushes;
        if (this.mAlarmManager == null || (allPushes = getAllPushes()) == null || allPushes.size() == 0) {
            return;
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "removeAllNotifacation, size: " + allPushes.size());
        }
        Iterator<Integer> it = allPushes.iterator();
        while (it.hasNext()) {
            int intValue = it.next().intValue();
            Intent alarmReceiverClazz = getAlarmReceiverClazz();
            if (alarmReceiverClazz == null) {
                return;
            }
            int i = DriveFile.MODE_WRITE_ONLY;
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    i = 603979776;
                }
                PendingIntent broadcast = PendingIntent.getBroadcast(this.mContext, intValue, alarmReceiverClazz, i);
                if (broadcast != null) {
                    this.mAlarmManager.cancel(broadcast);
                }
            } catch (Throwable th) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "removeAllNotifacation, Throwable: " + th.toString());
                }
            }
        }
        try {
            SharedPreferences.Editor edit = ((Activity) this.mContext).getPreferences(0).edit();
            edit.putString("PushNotifacationManager", "");
            edit.apply();
        } catch (Throwable th2) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "removeAllNotifacation, Throwable: " + th2.toString());
            }
        }
    }

    public void setLaunchNotification(String str) {
        if (str == null) {
            str = "";
        }
        Utile.writeToFile(this.mContext, "LaunchNotificationKey", str);
        this.mLaunchNotification = str;
    }

    public String getLaunchNotification() {
        String str = this.mLaunchNotification;
        if (str == null || str.isEmpty()) {
            str = Utile.readFromFile(this.mContext, "LaunchNotificationKey");
            Utile.writeToFile(this.mContext, "LaunchNotificationKey", "");
        }
        this.mLaunchNotification = "";
        return str;
    }

    public void setLaunchExtras(String str) {
        if (str == null) {
            str = "";
        }
        Utile.writeToFile(this.mContext, "LaunchExtras", str);
        this.mLaunchExtras = str;
    }

    public String getLaunchExtras() {
        String str = this.mLaunchExtras;
        if (str == null || str.isEmpty()) {
            str = Utile.readFromFile(this.mContext, "LaunchExtras");
            Utile.writeToFile(this.mContext, "LaunchExtras", "");
        }
        this.mLaunchExtras = "";
        return str;
    }

    public static String getChannelId(Context context) {
        String str = channelId;
        if (str != null) {
            return str;
        }
        String string = context.getResources().getString(context.getResources().getIdentifier("notification_channelid", "string", context.getPackageName()));
        channelId = string;
        return string;
    }

    private void createNotificationChannel(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                String packageName = context.getPackageName();
                channelId = getChannelId(context);
                ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(new NotificationChannel(channelId, context.getResources().getString(context.getResources().getIdentifier(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, "string", packageName)), 3));
            }
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "createNotificationChannel, Exception: " + e.toString());
            }
        }
    }

    private void cacheBaseInfoIfNeed() {
        new Thread(new Runnable() { // from class: com.moba.unityplugin.PushNotification.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String GetSharedPreferences = Utile.GetSharedPreferences(PushNotification.this.mContext.getApplicationContext(), "reportBasicInfo");
                    if (TextUtils.isEmpty(GetSharedPreferences)) {
                        return;
                    }
                    String str = PushNotification.this.mContext.getExternalCacheDir().getAbsolutePath() + File.separator + "sdk" + File.separator + "push";
                    File file = new File(str + File.separator + Util.md5("reportBasicInfo"));
                    if (file.exists()) {
                        return;
                    }
                    File file2 = new File(str);
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    file.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    fileOutputStream.write(GetSharedPreferences.getBytes(Charset.defaultCharset()));
                    fileOutputStream.flush();
                    fileOutputStream.close();
                } catch (Exception e) {
                    if (Utile.isDebug()) {
                        Utile.LogError(PushNotification.TAG, "cacheBaseInfoIfNeed, Exception: " + e.toString());
                    }
                }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String readBaseInfoFromCache(Context context) {
        try {
            File file = new File((context.getExternalCacheDir().getAbsolutePath() + File.separator + "sdk" + File.separator + "push") + File.separator + Util.md5("reportBasicInfo"));
            if (!file.exists()) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[(int) file.length()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            return new String(bArr, Charset.defaultCharset());
        } catch (Exception e) {
            if (!Utile.isDebug()) {
                return null;
            }
            Utile.LogError(TAG, "readBaseInfoFromCache, Exception: " + e.toString());
            return null;
        }
    }

    /* loaded from: classes2.dex */
    public static class PushReporter {
        private static final String TAG = "PushReporter";
        private static int appVersionCode;
        private static String basicInfo;
        private static int osVersionCode;

        public static void report(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
            if (context == null || TextUtils.isEmpty(str) || !Utile.GetSharedPreferences(context.getApplicationContext(), "pushReportSwitch").equals("0")) {
                return;
            }
            if (TextUtils.isEmpty(basicInfo)) {
                basicInfo = Utile.GetSharedPreferences(context.getApplicationContext(), "reportBasicInfo");
            }
            if (TextUtils.isEmpty(basicInfo) || "0".equals(basicInfo)) {
                basicInfo = PushNotification.readBaseInfoFromCache(context);
            }
            if (TextUtils.isEmpty(basicInfo) || "0".equals(basicInfo)) {
                return;
            }
            if (appVersionCode == 0) {
                appVersionCode = Utile.GetPackageVersionCode(context);
            }
            if (osVersionCode == 0) {
                osVersionCode = Build.VERSION.SDK_INT;
            }
            String str7 = "-1";
            if ("0".equals(str)) {
                str = "-1";
            }
            try {
                Long.parseLong(str);
                str7 = str;
            } catch (Exception unused) {
                if (Utile.isDebug()) {
                    Utile.LogError(PushNotification.TAG, String.format("name(pushID): %s Error", str));
                }
            }
            if (str3 == null) {
                str3 = "";
            }
            if (str4 == null) {
                str4 = "1";
            }
            if (str5 == null) {
                str5 = "";
            }
            if (str6 == null) {
                str6 = "";
            }
            SDKCommonReport.SendReport(basicInfo, "client_offline_pushoutsideAPP", str7 + str2 + appVersionCode + "|" + str3 + "|" + str4 + "|" + str5 + "|" + str6 + "|" + (AndroidUtile.GetNotificationStatus(context) ? 1 : 0) + "|" + osVersionCode + "|" + (Utile.isAppInForeground(context, context.getPackageName()) ? 1 : 0));
        }
    }
}
