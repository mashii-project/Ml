package com.bytedance.apm6.cpu.exception;

import com.bytedance.librarian.c;
import java.util.Arrays;

/* compiled from: ThreadExceptionItem.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private int f1405a;

    /* renamed from: b, reason: collision with root package name */
    private String f1406b;

    /* renamed from: c, reason: collision with root package name */
    private long f1407c;
    private double d;
    private String e;
    private String f;

    /* renamed from: g, reason: collision with root package name */
    private StackTraceElement f1408g;
    private long h;
    private int i;

    public StackTraceElement getFirstElement() {
        return this.f1408g;
    }

    public void setFirstElement(StackTraceElement stackTraceElement) {
        this.f1408g = stackTraceElement;
    }

    public int getPriority() {
        return this.i;
    }

    public void setPriority(int i) {
        this.i = i;
    }

    public String getWeight() {
        return this.e;
    }

    public void setWeight(String str) {
        this.e = str;
    }

    public long getProcessCpuTime() {
        return this.h;
    }

    public void setProcessCpuTime(long j) {
        this.h = j;
    }

    public String getStack() {
        return this.f;
    }

    public void setStack(String str) {
        this.f = str;
    }

    public double getCpuUsage() {
        return this.d;
    }

    public void setCpuUsage(double d) {
        this.d = d;
    }

    public int getThreadId() {
        return this.f1405a;
    }

    public void setThreadId(int i) {
        this.f1405a = i;
    }

    public String getThreadName() {
        return this.f1406b;
    }

    public void setThreadName(String str) {
        this.f1406b = str;
    }

    public long getThreadCpuTime() {
        return this.f1407c;
    }

    public void setThreadCpuTime(long j) {
        this.f1407c = j;
    }

    public String getKey() {
        return this.f1406b + c.a.SEPARATOR + this.f1405a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return getThreadId() == jVar.getThreadId() && getThreadName().equals(jVar.getThreadName());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(getThreadId()), getThreadName()});
    }

    public String toString() {
        return "ThreadExceptionItem{threadId=" + this.f1405a + ", threadName='" + this.f1406b + "', threadCpuTime=" + this.f1407c + ", processCpuTime=" + this.h + ", cpuUsage=" + this.d + ", weight=" + this.e + ", nice=" + this.i + '}';
    }
}
