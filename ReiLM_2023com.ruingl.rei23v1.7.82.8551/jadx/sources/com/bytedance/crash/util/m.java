package com.bytedance.crash.util;

import android.text.TextUtils;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.entity.Header;
import com.bytedance.librarian.c;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FileUtils.java */
/* loaded from: classes.dex */
public class m {
    private m() {
    }

    /* compiled from: FileUtils.java */
    /* loaded from: classes.dex */
    public static class a implements FilenameFilter {

        /* renamed from: a, reason: collision with root package name */
        private String f2247a;

        public a(String str) {
            this.f2247a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return !str.equals(this.f2247a);
        }
    }

    public static void writeFile(File file, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        file.getParentFile().mkdirs();
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file, z);
            try {
                fileOutputStream2.write(str.getBytes());
                fileOutputStream2.flush();
                p.close(fileOutputStream2);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                p.close(fileOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void a(File file, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        file.getParentFile().mkdirs();
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file, z);
            try {
                fileOutputStream2.write(str.getBytes());
                fileOutputStream2.flush();
                p.close(fileOutputStream2);
            } catch (Throwable unused) {
                fileOutputStream = fileOutputStream2;
                p.close(fileOutputStream);
            }
        } catch (Throwable unused2) {
        }
    }

    public static void b(File file) {
        FileOutputStream fileOutputStream;
        file.getParentFile().mkdirs();
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file, false);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write("".getBytes());
            fileOutputStream.flush();
            p.close(fileOutputStream);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            p.close(fileOutputStream2);
            throw th;
        }
    }

    public static void writeFile(File file, JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return;
        }
        file.getParentFile().mkdirs();
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file, z));
            try {
                r.writeTo(jSONObject, bufferedWriter2);
                p.close(bufferedWriter2);
            } catch (Throwable unused) {
                bufferedWriter = bufferedWriter2;
                p.close(bufferedWriter);
            }
        } catch (Throwable unused2) {
        }
    }

    public static void writeFile(File file, JSONArray jSONArray, boolean z) {
        if (jSONArray == null) {
            return;
        }
        file.getParentFile().mkdirs();
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file, z));
            try {
                r.writeTo(jSONArray, bufferedWriter2);
                p.close(bufferedWriter2);
            } catch (Throwable unused) {
                bufferedWriter = bufferedWriter2;
                p.close(bufferedWriter);
            }
        } catch (Throwable unused2) {
        }
    }

    public static boolean deleteFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return deleteFile(new File(str));
    }

    public static boolean deleteFile(File file) {
        boolean deleteFile;
        boolean z = true;
        if (!file.exists()) {
            return true;
        }
        if (!file.canWrite()) {
            return false;
        }
        if (file.isFile()) {
            return file.delete();
        }
        if (!file.isDirectory()) {
            return true;
        }
        File[] listFiles = file.listFiles();
        for (int i = 0; listFiles != null && i < listFiles.length; i++) {
            if (listFiles[i].isFile()) {
                if (listFiles[i].canWrite()) {
                    deleteFile = listFiles[i].delete();
                } else {
                    z = false;
                }
            } else {
                deleteFile = deleteFile(listFiles[i]);
            }
            z &= deleteFile;
        }
        return z & file.delete();
    }

    public static void c(File file) {
        File[] listFiles;
        if (!file.exists() || (listFiles = file.listFiles()) == null || listFiles.length == 0) {
            return;
        }
        for (File file2 : listFiles) {
            try {
                deleteFile(file2);
            } catch (Throwable unused) {
            }
        }
    }

    public static String readFile(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return readFile(new File(str), str2);
    }

    public static String readFile(File file, String str) {
        return readFile(file, str, -1L);
    }

    public static String readFile(File file, String str, long j) {
        if (file == null || !file.exists()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            if (j > 0) {
                try {
                    bufferedReader2.skip(j);
                    bufferedReader2.readLine();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    p.close(bufferedReader);
                    throw th;
                }
            }
            while (true) {
                String readLine = bufferedReader2.readLine();
                if (readLine != null) {
                    if (sb.length() != 0 && str != null) {
                        sb.append(str);
                    }
                    sb.append(readLine);
                } else {
                    p.close(bufferedReader2);
                    return sb.toString();
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static JSONArray readFileArray(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return readFileArray(new File(str), -1L);
    }

    public static JSONArray readFileArray(File file) {
        return readFileArray(file, -1L);
    }

    public static JSONArray readFileArray(File file, long j) {
        JSONArray jSONArray = new JSONArray();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            if (j > 0) {
                try {
                    bufferedReader2.skip(j);
                    bufferedReader2.readLine();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    p.close(bufferedReader);
                    throw th;
                }
            }
            while (true) {
                String readLine = bufferedReader2.readLine();
                if (readLine != null) {
                    jSONArray.put(readLine);
                } else {
                    p.close(bufferedReader2);
                    return jSONArray;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean isEmpty(File file) {
        String[] list = file.list();
        return list == null || list.length == 0;
    }

    public static boolean isEmpty(JSONArray jSONArray) {
        return jSONArray == null || jSONArray.length() == 0;
    }

    public static String readFile(String str) {
        return readFile(str, "\n");
    }

    public static String tryReadFile(File file) {
        try {
            return readFile(file);
        } catch (IOException unused) {
            return null;
        }
    }

    public static String readFile(File file) {
        return readFile(file, "\n");
    }

    public static String readFile(File file, long j) {
        return readFile(file, "\n", j);
    }

    public static JSONArray toJsonArray(String str, String str2) {
        JSONArray jSONArray = new JSONArray();
        if (str != null && str2 != null) {
            for (String str3 : str.split(str2)) {
                jSONArray.put(str3);
            }
        }
        return jSONArray;
    }

    public static com.bytedance.crash.entity.g readCrashFile(String str) {
        try {
            String readFile = readFile(str);
            if (readFile == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(readFile);
            com.bytedance.crash.entity.g gVar = new com.bytedance.crash.entity.g();
            gVar.setUploadUrl(jSONObject.optString("url"));
            gVar.setUploadBody(jSONObject.optJSONObject(TtmlNode.TAG_BODY));
            gVar.setDumpFilePath(jSONObject.optString("dump_file"));
            gVar.setEncrypt(jSONObject.optBoolean("encrypt", false));
            return gVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static com.bytedance.crash.entity.b a(File file) {
        com.bytedance.crash.entity.b a2 = a(new File(file, u.CRASH_LOG_EVENT_STACK), file.getName().contains("oom"));
        repackStepFileInner(a2, file);
        JSONObject optJSONObject = a2.getJson().optJSONObject("header");
        com.bytedance.crash.entity.b createBodyNextStart = Header.createBodyNextStart(a2.getJson().optString("process_name"), NpthBus.getApplicationContext(), a2.getJson().optLong("app_start_time", 0L), a2.getJson().optLong("crash_time", 0L));
        if (optJSONObject == null) {
            a2.setHeader(createBodyNextStart.getHeader().getHeaderJson());
        } else {
            q.assignIfNoExist(optJSONObject, createBodyNextStart.getHeader().getHeaderJson());
        }
        q.assignIfNoExist(a2.getDataJson(), createBodyNextStart.getDataJson());
        return a2;
    }

    public static boolean repackStepFile(com.bytedance.crash.entity.b bVar, File file) {
        return repackStepFileInner(bVar, file) != -1;
    }

    public static int repackStepFileInner(com.bytedance.crash.entity.b bVar, File file) {
        int i = -1;
        for (int i2 = 0; i2 < com.bytedance.crash.java.d.priorCount(); i2++) {
            File nativeCrashSubfile = u.getNativeCrashSubfile(file, c.a.DOT + i2);
            if (nativeCrashSubfile.exists()) {
                try {
                    bVar.expandCustom(new JSONObject(readFile(nativeCrashSubfile.getAbsolutePath())));
                    bVar.put(com.bytedance.crash.entity.b.SUCCESS_STEP, Integer.valueOf(i2));
                    i = i2;
                } catch (Throwable unused) {
                }
            }
        }
        bVar.addFilter(com.bytedance.crash.entity.b.SUCCESS_STEP, String.valueOf(i));
        return i;
    }

    public static com.bytedance.crash.entity.g repackJavaCrashFile(File file, CrashType crashType) {
        String javaUploadUrl;
        com.bytedance.crash.entity.b a2 = a(file);
        String name = file.getName();
        String substring = name.substring(name.lastIndexOf(95) + 1);
        JSONObject optJSONObject = a2.getJson().optJSONObject("header");
        if (optJSONObject.optString(Header.KEY_UNIQUE_KEY, null) == null) {
            try {
                optJSONObject.put(Header.KEY_UNIQUE_KEY, "android_" + NpthBus.getSettingManager().getDeviceId() + "_" + substring + "_" + CrashType.LAUNCH);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        com.bytedance.crash.entity.g gVar = new com.bytedance.crash.entity.g();
        if (crashType == CrashType.LAUNCH) {
            javaUploadUrl = com.bytedance.crash.upload.g.getLaunchUploadUrl();
        } else {
            javaUploadUrl = com.bytedance.crash.upload.g.getJavaUploadUrl();
        }
        gVar.setUploadUrl(com.bytedance.crash.upload.g.getCommonParamsUrl(javaUploadUrl, optJSONObject));
        gVar.setUploadBody(a2.getJson());
        gVar.setEncrypt(com.bytedance.crash.upload.g.isCrashEncrypt());
        return gVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0021, code lost:
    
        if (r18 != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0117, code lost:
    
        if (r18 != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x011a, code lost:
    
        r3 = com.bytedance.crash.util.ae.NO_STACK;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x011b, code lost:
    
        r0 = null;
        r5 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static com.bytedance.crash.entity.b a(File file, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        com.bytedance.crash.entity.b bVar = new com.bytedance.crash.entity.b();
        boolean exists = file.exists();
        String str5 = ae.NO_STACK_OOM;
        if (exists) {
            try {
                str = readFile(file.getAbsolutePath(), "\n");
            } catch (IOException unused) {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                String[] split = str.split("\n");
                ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                boolean z2 = false;
                boolean z3 = false;
                for (String str6 : split) {
                    if (!z2 && str6.startsWith("stack:")) {
                        z2 = true;
                    } else if (!z3 && str6.startsWith("err:")) {
                        z3 = true;
                    } else if (z3) {
                        sb2.append(str6);
                        sb2.append("\n");
                    } else if (z2) {
                        sb.append(str6);
                        sb.append("\n");
                    } else {
                        arrayList.add(str6);
                    }
                }
                String str7 = arrayList.size() >= 1 ? (String) arrayList.get(0) : null;
                String str8 = arrayList.size() >= 2 ? (String) arrayList.get(1) : null;
                String str9 = arrayList.size() >= 3 ? (String) arrayList.get(2) : null;
                String str10 = arrayList.size() >= 4 ? (String) arrayList.get(3) : null;
                if (z2 && sb.length() > 0) {
                    str2 = sb.toString();
                } else if (str9 != null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str9);
                    sb3.append("\nCaused by: ");
                    if (!z) {
                        str5 = ae.NO_STACK;
                    }
                    sb3.append(str5);
                    str2 = sb3.toString();
                } else if (str8 != null) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(str8);
                    sb4.append("\nCaused by: ");
                    if (!z) {
                        str5 = ae.NO_STACK;
                    }
                    sb4.append(str5);
                    str2 = sb4.toString();
                } else {
                    if (!z) {
                        str5 = ae.NO_STACK;
                    }
                    str2 = str5;
                }
                if (z3 && sb2.length() > 0) {
                    str2 = str2 + "\nCaused by: InvalidStack.CrashWhenWriteStack: err\n" + ((Object) sb2);
                }
                str5 = str2;
                str3 = str7;
                str4 = str10;
            }
        }
        bVar.put("data", str5);
        bVar.put("process_name", str3);
        bVar.put(com.bytedance.crash.entity.b.CRASH_THREAD_NAME, str4);
        bVar.put(com.bytedance.crash.entity.b.IS_OOM, Boolean.valueOf(z));
        return bVar;
    }

    public static com.bytedance.crash.entity.g readAlogCrashFile(String str) {
        try {
            JSONObject jSONObject = new JSONObject(readFile(str));
            com.bytedance.crash.entity.g gVar = new com.bytedance.crash.entity.g();
            gVar.setAid(jSONObject.optString("aid"));
            gVar.setDid(jSONObject.optString("did"));
            gVar.setProcessName(jSONObject.optString("processName"));
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray("alogFiles");
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    arrayList.add(optJSONArray.getString(i));
                }
                gVar.setAlogFiles(arrayList);
            }
            return gVar;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0041: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:20:0x0041 */
    public static Map<String, String> readPropertiesFile(File file) {
        FileInputStream fileInputStream;
        Closeable closeable;
        Closeable closeable2 = null;
        try {
            try {
                Properties properties = new Properties();
                fileInputStream = new FileInputStream(file);
                try {
                    properties.load(fileInputStream);
                    Set<String> stringPropertyNames = properties.stringPropertyNames();
                    HashMap hashMap = new HashMap();
                    for (String str : stringPropertyNames) {
                        hashMap.put(str, properties.getProperty(str));
                    }
                    p.close(fileInputStream);
                    return hashMap;
                } catch (IOException e) {
                    e = e;
                    y.w(e);
                    p.close(fileInputStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                p.close(closeable2);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            p.close(closeable2);
            throw th;
        }
    }

    public static void writePropertiesFile(File file, Map<String, String> map) {
        Properties properties;
        FileOutputStream fileOutputStream;
        if (map == null || map.isEmpty()) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                properties = new Properties();
                fileOutputStream = new FileOutputStream(file);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                properties.setProperty(entry.getKey(), entry.getValue());
            }
            properties.store(fileOutputStream, "no");
            p.close(fileOutputStream);
        } catch (IOException e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            y.w(e);
            p.close(fileOutputStream2);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            p.close(fileOutputStream2);
            throw th;
        }
    }

    public static String writeCrashFile(File file, String str, String str2, JSONObject jSONObject, boolean z) {
        return a(file, str, str2, jSONObject, null, z);
    }

    private static String a(File file, String str, String str2, JSONObject jSONObject, String str3, boolean z) {
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("url", str2);
            jSONObject2.put(TtmlNode.TAG_BODY, jSONObject);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject2.put("dump_file", str3);
            jSONObject2.put("encrypt", z);
            writeFile(file2, jSONObject2, false);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return file2.getAbsolutePath();
    }

    public static String writeALogUploadFile(File file, String str, String str2, String str3, String str4, List<String> list) {
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("aid", str3);
            jSONObject.put("did", str2);
            jSONObject.put("processName", str4);
            jSONObject.put("alogFiles", new JSONArray((Collection) list));
            writeFile(file2, jSONObject, false);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return file2.getAbsolutePath();
    }

    public static String[] readProcFile(String str) {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str)), 1000);
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            String readLine = bufferedReader.readLine();
            int indexOf = readLine.indexOf(")");
            if (indexOf > 0) {
                readLine = readLine.substring(indexOf + 2);
            }
            return readLine.split(" ");
        } catch (Throwable th2) {
            th = th2;
            try {
                th.printStackTrace();
                return null;
            } finally {
                p.close(bufferedReader);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x000b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<String> a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                String next = it.next();
                String str = u.getRootDirectory(NpthBus.getApplicationContext()) + c.a.SEPARATOR + com.bytedance.crash.constants.a.f1873a;
                String replace = next.contains(str) ? next.replace(str, u.getRootDirectory(NpthBus.getApplicationContext()) + c.a.SEPARATOR + com.bytedance.crash.constants.a.f1873a + "_diggo") : "";
                File file = new File(next);
                File file2 = new File(replace);
                if (file.exists() && !file2.exists()) {
                    if (!next.contains(u.CORE_DUMP_LOG_DIR)) {
                        if (file.isDirectory()) {
                            copyDir(file, file2);
                        } else {
                            copy(file, file2);
                        }
                    } else if (TextUtils.isEmpty(next)) {
                        arrayList.add(next);
                    }
                }
                next = replace;
                if (TextUtils.isEmpty(next)) {
                }
            }
        } catch (ThreadDeath e) {
            y.e(e);
        }
        return arrayList;
    }

    public static boolean isEmpty(File[] fileArr) {
        return fileArr == null || fileArr.length == 0;
    }

    public static void copy(File file, File file2) {
        copy(file, file2, Integer.MAX_VALUE);
    }

    public static void copyDir(File file, File file2) {
        if (file.exists()) {
            if (file.isFile()) {
                if (file2.exists()) {
                    if (file2.isDirectory()) {
                        return;
                    } else {
                        file2.delete();
                    }
                }
                copy(file, file2, Integer.MAX_VALUE);
                return;
            }
            if (file2.exists()) {
                if (file2.isFile()) {
                    file2.delete();
                } else if (!file2.getName().equals(file.getName())) {
                    return;
                }
            } else {
                file2.mkdirs();
            }
            for (String str : file.list()) {
                copyDir(new File(file, str), new File(file2, str));
            }
        }
    }

    public static void copy(File file, File file2, int i) {
        copy(file, file2, i, false);
    }

    public static void copyAppend(File file, File file2) {
        copy(file, file2, Integer.MAX_VALUE, true);
    }

    public static void copy(File file, File file2, int i, boolean z) {
        FileOutputStream fileOutputStream;
        if (file == null || file2 == null || !file.exists()) {
            return;
        }
        if (!file2.exists() || z) {
            FileInputStream fileInputStream = null;
            try {
                file2.getParentFile().mkdirs();
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    fileOutputStream = new FileOutputStream(file2, z);
                    try {
                        byte[] bArr = new byte[8192];
                        int i2 = 0;
                        do {
                            int read = fileInputStream2.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                            i2 += read;
                        } while (i2 < i);
                        p.close(fileInputStream2);
                    } catch (Exception unused) {
                        fileInputStream = fileInputStream2;
                        p.close(fileInputStream);
                        p.close(fileOutputStream);
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        p.close(fileInputStream);
                        p.close(fileOutputStream);
                        throw th;
                    }
                } catch (Exception unused2) {
                    fileOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            } catch (Exception unused3) {
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
            p.close(fileOutputStream);
        }
    }

    public static void a(String str, String str2, String[] strArr) {
        try {
            File file = new File(str);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            File file2 = new File(file.getParent(), file.getName() + ".temp");
            PrintWriter printWriter = new PrintWriter(new FileOutputStream(file2));
            int i = 0;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    if (readLine.equals(str2) && i <= 0) {
                        i++;
                        printWriter.println(readLine);
                        for (String str3 : strArr) {
                            printWriter.println(str3);
                        }
                    } else {
                        printWriter.println(readLine);
                    }
                } else {
                    printWriter.flush();
                    printWriter.close();
                    bufferedReader.close();
                    file.delete();
                    file2.renameTo(file);
                    return;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void zip(String str, String str2) {
        a(str2, new File(str));
    }

    public static void zip(List<String> list, String str) {
        ZipOutputStream zipOutputStream = null;
        try {
            ZipOutputStream zipOutputStream2 = new ZipOutputStream(new FileOutputStream(str));
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    File file = new File(it.next());
                    a(zipOutputStream2, file, file.getName());
                }
                p.close(zipOutputStream2);
            } catch (Throwable th) {
                th = th;
                zipOutputStream = zipOutputStream2;
                p.close(zipOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static void a(String str, File file) {
        ZipOutputStream zipOutputStream = null;
        try {
            new File(str).getParentFile().mkdirs();
            ZipOutputStream zipOutputStream2 = new ZipOutputStream(new FileOutputStream(str));
            try {
                a(zipOutputStream2, file, "");
                p.close(zipOutputStream2);
            } catch (Throwable th) {
                th = th;
                zipOutputStream = zipOutputStream2;
                p.close(zipOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* compiled from: FileUtils.java */
    /* loaded from: classes.dex */
    public static class b {
        public boolean mExtractDir;
        public File mFileOrDir;
        public File[] mFileOrDirs;

        public b(File file, boolean z) {
            this.mFileOrDir = null;
            this.mFileOrDirs = null;
            this.mExtractDir = false;
            this.mFileOrDir = file;
            this.mExtractDir = z;
        }

        public b(File[] fileArr, boolean z) {
            this.mFileOrDir = null;
            this.mFileOrDirs = null;
            this.mExtractDir = false;
            this.mFileOrDirs = fileArr;
            this.mExtractDir = z;
        }
    }

    public static void zip(OutputStream outputStream, b... bVarArr) {
        ZipOutputStream zipOutputStream = null;
        try {
            ZipOutputStream zipOutputStream2 = new ZipOutputStream(outputStream);
            try {
                zipOutputStream2.putNextEntry(new ZipEntry(c.a.SEPARATOR));
                for (b bVar : bVarArr) {
                    a(zipOutputStream2, bVar);
                }
                p.close(zipOutputStream2);
            } catch (Throwable th) {
                th = th;
                zipOutputStream = zipOutputStream2;
                p.close(zipOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static void a(ZipOutputStream zipOutputStream, b bVar) {
        if (bVar == null) {
            return;
        }
        if (bVar.mFileOrDir == null && bVar.mFileOrDirs != null) {
            for (File file : bVar.mFileOrDirs) {
                a(zipOutputStream, file, bVar.mExtractDir);
            }
            return;
        }
        a(zipOutputStream, bVar.mFileOrDir, bVar.mExtractDir);
    }

    private static void a(ZipOutputStream zipOutputStream, File file, boolean z) {
        if (file == null || !file.exists()) {
            return;
        }
        if (!z && file.isDirectory()) {
            a(zipOutputStream, file, file.getName());
            return;
        }
        File[] listFiles = file.isDirectory() ? file.listFiles() : new File[]{file};
        if (listFiles == null) {
            return;
        }
        for (File file2 : listFiles) {
            a(zipOutputStream, file2, file2.getName());
        }
    }

    private static void a(ZipOutputStream zipOutputStream, File file, String str) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return;
            }
            zipOutputStream.putNextEntry(new ZipEntry(str + c.a.SEPARATOR));
            String str2 = str.length() == 0 ? "" : str + c.a.SEPARATOR;
            for (File file2 : listFiles) {
                a(zipOutputStream, file2, str2 + file2.getName());
            }
            return;
        }
        zipOutputStream.putNextEntry(new ZipEntry(str));
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = fileInputStream2.read(bArr);
                    if (-1 != read) {
                        zipOutputStream.write(bArr, 0, read);
                    } else {
                        p.close(fileInputStream2);
                        return;
                    }
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                p.close(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static int lockWhenCrash(File file) {
        File file2 = new File(file, u.CRASH_LOCK_FILE);
        try {
            file2.createNewFile();
            return NativeTools.get().lockFile(file2.getAbsolutePath());
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            return -1;
        }
    }

    public static void unlockWhenCrash(int i) {
        NativeTools.get().unlockFile(i);
    }

    public static boolean hasLock(File file) {
        if (!file.isFile()) {
            file = new File(file, u.CRASH_LOCK_FILE);
        }
        if (!file.exists()) {
            return false;
        }
        try {
            int lockFile = NativeTools.get().lockFile(file.getAbsolutePath());
            if (lockFile <= 0) {
                return true;
            }
            NativeTools.get().unlockFile(lockFile);
            return false;
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            return false;
        }
    }

    public static void tryCreateNewFile(File file) {
        try {
            file.createNewFile();
        } catch (Throwable th) {
            y.w(th);
            y.i("err create file " + file.getAbsolutePath());
        }
    }

    public static boolean d(File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    for (File file2 : file.listFiles()) {
                        if (file2.getName().equals(u.f)) {
                            y.i("find a disaster drop crash");
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static void a(String str) {
        try {
            new File(str, u.f).createNewFile();
            y.i("create drop flag:" + str);
        } catch (Throwable unused) {
        }
    }
}
