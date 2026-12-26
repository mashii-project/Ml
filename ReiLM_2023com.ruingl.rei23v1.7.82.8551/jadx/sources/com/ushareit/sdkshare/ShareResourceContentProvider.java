package com.ushareit.sdkshare;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import b.a;
import b.b;
import c.c;
import c.d;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class ShareResourceContentProvider extends ContentProvider {
    private static final String[] COLUMNS = {"_display_name", "_size"};
    public static final String EXTRA_SHARE_FOLDER_INFO_VER = "share_folder_info_ver_code";
    public static final String EXTRA_VER_CODE = "ver_code";
    public static final String EXTRA_VER_NAME = "ver_name";
    public static final String METHOD_CHECK_CALLER_INFO = "checkCallerInfo";
    private static final String TAG = "ShareResourceProvider";
    private HashMap<String, List<String>> mCachePath = new HashMap<>();
    private HashMap<String, List<Long>> mCacheSize = new HashMap<>();

    private Pair<Integer, Integer> parseStartAndOffset(String str, int i) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (TextUtils.isEmpty(str)) {
            i2 = i;
        } else {
            String[] split = str.split(" ");
            if (split == null || split.length <= 1) {
                c.b(TAG, "query sort order is error");
                return null;
            }
            int length = split.length;
            i2 = i;
            int i6 = 0;
            while (i5 < length) {
                String lowerCase = split[i5].toLowerCase();
                if (lowerCase.equals("limit") && (i4 = i5 + 1) <= length) {
                    try {
                        i2 = Integer.parseInt(split[i4]);
                        if (i2 < 0) {
                            c.b(TAG, "query sort order length error! length : " + i2);
                            return null;
                        }
                    } catch (Exception unused) {
                    }
                }
                if (lowerCase.equals("offset") && (i3 = i5 + 1) <= length) {
                    try {
                        i6 = Integer.parseInt(split[i3]);
                        if (i6 < 0) {
                            c.b(TAG, "query sort order start error! start : " + i6);
                            return null;
                        }
                        if (i6 >= i) {
                            c.b(TAG, "query sort order start error! start : " + i6 + " total : " + i);
                            return null;
                        }
                    } catch (Exception unused2) {
                        continue;
                    }
                }
                i5 = i5 + 1 + 1;
            }
            i5 = i6;
        }
        int i7 = i - i5;
        if (i2 > i7) {
            i2 = i7;
        }
        return Pair.create(Integer.valueOf(i5), Integer.valueOf(i2));
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 19) {
            return null;
        }
        String callingPackage = getCallingPackage();
        if (!b.a(getContext(), callingPackage)) {
            c.a(TAG, "call Calling package " + callingPackage + " signature verification fail");
            return null;
        }
        if (!str.equals(METHOD_CHECK_CALLER_INFO)) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt(EXTRA_VER_CODE, 2);
        bundle2.putString(EXTRA_VER_NAME, "1.0.2");
        bundle2.putInt(EXTRA_SHARE_FOLDER_INFO_VER, 2);
        return bundle2;
    }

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
    public boolean onCreate() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e9, code lost:
    
        if (r14.isEmpty() != false) goto L42;
     */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Object obj;
        List<String> a2;
        List<String> list;
        if (Build.VERSION.SDK_INT < 19) {
            return null;
        }
        String callingPackage = getCallingPackage();
        if (!b.a(getContext(), callingPackage)) {
            c.a(TAG, "query Calling package " + callingPackage + " signature verification fail");
            return null;
        }
        if (strArr2 == null || strArr2.length == 0) {
            c.b(TAG, "query selectionArgs is empty!");
            return null;
        }
        String[] strArr3 = strArr == null ? COLUMNS : strArr;
        if (strArr3.length > COLUMNS.length) {
            c.b(TAG, "query projection incorrect : " + strArr3);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Collection<String> a3 = d.a(getContext());
        if (a3 != null && !a3.isEmpty()) {
            arrayList.addAll(a3);
        }
        List<String> onPrepareShareFiles = a.a().onPrepareShareFiles();
        if (onPrepareShareFiles != null && !onPrepareShareFiles.isEmpty()) {
            arrayList.addAll(onPrepareShareFiles);
        }
        c.b(TAG, "query all resourcePaths : " + arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (String str3 : strArr2) {
            if (arrayList.contains(str3)) {
                List<String> list2 = this.mCachePath.get(str3);
                List<Long> list3 = this.mCacheSize.get(str3);
                if (list2 != null && list3 != null && !list2.isEmpty()) {
                    list = list2;
                }
                list3 = new ArrayList<>();
                ArrayList arrayList4 = new ArrayList();
                File file = new File(str3);
                if (file.isDirectory() && (a2 = c.b.a(file, list3)) != null && !a2.isEmpty()) {
                    Iterator<String> it = a2.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(it.next().substring(str3.length()));
                    }
                }
                this.mCachePath.put(str3, arrayList4);
                this.mCacheSize.put(str3, list3);
                list = arrayList4;
                arrayList2.addAll(list);
                arrayList3.addAll(list3);
            } else {
                c.b(TAG, "query resourcePaths not contain selectionArg : " + str3);
            }
        }
        Pair<Integer, Integer> parseStartAndOffset = parseStartAndOffset(str2, arrayList2.size());
        if (parseStartAndOffset == null) {
            return null;
        }
        if (((Integer) parseStartAndOffset.first).intValue() + ((Integer) parseStartAndOffset.second).intValue() == arrayList2.size()) {
            for (String str4 : strArr2) {
                this.mCachePath.remove(str4);
                this.mCacheSize.remove(str4);
            }
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr3, ((Integer) parseStartAndOffset.second).intValue());
        c.b(TAG, "query start : " + parseStartAndOffset.first + " count : " + parseStartAndOffset.second + "sort : " + str2);
        for (int intValue = ((Integer) parseStartAndOffset.first).intValue(); intValue < ((Integer) parseStartAndOffset.first).intValue() + ((Integer) parseStartAndOffset.second).intValue(); intValue++) {
            ArrayList arrayList5 = new ArrayList();
            for (String str5 : strArr3) {
                if (TextUtils.equals(str5, "_display_name")) {
                    obj = arrayList2.get(intValue);
                } else {
                    if (!TextUtils.equals(str5, "_size")) {
                        c.b(TAG, "project value error!" + strArr3);
                        return null;
                    }
                    obj = arrayList3.get(intValue);
                }
                arrayList5.add(obj);
            }
            matrixCursor.addRow(arrayList5.toArray());
        }
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
