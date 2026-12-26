package com.bytedance.ttgame.library.module_manager.internal;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: AndroidManifestMetaDataLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/ttgame/library/module_manager/internal/AndroidManifestMetaDataLoader;", "Lcom/bytedance/ttgame/library/module_manager/internal/MetaDataLoader;", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "load", "", "Lcom/bytedance/ttgame/library/module_manager/internal/MetaData;", "module_manager_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class AndroidManifestMetaDataLoader implements MetaDataLoader {
    private final Context appContext;

    public AndroidManifestMetaDataLoader(Context appContext) {
        Intrinsics.checkParameterIsNotNull(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.bytedance.ttgame.library.module_manager.internal.MetaDataLoader
    public List<MetaData> load() {
        Set<String> keySet;
        Logger.INSTANCE.logVerbose("通过 AndroidManifest 装载组件信息。");
        ArrayList arrayList = new ArrayList();
        Bundle bundle = this.appContext.getPackageManager().getApplicationInfo(this.appContext.getPackageName(), 128).metaData;
        if (bundle != null && (keySet = bundle.keySet()) != null) {
            ArrayList<String> arrayList2 = new ArrayList();
            for (Object obj : keySet) {
                String it = (String) obj;
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (StringsKt.startsWith$default(it, "__gsdk_manifest", false, 2, (Object) null)) {
                    arrayList2.add(obj);
                }
            }
            for (String metaKey : arrayList2) {
                String string = bundle.getString(metaKey);
                if (string == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(string, "applicationMetaData.getString(metaKey)!!");
                Intrinsics.checkExpressionValueIsNotNull(metaKey, "metaKey");
                arrayList.add(new MetaData(metaKey, string));
            }
        }
        if (arrayList.isEmpty()) {
            Logger.INSTANCE.logError("通过 AndroidManifest 装载组件信息失败，错误：AndroidManifest 中不存在任何 meta data 信息。");
        } else {
            Logger.INSTANCE.logVerbose("通过 AndroidManifest 装载组件信息成功：" + CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null));
        }
        return arrayList;
    }
}
