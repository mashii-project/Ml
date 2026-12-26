package com.bytedance.applog.monitor;

import android.content.Context;
import android.util.Log;
import com.bytedance.librarian.c;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Store.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1613a = "Store";

    /* renamed from: b, reason: collision with root package name */
    private static final String f1614b = "monitor_file";

    /* renamed from: c, reason: collision with root package name */
    private static final String f1615c = "UTF-8";
    private static final String d = System.getProperty("line.separator", "\n");
    private final String e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Context context, String str) {
        this.e = context.getFilesDir() + c.a.SEPARATOR + str + f1614b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        File file = new File(this.e);
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a b() {
        a a2 = a(this.e);
        Log.i(f1613a, "[loadRecords]: ts:" + a2.f1616a + ",jsonObjects:" + a2.f1617b.size());
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j, List<JSONObject> list) {
        Log.i(f1613a, "[saveRecords]: lastReportTS:" + j + ",jsonObjects:" + list.size());
        a(this.e, j, list);
    }

    private void a(String str, long j, List<JSONObject> list) {
        OutputStreamWriter outputStreamWriter;
        BufferedWriter bufferedWriter;
        Closeable closeable = null;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            try {
                outputStreamWriter = new OutputStreamWriter(fileOutputStream, "UTF-8");
                try {
                    bufferedWriter = new BufferedWriter(outputStreamWriter);
                    try {
                        bufferedWriter.write(j + d);
                        if (list != null && list.size() != 0) {
                            for (int i = 0; i < list.size(); i++) {
                                bufferedWriter.write(list.get(i).toString() + d);
                            }
                            a(bufferedWriter);
                            a(outputStreamWriter);
                            a(fileOutputStream);
                            return;
                        }
                        a(bufferedWriter);
                        a(outputStreamWriter);
                        a(fileOutputStream);
                    } catch (Throwable th) {
                        th = th;
                        closeable = fileOutputStream;
                        try {
                            Log.e(f1613a, "[saveByLine]: ", th);
                        } finally {
                            a(bufferedWriter);
                            a(outputStreamWriter);
                            a(closeable);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = null;
                }
            } catch (Throwable th3) {
                th = th3;
                outputStreamWriter = null;
                bufferedWriter = null;
            }
        } catch (Throwable th4) {
            th = th4;
            outputStreamWriter = null;
            bufferedWriter = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.io.Closeable, java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.bytedance.applog.monitor.e] */
    private a a(String str) {
        InputStreamReader inputStreamReader;
        FileInputStream fileInputStream;
        ?? r4;
        Exception e;
        a aVar = new a();
        if (!new File(str).exists()) {
            Log.e(f1613a, "[loadByLine]: !exists");
            return aVar;
        }
        Closeable closeable = null;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
            r4 = 0;
        } catch (Throwable th) {
            th = th;
            inputStreamReader = null;
            fileInputStream = null;
        }
        try {
            inputStreamReader = new InputStreamReader(fileInputStream, "UTF-8");
        } catch (Exception e3) {
            e = e3;
            r4 = 0;
            e = e;
            inputStreamReader = r4;
            Log.e(f1613a, "[close]: ", e);
            a(r4);
            a(inputStreamReader);
            a(fileInputStream);
            return aVar;
        } catch (Throwable th2) {
            th = th2;
            inputStreamReader = null;
        }
        try {
            r4 = new BufferedReader(inputStreamReader);
            int i = 0;
            while (true) {
                try {
                    try {
                        String readLine = r4.readLine();
                        if (readLine != null) {
                            Log.e(f1613a, "[loadByLine]:lineIndex:" + i + ",line:" + readLine);
                            if (i == 0) {
                                aVar.f1616a = Long.parseLong(readLine);
                            } else {
                                aVar.f1617b.add(new JSONObject(readLine));
                            }
                            i++;
                        } else {
                            a(r4);
                            a(inputStreamReader);
                            a(fileInputStream);
                            return aVar;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        Log.e(f1613a, "[close]: ", e);
                        a(r4);
                        a(inputStreamReader);
                        a(fileInputStream);
                        return aVar;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    closeable = r4;
                    a(closeable);
                    a(inputStreamReader);
                    a(fileInputStream);
                    throw th;
                }
            }
        } catch (Exception e5) {
            r4 = 0;
            e = e5;
        } catch (Throwable th4) {
            th = th4;
            a(closeable);
            a(inputStreamReader);
            a(fileInputStream);
            throw th;
        }
    }

    private void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                Log.e(f1613a, "[close]: ", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Store.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        long f1616a = 0;

        /* renamed from: b, reason: collision with root package name */
        ArrayList<JSONObject> f1617b = new ArrayList<>();

        a() {
        }
    }
}
