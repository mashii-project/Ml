package com.bytedance.apm.agent.instrumentation.io;

import java.util.EventObject;

/* compiled from: StreamCompleteEvent.java */
/* loaded from: classes.dex */
public final class c extends EventObject {

    /* renamed from: a, reason: collision with root package name */
    private static final long f396a = 1;

    /* renamed from: b, reason: collision with root package name */
    private final long f397b;

    /* renamed from: c, reason: collision with root package name */
    private final Exception f398c;

    public c(Object obj, long j, Exception exc) {
        super(obj);
        this.f397b = j;
        this.f398c = exc;
    }

    public c(Object obj, long j) {
        this(obj, j, null);
    }

    public long getBytes() {
        return this.f397b;
    }

    public Exception getException() {
        return this.f398c;
    }

    public boolean isError() {
        return this.f398c != null;
    }
}
