package com.bytedance.crash.runtime.assembly;

import android.content.Context;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.util.aa;

/* compiled from: BaseCrashAssembly.java */
/* loaded from: classes.dex */
public class c extends b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public c(CrashType crashType, Context context, a aVar, BatteryWatcher batteryWatcher) {
        super(crashType, context, aVar, batteryWatcher);
    }

    @Override // com.bytedance.crash.runtime.assembly.b
    public com.bytedance.crash.entity.b assemblyCrashBody(com.bytedance.crash.entity.b bVar) {
        com.bytedance.crash.entity.b assemblyCrashBody = super.assemblyCrashBody(bVar);
        Header createHeader = Header.createHeader(this.f2026b);
        Header.addRuntimeHeader(createHeader);
        Header.addOtherHeader(createHeader);
        createHeader.expandCommonParams();
        createHeader.setDeviceId();
        createHeader.setUserId();
        assemblyCrashBody.setHeader(createHeader);
        assemblyCrashBody.put("process_name", com.bytedance.crash.util.b.getCurProcessName(this.f2026b));
        aa.packUniqueKey(assemblyCrashBody, createHeader, this.f2025a);
        return assemblyCrashBody;
    }
}
