package com.bytedance.framwork.core.sdklog;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.apm.constant.r;
import java.util.List;

/* compiled from: LogHandler.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private String f2341a;

    /* renamed from: b, reason: collision with root package name */
    private c f2342b;

    /* renamed from: c, reason: collision with root package name */
    protected String f2343c;
    protected b d;
    protected d e;
    private long f;

    /* renamed from: g, reason: collision with root package name */
    private long f2344g;

    /* compiled from: LogHandler.java */
    /* renamed from: com.bytedance.framwork.core.sdklog.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0090a implements b {
        @Override // com.bytedance.framwork.core.sdklog.a.b
        public long getLogExpireTime() {
            return com.bytedance.common.utility.date.a.WEEK;
        }

        @Override // com.bytedance.framwork.core.sdklog.a.b
        public int getMaxRetryCount() {
            return 4;
        }

        @Override // com.bytedance.framwork.core.sdklog.a.b
        public String getRedirectUrl() {
            return null;
        }

        @Override // com.bytedance.framwork.core.sdklog.a.b
        public long getRetryInterval() {
            return r.APP_START_MAX_LIMIT_MS;
        }
    }

    /* compiled from: LogHandler.java */
    /* loaded from: classes.dex */
    public interface b {
        List<String> getChannels();

        long getLogExpireTime();

        String getLogType();

        int getMaxRetryCount();

        String getRedirectUrl();

        long getRetryInterval();
    }

    /* compiled from: LogHandler.java */
    /* loaded from: classes.dex */
    public interface c {
        boolean getMoreChannelSwitch();

        boolean getRemoveSwitch();

        int getStatusCode();

        long getStopInterval();

        long getStopMoreChannelInterval();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(byte[] bArr, boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean a(String str, byte[] bArr);

    public long getLastStopTime() {
        return this.f;
    }

    public void setLastStopTime(long j) {
        this.f = j;
    }

    public long getStopMoreChannelInterval() {
        return this.f2344g;
    }

    public void setStopMoreChannelInterval(long j) {
        this.f2344g = j;
    }

    public a(Context context, b bVar) {
        this.d = bVar;
        if (bVar == null) {
            throw new IllegalArgumentException("config is null.");
        }
        String logType = bVar.getLogType();
        this.f2343c = logType;
        if (TextUtils.isEmpty(logType)) {
            throw new IllegalArgumentException("type is empty.");
        }
        d dVar = d.getInstance(context);
        this.e = dVar;
        dVar.registerLogHandler(this.f2343c, this);
    }

    public a(Context context, b bVar, c cVar) {
        this.d = bVar;
        this.f2342b = cVar;
        if (bVar == null) {
            throw new IllegalArgumentException("config is null.");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("responseConfig is null");
        }
        String logType = bVar.getLogType();
        this.f2343c = logType;
        if (TextUtils.isEmpty(logType)) {
            throw new IllegalArgumentException("type is empty.");
        }
        d dVar = d.getInstance(context);
        this.e = dVar;
        dVar.registerLogHandler(this.f2343c, this);
    }

    public boolean enqueue(String str) {
        return enqueue(com.bytedance.framwork.core.sdklog.c.safeGetBytes(str));
    }

    public boolean enqueue(byte[] bArr) {
        return this.e.a(this.f2343c, bArr);
    }

    public void updateConfig(b bVar) {
        if (bVar == null) {
            return;
        }
        this.d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a() {
        return this.f2343c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b b() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c c() {
        return this.f2342b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String d() {
        return this.f2341a;
    }

    public void setLastSuccessChannel(String str) {
        this.f2341a = str;
    }
}
