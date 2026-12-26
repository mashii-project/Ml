package com.moba.unityplugin;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

/* loaded from: classes2.dex */
public class UnityInitProvider extends ContentProvider {
    private static final String TAG = "UnityInitProvider";

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        initSDKReporter();
        return true;
    }

    private void initSDKReporter() {
        try {
            SDKCommonReport.Init(getContext().getAssets().open("version/android/version.xml"));
        } catch (Throwable th) {
            Log.e(TAG, "initSDKReporter, SDKCommonReport.Init, Throwable: " + th.toString());
        }
    }
}
