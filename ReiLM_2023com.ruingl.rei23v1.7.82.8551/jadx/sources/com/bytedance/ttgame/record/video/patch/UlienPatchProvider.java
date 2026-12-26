package com.bytedance.ttgame.record.video.patch;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

/* loaded from: classes2.dex */
public class UlienPatchProvider extends ContentProvider {
    private static final String TAG = "GameREC::UlienPatch";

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
        if (getContext() != null && getContext().getApplicationContext() != null) {
            hook(getContext().getApplicationContext());
            return true;
        }
        Log.e(TAG, "UlienVideoFileProvider get null Context:" + getContext());
        return true;
    }

    private void hook(Context context) {
        Log.d(TAG, "Provider: init result=" + UlienPatch.init(context));
    }
}
