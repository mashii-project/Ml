package com.bytedance.apm.agent.logging;

/* compiled from: DefaultAgentLog.java */
/* loaded from: classes.dex */
public class e implements a {

    /* renamed from: a, reason: collision with root package name */
    private a f425a = new f();

    public void setImpl(a aVar) {
        synchronized (this) {
            this.f425a = aVar;
        }
    }

    @Override // com.bytedance.apm.agent.logging.a
    public void audit(String str) {
        synchronized (this) {
            this.f425a.audit(str);
        }
    }

    @Override // com.bytedance.apm.agent.logging.a
    public void debug(String str) {
        synchronized (this) {
            this.f425a.debug(str);
        }
    }

    @Override // com.bytedance.apm.agent.logging.a
    public void info(String str) {
        synchronized (this) {
            this.f425a.info(str);
        }
    }

    @Override // com.bytedance.apm.agent.logging.a
    public void verbose(String str) {
        synchronized (this) {
            this.f425a.verbose(str);
        }
    }

    @Override // com.bytedance.apm.agent.logging.a
    public void warning(String str) {
        synchronized (this) {
            this.f425a.warning(str);
        }
    }

    @Override // com.bytedance.apm.agent.logging.a
    public void error(String str) {
        synchronized (this) {
            this.f425a.error(str);
        }
    }

    @Override // com.bytedance.apm.agent.logging.a
    public void error(String str, Throwable th) {
        synchronized (this) {
            this.f425a.error(str, th);
        }
    }

    @Override // com.bytedance.apm.agent.logging.a
    public int getLevel() {
        int level;
        synchronized (this) {
            level = this.f425a.getLevel();
        }
        return level;
    }

    @Override // com.bytedance.apm.agent.logging.a
    public void setLevel(int i) {
        synchronized (this) {
            this.f425a.setLevel(i);
        }
    }
}
