package com.bytedance.watson.assist.utils;

import android.util.Log;
import com.bytedance.librarian.c;
import com.bytedance.watson.assist.utils.c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: CpuUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f2797a = "/sys/devices/system/cpu";

    /* renamed from: b, reason: collision with root package name */
    private static final String f2798b = "/sys/devices/system/cpu/cpufreq";

    /* renamed from: c, reason: collision with root package name */
    private static final String f2799c = "/proc/cpuinfo";
    private static final String d = "/scaling_min_freq";
    private static final String e = "/scaling_max_freq";
    private static final String f = "/scaling_cur_freq";

    /* renamed from: g, reason: collision with root package name */
    private static int f2800g = -1;
    private static String h = null;
    private static List<C0099a> i = null;
    private static List<Integer> j = null;
    public static final int kClockTicksMs = 10;

    public static int getCpuCoreNum() {
        if (f2800g == -1) {
            f2800g = new File(f2797a).listFiles(new FilenameFilter() { // from class: com.bytedance.watson.assist.utils.a.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    return Pattern.matches("cpu[0-9]", str);
                }
            }).length;
        }
        return f2800g;
    }

    public static String getCpuHardware() {
        String str = h;
        if (str != null) {
            return str;
        }
        c.readFile(f2799c, new c.a() { // from class: com.bytedance.watson.assist.utils.a.2
            @Override // com.bytedance.watson.assist.utils.c.a
            public boolean onReadLine(String str2) {
                if (str2 == null || !str2.contains("Hardware")) {
                    return true;
                }
                String[] split = str2.split(":");
                if (split.length <= 1) {
                    return false;
                }
                String unused = a.h = split[1].trim();
                return false;
            }
        });
        return h;
    }

    public static List<C0099a> getCpuClusterInfoList() {
        List<C0099a> list = i;
        if (list != null) {
            return list;
        }
        i = new ArrayList();
        File[] listFiles = new File(f2798b).listFiles(new FilenameFilter() { // from class: com.bytedance.watson.assist.utils.a.3
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return Pattern.matches("policy[0-9]", str);
            }
        });
        Arrays.sort(listFiles, new Comparator<File>() { // from class: com.bytedance.watson.assist.utils.a.4
            @Override // java.util.Comparator
            public int compare(File file, File file2) {
                return file.getName().compareTo(file2.getName());
            }
        });
        if (listFiles != null) {
            for (File file : listFiles) {
                C0099a c0099a = new C0099a(file.getName());
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                c.readFile(file.getAbsolutePath() + "/scaling_available_frequencies", new c.a() { // from class: com.bytedance.watson.assist.utils.a.5
                    @Override // com.bytedance.watson.assist.utils.c.a
                    public boolean onReadLine(String str) {
                        if (str != null && !str.isEmpty()) {
                            for (String str2 : str.split(" ")) {
                                arrayList.add(Long.valueOf(Long.parseLong(str2)));
                            }
                        }
                        return true;
                    }
                });
                c.readFile(file.getAbsolutePath() + "/affected_cpus", new c.a() { // from class: com.bytedance.watson.assist.utils.a.6
                    @Override // com.bytedance.watson.assist.utils.c.a
                    public boolean onReadLine(String str) {
                        if (str != null && !str.isEmpty()) {
                            for (String str2 : str.split(" ")) {
                                arrayList2.add(Integer.valueOf(Integer.parseInt(str2)));
                            }
                        }
                        return true;
                    }
                });
                c0099a.setFreqList(arrayList);
                c0099a.setAffectedCpuList(arrayList2);
                i.add(c0099a);
            }
        }
        return i;
    }

    public static List<Integer> getClusterCpuNum() {
        List<Integer> list = j;
        if (list != null) {
            return list;
        }
        List<C0099a> cpuClusterInfoList = getCpuClusterInfoList();
        j = new ArrayList();
        Iterator<C0099a> it = cpuClusterInfoList.iterator();
        while (it.hasNext()) {
            j.add(Integer.valueOf(it.next().getAffectedCpuList().size()));
        }
        return j;
    }

    public static long getClusterCurrentFreq(int i2) {
        return a(i2, f);
    }

    public static long getClusterMinFreq(int i2) {
        return a(i2, d);
    }

    public static long getClusterMaxFreq(int i2) {
        return a(i2, e);
    }

    public static int getClusterCurrentFreqLevel(int i2) {
        return a(i2, a(i2, f));
    }

    public static int getClusterMinFreqLevelLevel(int i2) {
        return a(i2, a(i2, d));
    }

    public static int getClusterMaxFreqLevel(int i2) {
        return a(i2, a(i2, e));
    }

    private static long a(int i2, String str) {
        Long l = -1L;
        if (i2 < 0 || str == null) {
            return l.longValue();
        }
        String str2 = c.a.SEPARATOR;
        List<C0099a> cpuClusterInfoList = getCpuClusterInfoList();
        if (cpuClusterInfoList != null && cpuClusterInfoList.size() > i2) {
            str2 = c.a.SEPARATOR + cpuClusterInfoList.get(i2).getName();
        }
        BufferedReader openFile = c.openFile(new File(f2798b + str2 + str));
        if (openFile == null) {
            return l.longValue();
        }
        try {
            try {
                String readLine = openFile.readLine();
                if (readLine != null) {
                    l = Long.valueOf(Long.parseLong(readLine));
                }
            } catch (Exception e2) {
                b.w("get cluster freq error : " + str + Log.getStackTraceString(e2));
            }
            return l.longValue();
        } finally {
            c.closeFile(openFile);
        }
    }

    private static int a(int i2, long j2) {
        List<C0099a> cpuClusterInfoList;
        C0099a c0099a;
        if (i2 >= 0 && j2 > 0 && (cpuClusterInfoList = getCpuClusterInfoList()) != null && cpuClusterInfoList.size() >= i2 + 1 && (c0099a = cpuClusterInfoList.get(i2)) != null && c0099a.getFreqList() != null) {
            int size = c0099a.getFreqList().size();
            for (int i3 = 0; i3 < size; i3++) {
                if (c0099a.getFreqList().get(i3).longValue() == j2) {
                    int i4 = i3 / (size / 4);
                    if (i4 > 3) {
                        return 3;
                    }
                    return i4;
                }
            }
        }
        return -1;
    }

    /* compiled from: CpuUtils.java */
    /* renamed from: com.bytedance.watson.assist.utils.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0099a {

        /* renamed from: a, reason: collision with root package name */
        private String f2803a;

        /* renamed from: b, reason: collision with root package name */
        private List<Integer> f2804b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private List<Long> f2805c = new ArrayList();

        public C0099a(String str) {
            this.f2803a = str;
        }

        public String getName() {
            return this.f2803a;
        }

        public List<Integer> getAffectedCpuList() {
            return this.f2804b;
        }

        public void setAffectedCpuList(List<Integer> list) {
            this.f2804b = list;
        }

        public List<Long> getFreqList() {
            return this.f2805c;
        }

        public void setFreqList(List<Long> list) {
            this.f2805c = list;
        }

        public String toString() {
            return "CpuClusterInfo{name='" + this.f2803a + "', affectedCpuList=" + this.f2804b + ", freqList=" + this.f2805c + '}';
        }
    }
}
