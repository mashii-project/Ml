package com.bytedance.ttgame.module.crash.api;

import android.content.Context;
import com.bytedance.ttgame.framework.module.spi.IModuleApi;
import com.bytedance.ttgame.library.module_manager.ModuleManager;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RocketMini.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\u0004\u0018\u0001H\u0004\"\b\b\u0000\u0010\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/bytedance/ttgame/module/crash/api/RocketMini;", "", "()V", "getComponent", "T", "Lcom/bytedance/ttgame/framework/module/spi/IModuleApi;", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/bytedance/ttgame/framework/module/spi/IModuleApi;", "initAfterAttachBaseContext", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/content/Context;", "crash_api_isolate_i18nRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class RocketMini {
    public static final RocketMini INSTANCE = new RocketMini();

    private RocketMini() {
    }

    public final void initAfterAttachBaseContext(Context application) {
        Intrinsics.checkNotNullParameter(application, "application");
        ModuleManager.INSTANCE.setAppContext(application.getApplicationContext());
    }

    public final <T extends IModuleApi> T getComponent(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) ModuleManager.getPublicService$default(ModuleManager.INSTANCE, clazz, null, 2, null);
    }
}
