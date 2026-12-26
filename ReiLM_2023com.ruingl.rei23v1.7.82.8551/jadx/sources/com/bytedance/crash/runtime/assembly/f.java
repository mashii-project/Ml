package com.bytedance.crash.runtime.assembly;

import android.content.Context;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.nativecrash.NativeCrashCollector;
import com.bytedance.crash.util.aa;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NativeCrashAssembly.java */
/* loaded from: classes.dex */
public class f extends b {
    @Override // com.bytedance.crash.runtime.assembly.b
    protected boolean b() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Context context, a aVar, BatteryWatcher batteryWatcher) {
        super(CrashType.NATIVE, context, aVar, batteryWatcher);
    }

    @Override // com.bytedance.crash.runtime.assembly.b
    public com.bytedance.crash.entity.b assemblyCrashBodyInner(int i, com.bytedance.crash.entity.b bVar) {
        com.bytedance.crash.entity.b assemblyCrashBodyInner = super.assemblyCrashBodyInner(i, bVar);
        if (i == 0) {
            Header createHeader = Header.createHeader(this.f2026b);
            createHeader.expandCommonParams();
            assemblyCrashBodyInner.setHeader(createHeader);
            aa.packUniqueKey(assemblyCrashBodyInner, createHeader, this.f2025a);
        } else if (i == 1) {
            Header header = assemblyCrashBodyInner.getHeader();
            header.setDeviceId();
            header.setUserId();
        } else if (i == 2) {
            Header.addRuntimeHeader(assemblyCrashBodyInner.getHeader());
        }
        return assemblyCrashBodyInner;
    }

    @Override // com.bytedance.crash.runtime.assembly.b
    public int priorCount() {
        return NativeCrashCollector.priorCount();
    }
}
