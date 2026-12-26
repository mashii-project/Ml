package com.bytedance.crash.util;

import android.app.Activity;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.bytedance.crash.NpthBus;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DumpUtils.java */
/* loaded from: classes.dex */
public class i {
    public static void doAllNativeDumps() {
        File externalFilePath = u.getExternalFilePath(NpthBus.getApplicationContext());
        externalFilePath.mkdirs();
        doAllNativeDumps(externalFilePath);
    }

    public static void doAllNativeDumps(File file) {
        try {
            File file2 = new File(file, u.NATIVE_CRASH_MAPS_FILE);
            String absolutePath = !file2.exists() ? file2.getAbsolutePath() : null;
            File file3 = new File(file, "smaps.txt");
            String absolutePath2 = !file3.exists() ? file3.getAbsolutePath() : null;
            File file4 = new File(file, u.NATIVE_CRASH_MEMINFO_FILE);
            String absolutePath3 = !file4.exists() ? file4.getAbsolutePath() : null;
            File file5 = new File(file, u.NATIVE_CRASH_FDS_FILE);
            String absolutePath4 = !file5.exists() ? file5.getAbsolutePath() : null;
            File file6 = new File(file, u.NATIVE_CRASH_THREADS_FILE);
            String absolutePath5 = file6.exists() ? null : file6.getAbsolutePath();
            dumpLogcat(new File(file, u.CRASH_LOGCAT_FILE), new File(file, u.CRASH_LOGERR_FILE), false);
            NativeTools.get().dumpAllCrashInfo(absolutePath4, absolutePath, absolutePath2, absolutePath5, absolutePath3);
            b(file);
            a(file);
            dumpGfxInfo(file);
            dumpViewTree(file);
        } catch (Throwable unused) {
        }
    }

    public static File dumpLogcat(File file, File file2, boolean z) {
        if (file.exists() && file.length() > 0) {
            return file;
        }
        file.getParentFile().mkdirs();
        com.bytedance.crash.runtime.j.dumpLogcat(file.getAbsolutePath(), file2.getAbsolutePath(), z);
        return file;
    }

    private static void a(File file) {
        File file2 = new File(file, u.NATIVE_CRASH_MALLOC_INFO_FILE);
        if (file2.exists()) {
            return;
        }
        file2.getParentFile().mkdirs();
        NativeTools.get().dumpMallocInfo(file2.getAbsolutePath());
    }

    private static void b(File file) {
        File file2 = new File(file, "pthreads.txt");
        if (file2.exists()) {
            return;
        }
        File file3 = new File(file, "rountines.txt");
        file2.getParentFile().mkdirs();
        NativeTools.get().dumpPthreadList(file2.getAbsolutePath(), file3.getAbsolutePath());
    }

    public static void c(File file) {
        Map<String, String> a2 = NativeTools.a();
        if (a2 != null) {
            File file2 = new File(file, "custom_lib_uuid.txt");
            if (file2.exists()) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray();
                for (String str : a2.keySet()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, a2.get(str));
                    jSONArray.put(jSONObject);
                }
                m.writeFile(file2, jSONArray.toString(), false);
            } catch (Exception unused) {
            }
        }
    }

    public static void dumpViewTree(File file) {
        File file2 = new File(file, u.VIEW_TREE_FILE);
        if (file2.exists()) {
            return;
        }
        try {
            m.writeFile(file2, getViewTree(), false);
        } catch (Throwable unused) {
        }
    }

    public static void dumpGfxInfo(File file) {
        FileOutputStream fileOutputStream = null;
        try {
            Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
            Object invoke = cls.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            Method declaredMethod = cls.getDeclaredMethod("dumpGfxInfo", FileDescriptor.class, String[].class);
            declaredMethod.setAccessible(true);
            FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file, "gfxinfo.txt"));
            try {
                declaredMethod.invoke(invoke, fileOutputStream2.getFD(), new String[0]);
                p.close(fileOutputStream2);
            } catch (Throwable unused) {
                fileOutputStream = fileOutputStream2;
                p.close(fileOutputStream);
            }
        } catch (Throwable unused2) {
        }
    }

    public static File dumpAnrTrace(File file) {
        File file2 = new File(file, "anr_trace.txt");
        if (file2.exists() || !com.bytedance.crash.runtime.b.enableAnrWithSystemTracesTxt()) {
            return file2;
        }
        File file3 = new File(com.bytedance.crash.anr.a.ANR_TRACES_FILE);
        if (!file3.exists()) {
            return file2;
        }
        m.copy(file3, file2, 1048576);
        return file2;
    }

    public static JSONArray getViewTree() {
        Window window;
        View peekDecorView;
        JSONArray jSONArray = new JSONArray();
        ArrayList<WeakReference<Activity>> allActivities = com.bytedance.crash.runtime.assembly.a.getInstance().getAllActivities();
        if (allActivities == null || allActivities.size() <= 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator<WeakReference<Activity>> it = allActivities.iterator();
        while (it.hasNext()) {
            Activity activity = it.next().get();
            if (activity != null && (window = activity.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                JSONObject jSONObject = new JSONObject();
                linkedList.add(new Pair(peekDecorView, jSONObject));
                jSONArray.put(jSONObject);
            }
        }
        while (!linkedList.isEmpty()) {
            Pair pair = (Pair) linkedList.pop();
            View view = (View) pair.first;
            JSONObject jSONObject2 = (JSONObject) pair.second;
            q.jsonPutWithCatch(jSONObject2, "cls", String.valueOf(view.getClass()));
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                JSONArray jSONArray2 = new JSONArray();
                q.jsonPutWithCatch(jSONObject2, "children", jSONArray2);
                for (int i = 0; i < childCount; i++) {
                    try {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt != null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONArray2.put(jSONObject3);
                            linkedList.push(new Pair(childAt, jSONObject3));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return jSONArray;
    }
}
