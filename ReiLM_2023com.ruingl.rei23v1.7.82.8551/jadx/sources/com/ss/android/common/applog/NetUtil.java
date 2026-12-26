package com.ss.android.common.applog;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.bytedance.applog.monitor.c;
import com.bytedance.bdinstall.intf.b;
import com.bytedance.common.utility.d;
import com.bytedance.common.utility.k;
import com.bytedance.common.utility.l;
import com.bytedance.common.utility.o;
import com.bytedance.common.utility.p;
import com.facebook.appevents.codeless.internal.Constants;
import com.facebook.internal.NativeProtocol;
import com.ss.android.common.a;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.deviceregister.base.e;
import com.ss.android.deviceregister.core.c;
import com.ss.android.deviceregister.utils.h;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes3.dex */
public class NetUtil {
    private static volatile String APP_LOG_ENCRYPT_COUNT = "app_log_encrypt_switch_count";
    private static final String APP_LOG_ENCRYPT_FAILD_COUNT = "app_log_encrypt_faild_count";
    private static final String KEY_AB_VERSION = "ab_version";
    private static final String KEY_DEVICE_PLATFORM = "device_platform";
    private static IAliYunHandler sAliYunHandler;
    private static a sAppContext;
    public static IAppParam sAppParam;
    private static volatile int sEncryptFaildCount;
    private static volatile IExtraParams sExtraparams;
    private static b sFilter;
    private static volatile boolean sIsReadConfigFromSP;
    private static volatile boolean sIsWriteConfigSP;
    private static final String KEY_TT_DATA = "tt_data";
    public static final String[] KEYS_PLAINTEXT = {"aid", "app_version", KEY_TT_DATA, "device_id"};
    private static final String KEY_IID = "iid";
    public static final String[] KEYS_CONFIG_QUERY = {KEY_TT_DATA, "device_platform", "aid", "device_id", KEY_IID};
    public static final String[] KEYS_REPORT_QUERY = {"aid", "version_code", "ab_version", "device_id", KEY_IID, "device_platform"};
    private static Object mLock = new Object();
    private static final ConcurrentHashMap<String, String> sCustomParam = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, String> sL0OnlyParams = new ConcurrentHashMap<>();

    /* loaded from: classes3.dex */
    public interface IAppParam {
        void getSSIDs(Context context, Map<String, String> map);
    }

    /* loaded from: classes3.dex */
    public interface IExtraParams {
        HashMap<String, String> getExtrparams(com.bytedance.bdinstall.a aVar);
    }

    @Deprecated
    public static int checkHttpRequestException(Throwable th, String[] strArr) {
        return 1;
    }

