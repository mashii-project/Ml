package com.bytedance.apm6.cpu.exception;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: ThreadCpuExceptionUtils.java */
/* loaded from: classes.dex */
public class i {
    public static void getThreadInfo(int i, Map<Integer, j> map) {
        BufferedReader bufferedReader = null;
        for (File file : new File("/proc/" + i + "/task/").listFiles()) {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file.getPath() + "/stat")), 1000);
                try {
                    String readLine = bufferedReader2.readLine();
                    int lastIndexOf = readLine.lastIndexOf(41);
                    String substring = readLine.substring(0, lastIndexOf);
                    String substring2 = readLine.substring(lastIndexOf + 4);
                    int indexOf = substring.indexOf(40);
                    int intValue = Integer.valueOf(substring.substring(0, indexOf - 1)).intValue();
                    String substring3 = substring.substring(indexOf + 1);
                    String[] split = substring2.split(" ");
                    long parseLong = Long.parseLong(split[10]) + Long.parseLong(split[11]);
                    if (intValue != 0 && !substring3.isEmpty() && parseLong != 0) {
                        j jVar = new j();
                        jVar.setThreadName(substring3);
                        jVar.setThreadId(intValue);
                        jVar.setThreadCpuTime(parseLong);
                        map.put(Integer.valueOf(intValue), jVar);
                    }
                    com.bytedance.monitor.util.c.safeClose(bufferedReader2);
                    bufferedReader = bufferedReader2;
                } catch (Throwable unused) {
                    bufferedReader = bufferedReader2;
                    com.bytedance.monitor.util.c.safeClose(bufferedReader);
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public static void getThreadInfo(int i, List<j> list) {
        File[] listFiles = new File("/proc/" + i + "/task/").listFiles();
        long appCPUTime = com.bytedance.apm6.util.proc.a.getAppCPUTime();
        BufferedReader bufferedReader = null;
        for (File file : listFiles) {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file.getPath() + "/stat")), 1000);
                try {
                    String readLine = bufferedReader2.readLine();
                    int lastIndexOf = readLine.lastIndexOf(41);
                    String substring = readLine.substring(0, lastIndexOf);
                    String substring2 = readLine.substring(lastIndexOf + 4);
                    int indexOf = substring.indexOf(40);
                    int intValue = Integer.valueOf(substring.substring(0, indexOf - 1)).intValue();
                    String substring3 = substring.substring(indexOf + 1);
                    String[] split = substring2.split(" ");
                    long parseLong = Long.parseLong(split[10]) + Long.parseLong(split[11]);
                    if (intValue != 0 && !substring3.isEmpty() && parseLong != 0 && !Thread.currentThread().getName().contains(substring3)) {
                        j jVar = new j();
                        jVar.setThreadName(substring3);
                        jVar.setThreadId(intValue);
                        jVar.setThreadCpuTime(parseLong);
                        jVar.setProcessCpuTime(appCPUTime);
                        jVar.setPriority(Integer.parseInt(split[14]));
                        list.add(jVar);
                    }
                    com.bytedance.monitor.util.c.safeClose(bufferedReader2);
                    bufferedReader = bufferedReader2;
                } catch (Throwable unused) {
                    bufferedReader = bufferedReader2;
                    com.bytedance.monitor.util.c.safeClose(bufferedReader);
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public static void filterThreads(int i, List<j> list, List<j> list2, double d) {
        Iterator<j> it;
        String str = "/proc/" + i + "/task/";
        com.bytedance.apm6.util.log.b.i(com.bytedance.apm6.cpu.d.TAG, "size: " + list.size());
        long appCPUTime = com.bytedance.apm6.util.proc.a.getAppCPUTime();
        BufferedReader bufferedReader = null;
        for (Iterator<j> it2 = list.iterator(); it2.hasNext(); it2 = it) {
            j next = it2.next();
            if (next == null) {
                com.bytedance.common.utility.io.b.close(bufferedReader);
                it = it2;
            } else {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(str + next.getThreadId() + "/stat")), 1000);
                    try {
                        String readLine = bufferedReader2.readLine();
                        String[] split = readLine.substring(readLine.lastIndexOf(41) + 4).split(" ");
                        long parseLong = Long.parseLong(split[10]) + Long.parseLong(split[11]);
                        it = it2;
                        float threadCpuTime = ((float) (parseLong - next.getThreadCpuTime())) / ((float) (appCPUTime - next.getProcessCpuTime()));
                        try {
                            com.bytedance.apm6.util.log.b.i(com.bytedance.apm6.cpu.d.TAG, next.getThreadName() + " judge: " + parseLong + " " + next.getThreadCpuTime() + " " + threadCpuTime + " " + d);
                            double d2 = (double) threadCpuTime;
                            if (d2 >= d) {
                                next.setCpuUsage(d2);
                                next.setPriority(Integer.parseInt(split[18]));
                            } else {
                                list2.add(next);
                            }
                            com.bytedance.apm6.util.log.b.i(com.bytedance.apm6.cpu.d.TAG, "after item: " + next);
                            com.bytedance.common.utility.io.b.close(bufferedReader2);
                            bufferedReader = bufferedReader2;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            try {
                                com.bytedance.apm6.util.log.b.i(com.bytedance.apm6.cpu.d.TAG, "error: " + th.getLocalizedMessage());
                            } finally {
                                com.bytedance.common.utility.io.b.close(bufferedReader);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        it = it2;
                    }
                } catch (Throwable unused) {
                    it = it2;
                    try {
                        list2.add(next);
                    } catch (Throwable th3) {
                        th = th3;
                        com.bytedance.apm6.util.log.b.i(com.bytedance.apm6.cpu.d.TAG, "error: " + th.getLocalizedMessage());
                    }
                }
            }
        }
        list.removeAll(list2);
        com.bytedance.apm6.util.log.b.i(com.bytedance.apm6.cpu.d.TAG, "after size: " + list.size());
    }

    public static void filterThreads(int i, List<j> list, double d) {
        filterThreads(i, list, new LinkedList(), d);
    }
}
