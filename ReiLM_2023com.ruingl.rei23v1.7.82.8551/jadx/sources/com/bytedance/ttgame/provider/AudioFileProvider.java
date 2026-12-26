package com.bytedance.ttgame.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.ttgame.audio.AudioHook;
import com.bytedance.ttgame.audio.c;

/* loaded from: classes2.dex */
public class AudioFileProvider extends ContentProvider {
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
        c.e("AudioFileProvider get null Context:" + getContext());
        return true;
    }

    private void hook(Context context) {
        c.d("AudioFileProvider");
        c.d("AudioFileProvider: init result=" + AudioHook.init(context));
    }
}
