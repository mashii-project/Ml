package com.bytedance.crash.runtime.config;

import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.entity.Header;
import java.util.List;
import java.util.Map;

/* compiled from: ConfigPropGetter.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    private static final b f2043b = new b() { // from class: com.bytedance.crash.runtime.config.b.1

        /* renamed from: a, reason: collision with root package name */
        Header f2045a;

        @Override // com.bytedance.crash.runtime.config.b
        public Object getTagValue(String str) {
            return null;
        }

        @Override // com.bytedance.crash.runtime.config.b
        public Object getHeaderValue(String str) {
            if (this.f2045a == null) {
                this.f2045a = Header.createHeaderCurrent(NpthBus.getApplicationContext());
            }
            return this.f2045a.getHeaderJson().opt(str);
        }

        @Override // com.bytedance.crash.runtime.config.b
        public Object getCustomValue(CrashType crashType, String str) {
            List<AttachUserData> attachUserData = NpthBus.getCallCenter().getAttachUserData(crashType);
            if (attachUserData == null) {
                return null;
            }
            for (int i = 0; i < attachUserData.size(); i++) {
                try {
                    Map<? extends String, ? extends String> userData = attachUserData.get(i).getUserData(crashType);
                    if (userData != null && userData.containsKey(str)) {
                        return userData.get(str);
                    }
                } catch (Throwable unused) {
                }
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private b f2044a;

    public b() {
        this(f2043b);
    }

    b(b bVar) {
        this.f2044a = bVar;
    }

    public Object getHeaderValue(String str) {
        b bVar = this.f2044a;
        if (bVar != null) {
            return bVar.getHeaderValue(str);
        }
        return null;
    }

    public Object getCustomValue(CrashType crashType, String str) {
        b bVar = this.f2044a;
        if (bVar != null) {
            return bVar.getCustomValue(crashType, str);
        }
        return null;
    }

    public Object getTagValue(String str) {
        b bVar = this.f2044a;
        if (bVar != null) {
            return bVar.getTagValue(str);
        }
        return null;
    }

    public Object getLimitInfo(String str) {
        b bVar = this.f2044a;
        if (bVar != null) {
            return bVar.getLimitInfo(str);
        }
        return null;
    }

    public Object getJavaInfo(String str) {
        b bVar = this.f2044a;
        if (bVar != null) {
            return bVar.getJavaInfo(str);
        }
        return null;
    }
}
