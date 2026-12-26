package com.bytedance.apm.agent.instrumentation.okhttp3;

import okhttp3.Call;
import okhttp3.EventListener;

/* compiled from: OkHttpEventFactory.java */
/* loaded from: classes.dex */
public class c implements EventListener.Factory {
    public EventListener.Factory originFactory;

    public c(EventListener.Factory factory) {
        this.originFactory = factory;
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        EventListener.Factory factory = this.originFactory;
        return new d(factory != null ? factory.create(call) : null);
    }
}
