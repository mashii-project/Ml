package com.qiniu.android.bigdata;

import com.qiniu.android.http.ProxyConfiguration;

/* loaded from: classes.dex */
public final class Configuration implements Cloneable {
    public ProxyConfiguration proxy;
    public String pipelineHost = "https://pipeline.qiniu.com";
    public int connectTimeout = 3;
    public int responseTimeout = 10;

    public static Configuration copy(Configuration configuration) {
        if (configuration == null) {
            return new Configuration();
        }
        try {
            return configuration.m60clone();
        } catch (CloneNotSupportedException unused) {
            return new Configuration();
        }
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Configuration m60clone() throws CloneNotSupportedException {
        return (Configuration) super.clone();
    }
}
