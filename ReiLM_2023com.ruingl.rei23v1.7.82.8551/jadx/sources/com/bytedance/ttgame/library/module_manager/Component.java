package com.bytedance.ttgame.library.module_manager;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Component.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B_\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0002\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/ttgame/library/module_manager/Component;", "", "name", "", "apis", "", "Lcom/bytedance/ttgame/library/module_manager/ApiModule;", "impls", "Lcom/bytedance/ttgame/library/module_manager/ImplModule;", "bridges", "Lcom/bytedance/ttgame/library/module_manager/BridgeModule;", "demos", "Lcom/bytedance/ttgame/library/module_manager/DemoModule;", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getApis", "()Ljava/util/Map;", "getBridges", "getDemos", "getImpls", "getName", "()Ljava/lang/String;", "module_manager_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class Component {
    private final Map<String, ApiModule> apis;
    private final Map<String, BridgeModule> bridges;
    private final Map<String, DemoModule> demos;
    private final Map<String, ImplModule> impls;
    private final String name;

    public Component(String name, Map<String, ApiModule> apis, Map<String, ImplModule> impls, Map<String, BridgeModule> bridges, Map<String, DemoModule> demos) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(apis, "apis");
        Intrinsics.checkParameterIsNotNull(impls, "impls");
        Intrinsics.checkParameterIsNotNull(bridges, "bridges");
        Intrinsics.checkParameterIsNotNull(demos, "demos");
        this.name = name;
        this.apis = apis;
        this.impls = impls;
        this.bridges = bridges;
        this.demos = demos;
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, ApiModule> getApis() {
        return this.apis;
    }

    public final Map<String, ImplModule> getImpls() {
        return this.impls;
    }

    public final Map<String, BridgeModule> getBridges() {
        return this.bridges;
    }

    public final Map<String, DemoModule> getDemos() {
        return this.demos;
    }
}
