package com.bytedance.ttgame.library.module_manager;

import com.bytedance.ttgame.library.module_manager.internal.Logger;
import java.io.StringReader;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BridgeModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \f2\u00020\u0001:\u0001\fB?\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\r"}, d2 = {"Lcom/bytedance/ttgame/library/module_manager/BridgeModule;", "Lcom/bytedance/ttgame/library/module_manager/Module;", "name", "", "component", "group", "artifact", "version", "region", "pluginVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "Companion", "module_manager_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class BridgeModule extends Module {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BridgeModule(String name, String component, String group, String artifact, String version, String region, String pluginVersion) {
        super(name, component, group, artifact, version, region, pluginVersion);
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(component, "component");
        Intrinsics.checkParameterIsNotNull(group, "group");
        Intrinsics.checkParameterIsNotNull(artifact, "artifact");
        Intrinsics.checkParameterIsNotNull(version, "version");
        Intrinsics.checkParameterIsNotNull(region, "region");
        Intrinsics.checkParameterIsNotNull(pluginVersion, "pluginVersion");
    }

    @Override // com.bytedance.ttgame.library.module_manager.Module, com.bytedance.ttgame.library.module_manager.GSDKArtifact
    public String toString() {
        return "BridgeModule: " + super.toString();
    }

    /* compiled from: BridgeModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/ttgame/library/module_manager/BridgeModule$Companion;", "", "()V", "parse", "Lcom/bytedance/ttgame/library/module_manager/BridgeModule;", "config", "", "parse$module_manager_release", "module_manager_release"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BridgeModule parse$module_manager_release(String config) {
            Intrinsics.checkParameterIsNotNull(config, "config");
            Properties properties = new Properties();
            properties.load(new StringReader(config));
            String property = properties.getProperty("name");
            Intrinsics.checkExpressionValueIsNotNull(property, "properties.getProperty(\"name\")");
            String property2 = properties.getProperty("component");
            Intrinsics.checkExpressionValueIsNotNull(property2, "properties.getProperty(\"component\")");
            String property3 = properties.getProperty("group");
            Intrinsics.checkExpressionValueIsNotNull(property3, "properties.getProperty(\"group\")");
            String property4 = properties.getProperty("artifact");
            Intrinsics.checkExpressionValueIsNotNull(property4, "properties.getProperty(\"artifact\")");
            String property5 = properties.getProperty("version");
            Intrinsics.checkExpressionValueIsNotNull(property5, "properties.getProperty(\"version\")");
            String property6 = properties.getProperty("region");
            Intrinsics.checkExpressionValueIsNotNull(property6, "properties.getProperty(\"region\")");
            String property7 = properties.getProperty("pluginVersion");
            Intrinsics.checkExpressionValueIsNotNull(property7, "properties.getProperty(\"pluginVersion\")");
            BridgeModule bridgeModule = new BridgeModule(property, property2, property3, property4, property5, property6, property7);
            Logger.INSTANCE.logVerbose("装载到 " + bridgeModule);
            return bridgeModule;
        }
    }
}
