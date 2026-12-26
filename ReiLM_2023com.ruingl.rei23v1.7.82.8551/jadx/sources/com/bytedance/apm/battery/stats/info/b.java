package com.bytedance.apm.battery.stats.info;

/* compiled from: BaseHookInfo.java */
/* loaded from: classes.dex */
public abstract class b {
    public StackTraceElement[] elements;
    public long endTime;
    public long startTime;
    public String threadName;

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a() {
        StringBuilder sb = new StringBuilder();
        for (int i = 9; i < this.elements.length; i++) {
            sb.append("\tat ");
            sb.append(this.elements[i].toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
