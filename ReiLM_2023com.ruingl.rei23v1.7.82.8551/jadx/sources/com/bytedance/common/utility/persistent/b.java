package com.bytedance.common.utility.persistent;

import android.content.SharedPreferences;
import android.os.Build;

/* compiled from: SharedPrefsEditorCompat.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    static final InterfaceC0075b f1783a;

    /* compiled from: SharedPrefsEditorCompat.java */
    /* renamed from: com.bytedance.common.utility.persistent.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    interface InterfaceC0075b {
        void apply(SharedPreferences.Editor editor);
    }

    /* compiled from: SharedPrefsEditorCompat.java */
    /* loaded from: classes.dex */
    static class a implements InterfaceC0075b {
        a() {
        }

        @Override // com.bytedance.common.utility.persistent.b.InterfaceC0075b
        public void apply(SharedPreferences.Editor editor) {
            editor.commit();
        }
    }

    /* compiled from: SharedPrefsEditorCompat.java */
    /* loaded from: classes.dex */
    static class c implements InterfaceC0075b {
        c() {
        }

        @Override // com.bytedance.common.utility.persistent.b.InterfaceC0075b
        public void apply(SharedPreferences.Editor editor) {
            editor.apply();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 9) {
            f1783a = new c();
        } else {
            f1783a = new a();
        }
    }

    public static void apply(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        f1783a.apply(editor);
    }
}
