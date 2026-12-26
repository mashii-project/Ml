package com.bytedance.crash.runtime.assembly;

import android.content.Context;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.util.aa;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JavaCrashAssembly.java */
/* loaded from: classes.dex */
public class e extends b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Context context, a aVar, BatteryWatcher batteryWatcher, boolean z) {
        super(z ? CrashType.LAUNCH : CrashType.JAVA, context, aVar, batteryWatcher);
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
        } else if (i == 5) {
            Header.addOtherHeader(assemblyCrashBodyInner.getHeader());
        }
        return assemblyCrashBodyInner;
    }
}
