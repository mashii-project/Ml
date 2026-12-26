package com.bytedance.crash.nativecrash;

import android.text.TextUtils;
import com.bytedance.crash.util.u;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CrashHeader.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, String> f1954a;

    public b(File file) {
        String nativeCrashHeader;
        File nativeCrashHeaderFile = u.getNativeCrashHeaderFile(file);
        if (!nativeCrashHeaderFile.exists() || nativeCrashHeaderFile.length() == 0 || (nativeCrashHeader = NativeImpl.getNativeCrashHeader(nativeCrashHeaderFile.getAbsolutePath())) == null) {
            return;
        }
        String[] split = nativeCrashHeader.split("\n");
        this.f1954a = new HashMap();
        for (String str : split) {
            String[] split2 = str.split("=");
            if (split2.length == 2) {
                this.f1954a.put(split2[0], split2[1]);
            }
        }
    }

    public boolean isUsable() {
        Map<String, String> map = this.f1954a;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(this.f1954a.get("process_name")) || TextUtils.isEmpty(this.f1954a.get(com.bytedance.crash.entity.b.CRASH_THREAD_NAME)) || TextUtils.isEmpty(this.f1954a.get("pid")) || TextUtils.isEmpty(this.f1954a.get(com.bytedance.crash.entity.b.TID)) || TextUtils.isEmpty(this.f1954a.get("start_time")) || TextUtils.isEmpty(this.f1954a.get("crash_time"))) {
            return false;
        }
        return !TextUtils.isEmpty(this.f1954a.get(com.bytedance.crash.entity.b.SIGNAL_LINE));
    }

    public String getCrashContent() {
        Map<String, String> map = this.f1954a;
        return (map == null || map.isEmpty()) ? "" : this.f1954a.get(com.bytedance.crash.entity.b.SIGNAL_LINE);
    }

    public String a() {
        Map<String, String> map = this.f1954a;
        return (map == null || map.isEmpty()) ? "" : this.f1954a.get("process_name");
    }

    public Map<String, String> getMap() {
        return this.f1954a;
    }
}
