package com.bytedance.crash.util;

import com.bytedance.crash.NpthBus;
import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

/* compiled from: MapsMonitor.java */
/* loaded from: classes.dex */
public class w {
    public static void start() {
        if (b.isMainProcess(NpthBus.getApplicationContext())) {
            com.bytedance.crash.runtime.n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.util.w.1
                @Override // java.lang.Runnable
                public void run() {
                    w.sendMapsInfo();
                    com.bytedance.crash.runtime.n.getDefaultHandler().postDelayed(this, com.bytedance.crash.runtime.b.getMapsCollectInterval(600) * 1000);
                }
            });
        }
    }

    public static void sendMapsInfo() {
        File tmpFileDir = u.getTmpFileDir(NpthBus.getApplicationContext());
        if (!tmpFileDir.exists()) {
            tmpFileDir.mkdirs();
        }
        String absolutePath = tmpFileDir.getAbsolutePath();
        File file = new File(absolutePath, "map_size.txt");
        File file2 = new File(absolutePath, u.NATIVE_CRASH_MAPS_FILE);
        File file3 = new File(absolutePath, "pthreads.txt");
        File file4 = new File(absolutePath, "routine.txt");
        File file5 = new File(absolutePath, u.NATIVE_CRASH_THREADS_FILE);
        NativeTools.get().dumpMaps(file2.getAbsolutePath(), false);
        NativeTools.get().dumpPthreadList(file3.getAbsolutePath(), file4.getAbsolutePath());
        NativeTools.get().dumpAllThread(file5.getAbsolutePath(), false);
        if (NativeTools.get().getMapSize(absolutePath) == 0) {
            return;
        }
        com.bytedance.apm.maps.a.addMapInfo(getMapsSize(absolutePath));
        try {
            m.deleteFile(file2);
            m.deleteFile(file3);
            m.deleteFile(file4);
            m.deleteFile(file5);
            m.deleteFile(file);
        } catch (Throwable unused) {
        }
    }

    public static Properties getMapsSize(String str) {
        String str2 = str + "/map_size.txt";
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(str2));
            return properties;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
