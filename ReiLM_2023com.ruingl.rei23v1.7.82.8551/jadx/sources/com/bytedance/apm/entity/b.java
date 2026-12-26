package com.bytedance.apm.entity;

/* compiled from: BatteryLogEntity.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private long f804a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f805b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f806c;
    private String d;
    private long e;
    private String f;

    /* renamed from: g, reason: collision with root package name */
    private long f807g;
    private String h;
    private boolean i;
    private String j;
    private boolean k;
    public long time;
    public String type;

    public b() {
    }

    public b(boolean z, long j, String str) {
        this.f805b = z;
        this.time = j;
        this.type = str;
    }

    public b(boolean z, long j, String str, long j2) {
        this.f805b = z;
        this.time = j;
        this.type = str;
        this.e = j2;
    }

    public b(boolean z, long j, String str, boolean z2) {
        this.f805b = z;
        this.time = j;
        this.type = str;
        this.f806c = z2;
    }

    public b(boolean z, long j, String str, boolean z2, String str2) {
        this.f805b = z;
        this.time = j;
        this.type = str;
        this.f806c = z2;
        this.d = str2;
    }

    public b(boolean z, long j, String str, boolean z2, String str2, long j2) {
        this.f805b = z;
        this.time = j;
        this.type = str;
        this.f806c = z2;
        this.d = str2;
        this.e = j2;
    }

    public b(boolean z, long j, String str, boolean z2, String str2, long j2, String str3) {
        this.f805b = z;
        this.time = j;
        this.type = str;
        this.f806c = z2;
        this.d = str2;
        this.e = j2;
        this.f = str3;
    }

    public void setScene(String str) {
        this.d = str;
    }

    public boolean isFront() {
        return this.f805b;
    }

    public boolean isBack() {
        return !this.f805b;
    }

    public boolean isOn() {
        return this.f806c;
    }

    public boolean isOff() {
        return !this.f806c;
    }

    public long getAccumulation() {
        return this.e;
    }

    public long getTime() {
        return this.time;
    }

    public String getType() {
        return this.type;
    }

    public boolean isStatus() {
        return this.f806c;
    }

    public String getScene() {
        return this.d;
    }

    public String getSource() {
        return this.f;
    }

    public void setVersionId(long j) {
        this.f807g = j;
    }

    public long getVersionId() {
        return this.f807g;
    }

    public String getProcessName() {
        return this.h;
    }

    public void setProcessName(String str) {
        this.h = str;
    }

    public boolean isMainProcess() {
        return this.i;
    }

    public void setMainProcess(boolean z) {
        this.i = z;
    }

    public String getStartUuid() {
        return this.j;
    }

    public void setStartUuid(String str) {
        this.j = str;
    }

    public boolean isDeleteFlag() {
        return this.k;
    }

    public void setDeleteFlag(boolean z) {
        this.k = z;
    }

    public long getId() {
        return this.f804a;
    }

    public void setId(long j) {
        this.f804a = j;
    }

    public void setAccumulation(long j) {
        this.e = j;
    }

    public String toString() {
        return "BatteryLogEntity{id=" + this.f804a + ", front=" + this.f805b + ", time=" + this.time + ", type='" + this.type + "', status=" + this.f806c + ", scene='" + this.d + "', accumulation=" + this.e + ", source='" + this.f + "', versionId=" + this.f807g + ", processName='" + this.h + "', mainProcess=" + this.i + ", startUuid='" + this.j + "', deleteFlag=" + this.k + '}';
    }
}
