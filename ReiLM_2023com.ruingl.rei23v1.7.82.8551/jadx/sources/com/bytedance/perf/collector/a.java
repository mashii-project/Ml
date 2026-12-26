package com.bytedance.perf.collector;

import android.util.Log;
import androidx.constraintlayout.motion.widget.KeyCycleOscillator$1$$ExternalSyntheticBackport0;
import com.bytedance.apm.block.trace.h;
import com.bytedance.apm.block.trace.i;
import com.bytedance.apm.c;
import com.bytedance.apm.logging.g;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* compiled from: TraceDataUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f2624a = "TraceDataUtils";

    /* compiled from: TraceDataUtils.java */
    /* renamed from: com.bytedance.perf.collector.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0097a {
        void fallback(List<i> list, int i);

        int getFilterMaxCount();

        boolean isFilter(long j, int i);
    }

    private static boolean a(long j) {
        return ((j >> 63) & 1) == 1;
    }

    private static long b(long j) {
        return j & 8796093022207L;
    }

    public static int getMethodId(long j) {
        return (int) ((j >> 43) & 1048575);
    }

    public static void structuredDataToStack(long[] jArr, LinkedList<i> linkedList, long j, int i) {
        structuredDataToStack(h.METHOD_ID_DISPATCH, jArr, linkedList, true, j, i);
    }

    public static void structuredDataToStack(long[] jArr, LinkedList<i> linkedList, boolean z, long j) {
        structuredDataToStack(h.METHOD_ID_DISPATCH, jArr, linkedList, z, j, -1);
    }

    public static void structuredDataToStack(int i, long[] jArr, LinkedList<i> linkedList, boolean z, long j, int i2) {
        long j2;
        int methodId;
        if (jArr == null || jArr.length == 0) {
            return;
        }
        int i3 = 1;
        long j3 = 0;
        long b2 = jArr[jArr.length - 1] != 0 ? b(jArr[jArr.length - 1]) : Long.MAX_VALUE;
        char c2 = 0;
        int i4 = 0;
        while (i4 < jArr.length && b(jArr[i4]) >= b2) {
            i4++;
        }
        int i5 = i <= 0 ? h.METHOD_ID_DISPATCH : i;
        LinkedList linkedList2 = new LinkedList();
        int i6 = 0;
        boolean z2 = false;
        while (i4 < jArr.length) {
            long j4 = jArr[i4];
            if (j3 != j4) {
                if (z) {
                    if (a(j4) && i5 == getMethodId(j4)) {
                        z2 = true;
                    }
                    if (!z2) {
                        if (getMethodId(j4) > 1048000) {
                            Object[] objArr = new Object[2];
                            objArr[c2] = Integer.valueOf(getMethodId(j4));
                            objArr[i3] = Boolean.valueOf(a(j4));
                            g.i("SceneMethodsInfo", "s2 pass this method[%s], isIn [%b] ", objArr);
                        }
                    }
                }
                if (a(j4)) {
                    if (getMethodId(j4) == i5) {
                        linkedList2.clear();
                        i6 = 0;
                    }
                    i6 += i3;
                    linkedList2.push(Long.valueOf(j4));
                } else {
                    int methodId2 = getMethodId(j4);
                    if (!linkedList2.isEmpty()) {
                        long longValue = ((Long) linkedList2.pop()).longValue();
                        i6--;
                        LinkedList linkedList3 = new LinkedList();
                        linkedList3.push(Long.valueOf(longValue));
                        while (true) {
                            methodId = getMethodId(longValue);
                            if (methodId == methodId2 || linkedList2.isEmpty()) {
                                break;
                            }
                            if (c.isDebugMode()) {
                                Object[] objArr2 = new Object[2];
                                objArr2[c2] = Integer.valueOf(methodId);
                                objArr2[i3] = Integer.valueOf(methodId2);
                                g.w(f2624a, "pop inMethodId[%s] to continue match ouMethodId[%s]", objArr2);
                            }
                            longValue = ((Long) linkedList2.pop()).longValue();
                            i6--;
                            linkedList3.push(Long.valueOf(longValue));
                        }
                        if (methodId != methodId2 && methodId == i5) {
                            c.isDebugMode();
                            linkedList2.addAll(linkedList3);
                            i6 += linkedList2.size();
                        } else {
                            long b3 = b(j4) + h.getDiffTime();
                            while (linkedList3.size() != 0) {
                                long b4 = b(((Long) linkedList3.pop()).longValue()) + h.getDiffTime();
                                long j5 = b3 - b4;
                                if (j5 < 0) {
                                    if (c.isDebugMode()) {
                                        g.e(f2624a, "[structuredDataToStack] trace during invalid:%d", Long.valueOf(j5));
                                    }
                                    linkedList2.clear();
                                    linkedList.clear();
                                    return;
                                }
                                a(linkedList, new i(methodId2, (int) j5, b4, i6));
                            }
                        }
                        j2 = 0;
                    } else {
                        j2 = j3;
                        if (c.isDebugMode()) {
                            g.w(f2624a, "[structuredDataToStack] method[%s] not found in! ", Integer.valueOf(methodId2));
                        }
                    }
                    i4++;
                    j3 = j2;
                    c2 = 0;
                    i3 = 1;
                }
            }
            j2 = j3;
            i4++;
            j3 = j2;
            c2 = 0;
            i3 = 1;
        }
        g.i("SceneMethodsInfo", "structuredDataToStack inner, result.size: " + linkedList.size() + ", " + linkedList2.size(), new Object[0]);
        while (!linkedList2.isEmpty()) {
            long longValue2 = ((Long) linkedList2.pop()).longValue();
            int methodId3 = getMethodId(longValue2);
            boolean a2 = a(longValue2);
            long b5 = b(longValue2) + h.getDiffTime();
            if (c.isDebugMode()) {
                g.w(f2624a, "[structuredDataToStack] has never out method[%s], isIn:%s, inTime:%s, endTime:%s,rawData size:%s", Integer.valueOf(methodId3), Boolean.valueOf(a2), Long.valueOf(b5), Long.valueOf(j), Integer.valueOf(linkedList2.size()));
            }
            if (a2) {
                if (!(i2 > 0) || i6 <= i2) {
                    a(linkedList, new i(methodId3, (int) (j - b5), b5, linkedList2.size()));
                }
            } else if (c.isDebugMode()) {
                g.e(f2624a, "[structuredDataToStack] why has out Method[%s]? is wrong! ", Integer.valueOf(methodId3));
            }
        }
        b bVar = new b(null, null);
        stackToTree(linkedList, bVar);
        linkedList.clear();
        a(bVar, linkedList);
    }

    private static int a(LinkedList<i> linkedList, i iVar) {
        if (c.isDebugMode()) {
            Log.v(f2624a, "method:" + iVar);
        }
        i peek = linkedList.isEmpty() ? null : linkedList.peek();
        if (peek != null && peek.methodId == iVar.methodId && peek.depth == iVar.depth && iVar.depth != 0) {
            iVar.durTime = iVar.durTime == 5000 ? peek.durTime : iVar.durTime;
            peek.mergeMore(iVar.durTime);
            return peek.durTime;
        }
        linkedList.push(iVar);
        return iVar.durTime;
    }

    private static void a(b bVar) {
        if (bVar.f2628c.isEmpty()) {
            return;
        }
        int size = bVar.f2628c.size();
        b[] bVarArr = new b[size];
        bVar.f2628c.toArray(bVarArr);
        bVar.f2628c.clear();
        for (int i = 0; i < size; i++) {
            b bVar2 = bVarArr[i];
            bVar.f2628c.addFirst(bVar2);
            a(bVar2);
        }
    }

    private static void a(b bVar, LinkedList<i> linkedList) {
        LinkedList linkedList2 = new LinkedList();
        while (bVar != null) {
            if (bVar.f2626a != null) {
                linkedList.add(bVar.f2626a);
            }
            LinkedList<b> linkedList3 = bVar.f2628c;
            if (!linkedList3.isEmpty()) {
                for (int size = linkedList3.size() - 1; size >= 0; size--) {
                    linkedList2.add(linkedList3.get(size));
                }
            }
            bVar = (b) linkedList2.pollLast();
        }
    }

    public static int stackToTree(LinkedList<i> linkedList, b bVar) {
        ListIterator<i> listIterator = linkedList.listIterator(0);
        b bVar2 = null;
        int i = 0;
        while (listIterator.hasNext()) {
            b bVar3 = new b(listIterator.next(), bVar2);
            i++;
            if (bVar2 == null && bVar3.a() != 0) {
                if (c.isDebugMode()) {
                    g.e(f2624a, "[stackToTree] SceneMethodsInfo begin error! why the first node'depth is not 0!", new Object[0]);
                }
                return 0;
            }
            int a2 = bVar3.a();
            if (bVar2 == null || a2 == 0) {
                bVar.b(bVar3);
            } else if (bVar2.a() >= a2) {
                while (bVar2 != null && bVar2.a() > a2) {
                    bVar2 = bVar2.f2627b;
                }
                if (bVar2 != null) {
                    if (bVar2.f2627b != null) {
                        bVar3.f2627b = bVar2.f2627b;
                        bVar2.f2627b.b(bVar3);
                    }
                }
            } else {
                bVar2.b(bVar3);
            }
            bVar2 = bVar3;
        }
        g.i("SceneMethodsInfo", "[stackToTree] count [%d] ", Integer.valueOf(i));
        return i;
    }

    public static long stackToString(LinkedList<i> linkedList, StringBuilder sb) {
        Iterator<i> it = linkedList.iterator();
        long j = 0;
        while (it.hasNext()) {
            i next = it.next();
            sb.append(next.toString());
            sb.append('\n');
            if (j < next.durTime) {
                j = next.durTime;
            }
        }
        return j;
    }

    public static int countTreeNode(b bVar) {
        int size = bVar.f2628c.size();
        Iterator<b> it = bVar.f2628c.iterator();
        while (it.hasNext()) {
            size += countTreeNode(it.next());
        }
        return size;
    }

    /* compiled from: TraceDataUtils.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        i f2626a;

        /* renamed from: b, reason: collision with root package name */
        b f2627b;

        /* renamed from: c, reason: collision with root package name */
        LinkedList<b> f2628c = new LinkedList<>();

        b(i iVar, b bVar) {
            this.f2626a = iVar;
            this.f2627b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int a() {
            i iVar = this.f2626a;
            if (iVar == null) {
                return 0;
            }
            return iVar.depth;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(b bVar) {
            this.f2628c.addFirst(bVar);
        }

        private boolean b() {
            return this.f2628c.isEmpty();
        }
    }

    public static void printTree(b bVar, StringBuilder sb) {
        sb.append("|*   TraceStack: ");
        sb.append("\n");
        printTree(bVar, 0, sb, "|*        ");
    }

    public static void printTree(b bVar, int i, StringBuilder sb, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        for (int i2 = 0; i2 <= i; i2++) {
            sb2.append("    ");
        }
        for (int i3 = 0; i3 < bVar.f2628c.size(); i3++) {
            b bVar2 = bVar.f2628c.get(i3);
            sb.append(sb2.toString());
            sb.append(bVar2.f2626a.methodId);
            sb.append("[");
            sb.append(bVar2.f2626a.durTime);
            sb.append("]");
            sb.append("\n");
            if (!bVar2.f2628c.isEmpty()) {
                printTree(bVar2, i + 1, sb, str);
            }
        }
    }

    public static void trimStack(List<i> list, int i) {
        ListIterator<i> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            i previous = listIterator.previous();
            if (previous != null && previous.durTime < i) {
                listIterator.remove();
            }
        }
    }

    public static void trimStack(List<i> list, int i, InterfaceC0097a interfaceC0097a) {
        if (i < 0) {
            list.clear();
            return;
        }
        int size = list.size();
        int i2 = 1;
        while (size > i) {
            ListIterator<i> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                if (interfaceC0097a.isFilter(listIterator.previous().durTime, i2)) {
                    listIterator.remove();
                    size--;
                    if (size <= i) {
                        return;
                    }
                }
            }
            size = list.size();
            i2++;
            if (interfaceC0097a.getFilterMaxCount() < i2) {
                break;
            }
        }
        int size2 = list.size();
        if (size2 > i) {
            interfaceC0097a.fallback(list, size2);
        }
    }

    public static void simplyTrimStack(List<i> list, int i) {
        if (i < 0) {
            list.clear();
            return;
        }
        ListIterator<i> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (listIterator.previous().durTime < i) {
                listIterator.remove();
            }
        }
    }

    @Deprecated
    public static String getTreeKey(List<i> list, final int i) {
        StringBuilder sb = new StringBuilder();
        LinkedList linkedList = new LinkedList(list);
        trimStack(linkedList, i, new InterfaceC0097a() { // from class: com.bytedance.perf.collector.a.1
            @Override // com.bytedance.perf.collector.a.InterfaceC0097a
            public int getFilterMaxCount() {
                return 60;
            }

            @Override // com.bytedance.perf.collector.a.InterfaceC0097a
            public boolean isFilter(long j, int i2) {
                return j < ((long) (i2 * 5));
            }

            @Override // com.bytedance.perf.collector.a.InterfaceC0097a
            public void fallback(List<i> list2, int i2) {
                if (c.isDebugMode()) {
                    g.w(a.f2624a, "[getTreeKey] size:%s targetSize:%s", Integer.valueOf(i2), Integer.valueOf(i));
                }
                ListIterator<i> listIterator = list2.listIterator(Math.min(i2, i));
                while (listIterator.hasNext()) {
                    listIterator.next();
                    listIterator.remove();
                }
            }
        });
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sb.append(((i) it.next()).methodId + "|");
        }
        return sb.toString();
    }

    public static String getTreeKey(List<i> list, long j) {
        StringBuilder sb = new StringBuilder();
        long j2 = ((float) j) * 0.3f;
        LinkedList linkedList = new LinkedList();
        for (i iVar : list) {
            if (iVar.durTime >= j2) {
                linkedList.add(iVar);
            }
        }
        Collections.sort(linkedList, new Comparator<i>() { // from class: com.bytedance.perf.collector.a.2
            @Override // java.util.Comparator
            public int compare(i iVar2, i iVar3) {
                return KeyCycleOscillator$1$$ExternalSyntheticBackport0.m((iVar3.depth + 1) * iVar3.durTime, (iVar2.depth + 1) * iVar2.durTime);
            }
        });
        if (linkedList.isEmpty() && !list.isEmpty()) {
            linkedList.add(list.get(0));
        } else if (linkedList.size() > 1 && ((i) linkedList.peek()).methodId == 1048574) {
            linkedList.removeFirst();
        }
        Iterator it = linkedList.iterator();
        if (it.hasNext()) {
            sb.append(((i) it.next()).methodId + "\n");
        }
        return sb.toString();
    }
}
