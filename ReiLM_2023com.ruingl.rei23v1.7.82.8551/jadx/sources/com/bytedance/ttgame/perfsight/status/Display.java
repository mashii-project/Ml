package com.bytedance.ttgame.perfsight.status;

import android.app.Activity;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.apm.util.i;
import com.bytedance.ttgame.perfsight.core.ContextProvider;
import com.bytedance.ttgame.perfsight.core.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Display.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/bytedance/ttgame/perfsight/status/Display;", "", "()V", "displayManager", "Landroid/hardware/display/DisplayManager;", "getDisplayManager", "()Landroid/hardware/display/DisplayManager;", "setDisplayManager", "(Landroid/hardware/display/DisplayManager;)V", "refreshRate", "", "getRefreshRate", "()F", "setRefreshRate", "(F)V", "supportMultipleRefreshRate", "", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class Display {
    public static final Display INSTANCE = new Display();
    private static DisplayManager displayManager;
    private static float refreshRate;

    /* compiled from: Display.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/ttgame/perfsight/status/Display$1", "Landroid/hardware/display/DisplayManager$DisplayListener;", "onDisplayAdded", "", i.TAG, "", "onDisplayChanged", "onDisplayRemoved", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class a implements DisplayManager.DisplayListener {
        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            Display display = Display.INSTANCE;
            DisplayManager displayManager = display.getDisplayManager();
            android.view.Display display2 = displayManager != null ? displayManager.getDisplay(i) : null;
            display.setRefreshRate(display2 != null ? display2.getRefreshRate() : 0.0f);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }
    }

    static {
        android.view.Display[] displays;
        android.view.Display display;
        float refreshRate2;
        android.view.Display display2;
        ContextProvider.Companion companion = ContextProvider.INSTANCE;
        Context context = companion.get();
        Object systemService = context != null ? context.getSystemService("display") : null;
        if (systemService != null) {
            DisplayManager displayManager2 = (DisplayManager) systemService;
            displayManager = displayManager2;
            if (displayManager2 != null) {
                displayManager2.registerDisplayListener(new a(), null);
            }
            if (Build.VERSION.SDK_INT >= 30) {
                Activity activity = companion.activity();
                if (activity != null && (display2 = activity.getDisplay()) != null) {
                    refreshRate2 = display2.getRefreshRate();
                }
                refreshRate2 = 0.0f;
            } else {
                DisplayManager displayManager3 = displayManager;
                if (displayManager3 != null && (displays = displayManager3.getDisplays()) != null && (display = displays[0]) != null) {
                    refreshRate2 = display.getRefreshRate();
                }
                refreshRate2 = 0.0f;
            }
            refreshRate = refreshRate2;
            Logger.INSTANCE.d("Display", "refresh rate " + refreshRate);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.hardware.display.DisplayManager");
    }

    private Display() {
    }

    public final DisplayManager getDisplayManager() {
        return displayManager;
    }

    public final float getRefreshRate() {
        return refreshRate;
    }

    public final void setDisplayManager(DisplayManager displayManager2) {
        displayManager = displayManager2;
    }

    public final void setRefreshRate(float f) {
        refreshRate = f;
    }

    public final boolean supportMultipleRefreshRate() {
        WindowManager windowManager;
        android.view.Display defaultDisplay;
        Display.Mode[] supportedModes;
        android.view.Display display;
        Display.Mode[] supportedModes2;
        try {
            int i = Build.VERSION.SDK_INT;
            Integer num = null;
            if (i >= 30) {
                Activity activity = ContextProvider.INSTANCE.activity();
                if (activity != null && (display = activity.getDisplay()) != null && (supportedModes2 = display.getSupportedModes()) != null) {
                    num = Integer.valueOf(supportedModes2.length);
                }
                Intrinsics.checkNotNull(num);
                return num.intValue() > 0;
            }
            if (i < 23) {
                return false;
            }
            Activity activity2 = ContextProvider.INSTANCE.activity();
            if (activity2 != null && (windowManager = activity2.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null && (supportedModes = defaultDisplay.getSupportedModes()) != null) {
                num = Integer.valueOf(supportedModes.length);
            }
            Intrinsics.checkNotNull(num);
            return num.intValue() > 0;
        } catch (Throwable unused) {
            return false;
        }
    }
}
