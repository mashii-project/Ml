package com.bytedance.apm.alog;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

/* compiled from: DefaultAlogUploadStrategy.java */
/* loaded from: classes.dex */
public class c implements f {
    @Override // com.bytedance.apm.alog.f
    public List<String> getUploadAlogFiles(Context context, String str, long j, long j2) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str) && j <= j2) {
            File file = new File(str);
            if (file.exists() && file.listFiles() != null) {
                for (File file2 : file.listFiles()) {
                    a parseLogFile = a.parseLogFile(file2);
                    if (a.isValid(parseLogFile) && parseLogFile.f470b <= j2) {
                        if (!hashMap.containsKey(parseLogFile.f471c)) {
                            hashMap.put(parseLogFile.f471c, new PriorityQueue());
                        }
                        ((PriorityQueue) hashMap.get(parseLogFile.f471c)).offer(parseLogFile);
                    }
                }
                for (PriorityQueue priorityQueue : hashMap.values()) {
                    while (!priorityQueue.isEmpty()) {
                        a aVar = (a) priorityQueue.poll();
                        arrayList.add(aVar.f469a);
                        if (aVar.f470b < j) {
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* compiled from: DefaultAlogUploadStrategy.java */
    /* loaded from: classes.dex */
    static class a implements Comparable<a> {
        private static final long d = -1;
        private static final String e = "INVALID_FORMAT";

        /* renamed from: a, reason: collision with root package name */
        private String f469a;

        /* renamed from: b, reason: collision with root package name */
        private long f470b;

        /* renamed from: c, reason: collision with root package name */
        private String f471c;

        a(String str, long j, String str2) {
            this.f469a = str;
            this.f470b = j;
            this.f471c = str2;
        }

        @Override // java.lang.Comparable
        public int compareTo(a aVar) {
            return (int) (aVar.f470b - this.f470b);
        }

        public static a parseLogFile(File file) {
            long j;
            String[] split = file.getName().split("_");
            String str = "";
            try {
                if (split.length >= 4) {
                    j = Long.parseLong(split[3]);
                    str = split[5];
                } else if (split.length > 1) {
                    long parseLong = Long.parseLong(split[0]);
                    str = split[1];
                    j = parseLong;
                } else {
                    j = -1;
                }
                if (j < 0) {
                    throw new NumberFormatException();
                }
                return new a(file.getAbsolutePath(), j / 1000, str);
            } catch (NumberFormatException unused) {
                return new a(e, -1L, "");
            }
        }

        public static boolean isValid(a aVar) {
            return aVar.f469a.endsWith(".hot") && !aVar.f469a.equals(e);
        }
    }
}
