package com.google.android.play.core.splitinstall.testing;

import android.content.Context;
import com.google.android.play.core.common.LocalTestingException;
import com.google.android.play.core.splitcompat.SplitCompat;
import com.google.android.play.core.splitinstall.k;
import com.google.android.play.core.splitinstall.p;
import java.io.File;

/* loaded from: classes2.dex */
public class FakeSplitInstallManagerFactory {

    /* renamed from: a, reason: collision with root package name */
    private static FakeSplitInstallManager f3399a;

    public static FakeSplitInstallManager create(Context context) {
        try {
            File b2 = k.a(context).b();
            if (b2 == null) {
                throw new LocalTestingException("Failed to retrieve local testing directory path");
            }
            if (b2.exists()) {
                return create(context, b2);
            }
            throw new LocalTestingException(String.format("Local testing directory not found: %s", b2));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static synchronized FakeSplitInstallManager create(Context context, File file) {
        FakeSplitInstallManager fakeSplitInstallManager;
        synchronized (FakeSplitInstallManagerFactory.class) {
            FakeSplitInstallManager fakeSplitInstallManager2 = f3399a;
            if (fakeSplitInstallManager2 == null) {
                f3399a = createNewInstance(context, file);
            } else if (!fakeSplitInstallManager2.c().getAbsolutePath().equals(file.getAbsolutePath())) {
                throw new RuntimeException(String.format("Different module directories used to initialize FakeSplitInstallManager: '%s' and '%s'", f3399a.c().getAbsolutePath(), file.getAbsolutePath()));
            }
            fakeSplitInstallManager = f3399a;
        }
        return fakeSplitInstallManager;
    }

    public static FakeSplitInstallManager createNewInstance(Context context, File file) {
        SplitCompat.install(context);
        return new FakeSplitInstallManager(context, file, new p(context, context.getPackageName()));
    }
}
