package com.ss.android.agilelogger.formatter.message;

import com.ss.android.agilelogger.formatter.b;
import java.util.Date;

/* compiled from: DefaultDateFormatter.java */
/* loaded from: classes3.dex */
public class a implements b<String> {

    /* renamed from: a, reason: collision with root package name */
    private Date f3627a;

    @Override // com.ss.android.agilelogger.formatter.b
    public String format(String str) {
        return str;
    }

    public a() {
        this("MM-dd HH:mm:ss");
    }

    public a(String str) {
        this.f3627a = new Date();
    }
}