    public static String doPost(String str, byte[] bArr, boolean z, String str2, boolean z2, final boolean z3, boolean z4) {
        HashMap hashMap = new HashMap();
        if (z) {
            try {
                bArr = k.compressWithgzip(bArr);
                hashMap.put("Content-Encoding", "gzip");
            } catch (Exception e) {
                throw new d(0, e.getMessage());
            }
        }
        if (!o.isEmpty(str2)) {
            hashMap.put("Content-Type", str2);
        }
        if (!z4) {
            try {
                Pair buildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new com.ss.android.ugc.quota.a() { // from class: com.ss.android.common.applog.NetUtil.1
                    public int triggerType() {
                        return 0;
                    }

                    public boolean markAsNewUser() {
                        return z3;
                    }
                });
                if (buildBDNetworkTag != null) {
                    hashMap.put(buildBDNetworkTag.first, buildBDNetworkTag.second);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        k.a aVar = new k.a();
        aVar.addCommonParams = z2;
        return k.getDefault().post(str, bArr, hashMap, aVar);
    }

    public static void setParamsFilter(b bVar) {
        sFilter = bVar;
    }

    public static void setAppParam(IAppParam iAppParam) {
        sAppParam = iAppParam;
    }

    public static void setExtraparams(IExtraParams iExtraParams) {
        if (sExtraparams != null || iExtraParams == null) {
            return;
        }
        sExtraparams = iExtraParams;
    }

    public static void setAppContext(a aVar) {
        sAppContext = aVar;
    }

    @Deprecated
    public static void appendCommonParams(StringBuilder sb, boolean z) {
        appendCommonParamsWithLevel(sb, z, com.bytedance.bdinstall.a.L0);
    }

    @Deprecated
    public static void putCommonParams(Map<String, String> map, boolean z) {
        putCommonParamsWithLevel(map, z, com.bytedance.bdinstall.a.L0);
    }

    @Deprecated
    public static String addCommonParams(String str, boolean z) {
        return addCommonParamsWithLevel(str, z, com.bytedance.bdinstall.a.L0);
    }

    public static void appendCommonParamsWithLevel(StringBuilder sb, boolean z, com.bytedance.bdinstall.a aVar) {
        if (sAppContext == null || sb == null) {
            return;
        }
        String sb2 = sb.toString();
        if (TextUtils.isEmpty(sb2)) {
            return;
        }
        Uri parse = Uri.parse(sb2);
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        Uri.Builder buildUpon = parse.buildUpon();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        putCommonParamsWithLevel(linkedHashMap, z, aVar);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (!queryParameterNames.contains(str) && !TextUtils.isEmpty(str2)) {
                buildUpon.appendQueryParameter(str, (String) entry.getValue());
            }
        }
        sb.delete(0, sb.length());
        sb.append(buildUpon.build().toString());
    }

    public static void activePutCommonParams(StringBuilder sb, Map<String, String> map) {
        Uri parse = Uri.parse(sb.toString());
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        Uri.Builder buildUpon = parse.buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!queryParameterNames.contains(key) && !TextUtils.isEmpty(value)) {
                buildUpon.appendQueryParameter(key, entry.getValue());
            }
        }
        sb.delete(0, sb.length());
        sb.append(buildUpon.build().toString());
    }

    public static String addCommonParamsWithLevel(String str, boolean z, com.bytedance.bdinstall.a aVar) {
        a aVar2 = sAppContext;
        if (o.isEmpty(str) || aVar2 == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        appendCommonParamsWithLevel(sb, z, aVar);
        return sb.toString();
    }

    public static void putCommonParamsWithLevel(Map<String, String> map, boolean z, com.bytedance.bdinstall.a aVar) {
        HashMap<String, String> extrparams;
        a aVar2 = sAppContext;
        if (map == null || aVar2 == null || aVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        try {
            if (com.ss.android.common.util.d.isMessageProcess(aVar2.getContext())) {
                IAppParam iAppParam = sAppParam;
                if (iAppParam != null) {
                    iAppParam.getSSIDs(aVar2.getContext(), hashMap);
                }
                com.ss.android.common.util.b.d("idmap = " + o.mapToString(hashMap));
            } else {
                DeviceRegisterManager.getSSIDs(hashMap);
            }
        } catch (Exception unused) {
            DeviceRegisterManager.getSSIDs(hashMap);
        }
        String str = (String) hashMap.get("install_id");
        if (!o.isEmpty(str)) {
            map.put(KEY_IID, str);
        }
        String str2 = (String) hashMap.get("device_id");
        if (!o.isEmpty(str2)) {
            map.put("device_id", str2);
        }
        Context context = aVar2.getContext();
        if (context != null) {
            String networkAccessType = l.getNetworkAccessType(context);
            if (!o.isEmpty(networkAccessType)) {
                map.put("ac", networkAccessType);
            }
        }
        boolean hasAccept = c.hasAccept(context);
        String tweakedChannel = aVar2.getTweakedChannel();
        if (tweakedChannel != null) {
            map.put("channel", tweakedChannel);
        }
        map.put("aid", String.valueOf(aVar2.getAid()));
        String appName = aVar2.getAppName();
        if (appName != null) {
            map.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, appName);
        }
        map.put("version_code", String.valueOf(aVar2.getVersionCode()));
        map.put("version_name", aVar2.getVersion());
        map.put("device_platform", Constants.PLATFORM);
        appendCommonParam(map);
        String abVersion = aVar2.getAbVersion();
        if (!o.isEmpty(abVersion)) {
            map.put("ab_version", abVersion);
        }
        String abClient = aVar2.getAbClient();
        if (!o.isEmpty(abClient)) {
            map.put("ab_client", abClient);
        }
        String abGroup = aVar2.getAbGroup();
        if (!o.isEmpty(abGroup)) {
            map.put("ab_group", abGroup);
        }
        String abFeature = aVar2.getAbFeature();
        if (!o.isEmpty(abFeature)) {
            map.put("ab_feature", abFeature);
        }
        long abFlag = aVar2.getAbFlag();
        if (abFlag > 0) {
            map.put("abflag", String.valueOf(abFlag));
        }
        if (z) {
            map.put("ssmix", "a");
        }
        map.put("device_type", Build.MODEL);
        map.put("device_brand", Build.BRAND);
        map.put("language", Locale.getDefault().getLanguage());
        map.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        try {
            String str3 = Build.VERSION.RELEASE;
            if (str3 != null && str3.length() > 10) {
                str3 = str3.substring(0, 10);
            }
            map.put("os_version", str3);
        } catch (Exception unused2) {
        }
        if (aVar == com.bytedance.bdinstall.a.L0) {
            if (!DeviceRegisterManager.isChildMode()) {
                String str4 = (String) hashMap.get("openudid");
                if (!o.isEmpty(str4)) {
                    map.put("openudid", str4);
                }
            }
            IAliYunHandler iAliYunHandler = sAliYunHandler;
            if (iAliYunHandler != null) {
                String cloudUUID = iAliYunHandler.getCloudUUID();
                if (!TextUtils.isEmpty(cloudUUID)) {
                    map.put("aliyun_uuid", cloudUUID);
                }
            }
        }
        map.put("manifest_version_code", String.valueOf(aVar2.getManifestVersionCode()));
        String screenResolution = p.getScreenResolution(aVar2.getContext());
        if (!o.isEmpty(screenResolution)) {
            map.put("resolution", screenResolution);
        }
        int dpi = p.getDpi(aVar2.getContext());
        if (dpi > 0) {
            map.put("dpi", String.valueOf(dpi));
        }
        map.put("update_version_code", String.valueOf(aVar2.getUpdateVersionCode()));
        map.put("_rticket", String.valueOf(System.currentTimeMillis()));
        copyMap(sCustomParam, map);
        if (aVar == com.bytedance.bdinstall.a.L0) {
            copyMap(sL0OnlyParams, map);
        }
        try {
            if (sExtraparams != null && (extrparams = sExtraparams.getExtrparams(aVar)) != null && !extrparams.isEmpty()) {
                for (Map.Entry<String, String> entry : extrparams.entrySet()) {
                    if (entry != null) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (!o.isEmpty(key) && !o.isEmpty(value) && !map.containsKey(key)) {
                            map.put(key, value);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String str5 = com.ss.android.deviceregister.utils.a.get(context);
        if (!o.isEmpty(str5)) {
            map.put(e.KEY_CDID, str5);
        }
        if (aVar == com.bytedance.bdinstall.a.L0) {
            com.ss.android.deviceregister.base.b.appendCommonParam(context, aVar2, map, hasAccept);
        }
        if (DeviceRegisterManager.isNewUserMode(context)) {
            com.ss.android.deviceregister.newusermode.b.getInstance(context).mapCustomParams(map);
        }
        b bVar = sFilter;
        if (bVar != null) {
            bVar.filterCommonParams(map);
        }
    }

    private static void copyMap(Map<String, String> map, Map<String, String> map2) {
        try {
            if (map.isEmpty()) {
                return;
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!o.isEmpty(key) && !o.isEmpty(value)) {
                        map2.put(key, value);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    @Deprecated
    public static void addCustomParams(String str, String str2) {
        addCustomParamsWithLevel(str, str2, com.bytedance.bdinstall.a.L1);
    }

    public static void addCustomParamsWithLevel(String str, String str2, com.bytedance.bdinstall.a aVar) {
        if (aVar == null || o.isEmpty(str) || o.isEmpty(str2)) {
            return;
        }
        int i = AnonymousClass4.$SwitchMap$com$bytedance$bdinstall$Level[aVar.ordinal()];
        if (i == 1) {
            sL0OnlyParams.put(str, str2);
        } else {
            if (i != 2) {
                return;
            }
            sCustomParam.put(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ss.android.common.applog.NetUtil$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$bytedance$bdinstall$Level;

        static {
            int[] iArr = new int[com.bytedance.bdinstall.a.values().length];
            $SwitchMap$com$bytedance$bdinstall$Level = iArr;
            try {
                iArr[com.bytedance.bdinstall.a.L0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$bytedance$bdinstall$Level[com.bytedance.bdinstall.a.L1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static boolean isBadId(String str) {
        if (o.isEmpty(str) || str.equalsIgnoreCase("unknown") || str.equalsIgnoreCase("None")) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != '0') {
                return false;
            }
        }
        return true;
    }

    public static void setAliYunHanlder(IAliYunHandler iAliYunHandler) {
        sAliYunHandler = iAliYunHandler;
    }

    public static String getAliyunUuid() {
        IAliYunHandler iAliYunHandler = sAliYunHandler;
        if (iAliYunHandler != null) {
            return iAliYunHandler.getCloudUUID();
        }
        return null;
    }

    public static String sendEncryptLog(String str, byte[] bArr, Context context, boolean z, String[] strArr, String str2, Map<String, String> map, final boolean z2, boolean z3) {
        if (o.isEmpty(str)) {
            return null;
        }
        if (bArr == null || bArr.length <= 0) {
            AppLogMonitor.recordPack(str2, c.EnumC0066c.f_to_bytes_null);
            return null;
        }
        byte[] compressAndEncryptData = compressAndEncryptData(context, bArr, str2);
        if (compressAndEncryptData != null) {
            String str3 = str + "&" + KEY_TT_DATA + "=a";
            if (z) {
                str3 = str3 + "&config_retry=b";
            }
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/octet-stream;tt-data=a");
            if (map != null) {
                hashMap.putAll(map);
            }
            if (!z3) {
                try {
                    Pair buildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new com.ss.android.ugc.quota.a() { // from class: com.ss.android.common.applog.NetUtil.2
                        public int triggerType() {
                            return 0;
                        }

                        public boolean markAsNewUser() {
                            return z2;
                        }
                    });
                    if (buildBDNetworkTag != null) {
                        hashMap.put(buildBDNetworkTag.first, buildBDNetworkTag.second);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            if (com.ss.android.deviceregister.core.cache.internal.c.isValidKeyIv(strArr)) {
                byte[] postDataStream = k.getDefault().postDataStream(str3, compressAndEncryptData, hashMap, null);
                if (postDataStream == null) {
                    throw new RuntimeException("get encrypted resp failed");
                }
                byte[] decryptAesCbc = com.ss.android.deviceregister.core.cache.internal.c.decryptAesCbc(postDataStream, strArr[0], strArr[1]);
                if (decryptAesCbc == null) {
                    return new String(postDataStream);
                }
                return new String(com.ss.android.deviceregister.core.cache.internal.c.gzipUncompress(decryptAesCbc));
            }
            return k.getDefault().post(str3, compressAndEncryptData, hashMap, (k.a) null);
        }
        throw new RuntimeException("encrypt failed");
    }

    public static byte[] compressAndEncryptData(Context context, byte[] bArr, String str) {
        byte[] bArr2 = null;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (context != null) {
                addFailedCount(context);
                if (sEncryptFaildCount < 3) {
                    bArr2 = com.bytedance.frameworks.core.encrypt.c.encrypt(byteArray, byteArray.length);
                    minusFailedCount(context);
                    if (bArr2 == null) {
                        AppLogMonitor.recordPack(str, c.EnumC0066c.f_to_bytes_encrypt);
                    }
                }
            } else {
                bArr2 = com.bytedance.frameworks.core.encrypt.c.encrypt(byteArray, byteArray.length);
                if (bArr2 == null) {
                    AppLogMonitor.recordPack(str, c.EnumC0066c.f_to_bytes_encrypt);
                }
            }
            return bArr2;
        } catch (Throwable th) {
            try {
                AppLogMonitor.recordPack(str, c.EnumC0066c.f_to_bytes_compress);
                com.ss.android.common.util.b.e("compress with gzip exception: ", th);
                return null;
            } finally {
                gZIPOutputStream.close();
            }
        }
    }

    private static void addFailedCount(Context context) {
        if (sIsReadConfigFromSP || context == null) {
            return;
        }
        synchronized (mLock) {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences(APP_LOG_ENCRYPT_COUNT, 0);
                sEncryptFaildCount = sharedPreferences.getInt(APP_LOG_ENCRYPT_FAILD_COUNT, 0);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt(APP_LOG_ENCRYPT_FAILD_COUNT, sEncryptFaildCount + 1);
                edit.apply();
                sIsReadConfigFromSP = true;
            } catch (Throwable unused) {
            }
        }
    }

    private static void minusFailedCount(Context context) {
        if (sIsWriteConfigSP || context == null) {
            return;
        }
        synchronized (mLock) {
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences(APP_LOG_ENCRYPT_COUNT, 0).edit();
                if (sEncryptFaildCount > 2) {
                    sEncryptFaildCount -= 2;
                } else {
                    sEncryptFaildCount = 0;
                }
                edit.putInt(APP_LOG_ENCRYPT_FAILD_COUNT, sEncryptFaildCount);
                edit.apply();
                sIsWriteConfigSP = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static void setEncryptSPName(String str) {
        if (o.isEmpty(str)) {
            return;
        }
        APP_LOG_ENCRYPT_COUNT = str;
    }

    public static String filterQuery(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri parse = Uri.parse(str);
        HashMap hashMap = new HashMap(strArr.length);
        for (String str2 : strArr) {
            String queryParameter = parse.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                hashMap.put(str2, queryParameter);
            }
        }
        Uri.Builder buildUpon = parse.buildUpon();
        buildUpon.clearQuery();
        for (String str3 : hashMap.keySet()) {
            buildUpon.appendQueryParameter(str3, (String) hashMap.get(str3));
        }
        return buildUpon.build().toString();
    }

    public static String encryptUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri.Builder buildUpon = Uri.parse(filterQuery(str, KEYS_PLAINTEXT)).buildUpon();
        try {
            buildUpon.appendQueryParameter("tt_info", new String(Base64.encode(compressAndEncryptData(null, Uri.parse(str).getQuery().getBytes("UTF-8"), null), 8)));
            return buildUpon.build().toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public static String sendRawLog(String str, byte[] bArr, boolean z, String str2, boolean z2, Map<String, String> map, final boolean z3, boolean z4) {
        HashMap hashMap = new HashMap();
        if (z) {
            try {
                bArr = k.compressWithgzip(bArr);
                hashMap.put("Content-Encoding", "gzip");
            } catch (Exception e) {
                throw new d(0, e.getMessage());
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("Content-Type", str2);
        }
        if (map != null) {
            hashMap.putAll(map);
        }
        if (!z4) {
            try {
                Pair buildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new com.ss.android.ugc.quota.a() { // from class: com.ss.android.common.applog.NetUtil.3
                    public int triggerType() {
                        return 0;
                    }

                    public boolean markAsNewUser() {
                        return z3;
                    }
                });
                if (buildBDNetworkTag != null) {
                    hashMap.put(buildBDNetworkTag.first, buildBDNetworkTag.second);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        k.a aVar = new k.a();
        aVar.addCommonParams = z2;
        return k.getDefault().post(str, bArr, hashMap, aVar);
    }

    private static void appendCommonParam(Map<String, String> map) {
        map.put("os", com.ss.android.deviceregister.utils.e.isHarmonyUI() ? "harmony" : Constants.PLATFORM);
        try {
            if (com.ss.android.deviceregister.utils.e.isHarmonyUI()) {
                map.put("sub_os_api", String.valueOf(h.get("hw_sc.build.os.apiversion")));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
