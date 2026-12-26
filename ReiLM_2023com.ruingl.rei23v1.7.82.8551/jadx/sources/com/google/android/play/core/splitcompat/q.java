package com.google.android.play.core.splitcompat;

import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    private final File f3317a;

    /* renamed from: b, reason: collision with root package name */
    private final String f3318b;

    q() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(File file, String str) {
        this();
        if (file == null) {
            throw new NullPointerException("Null splitFile");
        }
        this.f3317a = file;
        if (str == null) {
            throw new NullPointerException("Null splitId");
        }
        this.f3318b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File a() {
        return this.f3317a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String b() {
        return this.f3318b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f3317a.equals(qVar.a()) && this.f3318b.equals(qVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3317a.hashCode() ^ 1000003) * 1000003) ^ this.f3318b.hashCode();
    }

    public String toString() {
        String valueOf = String.valueOf(this.f3317a);
        String str = this.f3318b;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 35 + str.length());
        sb.append("SplitFileInfo{splitFile=");
        sb.append(valueOf);
        sb.append(", splitId=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
