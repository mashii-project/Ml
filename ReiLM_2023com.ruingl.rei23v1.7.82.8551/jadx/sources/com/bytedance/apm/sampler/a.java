package com.bytedance.apm.sampler;

import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.apm.perf.e;
import com.bytedance.apm.samplers.b;

/* compiled from: DefaultSampler.java */
/* loaded from: classes.dex */
public class a implements b {
    @Override // com.bytedance.apm.samplers.b
    public boolean getLogTypeSwitch(String str) {
        return ApmDelegate.getInstance().getLogTypeSwitch(str);
    }

    @Override // com.bytedance.apm.samplers.b
    public boolean getServiceSwitch(String str) {
        return ApmDelegate.getInstance().getServiceNameSwitch(str);
    }

    @Override // com.bytedance.apm.samplers.b
    public boolean getMetricSwitch(String str) {
        return ApmDelegate.getInstance().getMetricsTypeSwitch(str);
    }

    @Override // com.bytedance.apm.samplers.b
    public boolean getPerfAllowSwitch(String str) {
        return e.getInstance().getPerfAllowSwitch(str);
    }

    @Override // com.bytedance.apm.samplers.b
    public boolean getPerfFpsAllowSwitch(String str, String str2) {
        return e.getInstance().getPerfFpsAllowSwitch(str, str2);
    }

    @Override // com.bytedance.apm.samplers.b
    public boolean getPerfSecondStageSwitch(String str) {
        return e.getInstance().getPerfSecondStageSwitch(str);
    }
}
