package com.bytedance.crash.util;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.crash.Constants;
import com.bytedance.crash.util.h;
import com.bytedance.librarian.c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Stack.java */
/* loaded from: classes.dex */
public final class ae {
    public static final String DIED_PROCESS_STACK = "DiedProcess.unknownReason: please see logcat or oncall.\n";
    public static final String NO_STACK = "InvalidStack.NoStackAvailable: Not OOM.\n";
    public static final String NO_STACK_ANR = "at InvalidStack.NoStackAvailable(Invalid.java:1).\n";
    public static final String NO_STACK_OOM = "InvalidStack.NoStackAvailable: Is OOM.\n";

    /* renamed from: a, reason: collision with root package name */
    private static final String f2222a = "Suppressed: ";

    /* renamed from: b, reason: collision with root package name */
    private static final String f2223b = "Caused by: ";

    /* renamed from: c, reason: collision with root package name */
    private static final int f2224c = 256;
    private static final int d = 128;
    private static final StackTraceElement e = new StackTraceElement("", "", "", 0);

    private static boolean a(String str) {
        return false;
    }

    private ae() {
    }

    public static String getStackInfo(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            getStackTraceElementInfo(stackTraceElement, sb);
        }
        return sb.toString();
    }

    public static StringBuilder getStackTraceElementInfo(StackTraceElement stackTraceElement, StringBuilder sb) {
        String className = stackTraceElement.getClassName();
        sb.append("  at ");
        sb.append(className);
        sb.append(c.a.DOT);
        sb.append(stackTraceElement.getMethodName());
        sb.append("(");
        sb.append(stackTraceElement.getFileName());
        sb.append(":");
        sb.append(stackTraceElement.getLineNumber());
        sb.append(")\n");
        return sb;
    }

    public static String getStackTraceElementInfo(StackTraceElement stackTraceElement) {
        return getStackTraceElementInfo(stackTraceElement, new StringBuilder()).toString();
    }

    public static String getExceptionStackStart(Throwable th, int i) {
        if (th == null) {
            return null;
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        return a(th, stackTrace, i, stackTrace.length);
    }

    public static String getExceptionStackStartEnd(Throwable th, int i, int i2) {
        if (th == null) {
            return null;
        }
        return a(th, th.getStackTrace(), i, i2);
    }

    private static String a(Throwable th, StackTraceElement[] stackTraceElementArr, int i, int i2) {
        if (i < 0 || i >= stackTraceElementArr.length || i2 <= i || i2 > stackTraceElementArr.length) {
            return null;
        }
        th.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTraceElementArr, i, i2));
        String exceptionStack = getExceptionStack(th);
        th.setStackTrace(stackTraceElementArr);
        return exceptionStack;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static String getExceptionStack(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            a(th, printWriter);
            String stringWriter2 = stringWriter.toString();
            printWriter.close();
            return stringWriter2;
        } catch (Throwable unused) {
            printWriter.close();
            return "";
        }
    }

    public static StackTraceElement[] getExceptionTraceElement(Throwable th) {
        ArrayList arrayList = new ArrayList();
        try {
            a(th, arrayList);
        } catch (Throwable unused) {
        }
        return (StackTraceElement[]) arrayList.toArray(new StackTraceElement[arrayList.size()]);
    }

    public static void printStackTraceWhenOOM(Throwable th, int i) {
        try {
            b(th, i);
        } catch (Throwable unused) {
        }
    }

    public static String printStackTrace(Throwable th, Thread thread, PrintStream printStream, h.a aVar) {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (Throwable unused) {
            messageDigest = null;
        }
        h hVar = new h(printStream, messageDigest, aVar);
        try {
            a(th, hVar);
        } catch (Throwable unused2) {
        }
        hVar.close();
        if (messageDigest != null) {
            return byteArrayToHex(messageDigest.digest());
        }
        return null;
    }

    public static String byteArrayToHex(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return "";
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b2 >>> 4) & 15];
            i = i2 + 1;
            cArr2[i2] = cArr[b2 & 15];
        }
        return new String(cArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getExceptionStackFromFile(String str) {
        BufferedReader bufferedReader = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            int i2 = 0;
            while (true) {
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        break;
                    }
                    if (i2 <= 256) {
                        sb.append(readLine);
                        sb.append('\n');
                    } else {
                        linkedList.add(readLine);
                        if (linkedList.size() > 256) {
                            linkedList.poll();
                            i++;
                        }
                    }
                    i2++;
                } catch (Throwable unused) {
                    bufferedReader = bufferedReader2;
                    p.close(bufferedReader);
                    if (!linkedList.isEmpty()) {
                    }
                    return sb.toString();
                }
            }
            p.close(bufferedReader2);
        } catch (Throwable unused2) {
        }
        if (!linkedList.isEmpty()) {
            if (i != 0) {
                sb.append("\t... skip ");
                sb.append(i);
                sb.append(" lines\n");
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0029 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject getAllStackTraces(String str) {
        boolean z;
        try {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            JSONObject jSONObject = new JSONObject();
            if (allStackTraces == null) {
                return null;
            }
            jSONObject.put("thread_all_count", allStackTraces.size());
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
                JSONObject jSONObject2 = new JSONObject();
                Thread key = entry.getKey();
                String name = key.getName();
                if (!a(name) && (str == null || (!str.equals(name) && !name.startsWith(str) && !name.endsWith(str)))) {
                    jSONObject2.put("thread_name", key.getName() + "(" + key.getId() + ")");
                    StackTraceElement[] value = entry.getValue();
                    if (value != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (StackTraceElement stackTraceElement : value) {
                            jSONArray2.put(stackTraceElement.getClassName() + c.a.DOT + stackTraceElement.getMethodName() + "(" + stackTraceElement.getLineNumber() + ")");
                        }
                        jSONObject2.put("thread_stack", jSONArray2);
                        if (jSONArray2.length() <= 0) {
                            z = false;
                            if (!z) {
                                jSONArray.put(jSONObject2);
                            }
                        }
                    }
                    z = true;
                    if (!z) {
                    }
                }
            }
            jSONObject.put("thread_stacks", jSONArray);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean isOutOfMemoryError(Throwable th) {
        if (th == null) {
            return false;
        }
        int i = 0;
        while (th != null) {
            try {
                if (th instanceof OutOfMemoryError) {
                    return true;
                }
                if (i > 20) {
                    return false;
                }
                i++;
                th = th.getCause();
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean isJavaOutOfMemoryError(Throwable th) {
        if (th == null) {
            return false;
        }
        int i = 0;
        while (th != null) {
            try {
                if ((th instanceof OutOfMemoryError) && (th.getMessage().contains("allocate") || th.getMessage().contains("thrown"))) {
                    return true;
                }
                if (i > 20) {
                    return false;
                }
                i++;
                th = th.getCause();
            } catch (Throwable unused) {
                return true;
            }
        }
        return false;
    }

    private static void a(Throwable th, int i) {
        String localizedMessage = th.getLocalizedMessage();
        try {
            a(th.getClass().getName(), i);
            if (localizedMessage != null) {
                a(": ", i);
                a(localizedMessage, i);
            }
            a("\n", i);
        } catch (Throwable unused) {
        }
    }

    private static void a(StackTraceElement stackTraceElement, int i) {
        try {
            a("\tat ", i);
            a(stackTraceElement.getClassName(), i);
            a(c.a.DOT, i);
            a(stackTraceElement.getMethodName(), i);
            if (stackTraceElement.isNativeMethod()) {
                a("(Native Method)", i);
            } else if (stackTraceElement.getFileName() != null) {
                if (stackTraceElement.getLineNumber() >= 0) {
                    a("(", i);
                    a(stackTraceElement.getFileName(), i);
                    a(":", i);
                    a(String.valueOf(stackTraceElement.getLineNumber()), i);
                    a(")", i);
                } else {
                    a("(", i);
                    a(stackTraceElement.getFileName(), i);
                    a(")", i);
                }
            } else if (stackTraceElement.getLineNumber() >= 0) {
                a("(Unknown Source:", i);
                a(String.valueOf(stackTraceElement.getLineNumber()), i);
                a(")", i);
            } else {
                a("(Unknown Source)", i);
            }
            a("\n", i);
        } catch (Throwable unused) {
        }
    }

    private static void a(String str, int i) {
        NativeTools.get().writeFile(i, str);
    }

    private static void b(Throwable th, int i) {
        if (th == null || i <= 0) {
            return;
        }
        a(th, i);
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            a(stackTraceElement, i);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            for (Throwable th2 : new Throwable[0]) {
                a(th2, i, f2222a, Constants.Split.TAB);
            }
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            a(cause, i, f2223b, "");
        }
    }

    private static void a(Throwable th, List<StackTraceElement> list) {
        if (th == null || list == null) {
            return;
        }
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        newSetFromMap.add(th);
        list.add(e);
        StackTraceElement[] stackTrace = th.getStackTrace();
        boolean z = stackTrace.length > 384;
        int length = stackTrace.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i];
            if (z && i2 > 256) {
                list.add(e);
                break;
            } else {
                list.add(stackTraceElement);
                i2++;
                i++;
            }
        }
        if (z) {
            for (int length2 = stackTrace.length - 128; length2 < stackTrace.length; length2++) {
                list.add(stackTrace[length2]);
            }
        }
        if (Build.VERSION.SDK_INT >= 19) {
            for (Throwable th2 : new Throwable[0]) {
                a(th2, list, stackTrace, f2222a, Constants.Split.TAB, (Set<Throwable>) newSetFromMap, 128);
            }
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            a(cause, list, stackTrace, f2223b, "", (Set<Throwable>) newSetFromMap, 128);
        }
    }

    private static void a(Throwable th, List<StackTraceElement> list, StackTraceElement[] stackTraceElementArr, String str, String str2, Set<Throwable> set, int i) {
        if (set.contains(th)) {
            list.add(e);
            return;
        }
        set.add(th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        boolean z = stackTrace.length > i;
        list.add(e);
        int length = stackTrace.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i2];
            if (z && i3 > i) {
                list.add(e);
                break;
            } else {
                list.add(stackTraceElement);
                i3++;
                i2++;
            }
        }
        if (z) {
            for (int length2 = stackTrace.length - (i / 2); length2 < stackTrace.length; length2++) {
                list.add(stackTrace[length2]);
            }
        }
        if (Build.VERSION.SDK_INT >= 19) {
            for (Throwable th2 : new Throwable[0]) {
                int i4 = i / 2;
                a(th2, list, stackTrace, f2222a, str2 + Constants.Split.TAB, set, i4 > 10 ? i4 : 10);
            }
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            int i5 = i / 2;
            a(cause, list, stackTrace, f2223b, str2, set, i5 > 10 ? i5 : 10);
        }
    }

    private static void a(Throwable th, PrintWriter printWriter) {
        if (th == null || printWriter == null) {
            return;
        }
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        newSetFromMap.add(th);
        printWriter.println(th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        boolean z = stackTrace.length > 384;
        int length = stackTrace.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i];
            if (z && i2 > 256) {
                StringBuilder sb = new StringBuilder();
                sb.append("\t... skip ");
                sb.append((stackTrace.length - i2) - 128);
                sb.append(" lines");
                printWriter.println(sb.toString());
                break;
            }
            printWriter.println("\tat " + stackTraceElement);
            i2++;
            i++;
        }
        if (z) {
            for (int length2 = stackTrace.length - 128; length2 < stackTrace.length; length2++) {
                printWriter.println("\tat " + stackTrace[length2]);
            }
        }
        if (Build.VERSION.SDK_INT >= 19) {
            for (Throwable th2 : new Throwable[0]) {
                a(th2, printWriter, stackTrace, f2222a, Constants.Split.TAB, (Set<Throwable>) newSetFromMap, 128);
            }
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            a(cause, printWriter, stackTrace, f2223b, "", (Set<Throwable>) newSetFromMap, 128);
        }
    }

    private static void a(Throwable th, int i, String str, String str2) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        try {
            NativeTools.get().writeFile(i, str2);
            NativeTools.get().writeFile(i, str);
        } catch (Throwable unused) {
        }
        a(th, i);
        for (StackTraceElement stackTraceElement : stackTrace) {
            a(stackTraceElement, i);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            for (Throwable th2 : new Throwable[0]) {
                a(th2, i, f2222a, str2 + Constants.Split.TAB);
            }
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            a(cause, i, f2223b, str2);
        }
    }

    private static void a(Throwable th, PrintWriter printWriter, StackTraceElement[] stackTraceElementArr, String str, String str2, Set<Throwable> set, int i) {
        if (set.contains(th)) {
            printWriter.println("\t[CIRCULAR REFERENCE:" + th + "]");
            return;
        }
        set.add(th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        boolean z = stackTrace.length > i;
        printWriter.println(str2 + str + th);
        int length = stackTrace.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i2];
            if (z && i3 > i) {
                printWriter.println("\t... skip " + ((stackTrace.length - i3) - (i / 2)) + " lines");
                break;
            }
            printWriter.println("\tat " + stackTraceElement);
            i3++;
            i2++;
        }
        if (z) {
            for (int length2 = stackTrace.length - (i / 2); length2 < stackTrace.length; length2++) {
                printWriter.println("\tat " + stackTrace[length2]);
            }
        }
        if (Build.VERSION.SDK_INT >= 19) {
            for (Throwable th2 : new Throwable[0]) {
                int i4 = i / 2;
                a(th2, printWriter, stackTrace, f2222a, str2 + Constants.Split.TAB, set, i4 > 10 ? i4 : 10);
            }
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            int i5 = i / 2;
            a(cause, printWriter, stackTrace, f2223b, str2, set, i5 > 10 ? i5 : 10);
        }
    }

    /* compiled from: Stack.java */
    /* loaded from: classes.dex */
    public static class a {
        public int end;
        public int start;

        public a(int i, int i2) {
            this.start = -1;
            this.end = -1;
            this.start = i;
            this.end = i2;
        }

        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("start", this.start);
                jSONObject.put("end", this.end);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public static JSONArray getMatchLines(StackTraceElement[] stackTraceElementArr, String str) {
        a aVar = new a(-1, -1);
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < stackTraceElementArr.length; i++) {
            if (aVar.start == -1) {
                if (stackTraceElementArr[i].getClassName().contains(str)) {
                    aVar.start = i;
                    aVar.end = i;
                }
            } else if (!stackTraceElementArr[i].getClassName().contains(str)) {
                aVar.end = i;
                jSONArray.put(aVar.toJson());
                aVar = new a(-1, -1);
            }
        }
        if (aVar.start != -1) {
            aVar.end = stackTraceElementArr.length;
            jSONArray.put(aVar.toJson());
        }
        return jSONArray;
    }

    public static JSONArray getMatchLines(String[] strArr, String str) {
        a aVar = new a(-1, -1);
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < strArr.length; i++) {
            if (aVar.start == -1) {
                if (strArr[i].contains(str)) {
                    aVar.start = i;
                    aVar.end = i;
                }
            } else if (!strArr[i].contains(str)) {
                aVar.end = i;
                jSONArray.put(aVar.toJson());
                aVar = new a(-1, -1);
            }
        }
        if (aVar.start != -1) {
            aVar.end = strArr.length;
            jSONArray.put(aVar.toJson());
        }
        return jSONArray;
    }

    public static boolean compareStack(String str, String str2) {
        String str3;
        String str4 = "";
        if (str == "" && str2 == "") {
            return true;
        }
        String[] split = str != "" ? str.split("\n") : null;
        String[] split2 = str2 != "" ? str2.split("\n") : null;
        if (split2 != null && split != null) {
            int i = 0;
            while (true) {
                if (i >= split.length) {
                    str3 = "";
                    break;
                }
                if (split[i].startsWith("  at ")) {
                    str3 = split[i];
                    if (str3.contains("(")) {
                        str3 = str3.split("\\(")[0];
                    }
                } else {
                    i++;
                }
            }
            int i2 = 0;
            while (true) {
                if (i2 >= split2.length) {
                    break;
                }
                if (split2[i2].startsWith("  at ")) {
                    str4 = split2[i2];
                    if (str4.contains("(")) {
                        str4 = str4.split("\\(")[0];
                    }
                } else {
                    i2++;
                }
            }
            if (str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }
}
