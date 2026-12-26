package com.bytedance.monitor.collector;

import androidx.core.app.NotificationCompat;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: SamplingStackUtil.java */
/* loaded from: classes.dex */
public class q {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SamplingStackUtil.java */
    /* loaded from: classes.dex */
    public static class a implements Comparable<a> {

        /* renamed from: a, reason: collision with root package name */
        boolean f2552a;

        /* renamed from: b, reason: collision with root package name */
        int f2553b;

        /* renamed from: c, reason: collision with root package name */
        long f2554c;
        long d;
        long e;
        long f;

        /* renamed from: g, reason: collision with root package name */
        long f2555g;

        public a(boolean z, int i, long j, long j2, long j3, long j4) {
            this.f2552a = false;
            this.f2552a = z;
            this.f2553b = i;
            this.f2554c = j;
            this.d = j2;
            this.e = j3;
            this.f = j4;
            this.f2555g = (j3 - j2) / 1000000;
        }

        @Override // java.lang.Comparable
        public int compareTo(a aVar) {
            long j = this.d;
            long j2 = aVar.d;
            if (j > j2) {
                return 1;
            }
            return j == j2 ? 0 : -1;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f2553b);
            sb.append(",");
            sb.append(this.f2552a ? NotificationCompat.CATEGORY_SYSTEM : "app");
            sb.append(",");
            sb.append(this.f2554c);
            sb.append(",");
            sb.append(this.d);
            sb.append(",");
            sb.append(this.e);
            sb.append(",");
            sb.append(this.f);
            return sb.toString();
        }
    }

    public static String trimStack(String str, StringBuilder sb, int i, long j) {
        LinkedList<a> a2 = a(str);
        while (a2.size() > i) {
            long j2 = 21;
            Iterator<a> it = a2.iterator();
            while (it.hasNext()) {
                if (it.next().f2555g < j2) {
                    it.remove();
                }
            }
        }
        Iterator<a> it2 = a2.iterator();
        while (it2.hasNext()) {
            sb.append(it2.next().toString());
            sb.append('\n');
        }
        if (a2.size() == 0) {
            return null;
        }
        return getStackKey(a2, j);
    }

    private static LinkedList<a> a(String str) {
        LinkedList<a> linkedList = new LinkedList<>();
        for (String str2 : str.split("\n")) {
            String[] split = str2.split(",");
            if (split != null && split.length >= 6) {
                linkedList.add(new a(split[1].startsWith(NotificationCompat.CATEGORY_SYSTEM), Integer.parseInt(split[0]), Long.parseLong(split[2]), Long.parseLong(split[3]), Long.parseLong(split[4]), Long.parseLong(split[5])));
            }
        }
        Collections.sort(linkedList);
        return linkedList;
    }

    public static String getStackString(String str) {
        if (str == null) {
            return null;
        }
        Iterator<a> it = a(str).iterator();
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            sb.append('\n');
        }
        return sb.toString();
    }

    public static String getStackKey(List<a> list, long j) {
        StringBuilder sb = new StringBuilder();
        long j2 = ((float) j) * 0.3f;
        LinkedList linkedList = new LinkedList();
        for (a aVar : list) {
            if (aVar.e - aVar.d >= j2) {
                linkedList.add(aVar);
            }
        }
        Collections.sort(linkedList, new Comparator<a>() { // from class: com.bytedance.monitor.collector.q.1
            @Override // java.util.Comparator
            public int compare(a aVar2, a aVar3) {
                return (((aVar3.f2553b + 1) * (aVar3.e - aVar3.d)) > ((aVar2.f2553b + 1) * (aVar2.e - aVar2.d)) ? 1 : (((aVar3.f2553b + 1) * (aVar3.e - aVar3.d)) == ((aVar2.f2553b + 1) * (aVar2.e - aVar2.d)) ? 0 : -1));
            }
        });
        if (linkedList.isEmpty() && !list.isEmpty()) {
            linkedList.add(list.get(0));
        }
        Iterator it = linkedList.iterator();
        if (it.hasNext()) {
            sb.append(((a) it.next()).f2554c + "\n");
        }
        return sb.toString();
    }
}
