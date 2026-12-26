package org.onepf.oms;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class SkuManager {
    static final String TAG = "SkuManager";
    private final Map<String, Map<String, String>> sku2storeSkuMappings;
    private final Map<String, Map<String, String>> storeSku2skuMappings;

    public SkuManager mapSku(String str, String str2, String str3) {
        checkSkuMappingParams(str, str2, str3);
        Map<String, String> map = this.sku2storeSkuMappings.get(str2);
        if (map == null) {
            map = new HashMap<>();
            this.sku2storeSkuMappings.put(str2, map);
        } else if (map.containsKey(str)) {
            throw new SkuMappingException("Already specified SKU. sku: " + str + " -> storeSku: " + map.get(str));
        }
        Map<String, String> map2 = this.storeSku2skuMappings.get(str2);
        if (map2 == null) {
            map2 = new HashMap<>();
            this.storeSku2skuMappings.put(str2, map2);
        } else if (map2.get(str3) != null) {
            throw new SkuMappingException("Ambiguous SKU mapping. You try to map sku: " + str + " -> storeSku: " + str3 + ", that is already mapped to sku: " + map2.get(str3));
        }
        map.put(str, str3);
        map2.put(str3, str);
        return this;
    }

    private static void checkSkuMappingParams(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw SkuMappingException.newInstance(2);
        }
        if (TextUtils.isEmpty(str2)) {
            throw SkuMappingException.newInstance(3);
        }
    }

    private static void checkSkuMappingParams(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            throw SkuMappingException.newInstance(1);
        }
        checkSkuMappingParams(str2, str3);
    }

    public SkuManager mapSku(String str, Map<String, String> map) {
        if (map == null) {
            throw new SkuMappingException("Store skus map can't be null.");
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            mapSku(str, entry.getKey(), entry.getValue());
        }
        return this;
    }

    public String getStoreSku(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw SkuMappingException.newInstance(2);
        }
        if (TextUtils.isEmpty(str2)) {
            throw SkuMappingException.newInstance(1);
        }
        Map<String, String> map = this.sku2storeSkuMappings.get(str);
        return (map == null || !map.containsKey(str2)) ? str2 : map.get(str2);
    }

    public String getSku(String str, String str2) {
        checkSkuMappingParams(str, str2);
        Map<String, String> map = this.storeSku2skuMappings.get(str);
        return (map == null || !map.containsKey(str2)) ? str2 : map.get(str2);
    }

    public List<String> getAllStoreSkus(String str) {
        if (TextUtils.isEmpty(str)) {
            throw SkuMappingException.newInstance(2);
        }
        Map<String, String> map = this.sku2storeSkuMappings.get(str);
        if (map == null) {
            return null;
        }
        return Collections.unmodifiableList(new ArrayList(map.values()));
    }

    public static SkuManager getInstance() {
        return InstanceHolder.SKU_MANAGER;
    }

    private SkuManager() {
        this.sku2storeSkuMappings = new ConcurrentHashMap();
        this.storeSku2skuMappings = new ConcurrentHashMap();
    }

    /* synthetic */ SkuManager(SkuManager skuManager) {
        this();
    }

    /* loaded from: classes3.dex */
    private static final class InstanceHolder {
        static final SkuManager SKU_MANAGER = new SkuManager(null);

        private InstanceHolder() {
        }
    }
}
