package com.bytedance.apm.trace;

/* compiled from: TraceConfig.java */
@Deprecated
/* loaded from: classes.dex */
public class e {
    public static final String KEY_FRAGMENT_CREATE_TO_VIEW_SHOW_TIME = "fragmentOnCreateToViewShow";
    public static final String KEY_FRAGMENT_HIDECHANGED_TO_VIEW_SHOW_TIME = "fragmentOnHiddenChangedToViewShow";
    public static final String KEY_FRAGMENT_VISIBLEHINT_TO_VIEW_SHOW_TIME = "fragmentUserVisibleToViewShow";
    public static final String KEY_PAGE_LOAD_TO_VIEW_SHOW_TIME = "activityOnCreateToViewShow";

    /* renamed from: b, reason: collision with root package name */
    private boolean f1115b;
    private boolean d;

    /* renamed from: a, reason: collision with root package name */
    private long f1114a = 30000;

    /* renamed from: c, reason: collision with root package name */
    private int f1116c = 1000;

    public e setAnnotationPageTimeTraceSwitch(boolean z) {
        this.f1115b = z;
        return this;
    }

    public e setMaxWaitViewShowTime(long j) {
        this.f1114a = j;
        return this;
    }

    public e setBlockThresholdMs(int i) {
        this.f1116c = i;
        return this;
    }

    public e setDropFrameReportStackSwitch(boolean z) {
        this.d = z;
        return this;
    }

    public boolean isDropFrameReportEvilMethodSwitch() {
        return this.d;
    }

    @Deprecated
    public e setSwitch(boolean z) {
        return setAnnotationPageTimeTraceSwitch(z);
    }

    public long getMaxWaitViewShowTimeMs() {
        return this.f1114a;
    }

    public boolean isPageAnnotationTraceTimeSwitchOn() {
        return this.f1115b;
    }

    public int getEvilMethodThresholdMs() {
        return this.f1116c;
    }
}
