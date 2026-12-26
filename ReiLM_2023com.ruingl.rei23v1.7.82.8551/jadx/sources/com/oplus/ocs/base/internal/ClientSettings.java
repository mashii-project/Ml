package com.oplus.ocs.base.internal;

import com.oplus.ocs.base.common.Feature;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ClientSettings {

    /* renamed from: a, reason: collision with root package name */
    private String f3544a;

    /* renamed from: b, reason: collision with root package name */
    private int f3545b;

    /* renamed from: c, reason: collision with root package name */
    private List<Feature> f3546c;

    public ClientSettings(String str) {
        this.f3544a = str;
        this.f3545b = 100011;
        this.f3546c = new ArrayList();
    }

    public List<Feature> getList() {
        return this.f3546c;
    }

    public String getPackageName() {
        return this.f3544a;
    }

    public int getVersionCode() {
        return this.f3545b;
    }

    public ClientSettings(String str, int i, List<Feature> list) {
        this.f3544a = str;
        this.f3545b = i;
        this.f3546c = list;
    }
}
