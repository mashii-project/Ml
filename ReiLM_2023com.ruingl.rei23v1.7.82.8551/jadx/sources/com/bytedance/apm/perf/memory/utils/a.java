package com.bytedance.apm.perf.memory.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.apm.logging.e;
import java.lang.reflect.Field;
import org.json.JSONObject;

/* compiled from: ActivityLeakFixer.java */
/* loaded from: classes.dex */
public final class a {
    public static final String ACTIVITY_LEAK_EVENT = "activity_leak_event";

    /* renamed from: a, reason: collision with root package name */
    private static final String f997a = "ActivityLeakFixer";

    public static void fixInputMethodManagerLeak(Context context) {
        InputMethodManager inputMethodManager;
        long currentTimeMillis = System.currentTimeMillis();
        if (context != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null) {
            String[] strArr = {"mCurRootView", "mServedView", "mNextServedView"};
            for (int i = 0; i < 3; i++) {
                try {
                    Field declaredField = inputMethodManager.getClass().getDeclaredField(strArr[i]);
                    if (!declaredField.isAccessible()) {
                        declaredField.setAccessible(true);
                    }
                    Object obj = declaredField.get(inputMethodManager);
                    if (obj instanceof View) {
                        View view = (View) obj;
                        if (view.getContext() == context) {
                            declaredField.set(inputMethodManager, null);
                        } else {
                            if (!com.bytedance.apm.c.isDebugMode()) {
                                break;
                            }
                            e.i(f997a, "fixInputMethodManagerLeak break, context is not suitable, get_context=" + view.getContext() + " dest_context=" + context);
                            break;
                        }
                    } else {
                        continue;
                    }
                } catch (Throwable th) {
                    if (com.bytedance.apm.c.isDebugMode()) {
                        e.e(f997a, "failed to fix InputMethodManagerLeak, " + th.toString());
                    }
                }
            }
        }
        if (com.bytedance.apm.c.isDebugMode()) {
            e.i(f997a, "fixInputMethodManagerLeak done, cost: " + (System.currentTimeMillis() - currentTimeMillis) + " ms.");
        }
    }

    public static void uploadLeakEvent(String str) {
        boolean serviceSwitch = com.bytedance.apm.samplers.c.getServiceSwitch(ACTIVITY_LEAK_EVENT);
        if (com.bytedance.apm.c.isDebugMode()) {
            e.i(f997a, "activity_leak_event : " + serviceSwitch);
        }
        if (!serviceSwitch || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, 1);
            com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.c(ACTIVITY_LEAK_EVENT, 0, null, jSONObject, null, null));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void unbindDrawables(Activity activity) {
        long currentTimeMillis = System.currentTimeMillis();
        if (activity != null && activity.getWindow() != null && activity.getWindow().peekDecorView() != null) {
            try {
                if (Build.VERSION.SDK_INT > 16 && !activity.isDestroyed()) {
                    return;
                }
                if (activity.getWindow().getContext() == activity) {
                    View rootView = activity.getWindow().peekDecorView().getRootView();
                    ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
                    if (viewGroup.getChildCount() > 0 && viewGroup.getChildAt(0).getContext() == activity) {
                        a(rootView, activity);
                    }
                }
            } catch (Throwable th) {
                if (com.bytedance.apm.c.isDebugMode()) {
                    e.w(f997a, "caught unexpected exception when unbind drawables.", th.getMessage());
                }
            }
        } else if (com.bytedance.apm.c.isDebugMode()) {
            e.i(f997a, "unbindDrawables, ui or ui's window is null, skip rest works.");
        }
        if (com.bytedance.apm.c.isDebugMode()) {
            e.i(f997a, "unbindDrawables done, cost: " + (System.currentTimeMillis() - currentTimeMillis) + " ms.");
        }
    }

    private static void a(View view, Activity activity) {
        if (view == null || view.getContext() == null) {
            return;
        }
        if (view.getContext() == activity) {
            a(view);
            if (view instanceof ImageView) {
                a((ImageView) view);
            }
            if (view instanceof TextView) {
                a((TextView) view);
            }
        }
        if (view instanceof ViewGroup) {
            a((ViewGroup) view, activity);
        }
    }

    private static void a(View view) {
        if (view.getBackground() != null) {
            try {
                view.getBackground().setCallback(null);
                view.setBackgroundDrawable(null);
            } catch (Throwable unused) {
            }
        }
    }

    private static void a(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setCallback(null);
        }
        imageView.setImageDrawable(null);
    }

    private static void a(TextView textView) {
        for (Drawable drawable : textView.getCompoundDrawables()) {
            if (drawable != null) {
                drawable.setCallback(null);
            }
        }
        textView.setCompoundDrawables(null, null, null, null);
    }

    private static void a(ViewGroup viewGroup, Activity activity) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            a(viewGroup.getChildAt(i), activity);
        }
    }
}
