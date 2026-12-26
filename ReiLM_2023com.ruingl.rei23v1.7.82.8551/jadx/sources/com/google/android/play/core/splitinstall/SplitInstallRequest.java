package com.google.android.play.core.splitinstall;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class SplitInstallRequest {

    /* renamed from: a, reason: collision with root package name */
    private final List<String> f3321a;

    /* renamed from: b, reason: collision with root package name */
    private final List<Locale> f3322b;

    /* loaded from: classes2.dex */
    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private final List<String> f3323a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private final List<Locale> f3324b = new ArrayList();

        private Builder() {
        }

        /* synthetic */ Builder(byte[] bArr) {
        }

        public Builder addLanguage(Locale locale) {
            this.f3324b.add(locale);
            return this;
        }

        public Builder addModule(String str) {
            this.f3323a.add(str);
            return this;
        }

        public SplitInstallRequest build() {
            return new SplitInstallRequest(this);
        }
    }

    /* synthetic */ SplitInstallRequest(Builder builder) {
        this.f3321a = new ArrayList(builder.f3323a);
        this.f3322b = new ArrayList(builder.f3324b);
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public List<Locale> getLanguages() {
        return this.f3322b;
    }

    public List<String> getModuleNames() {
        return this.f3321a;
    }

    public String toString() {
        return String.format("SplitInstallRequest{modulesNames=%s,languages=%s}", this.f3321a, this.f3322b);
    }
}
