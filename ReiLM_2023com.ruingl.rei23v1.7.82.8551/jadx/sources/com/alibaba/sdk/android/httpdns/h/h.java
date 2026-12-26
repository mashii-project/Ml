package com.alibaba.sdk.android.httpdns.h;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.g.i;
import com.alibaba.sdk.android.httpdns.g.j;
import com.alibaba.sdk.android.httpdns.g.k;
import com.bytedance.librarian.c;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class h {
    public static void a(com.alibaba.sdk.android.httpdns.d.d dVar, String str, i<g> iVar) {
        String str2;
        b[] a2;
        RequestIpType requestIpType;
        StringBuilder sb = new StringBuilder();
        sb.append(c.a.SEPARATOR);
        sb.append(dVar.getAccountId());
        sb.append("/ss?platform=android&sdk_version=");
        sb.append("2.3.0");
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            str2 = "&region=" + str;
        }
        sb.append(str2);
        sb.append(com.alibaba.sdk.android.httpdns.e.f.e());
        String sb2 = sb.toString();
        HttpDnsSettings.NetworkDetector a3 = dVar.a();
        if (a3 == null || a3.getNetType(dVar.getContext()) != NetType.v6) {
            a2 = a(dVar.m18a().a(), dVar.m18a().getPorts(), dVar.m17a().m9a(), dVar.m17a().getPorts(), dVar.b().m9a(), dVar.b().getPorts());
            requestIpType = RequestIpType.v4;
        } else {
            a2 = a(dVar.m18a().b(), dVar.m18a().a(), dVar.m17a().b(), dVar.m17a().a(), dVar.b().b(), dVar.b().a());
            requestIpType = RequestIpType.v6;
        }
        try {
            dVar.m19a().execute(new com.alibaba.sdk.android.httpdns.g.f(new k(new com.alibaba.sdk.android.httpdns.g.g(new com.alibaba.sdk.android.httpdns.g.g(new com.alibaba.sdk.android.httpdns.g.c(new com.alibaba.sdk.android.httpdns.g.d(dVar.d(), a2[0].b(), a2[0].a(dVar.d()), sb2, dVar.getTimeout(), requestIpType), new j<g>() { // from class: com.alibaba.sdk.android.httpdns.h.h.1
                @Override // com.alibaba.sdk.android.httpdns.g.j
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public g a(String str3) {
                    return g.a(str3);
                }
            }), new com.alibaba.sdk.android.httpdns.g.e(com.alibaba.sdk.android.httpdns.f.b.a(dVar.getAccountId()))), new e(a2)), a2.length - 1), iVar));
        } catch (Throwable th) {
            iVar.b(th);
        }
    }

    private static b[] a(String[] strArr, int[] iArr, String[] strArr2, int[] iArr2, String[] strArr3, int[] iArr3) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (strArr != null) {
            int i = 0;
            while (i < strArr.length) {
                arrayList.add(strArr[i]);
                arrayList2.add(Integer.valueOf((iArr == null || iArr.length <= i) ? -1 : iArr[i]));
                i++;
            }
        }
        if (strArr2 != null) {
            int i2 = 0;
            while (i2 < strArr2.length) {
                arrayList.add(strArr2[i2]);
                arrayList2.add(Integer.valueOf((iArr2 == null || iArr2.length <= i2) ? -1 : iArr2[i2]));
                i2++;
            }
        }
        if (strArr3 != null) {
            int i3 = 0;
            while (i3 < strArr3.length) {
                arrayList.add(strArr3[i3]);
                arrayList2.add(Integer.valueOf((iArr3 == null || iArr3.length <= i3) ? -1 : iArr3[i3]));
                i3++;
            }
        }
        b[] bVarArr = new b[arrayList.size()];
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            bVarArr[i4] = new b((String) arrayList.get(i4), ((Integer) arrayList2.get(i4)).intValue());
        }
        return bVarArr;
    }
}
