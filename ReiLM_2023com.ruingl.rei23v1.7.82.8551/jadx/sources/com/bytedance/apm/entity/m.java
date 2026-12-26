package com.bytedance.apm.entity;

import java.util.List;

/* compiled from: UploadLogLegacyCommand.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private List<String> f816a;
    public long endTime;
    public long startTime;

    public m(long j, long j2, List<String> list) {
        this.startTime = j;
        this.endTime = j2;
        this.f816a = list;
    }

    public List<String> getUploadTypeList() {
        return this.f816a;
    }
}
