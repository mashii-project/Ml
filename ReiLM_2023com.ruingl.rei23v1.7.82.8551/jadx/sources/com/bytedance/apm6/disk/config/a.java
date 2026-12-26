package com.bytedance.apm6.disk.config;

import java.util.List;

/* compiled from: DiskConfig.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private boolean f1436a;

    /* renamed from: b, reason: collision with root package name */
    private long f1437b;

    /* renamed from: c, reason: collision with root package name */
    private long f1438c;
    private long d;
    private int e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f1439g;
    private int h;
    private long i;
    private List<String> j;
    private List<String> k;
    private boolean l;

    public boolean isEnable() {
        return this.f1436a;
    }

    public void setEnable(boolean z) {
        this.f1436a = z;
    }

    public void setSample(boolean z) {
        this.l = z;
    }

    public boolean isSample() {
        return this.l;
    }

    public long getDiskThresholdBytes() {
        return this.f1437b;
    }

    public void setDiskThresholdBytes(long j) {
        this.f1437b = j;
    }

    public long getFolderThresholdBytes() {
        return this.f1438c;
    }

    public void setFolderThresholdBytes(long j) {
        this.f1438c = j;
    }

    public long getFileThresholdBytes() {
        return this.d;
    }

    public void setFileThresholdBytes(long j) {
        this.d = j;
    }

    public int getReportMaxCount() {
        return this.e;
    }

    public void setReportMaxCount(int i) {
        this.e = i;
    }

    public int getReportMaxOutdatedCount() {
        return this.f;
    }

    public void setReportMaxOutdatedCount(int i) {
        this.f = i;
    }

    public int getReportMaxTopCount() {
        return this.f1439g;
    }

    public void setReportMaxTopCount(int i) {
        this.f1439g = i;
    }

    public int getReportExceptionDirMaxCount() {
        return this.h;
    }

    public void setReportExceptionDirMaxCount(int i) {
        this.h = i;
    }

    public void setOutdatedIntervalMs(long j) {
        this.i = j;
    }

    public long getOutdatedIntervalMs() {
        return this.i;
    }

    public List<String> getCustomRelativePaths() {
        return this.j;
    }

    public void setCustomRelativePaths(List<String> list) {
        this.j = list;
    }

    public List<String> getIgnoredRelativePaths() {
        return this.k;
    }

    public void setIgnoredRelativePaths(List<String> list) {
        this.k = list;
    }

    public String toString() {
        return "DiskConfig{isEnable=" + this.f1436a + ", diskThresholdBytes=" + this.f1437b + ", folderThresholdBytes=" + this.f1438c + ", fileThresholdBytes=" + this.d + ", reportMaxCount=" + this.e + ", reportMaxOutdatedCount=" + this.f + ", reportMaxTopCount=" + this.f1439g + ", reportExceptionDirMaxCount=" + this.h + ", outdatedIntervalMs=" + this.i + ", customRelativePaths=" + this.j + ", ignoredRelativePaths=" + this.k + ", isSample=" + this.l + '}';
    }
}
