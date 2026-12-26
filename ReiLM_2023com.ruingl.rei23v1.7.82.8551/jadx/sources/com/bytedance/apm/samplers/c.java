package com.bytedance.apm.samplers;

/* compiled from: SamplerHelper.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static b f1053a = new a();

    public static void setSampler(b bVar) {
        f1053a = bVar;
    }

    public static boolean getLogTypeSwitch(String str) {
        return f1053a.getLogTypeSwitch(str);
    }

    public static boolean getServiceSwitch(String str) {
        return f1053a.getServiceSwitch(str);
    }

    public static boolean getMetricSwitch(String str) {
        return f1053a.getMetricSwitch(str);
    }

    public static boolean getPerfAllowSwitch(String str) {
        return f1053a.getPerfAllowSwitch(str);
    }

    public static boolean getPerfFpsAllowSwitch(String str, String str2) {
        return f1053a.getPerfFpsAllowSwitch(str, str2);
    }

    public static boolean getPerfSecondStageSwitch(String str) {
        return f1053a.getPerfSecondStageSwitch(str);
    }
}
