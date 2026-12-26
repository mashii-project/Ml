package com.bytedance.framwork.core.sdkmonitor;

import android.content.Context;
import com.bytedance.librarian.c;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* compiled from: MonitorHelper.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private static String f2410a;

    /* renamed from: b, reason: collision with root package name */
    private static String f2411b;

    public static String getShortProcessName(Context context) {
        if (f2411b == null) {
            String replace = com.bytedance.framwork.core.sdklib.util.f.getCurProcessName(context).replace(context.getPackageName(), TtmlNode.TAG_P).replace(":", "_");
            f2411b = replace;
            f2411b = replace.replace(c.a.DOT, "_");
        }
        return f2411b;
    }

    public static String getProcessName(Context context) {
        if (f2410a == null) {
            f2410a = com.bytedance.framwork.core.sdklib.util.f.getCurProcessName(context);
        }
        return f2410a;
    }
}
