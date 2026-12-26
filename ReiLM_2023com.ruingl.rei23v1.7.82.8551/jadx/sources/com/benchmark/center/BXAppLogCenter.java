package com.benchmark.center;

import com.benchmark.BTCHServiceManager;
import com.benchmark.tools.BTCListener;
import com.benchmark.tools.BXLogUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class BXAppLogCenter {
    public static final String BYTEBENCH_COLLECTION_INIT = "bytebench_collection_init_v2";
    public static final String BYTEBENCH_COLLECTION_REPORT_ALL_TASKS = "bytebench_task";
    public static final String BYTEBENCH_COLLECTION_REPORT_TASK = "bytebench_collection_report_task";
    public static final String BYTEBENCH_COLLRCTION_LOAD_TASK = "bytebench_collection_load_task_v2";
    public static final String BYTEBENCH_INIT = "bytebench_init";
    public static final String BYTEBENCH_STRATEGY_CLASS_OBTAIN = "bytebench_strategy_class_obtain_v2";
    public static final String BYTEBENCH_STRATEGY_GETOPERATION_COSTTIME = "bytebench_strategy_get_operation_cost_time";
    public static final String BYTEBENCH_STRATEGY_GETOPERATION_RESULT = "bytebench_strategy_get_operation_result";
    public static final String BYTEBENCH_STRATEGY_INIT = "bytebench_strategy_init_v2";
    private static final String TAG = "ByteBench AppLogCenter";
    private static BTCListener.BTCAppLogListener mListener;

    public static synchronized void setListener(BTCListener.BTCAppLogListener bTCAppLogListener) {
        synchronized (BXAppLogCenter.class) {
            mListener = bTCAppLogListener;
        }
    }

    public static void onEvent(String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            BXLogUtils.d(TAG, str + ": " + jSONObject.toString());
        } else {
            BXLogUtils.w(TAG, str + ": param is null");
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("sdk_version", "4.8.0-moonton_2");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        BTCListener.BTCAppLogListener bTCAppLogListener = mListener;
        if (bTCAppLogListener != null) {
            bTCAppLogListener.onEvent(str, jSONObject);
        } else {
            BTCHServiceManager.onEventReport(str, jSONObject);
        }
    }

    public static void onEventJsonString(String str, String str2) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str2);
        } catch (JSONException e) {
            e.printStackTrace();
            jSONObject = null;
        }
        BXLogUtils.d("ByteBench AppLogCenternot json", str2);
        onEvent(str, jSONObject);
    }
}
