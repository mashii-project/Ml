package com.bytedance.ttgame.library.module_manager.internal;

import com.bytedance.ttgame.framework.module.spi.IService;
import com.bytedance.ttgame.library.module_manager.ModuleManager;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstanceProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\b\u001a\u00020\t\"\b\b\u0000\u0010\n*\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\fH\u0002J.\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e\"\b\b\u0000\u0010\n*\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\f2\b\b\u0002\u0010\u000f\u001a\u00020\u0010R \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/ttgame/library/module_manager/internal/InstanceProvider;", "", "()V", "serviceCache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "Lcom/bytedance/ttgame/framework/module/spi/IService;", "doLoadService", "", "T", "clazz", "Ljava/lang/Class;", "getService", "", "forceLoad", "", "module_manager_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class InstanceProvider {
    public static final InstanceProvider INSTANCE = new InstanceProvider();
    private static final ConcurrentHashMap<String, Set<IService>> serviceCache = new ConcurrentHashMap<>();

    private InstanceProvider() {
    }

    public static /* synthetic */ List getService$default(InstanceProvider instanceProvider, Class cls, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return instanceProvider.getService(cls, z);
    }

    public final <T extends IService> List<IService> getService(Class<T> clazz, boolean forceLoad) {
        List<IService> list;
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        if (forceLoad) {
            synchronized (clazz) {
                INSTANCE.doLoadService(clazz);
                Unit unit = Unit.INSTANCE;
            }
        } else {
            ConcurrentHashMap<String, Set<IService>> concurrentHashMap = serviceCache;
            if (!concurrentHashMap.containsKey(clazz.getName())) {
                synchronized (clazz) {
                    if (!concurrentHashMap.containsKey(clazz.getName())) {
                        INSTANCE.doLoadService(clazz);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
        Set<IService> set = serviceCache.get(clazz.getName());
        return (set == null || (list = CollectionsKt.toList(set)) == null) ? CollectionsKt.emptyList() : list;
    }

    private final <T extends IService> void doLoadService(Class<T> clazz) {
        Set<IService> loadService = AssetServiceLoader.INSTANCE.loadService(ModuleManager.INSTANCE.getAppContext(), clazz);
        if (loadService == null) {
            loadService = ResourceServiceLoader.INSTANCE.loadService(clazz);
        }
        if (loadService == null) {
            Logger.INSTANCE.logError("Service: " + clazz.getName() + " 装载失败！");
            return;
        }
        ConcurrentHashMap<String, Set<IService>> concurrentHashMap = serviceCache;
        String name = clazz.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "clazz.name");
        concurrentHashMap.put(name, loadService);
    }
}
