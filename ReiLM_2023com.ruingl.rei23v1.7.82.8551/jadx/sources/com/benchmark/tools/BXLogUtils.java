package com.benchmark.tools;

import android.util.Log;

/* loaded from: classes.dex */
public class BXLogUtils {
    private static String AUTO_TEST_MONITOR = "monitorInfo";
    private static byte DEBUG_LEVEL = 3;
    public static final byte DEBUG_LEVEL_D = 15;
    public static final byte DEBUG_LEVEL_E = 1;
    public static final byte DEBUG_LEVEL_I = 7;
    public static final byte DEBUG_LEVEL_N = 0;
    public static final byte DEBUG_LEVEL_V = 31;
    public static final byte DEBUG_LEVEL_W = 3;
    private static byte LOGD = 8;
    private static byte LOGE = 1;
    private static byte LOGI = 4;
    private static byte LOGV = 16;
    private static byte LOGW = 2;
    public static boolean mEnableLogcat = true;
    private static LogClient mLogOutput = null;
    private static String strProjectName = "Bench-";

    /* loaded from: classes.dex */
    public interface LogClient {
        void Log(byte b2, String str);
    }

    public static int getAndroidLogLevel(byte b2) {
        if (b2 == 1) {
            return 6;
        }
        if (b2 == 3) {
            return 5;
        }
        if (b2 == 7) {
            return 4;
        }
        if (b2 != 15) {
            return b2 != 31 ? 0 : 2;
        }
        return 3;
    }

    public static byte getLogLevel(int i) {
        if (i == 2) {
            return (byte) 31;
        }
        if (i == 3) {
            return (byte) 15;
        }
        if (i == 4) {
            return (byte) 7;
        }
        if (i != 5) {
            return i != 6 ? (byte) 0 : (byte) 1;
        }
        return (byte) 3;
    }

    public static void setUp(String str, byte b2) {
        if (str != null && str.length() > 0) {
            strProjectName = str + "-";
        }
        DEBUG_LEVEL = b2;
    }

    public static void setUp(String str, int i) {
        setUp(str, getLogLevel(i));
    }

    public static void setUp(String str, int i, LogClient logClient, boolean z) {
        setUp(str, i);
        mLogOutput = logClient;
        mEnableLogcat = z;
    }

    public static void logMonitorInfo(String str, Object obj) {
        if ((LOGD & DEBUG_LEVEL) == 0 || !mEnableLogcat) {
            return;
        }
        Log.d(AUTO_TEST_MONITOR, str + " = " + obj.toString());
    }

    public static void i(String str, String str2) {
        if ((LOGI & DEBUG_LEVEL) != 0) {
            String str3 = strProjectName + str;
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.i(str3, str2);
                }
            } else {
                logClient.Log(LOGI, str3 + str2);
            }
        }
    }

    public static void d(String str, String str2) {
        if ((LOGD & DEBUG_LEVEL) != 0) {
            String str3 = strProjectName + str;
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.d(str3, str2);
                }
            } else {
                logClient.Log(LOGD, str3 + str2);
            }
        }
    }

    public static void w(String str, String str2) {
        if ((LOGW & DEBUG_LEVEL) != 0) {
            String str3 = strProjectName + str;
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.w(str3, str2);
                }
            } else {
                logClient.Log(LOGW, str3 + str2);
            }
        }
    }

    public static void w(String str, String str2, Throwable th) {
        if ((LOGW & DEBUG_LEVEL) != 0) {
            String str3 = strProjectName + str;
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.w(str3, str2, th);
                    return;
                }
                return;
            }
            logClient.Log(LOGW, str3 + str2 + th.getMessage() + "stack: " + Log.getStackTraceString(th));
        }
    }

    public static void e(String str, String str2) {
        if ((LOGE & DEBUG_LEVEL) != 0) {
            String str3 = strProjectName + str;
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.e(str3, str2);
                }
            } else {
                logClient.Log(LOGE, str3 + str2);
            }
        }
    }

    public static void v(String str, String str2) {
        if ((LOGV & DEBUG_LEVEL) != 0) {
            String str3 = strProjectName + str;
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.v(str3, str2);
                }
            } else {
                logClient.Log(LOGV, str3 + str2);
            }
        }
    }

    public static void log(byte b2, String str, String str2) {
        if ((b2 & DEBUG_LEVEL) != 0) {
            String str3 = strProjectName + str;
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.v(str3, str2);
                }
            } else {
                logClient.Log(LOGV, str3 + str2);
            }
        }
    }

    public static void v(Class<?> cls, String str) {
        if ((LOGV & DEBUG_LEVEL) != 0) {
            String str2 = strProjectName + cls.getSimpleName();
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.v(str2, str);
                }
            } else {
                logClient.Log(LOGV, str2 + str);
            }
        }
    }

    public static void d(Class<?> cls, String str) {
        if ((LOGD & DEBUG_LEVEL) != 0) {
            String str2 = strProjectName + cls.getSimpleName();
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.d(str2, str);
                }
            } else {
                logClient.Log(LOGD, str2 + str);
            }
        }
    }

    public static void w(Class<?> cls, String str) {
        if ((LOGW & DEBUG_LEVEL) != 0) {
            String str2 = strProjectName + cls.getSimpleName();
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.w(str2, str);
                }
            } else {
                logClient.Log(LOGW, str2 + str);
            }
        }
    }

    public static void w(Class<?> cls, String str, Throwable th) {
        if ((LOGW & DEBUG_LEVEL) != 0) {
            String str2 = strProjectName + cls.getSimpleName();
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.w(str2, str, th);
                    return;
                }
                return;
            }
            logClient.Log(LOGW, str2 + str + th.getMessage() + "stack: " + Log.getStackTraceString(th));
        }
    }

    public static void e(Class<?> cls, String str) {
        if ((LOGE & DEBUG_LEVEL) != 0) {
            String str2 = strProjectName + cls.getSimpleName();
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.e(str2, str);
                }
            } else {
                logClient.Log(LOGE, str2 + str);
            }
        }
    }

    public static void log(byte b2, Class<?> cls, String str) {
        if ((b2 & DEBUG_LEVEL) != 0) {
            String str2 = strProjectName + cls.getSimpleName();
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.e(str2, str);
                }
            } else {
                logClient.Log(LOGE, str2 + str);
            }
        }
    }

    public static void e(String str, String str2, Throwable th) {
        byte b2 = LOGE;
        if ((DEBUG_LEVEL & b2) != 0) {
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.e(str, str2, th);
                    return;
                }
                return;
            }
            logClient.Log(b2, str + str2 + th.getMessage() + "stack: " + Log.getStackTraceString(th));
        }
    }

    public static void e(Class<?> cls, String str, Throwable th) {
        if ((LOGE & DEBUG_LEVEL) != 0) {
            String str2 = strProjectName + cls.getSimpleName();
            LogClient logClient = mLogOutput;
            if (logClient == null) {
                if (mEnableLogcat) {
                    Log.e(str2, str, th);
                    return;
                }
                return;
            }
            logClient.Log(LOGE, str2 + str + th.getMessage() + "stack: " + Log.getStackTraceString(th));
        }
    }

    public static String getStackTraceString() {
        return Log.getStackTraceString(new Throwable());
    }
}
