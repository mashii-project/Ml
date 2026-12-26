package com.bytedance.apm.block;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.services.apm.api.IActivityLifeObserver;

/* compiled from: BlockDetector.java */
/* loaded from: classes.dex */
public class c extends a implements com.bytedance.apm.i, IActivityLifeObserver {

    /* renamed from: a, reason: collision with root package name */
    private static final String f634a = "BlockDetector";

    /* renamed from: b, reason: collision with root package name */
    private boolean f635b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f636c;
    private k d = k.a();

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onActivityPause(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onActivityResume(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onChange(Activity activity, Fragment fragment) {
    }

    public void init() {
        ActivityLifeObserver.getInstance().register(this);
        com.bytedance.apm.j.addListener(this);
        this.d.init();
        com.bytedance.apm.block.trace.g.getMonitor().addObserver(this);
        this.f635b = true;
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm.logging.e.d(f634a, "BlockDetector init: ");
        }
    }

    @Override // com.bytedance.apm.i
    public void onRefresh(com.bytedance.apm.config.g gVar) {
        if (gVar == null) {
            return;
        }
        long blockThreshold = gVar.getBlockThreshold();
        long seriousBlockThreshold = gVar.getSeriousBlockThreshold();
        boolean isEnableGfxMonitor = gVar.isEnableGfxMonitor();
        boolean isBlockDumpStackEnable = gVar.isBlockDumpStackEnable();
        this.d.setEnableGfxMonitor(isEnableGfxMonitor);
        this.d.setBlockInterval(blockThreshold);
        this.d.setSeriousBlockInterval(seriousBlockThreshold);
        this.d.setEnableDumpStack(isBlockDumpStackEnable);
        this.d.setNeedMonitorBlock(com.bytedance.apm.c.isNeedSalvage() || gVar.isBlockEnableUpload());
        this.d.setNeedMonitorSeriousBlock(com.bytedance.apm.c.isNeedSalvage() || gVar.isSeriousBlockEnableUpload());
    }

    public void start() {
        if (!this.f635b || this.f636c) {
            return;
        }
        this.f636c = true;
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm.logging.e.d(f634a, "BlockDetector start: ");
        }
    }

    public void stop() {
        if (this.f636c) {
            this.f636c = false;
            this.d.printEnd(false);
            if (com.bytedance.apm.c.isDebugMode()) {
                com.bytedance.apm.logging.e.d(f634a, "BlockDetector stop: ");
            }
        }
    }

    @Override // com.bytedance.apm.block.a
    public void dispatchEnd(long j, long j2, long j3, long j4, boolean z) {
        super.dispatchEnd(j, j2, j3, j4, z);
        if (this.f636c) {
            this.d.printEnd(z);
        }
    }

    @Override // com.bytedance.apm.block.a
    public void dispatchBegin(String str) {
        super.dispatchBegin(str);
        if (this.f636c) {
            this.d.printStart(str);
        }
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onBackground(Activity activity) {
        stop();
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onFront(Activity activity) {
        start();
    }

    public void setBlockThresholdMs(long j) {
        this.d.setBlockInterval(j);
    }

    public void setWithSeriousBlockDetect(boolean z) {
        this.d.setWithSeriousBlock(z);
    }
}
