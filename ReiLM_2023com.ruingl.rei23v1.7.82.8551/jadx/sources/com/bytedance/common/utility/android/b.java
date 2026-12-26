package com.bytedance.common.utility.android;

import android.content.ClipData;
import android.content.Context;
import android.os.Build;
import android.text.ClipboardManager;

/* compiled from: ClipboardCompat.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final InterfaceC0071b f1687a;

    /* compiled from: ClipboardCompat.java */
    /* renamed from: com.bytedance.common.utility.android.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    interface InterfaceC0071b {
        void setText(Context context, CharSequence charSequence, CharSequence charSequence2);
    }

    /* compiled from: ClipboardCompat.java */
    /* loaded from: classes.dex */
    static class a implements InterfaceC0071b {
        a() {
        }

        @Override // com.bytedance.common.utility.android.b.InterfaceC0071b
        public void setText(Context context, CharSequence charSequence, CharSequence charSequence2) {
            ((ClipboardManager) context.getSystemService("clipboard")).setText(charSequence2);
        }
    }

    /* compiled from: ClipboardCompat.java */
    /* loaded from: classes.dex */
    static class c implements InterfaceC0071b {
        c() {
        }

        @Override // com.bytedance.common.utility.android.b.InterfaceC0071b
        public void setText(Context context, CharSequence charSequence, CharSequence charSequence2) {
            ((android.content.ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(charSequence, charSequence2));
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 11) {
            f1687a = new c();
        } else {
            f1687a = new a();
        }
    }

    public static void setText(Context context, CharSequence charSequence, CharSequence charSequence2) {
        if (context != null && charSequence != null && charSequence2 != null) {
            try {
                f1687a.setText(context, charSequence, charSequence2);
            } catch (Throwable unused) {
            }
        }
    }
}
