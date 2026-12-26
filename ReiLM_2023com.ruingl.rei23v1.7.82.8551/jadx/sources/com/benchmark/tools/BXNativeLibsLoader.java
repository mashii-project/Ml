package com.benchmark.tools;

import android.content.Context;
import android.util.Log;
import java.util.List;

/* loaded from: classes.dex */
public class BXNativeLibsLoader {
    private static final String TAG = "BXNativeLibsLoader";
    protected static ILibraryLoader mLibraryLoader;
    private static Context sContext;
    protected static ILibraryLoader sDefaultLibraryLoader = new DefaultLibraryLoader();

    /* loaded from: classes.dex */
    public interface ILibraryLoader {
        boolean onLoadNativeLibs(List<String> list);
    }

    public static synchronized void setContext(Context context) {
        synchronized (BXNativeLibsLoader.class) {
            sContext = context;
        }
    }

    /* loaded from: classes.dex */
    public static class DefaultLibraryLoader implements ILibraryLoader {
        @Override // com.benchmark.tools.BXNativeLibsLoader.ILibraryLoader
        public boolean onLoadNativeLibs(List<String> list) {
            Log.e(BXNativeLibsLoader.TAG, "Load library start...");
            long currentTimeMillis = System.currentTimeMillis();
            for (String str : list) {
                long currentTimeMillis2 = System.currentTimeMillis();
                if (!BXSafelyLibsLoader.loadLibrary(str, BXNativeLibsLoader.sContext)) {
                    Log.e(BXNativeLibsLoader.TAG, "loadLibrary " + str + " failed");
                    return false;
                }
                long currentTimeMillis3 = System.currentTimeMillis();
                Log.e(BXNativeLibsLoader.TAG, "Load " + str + " cost " + (currentTimeMillis3 - currentTimeMillis) + "ms");
                StringBuilder sb = new StringBuilder();
                sb.append("Finish loadLibrary ");
                sb.append(str);
                sb.append(" cost time:");
                sb.append(System.currentTimeMillis() - currentTimeMillis2);
                Log.w(BXNativeLibsLoader.TAG, sb.toString());
                currentTimeMillis = currentTimeMillis3;
            }
            return true;
        }
    }

    public static void setLibraryLoad(ILibraryLoader iLibraryLoader) {
        mLibraryLoader = iLibraryLoader;
    }

    /* loaded from: classes.dex */
    public static class LibraryReferenceNode {
        public volatile boolean isLoaded;
        public String strLibName;

        public LibraryReferenceNode(String str) {
            this.isLoaded = false;
            this.strLibName = str;
            this.isLoaded = false;
        }
    }
}
