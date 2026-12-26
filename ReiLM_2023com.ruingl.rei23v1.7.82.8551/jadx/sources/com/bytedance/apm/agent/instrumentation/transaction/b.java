package com.bytedance.apm.agent.instrumentation.transaction;

import com.bytedance.apm.util.am;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TransactionState.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final com.bytedance.apm.agent.logging.a f416a = com.bytedance.apm.agent.logging.b.getAgentLog();

    /* renamed from: b, reason: collision with root package name */
    private String f417b;
    private long d;
    private long e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f419g;
    private long h;
    private long i;
    private String k;
    private String m;
    private com.bytedance.apm.agent.instrumentation.transaction.a o;

    /* renamed from: c, reason: collision with root package name */
    private String f418c = "unknown";
    private String j = "unknown";
    private a n = a.READY;
    private JSONObject l = new JSONObject();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TransactionState.java */
    /* loaded from: classes.dex */
    public enum a {
        READY,
        SENT,
        COMPLETE
    }

    public long getStartTime() {
        return this.d;
    }

    public void setStartTime(long j) {
        this.d = j;
    }

    public void setUrl(String str) {
        if (this.m == null) {
            this.m = str;
        }
        String sanitizeUrl = am.sanitizeUrl(str);
        if (sanitizeUrl == null) {
            return;
        }
        if (!isSent()) {
            this.f417b = sanitizeUrl;
            return;
        }
        f416a.warning("setUrl(...) called on TransactionState in " + this.n.toString() + " state");
    }

    public String getUrl() {
        return this.f417b;
    }

    public void setCarrier(String str) {
        if (!isSent()) {
            this.f418c = str;
            return;
        }
        f416a.warning("setCarrier(...) called on TransactionState in " + this.n.toString() + " state");
    }

    public void setMethod(String str) {
        if (!isSent()) {
            this.k = str;
            return;
        }
        f416a.warning("setHttpMethod(...) called on TransactionState in " + this.n.toString() + " state");
    }

    public void setWanType(String str) {
        if (!isSent()) {
            this.j = str;
            return;
        }
        f416a.warning("setWanType(...) called on TransactionState in " + this.n.toString() + " state");
    }

    public void addAssistData(String str, String str2) {
        if (isComplete()) {
            f416a.warning("addAssistData(...) called on TransactionState in " + this.n.toString() + " state");
        }
        try {
            this.l.put(str, str2);
        } catch (JSONException e) {
            f416a.error("Caught error while addAssistData: ", e);
        }
    }

    public boolean isSent() {
        return this.n.ordinal() >= a.SENT.ordinal();
    }

    public boolean isComplete() {
        return this.n.ordinal() >= a.COMPLETE.ordinal();
    }

    public void setStatusCode(int i) {
        if (!isComplete()) {
            this.f = i;
            return;
        }
        if (this.f == 0 && i != 0) {
            this.f = i;
        }
        f416a.warning("setStatusCode(...) called on TransactionState in " + this.n.toString() + " state");
    }

    public int getStatusCode() {
        return this.f;
    }

    public void setErrorCode(int i) {
        if (!isComplete()) {
            this.f419g = i;
            return;
        }
        com.bytedance.apm.agent.instrumentation.transaction.a aVar = this.o;
        if (aVar != null) {
            aVar.setErrorCode(i);
        }
        f416a.warning("setErrorCode(...) called on TransactionState in " + this.n.toString() + " state");
    }

    public int getErrorCode() {
        return this.f419g;
    }

    public void setBytesSent(long j) {
        if (!isComplete()) {
            this.h = j;
            this.n = a.SENT;
            return;
        }
        f416a.warning("setBytesSent(...) called on TransactionState in " + this.n.toString() + " state");
    }

    public void setBytesReceived(long j) {
        if (!isComplete()) {
            this.i = j;
            return;
        }
        f416a.warning("setBytesReceived(...) called on TransactionState in " + this.n.toString() + " state");
    }

    public long getReceivedBytes() {
        return this.i;
    }

    public String toString() {
        return " StartTime " + String.valueOf(this.d) + " BytesReceived " + String.valueOf(this.i) + " BytesSent " + String.valueOf(this.h) + " Url " + this.f417b;
    }

    public com.bytedance.apm.agent.instrumentation.transaction.a end() {
        addAssistData("startTime", this.d + "");
        if (!isComplete()) {
            this.n = a.COMPLETE;
            this.e = System.currentTimeMillis();
        }
        return a();
    }

    private com.bytedance.apm.agent.instrumentation.transaction.a a() {
        if (!isComplete()) {
            f416a.warning("toTransactionData() called on incomplete TransactionState");
        }
        String str = this.f417b;
        if (str == null) {
            f416a.error("Attempted to convert TransactionData TransactionState instance with no URL into TransactionData TransactionData");
            return null;
        }
        if (this.o == null) {
            com.bytedance.apm.agent.instrumentation.transaction.a aVar = new com.bytedance.apm.agent.instrumentation.transaction.a(str, this.f418c, this.e - this.d, this.f, this.f419g, this.h, this.i, this.j, this.k, this.l);
            this.o = aVar;
            aVar.setRequestEnd(this.e);
            this.o.setErrorCode(this.f419g);
        }
        return this.o;
    }
}
