package com.ruingl.rei23.setup;

import java.util.Locale;

/* loaded from: classes4.dex */
public final class SetupConfig {
    public static final String BASE_URL = "https://github.com/ruingl/cdn/releases/download/reilm23-resources-v1/";
    public static final String KEY_MOBILE_OK = "mobile_data_ok";
    public static final String MARKER_CONTENT = "reilm23-resources-v1|1.7.84.855.3\n";
    public static final String MARKER_FILE = ".reilm23_res_v1";
    public static final long MIN_FREE_BYTES = 7100000000L;
    public static final String NEXT_ACTIVITY = "com.moba.unityplugin.MobaGameMainActivityWithExtractor";
    public static final Part[] PARTS = {new Part(1, "reilm23-resources.tar.gz.001", 1048576000, "a9712260906ec9cd72a0a8057527c0066b85596f4f1ac7cef533c51e99db3b54"), new Part(2, "reilm23-resources.tar.gz.002", 1048576000, "e400e8fb5e9876c579b7afaa054d53751e217cfec90e2894c76e2fa3c528968e"), new Part(3, "reilm23-resources.tar.gz.003", 1048576000, "faa49f3659a5bd7286de3bcae62a67b69071c335b5345ae1d210b08b1a386f3d"), new Part(4, "reilm23-resources.tar.gz.004", 1048576000, "a24e299dec49ceb9533523b8d358c5bd2ecb6ff6fc917f242dd65055014d236c"), new Part(5, "reilm23-resources.tar.gz.005", 1048576000, "455056a6b38a49dc5401768aa277eedcd1170f706254d3d6cf3f02578e0d95d9"), new Part(6, "reilm23-resources.tar.gz.006", 266434560, "96438e92e9adc00962cabe91d0cf01a293b6a9410f43ee4efc13fb228ffc0bd6")};
    public static final String PREFS_NAME = "reilm23_setup";
    public static final String TMP_DIR_NAME = ".reilm23_tmp";
    public static final long TOTAL_COMPRESSED_BYTES = 5509314560L;
    public static final long TOTAL_EXTRACTED_ESTIMATE = 5801500000L;

    /* loaded from: classes4.dex */
    public static final class Part {
        public final long expectedBytes;
        public final String fileName;
        public final int index;
        public final String sha256;
        public final String url;

        public Part(int i, String str, long j, String str2) {
            this.index = i;
            this.fileName = str;
            this.url = SetupConfig.BASE_URL + str;
            this.expectedBytes = j;
            this.sha256 = str2;
        }
    }

    public static String formatBytes(long j) {
        if (j < 0) {
            j = 0;
        }
        double d = j;
        if (d >= 1.073741824E9d) {
            Locale locale = Locale.US;
            Double.isNaN(d);
            return String.format(locale, "%.2f GB", Double.valueOf(d / 1.073741824E9d));
        }
        if (d >= 1048576.0d) {
            Locale locale2 = Locale.US;
            Double.isNaN(d);
            return String.format(locale2, "%.1f MB", Double.valueOf(d / 1048576.0d));
        }
        if (d >= 1024.0d) {
            Locale locale3 = Locale.US;
            Double.isNaN(d);
            return String.format(locale3, "%.0f KB", Double.valueOf(d / 1024.0d));
        }
        return j + " B";
    }

    private SetupConfig() {
    }
}
