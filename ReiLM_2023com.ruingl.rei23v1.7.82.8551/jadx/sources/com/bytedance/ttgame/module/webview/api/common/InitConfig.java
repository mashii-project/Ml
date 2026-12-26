package com.bytedance.ttgame.module.webview.api.common;

import android.content.Context;
import gsdk.impl.webview.isolate.ak;
import gsdk.impl.webview.isolate.ar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class InitConfig {
    private final String aid;
    private final boolean enableWebInterceptBackPress;
    private final boolean isDebug;
    private final boolean isDetachedProcess;
    private final UrlParamsGetter urlParamsGetter;
    private final IWebViewLogger webViewLogger;
    private List<String> whiteList;

    public boolean isDetachedProcess() {
        return this.isDetachedProcess;
    }

    public boolean isDebug() {
        return this.isDebug;
    }

    public boolean isEnableWebInterceptBackPress() {
        return this.enableWebInterceptBackPress;
    }

    public IWebViewLogger getWebViewLogger() {
        return this.webViewLogger;
    }

    public Map<String, String> getUrlParams() {
        UrlParamsGetter urlParamsGetter = this.urlParamsGetter;
        if (urlParamsGetter == null) {
            return new HashMap();
        }
        return urlParamsGetter.getUrlParams();
    }

    public List<String> getWhiteList() {
        return this.whiteList;
    }

    public String getAid() {
        return this.aid;
    }

    public void setWhiteList(List<String> list, Context context) {
        ar.a(ak.f4076b, list, context);
        this.whiteList = list;
    }

    public InitConfig(UrlParamsGetter urlParamsGetter, IWebViewLogger iWebViewLogger, boolean z, boolean z2, boolean z3, String str, List<String> list) {
        this.urlParamsGetter = urlParamsGetter;
        this.webViewLogger = iWebViewLogger;
        this.isDetachedProcess = z;
        this.isDebug = z2;
        this.enableWebInterceptBackPress = z3;
        this.aid = str;
        this.whiteList = list;
    }

    /* loaded from: classes2.dex */
    public static final class Builder {
        private String aid;
        private UrlParamsGetter urlParamsGetter;
        private IWebViewLogger webViewLogger;
        private List<String> whiteList;
        private boolean isDetachedProcess = false;
        private boolean isDebug = false;
        private boolean enableWebInterceptBackPress = false;

        public Builder isDetachedProcess(boolean z) {
            this.isDetachedProcess = z;
            return this;
        }

        public Builder isDebug(boolean z) {
            this.isDebug = z;
            return this;
        }

        public Builder enableWebInterceptBackPress(boolean z) {
            this.enableWebInterceptBackPress = z;
            return this;
        }

        public Builder setUrlParamsGetter(UrlParamsGetter urlParamsGetter) {
            this.urlParamsGetter = urlParamsGetter;
            return this;
        }

        public Builder setWebViewLogger(IWebViewLogger iWebViewLogger) {
            this.webViewLogger = iWebViewLogger;
            return this;
        }

        public final Builder setWhiteList(List<String> list) {
            this.whiteList = list;
            return this;
        }

        public final Builder setAid(String str) {
            this.aid = str;
            return this;
        }

        public final InitConfig build() {
            return new InitConfig(this.urlParamsGetter, this.webViewLogger, this.isDetachedProcess, this.isDebug, this.enableWebInterceptBackPress, this.aid, this.whiteList);
        }
    }
}
