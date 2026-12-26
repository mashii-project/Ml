package com.bytedance.apm.trace.model.wrapper;

import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: SerialTracingWrapper.java */
/* loaded from: classes.dex */
public class c extends a {

    /* renamed from: c, reason: collision with root package name */
    protected d f1173c;
    private AtomicBoolean d;
    private Map<String, Deque<com.bytedance.apm.trace.api.a>> e;
    private Map<String, Deque<com.bytedance.apm.trace.api.c>> f;

    public c(com.bytedance.apm.trace.api.d dVar) {
        super(dVar);
        this.d = new AtomicBoolean(false);
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
    }

    @Override // com.bytedance.apm.trace.model.wrapper.a, com.bytedance.apm.trace.api.wrapper.a
    public void start() {
        if (this.d.get()) {
            return;
        }
        super.start();
        d dVar = new d();
        this.f1173c = dVar;
        dVar.startTrace();
        this.d.set(true);
    }

    @Override // com.bytedance.apm.trace.model.wrapper.a, com.bytedance.apm.trace.api.wrapper.a
    public void startWithCross() {
        if (this.d.get()) {
            return;
        }
        super.startWithCross();
        d dVar = new d();
        this.f1173c = dVar;
        dVar.startTrace();
        this.d.set(true);
    }

    @Override // com.bytedance.apm.trace.model.wrapper.a, com.bytedance.apm.trace.api.wrapper.a
    public void end() {
        if (this.d.get()) {
            this.d.set(false);
            super.end();
            this.f1173c.endTrace();
        }
    }

    @Override // com.bytedance.apm.trace.model.wrapper.a, com.bytedance.apm.trace.api.wrapper.a
    public void end(long j) {
        if (this.d.get()) {
            this.d.set(false);
            super.end(j);
            this.f1173c.endTrace();
        }
    }

    @Override // com.bytedance.apm.trace.model.wrapper.a, com.bytedance.apm.trace.api.wrapper.a
    public void cancel() {
        if (this.d.get()) {
            this.d.set(false);
            super.cancel();
            this.f1173c.endTrace();
        }
    }

    @Override // com.bytedance.apm.trace.model.wrapper.a, com.bytedance.apm.trace.api.wrapper.a
    public void addTracingTag(String str, String str2) {
        if (this.d.get()) {
            super.addTracingTag(str, str2);
        }
    }

    @Override // com.bytedance.apm.trace.api.wrapper.a
    public com.bytedance.apm.trace.api.c createWindowSpan(String str) {
        if (!this.d.get()) {
            com.bytedance.apm.launch.b.getInstance().logE(str + " is start after Trace finish not Trace not being !!!!!, it will be ignore!!!!");
            return null;
        }
        a(this.f1170b);
        com.bytedance.apm.trace.api.c createWindowSpan = this.f1169a.createWindowSpan(str);
        if (createWindowSpan != null) {
            Deque<com.bytedance.apm.trace.api.c> deque = this.f.get(str);
            if (deque == null) {
                deque = new LinkedList<>();
                this.f.put(str, deque);
            }
            deque.push(createWindowSpan);
        }
        return createWindowSpan;
    }

    @Override // com.bytedance.apm.trace.api.wrapper.a
    public void endWindowSpan(String str, long j, long j2) {
        if (!this.d.get()) {
            com.bytedance.apm.launch.b.getInstance().logE(str + " is end after Trace finish not Trace not being !!!!!, it will be ignore!!!!");
            return;
        }
        a(this.f1170b);
        Deque<com.bytedance.apm.trace.api.c> deque = this.f.get(str);
        com.bytedance.apm.trace.api.c cVar = null;
        if (deque != null && !deque.isEmpty()) {
            cVar = deque.pop();
        }
        if (cVar != null) {
            this.f1173c.startSpan(cVar);
            cVar.endWindowSpan(j, j2);
            this.f1173c.endSpan();
        }
    }

    @Override // com.bytedance.apm.trace.api.wrapper.a
    public void createAndEndWindowSpan(String str, long j, long j2) {
        if (!this.d.get()) {
            com.bytedance.apm.launch.b.getInstance().logE(str + " is create after Trace finish not Trace not being !!!!!, it will be ignore!!!!");
            return;
        }
        a(this.f1170b);
        com.bytedance.apm.trace.api.c createWindowSpan = this.f1169a.createWindowSpan(str);
        if (createWindowSpan != null) {
            this.f1173c.startSpan(createWindowSpan);
            createWindowSpan.endWindowSpan(j, j2);
            this.f1173c.endSpan();
        }
    }

    @Override // com.bytedance.apm.trace.api.wrapper.a
    public com.bytedance.apm.trace.api.a startSpan(String str) {
        if (!this.d.get()) {
            com.bytedance.apm.launch.b.getInstance().logE(str + " is start after Trace finish not Trace not being !!!!!, it will be ignore!!!!");
            return null;
        }
        a(this.f1170b);
        com.bytedance.apm.trace.api.a createSpan = this.f1169a.createSpan(str);
        if (createSpan != null) {
            Deque<com.bytedance.apm.trace.api.a> deque = this.e.get(str);
            if (deque == null) {
                deque = new LinkedList<>();
                this.e.put(str, deque);
            }
            deque.push(createSpan);
            this.f1173c.startSpan(createSpan);
            createSpan.startSpan();
        }
        return createSpan;
    }

    @Override // com.bytedance.apm.trace.api.wrapper.a
    public void endSpan(String str) {
        if (!this.d.get()) {
            com.bytedance.apm.launch.b.getInstance().logE(str + " is end after Trace finish not Trace not being !!!!!, it will be ignore!!!!");
            return;
        }
        a(this.f1170b);
        Deque<com.bytedance.apm.trace.api.a> deque = this.e.get(str);
        com.bytedance.apm.trace.api.a aVar = null;
        if (deque != null && !deque.isEmpty()) {
            aVar = deque.pop();
        }
        if (aVar != null) {
            aVar.endSpan();
            this.f1173c.endSpan();
        }
    }
}
