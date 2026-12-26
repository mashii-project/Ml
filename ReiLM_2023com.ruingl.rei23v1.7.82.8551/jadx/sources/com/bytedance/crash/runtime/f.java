package com.bytedance.crash.runtime;

import android.text.TextUtils;
import com.bytedance.crash.CrashInfoCallback;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.NpthCore;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONArray;

/* compiled from: CrashInfoCombine.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static final int f2053a = 1048576;

    public static void onCrash(File file, CrashType crashType) {
        if (b.disableCrashWithCustomFiles()) {
            return;
        }
        try {
            File file2 = crashType == CrashType.ANR ? null : new File(file, com.bytedance.crash.util.u.CRASH_EXTERNAL_FILES);
            if (file2 == null || !file2.exists()) {
                Iterator<CrashInfoCallback> it = NpthCore.getCallCenter().getCrashInfoCallback(crashType).iterator();
                while (it.hasNext()) {
                    File[] crashFileList = it.next().crashFileList(crashType);
                    if (crashFileList != null) {
                        for (File file3 : crashFileList) {
                            if (crashType == CrashType.ANR) {
                                File file4 = new File(file, file3.getName());
                                if (!file4.exists() && file3.length() < b.getCrashFileSizeLimit(1048576)) {
                                    com.bytedance.crash.util.m.copy(file3, file4);
                                }
                            } else {
                                com.bytedance.crash.util.m.writeFile(file2, file3.getAbsolutePath() + "\n", true);
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void onUpload(File file) {
        File file2 = new File(file, com.bytedance.crash.util.u.CRASH_EXTERNAL_FILES);
        if (file2.exists()) {
            try {
                JSONArray readFileArray = com.bytedance.crash.util.m.readFileArray(file2.getAbsolutePath());
                if (readFileArray == null) {
                    return;
                }
                for (int i = 0; i < readFileArray.length(); i++) {
                    String optString = readFileArray.optString(i);
                    if (!TextUtils.isEmpty(optString)) {
                        File file3 = new File(optString);
                        if (file3.exists()) {
                            File file4 = new File(file, file3.getName());
                            if (!file4.exists() && file3.length() < b.getCrashFileSizeLimit(1048576)) {
                                com.bytedance.crash.util.m.copy(file3, file4);
                            }
                        }
                    }
                }
            } catch (IOException unused) {
            }
        }
    }
}
