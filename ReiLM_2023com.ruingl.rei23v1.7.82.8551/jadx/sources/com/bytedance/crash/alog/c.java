package com.bytedance.crash.alog;

import android.text.TextUtils;
import com.bytedance.crash.NpthBus;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DefaultAlogUploadStrategy.java */
/* loaded from: classes.dex */
public class c implements e {

    /* renamed from: a, reason: collision with root package name */
    private String f1827a;

    public c(String str) {
        this.f1827a = str;
    }

    public c() {
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c9  */
    @Override // com.bytedance.crash.alog.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<String> getUploadAlogFiles(String str, long j) {
        File file;
        if (this.f1827a == null) {
            this.f1827a = com.bytedance.crash.util.b.getCurProcessName(NpthBus.getApplicationContext());
        }
        boolean z = this.f1827a != null ? !r1.contains(":") : true;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        try {
            File file2 = new File(str);
            File file3 = null;
            if (!file2.exists() || file2.listFiles() == null) {
                file = null;
            } else {
                String replace = this.f1827a.contains(":") ? this.f1827a.replace(":", "-") : this.f1827a;
                File file4 = null;
                long j2 = 0;
                long j3 = 0;
                for (File file5 : file2.listFiles()) {
                    String name = file5.getName();
                    if (name.endsWith(".hot") && ((!z || !file5.getName().contains("-")) && ((z || file5.getName().contains("-")) && name.contains(replace)))) {
                        String[] split = name.split("_");
                        long j4 = -1;
                        if (split != null && split.length >= 4) {
                            j4 = Long.parseLong(split[3]);
                        } else if (split != null && split.length > 1) {
                            j4 = Long.parseLong(split[0]);
                            if (j > 0 || j4 <= j) {
                                if (j2 >= j4) {
                                    file4 = file3;
                                    j3 = j2;
                                    file3 = file5;
                                    j2 = j4;
                                } else if (j3 < j4) {
                                    file4 = file5;
                                    j3 = j4;
                                }
                            }
                        }
                        if (j > 0) {
                        }
                        if (j2 >= j4) {
                        }
                    }
                }
                file = file3;
                file3 = file4;
            }
            if (file3 != null && file3.length() > 0) {
                arrayList.add(file3.getAbsolutePath());
            }
            if (file != null && file.length() > 0) {
                arrayList.add(file.getAbsolutePath());
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }
}
