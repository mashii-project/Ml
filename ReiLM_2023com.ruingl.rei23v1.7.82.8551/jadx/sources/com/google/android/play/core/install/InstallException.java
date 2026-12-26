package com.google.android.play.core.install;

import com.google.android.play.core.tasks.j;

/* loaded from: classes2.dex */
public class InstallException extends j {

    /* renamed from: a, reason: collision with root package name */
    private final int f3199a;

    public InstallException(int i) {
        super(String.format("Install Error(%d): %s", Integer.valueOf(i), com.google.android.play.core.install.model.a.a(i)));
        if (i == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
        this.f3199a = i;
    }

    @Override // com.google.android.play.core.tasks.j
    public int getErrorCode() {
        return this.f3199a;
    }
}
