package com.bytedance.apm6.consumer.slardar.config;

import android.text.TextUtils;
import com.bytedance.apm6.util.g;
import java.util.ArrayList;
import java.util.List;

/* compiled from: SlardarHandlerConfig.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private long f1255a;

    /* renamed from: b, reason: collision with root package name */
    private List<String> f1256b;

    /* renamed from: c, reason: collision with root package name */
    private List<String> f1257c;
    private List<String> d;
    private boolean e = true;
    private boolean f = true;

    /* renamed from: g, reason: collision with root package name */
    private long f1258g;
    private int h;
    private int i;

    public void setOnceReportMaxSizeBytes(long j) {
        this.f1255a = j;
    }

    public void setReportInterval(long j) {
        this.f1258g = j;
    }

    public void setReportUrlList(List<String> list) {
        if (g.isEmpty(list)) {
            return;
        }
        this.f1256b = list;
    }

    public List<String> getReportUrlList() {
        return this.f1256b;
    }

    public void setExceptionUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.f1257c = arrayList;
        arrayList.add(str);
    }

    public void setTraceReportUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        arrayList.add(str);
    }

    public List<String> getTraceReportUrl() {
        return this.d;
    }

    public List<String> getExceptionUrl() {
        return this.f1257c;
    }

    public void setEncrypt(boolean z) {
        this.e = z;
    }

    public boolean isEncrypt() {
        return this.e;
    }

    public boolean isUploadInternalException() {
        return this.f;
    }

    public void setUploadInternalException(boolean z) {
        this.f = z;
    }

    public long getOnceReportMaxSizeBytes() {
        return this.f1255a;
    }

    public long getReportInterval() {
        return this.f1258g;
    }

    public int getMaxSizeMB() {
        return this.h;
    }

    public void setMaxSizeMB(int i) {
        this.h = i;
    }

    public int getKeepDays() {
        return this.i;
    }

    public void setKeepDays(int i) {
        this.i = i;
    }

    public String toString() {
        return "SlardarHandlerConfig{onceReportMaxSizeBytes=" + this.f1255a + ", reportUrlList=" + this.f1256b + ", exceptionUrl=" + this.f1257c + ", traceReportUrl=" + this.d + ", isEncrypt=" + this.e + ", isUploadInternalExcetpion=" + this.f + ", reportInterval=" + this.f1258g + ", maxSizeMB=" + this.h + ", keepDays=" + this.i + '}';
    }
}
