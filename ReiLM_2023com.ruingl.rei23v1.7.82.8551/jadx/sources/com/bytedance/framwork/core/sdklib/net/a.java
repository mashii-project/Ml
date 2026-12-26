package com.bytedance.framwork.core.sdklib.net;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.framwork.core.sdklog.a;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.framwork.core.sdkmonitor.h;
import java.net.URL;
import java.util.List;

/* compiled from: DefaultLogSendImpl.java */
/* loaded from: classes.dex */
public class a implements b {

    /* renamed from: a, reason: collision with root package name */
    com.bytedance.framwork.core.sdklog.a f2302a;

    /* renamed from: b, reason: collision with root package name */
    String f2303b;

    /* renamed from: c, reason: collision with root package name */
    int f2304c;
    volatile long d;
    boolean e;
    int f;

    /* renamed from: g, reason: collision with root package name */
    Context f2305g;
    String h;
    int i;
    volatile long j;
    volatile long k;
    String l;
    private boolean m = true;

    @Override // com.bytedance.framwork.core.sdklib.net.b
    public boolean logStopCollectSwitch() {
        return false;
    }

    public a(Context context, final String str) {
        this.h = str;
        this.f2305g = context;
        this.f2302a = new com.bytedance.framwork.core.sdklog.a(context.getApplicationContext(), new a.AbstractC0090a() { // from class: com.bytedance.framwork.core.sdklib.net.a.1
            @Override // com.bytedance.framwork.core.sdklog.a.b
            public String getLogType() {
                return str + h.REPORT_TYPE;
            }

            @Override // com.bytedance.framwork.core.sdklog.a.b
            public List<String> getChannels() {
                return com.bytedance.framwork.core.sdklib.config.c.getReportUrl(str, h.REPORT_TYPE);
            }

            @Override // com.bytedance.framwork.core.sdklog.a.AbstractC0090a, com.bytedance.framwork.core.sdklog.a.b
            public int getMaxRetryCount() {
                return com.bytedance.framwork.core.sdklib.config.c.getReportFailRepeatCount(str);
            }

            @Override // com.bytedance.framwork.core.sdklog.a.AbstractC0090a, com.bytedance.framwork.core.sdklog.a.b
            public long getRetryInterval() {
                return com.bytedance.framwork.core.sdklib.config.c.getReportFailBaseTime(str);
            }

            @Override // com.bytedance.framwork.core.sdklog.a.AbstractC0090a, com.bytedance.framwork.core.sdklog.a.b
            public String getRedirectUrl() {
                List<String> channels;
                if (TextUtils.isEmpty(a.this.l) || (channels = getChannels()) == null || channels.size() <= 0) {
                    return null;
                }
                try {
                    return "https://" + a.this.l + new URL(channels.get(0)).getPath();
                } catch (Throwable unused) {
                    return null;
                }
            }
        }, new a.c() { // from class: com.bytedance.framwork.core.sdklib.net.a.2
            @Override // com.bytedance.framwork.core.sdklog.a.c
            public boolean getRemoveSwitch() {
                return com.bytedance.framwork.core.sdklib.config.c.getLogRemoveSwitch(str);
            }

            @Override // com.bytedance.framwork.core.sdklog.a.c
            public int getStatusCode() {
                return a.this.f2304c;
            }

            @Override // com.bytedance.framwork.core.sdklog.a.c
            public long getStopInterval() {
                return a.this.g();
            }

            @Override // com.bytedance.framwork.core.sdklog.a.c
            public boolean getMoreChannelSwitch() {
                return a.this.e;
            }

            @Override // com.bytedance.framwork.core.sdklog.a.c
            public long getStopMoreChannelInterval() {
                return com.bytedance.framwork.core.sdklib.config.c.getStopMoreChannelInterval(str);
            }
        }) { // from class: com.bytedance.framwork.core.sdklib.net.a.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.framwork.core.sdklog.a
            public boolean a(String str2, byte[] bArr) {
                if (d.getISendLog(str) != null) {
                    f sendLog = d.getISendLog(str).sendLog(str2, bArr);
                    a.this.a((String) null);
                    if (sendLog == null || sendLog.stateCode <= 0) {
                        a.this.b();
                        a.this.e = true;
                    } else {
                        a.this.e = false;
                        if (sendLog.stateCode == 200 && sendLog.responseMsg != null) {
                            if ("success".equals(sendLog.responseMsg.opt("message"))) {
                                a.this.c();
                                String optString = sendLog.responseMsg.optString("redirect");
                                long optLong = sendLog.responseMsg.optLong("delay");
                                if (!TextUtils.isEmpty(optString)) {
                                    a.this.a(optString);
                                }
                                if (optLong > 0) {
                                    a.this.a(optLong);
                                }
                                return true;
                            }
                            boolean equals = "drop data".equals(sendLog.responseMsg.opt("message"));
                            boolean equals2 = "drop all data".equals(sendLog.responseMsg.opt("message"));
                            String optString2 = sendLog.responseMsg.optString("redirect");
                            long optLong2 = sendLog.responseMsg.optLong("delay");
                            if (!TextUtils.isEmpty(optString2)) {
                                a.this.a(optString2);
                            }
                            if (optLong2 > 0) {
                                a.this.a(optLong2);
                            }
                            if (equals) {
                                a.this.d();
                            } else {
                                a.this.e();
                            }
                            if (equals2) {
                                a.this.f();
                            }
                            return false;
                        }
                        if (500 <= sendLog.stateCode && sendLog.stateCode <= 600) {
                            a.this.a();
                            return false;
                        }
                    }
                }
                return false;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.m) {
            int i = this.f;
            if (i == 0) {
                this.d = 300000L;
                this.f++;
            } else if (i == 1) {
                this.d = 900000L;
                this.f++;
            } else if (i == 2) {
                this.d = 1800000L;
                this.f++;
            } else {
                this.d = 1800000L;
                this.f++;
            }
            SDKMonitorUtils.getInstance(this.h).setCollectDelay(this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.m) {
            int i = this.i;
            if (i == 0) {
                this.j = 30000L;
                this.i++;
            } else if (i == 1) {
                this.j = 60000L;
                this.i++;
            } else if (i == 2) {
                this.j = 120000L;
                this.i++;
            } else if (i == 3) {
                this.j = 240000L;
                this.i++;
            } else {
                this.j = 300000L;
                this.i++;
            }
            SDKMonitorUtils.getInstance(this.h).setCollectDelay(this.j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.m) {
            SDKMonitorUtils.getInstance(this.h).restoreCollectDelay();
            SDKMonitorUtils.getInstance(this.h).setStopCollect(false);
            this.f = 0;
            this.d = 0L;
            this.i = 0;
            this.j = 0L;
            this.k = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.m) {
            a();
            SDKMonitorUtils.getInstance(this.h).setStopCollect(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.m) {
            SDKMonitorUtils.getInstance(this.h).setStopCollect(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.m) {
            a();
            SDKMonitorUtils.getInstance(this.h).setStopCollect(true);
            SDKMonitorUtils.getInstance(this.h).deleteAllLogs();
            SDKMonitorUtils.getInstance(this.h).dropAllData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.m) {
            this.l = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        if (this.m) {
            this.k = j * 1000;
            SDKMonitorUtils.getInstance(this.h).setCollectDelay(this.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long g() {
        if (!this.m) {
            return 0L;
        }
        long j = this.d > this.j ? this.d : this.j;
        return j > this.k ? j : this.k;
    }

    @Override // com.bytedance.framwork.core.sdklib.net.b
    public boolean send(String str) {
        return this.f2302a.enqueue(str);
    }

    public void setLastSuccessChannel(String str) {
        this.f2302a.setLastSuccessChannel(str);
    }
}
