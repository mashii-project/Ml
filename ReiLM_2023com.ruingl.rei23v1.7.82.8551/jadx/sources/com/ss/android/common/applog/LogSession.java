package com.ss.android.common.applog;

/* compiled from: DataTypes.java */
/* loaded from: classes3.dex */
class LogSession {
    public boolean active;
    public String app_version;
    public int duration;
    public long eventIndex;
    public long id;
    public boolean launch_sent;
    public boolean non_page;
    public long pausetime;
    public long timestamp;
    public String value;
    public int version_code;

    public String toString() {
        return "session: " + this.value + ", " + this.timestamp + ", " + this.non_page;
    }
}
