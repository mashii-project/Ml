package com.alibaba.sdk.android.httpdns;

import com.alibaba.sdk.android.httpdns.probe.IPProbeItem;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class InitConfig {
    private CacheTtlChanger cacheTtlChanger;
    private boolean enableCacheIp;
    private boolean enableExpiredIp;
    private boolean enableHttps;
    private List<String> hostListWithFixedIp;
    private List<IPProbeItem> ipProbeItems;
    private String region;
    private int timeout;
    private static final HashMap<String, InitConfig> configs = new HashMap<>();
    public static final String NOT_SET = null;

    /* loaded from: classes.dex */
    public static class Builder {
        private boolean enableExpiredIp = true;
        private boolean enableCacheIp = false;
        private int timeout = 15000;
        private boolean enableHttps = false;
        private List<IPProbeItem> ipProbeItems = null;
        private String region = InitConfig.NOT_SET;
        private CacheTtlChanger cacheTtlChanger = null;
        private List<String> hostListWithFixedIp = null;

        public InitConfig buildFor(String str) {
            InitConfig initConfig = new InitConfig(this);
            InitConfig.addConfig(str, initConfig);
            return initConfig;
        }

        public Builder configCacheTtlChanger(CacheTtlChanger cacheTtlChanger) {
            this.cacheTtlChanger = cacheTtlChanger;
            return this;
        }

        public Builder configHostWithFixedIp(List<String> list) {
            this.hostListWithFixedIp = list;
            return this;
        }

        public Builder setEnableCacheIp(boolean z) {
            this.enableCacheIp = z;
            return this;
        }

        public Builder setEnableExpiredIp(boolean z) {
            this.enableExpiredIp = z;
            return this;
        }

        public Builder setEnableHttps(boolean z) {
            this.enableHttps = z;
            return this;
        }

        public Builder setIpProbeItems(List<IPProbeItem> list) {
            this.ipProbeItems = list;
            return this;
        }

        public Builder setRegion(String str) {
            this.region = str;
            return this;
        }

        public Builder setTimeout(int i) {
            this.timeout = i;
            return this;
        }
    }

    private InitConfig(Builder builder) {
        this.enableExpiredIp = builder.enableExpiredIp;
        this.enableCacheIp = builder.enableCacheIp;
        this.timeout = builder.timeout;
        this.enableHttps = builder.enableHttps;
        this.ipProbeItems = builder.ipProbeItems;
        this.region = builder.region;
        this.cacheTtlChanger = builder.cacheTtlChanger;
        this.hostListWithFixedIp = builder.hostListWithFixedIp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void addConfig(String str, InitConfig initConfig) {
        configs.put(str, initConfig);
    }

    public static InitConfig getInitConfig(String str) {
        return configs.get(str);
    }

    public static void removeConfig(String str) {
        if (str == null || str.isEmpty()) {
            configs.clear();
        } else {
            configs.remove(str);
        }
    }

    public CacheTtlChanger getCacheTtlChanger() {
        return this.cacheTtlChanger;
    }

    public List<String> getHostListWithFixedIp() {
        return this.hostListWithFixedIp;
    }

    public List<IPProbeItem> getIpProbeItems() {
        return this.ipProbeItems;
    }

    public String getRegion() {
        return this.region;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public boolean isEnableCacheIp() {
        return this.enableCacheIp;
    }

    public boolean isEnableExpiredIp() {
        return this.enableExpiredIp;
    }

    public boolean isEnableHttps() {
        return this.enableHttps;
    }
}
