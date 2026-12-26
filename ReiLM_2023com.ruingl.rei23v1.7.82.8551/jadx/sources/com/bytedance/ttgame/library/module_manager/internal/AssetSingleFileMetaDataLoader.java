package com.bytedance.ttgame.library.module_manager.internal;

import android.content.Context;
import com.bytedance.ttgame.library.module_manager.ModuleManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* compiled from: AssetSingleFileMetaDataLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/ttgame/library/module_manager/internal/AssetSingleFileMetaDataLoader;", "Lcom/bytedance/ttgame/library/module_manager/internal/MetaDataLoader;", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "configFileName", "", "load", "", "Lcom/bytedance/ttgame/library/module_manager/internal/MetaData;", "module_manager_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class AssetSingleFileMetaDataLoader implements MetaDataLoader {
    private final Context appContext;
    private final String configFileName;

    public AssetSingleFileMetaDataLoader(Context appContext) {
        Intrinsics.checkParameterIsNotNull(appContext, "appContext");
        this.appContext = appContext;
        this.configFileName = "g/metadata/metadata.json";
    }

    @Override // com.bytedance.ttgame.library.module_manager.internal.MetaDataLoader
    public List<MetaData> load() {
        Logger.INSTANCE.logVerbose("通过 single asset file 装载组件信息。");
        try {
            InputStream open = this.appContext.getAssets().open(this.configFileName);
            Intrinsics.checkExpressionValueIsNotNull(open, "appContext.assets.open(configFileName)");
            InputStreamReader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
            Throwable th = (Throwable) null;
            try {
                List<MetaData> metaDataList = (List) new Gson().fromJson(inputStreamReader, new TypeToken<List<? extends MetaData>>() { // from class: com.bytedance.ttgame.library.module_manager.internal.AssetSingleFileMetaDataLoader$load$metaDataList$1$listType$1
                }.getType());
                CloseableKt.closeFinally(inputStreamReader, th);
                Intrinsics.checkExpressionValueIsNotNull(metaDataList, "metaDataList");
                for (MetaData metaData : metaDataList) {
                    metaData.setValue(StringsKt.replace$default(metaData.getValue(), "\\n", "\n", false, 4, (Object) null));
                }
                if (metaDataList.isEmpty()) {
                    Logger.INSTANCE.logError("通过 single asset file 装载组件信息失败，错误：asset " + this.configFileName + " 中不存在任何 meta data 信息。");
                } else {
                    Logger.INSTANCE.logVerbose("通过 single asset file 装载组件信息成功：" + CollectionsKt.joinToString$default(metaDataList, "\n", null, null, 0, null, null, 62, null));
                }
                return metaDataList;
            } finally {
            }
        } catch (Exception e) {
            Logger.INSTANCE.logError("通过 single asset file 装载组件信息失败，错误：" + e.getClass().getName() + ':' + e.getMessage());
            if (ModuleManager.INSTANCE.isDebug()) {
                e.printStackTrace();
            }
            return CollectionsKt.emptyList();
        }
    }
}
