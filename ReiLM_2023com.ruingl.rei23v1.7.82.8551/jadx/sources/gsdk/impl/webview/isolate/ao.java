package gsdk.impl.webview.isolate;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.bytedance.ttgame.module.webview.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PermissionMediator.java */
/* loaded from: classes3.dex */
public class ao {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4090a = "ao";

    /* renamed from: b, reason: collision with root package name */
    private static int f4091b;

    /* renamed from: c, reason: collision with root package name */
    private static Map<Integer, b> f4092c = new HashMap();
    private static Map<String, Map<String, Integer>> d = new HashMap();

    /* compiled from: PermissionMediator.java */
    /* loaded from: classes3.dex */
    public static abstract class a implements b {
        @Override // gsdk.impl.webview.isolate.ao.b
        public void a(boolean z, String str) {
        }

        @Override // gsdk.impl.webview.isolate.ao.b
        public void a(boolean z, String[] strArr, int[] iArr) {
        }
    }

    /* compiled from: PermissionMediator.java */
    /* loaded from: classes3.dex */
    public interface b {
        void a(boolean z, String str);

        void a(boolean z, String[] strArr, int[] iArr);
    }

    public static void a(String str, Activity activity, int i, String[] strArr, int[] iArr, String str2, String str3, String str4) {
        b bVar;
        boolean z;
        if (strArr.length == 0 || iArr.length == 0 || (bVar = f4092c.get(Integer.valueOf(i))) == null) {
            return;
        }
        boolean z2 = false;
        if (strArr.length == 1) {
            z = iArr[0] == 0;
            bVar.a(z, strArr[0]);
        } else {
            int length = iArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z2 = true;
                    break;
                } else {
                    if (iArr[i2] != 0) {
                        bVar.a(false, strArr, iArr);
                        break;
                    }
                    i2++;
                }
            }
            if (z2) {
                bVar.a(true, strArr, iArr);
            }
            z = z2;
        }
        if (!z && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str2)) {
            a(activity, a(activity, strArr, iArr), a(str, activity, strArr, iArr), str2, str3, str4, false);
        }
        f4092c.remove(Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r11[0] == 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(String str, Activity activity, String[] strArr, int[] iArr, String str2, String str3, String str4) {
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        boolean z = false;
        if (strArr.length != 1) {
            for (int i : iArr) {
                if (i != 0) {
                    break;
                }
            }
            z = true;
        }
        if (!z && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str2)) {
            a(activity, a(activity, strArr, iArr), a(str, activity, strArr, iArr), str2, str3, str4, true);
        } else {
            activity.finish();
        }
    }

    public static boolean a(String str, Activity activity, String[] strArr, int[] iArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (iArr[i] != 0 && ActivityCompat.shouldShowRequestPermissionRationale(activity, strArr[i])) {
                if (d.containsKey(str)) {
                    Map<String, Integer> map = d.get(str);
                    if (map != null && map.containsKey(strArr[i])) {
                        map.put(strArr[i], Integer.valueOf(map.get(strArr[i]).intValue() + 1));
                        return map.get(strArr[i]).intValue() < 2;
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put(strArr[i], 1);
                    d.put(str, hashMap);
                    return true;
                }
                HashMap hashMap2 = new HashMap();
                hashMap2.put(strArr[i], 1);
                d.put(str, hashMap2);
                return true;
            }
        }
        return false;
    }

    public static void a(Activity activity, int i, String[] strArr, int[] iArr) {
        a(activity, i, strArr, iArr, (String) null);
    }

    public static void a(Activity activity, int i, String[] strArr, int[] iArr, String str) {
        boolean z;
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        boolean z2 = false;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (iArr[i2] != 0 && !ActivityCompat.shouldShowRequestPermissionRationale(activity, strArr[i2])) {
                a(activity.getApplicationContext(), strArr[i2]);
            }
        }
        b bVar = f4092c.get(Integer.valueOf(i));
        if (bVar != null) {
            if (strArr.length == 1) {
                z = iArr[0] == 0;
                bVar.a(z, strArr[0]);
            } else {
                int length = iArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z2 = true;
                        break;
                    } else {
                        if (iArr[i3] != 0) {
                            bVar.a(false, strArr, iArr);
                            break;
                        }
                        i3++;
                    }
                }
                if (z2) {
                    bVar.a(true, strArr, iArr);
                }
                z = z2;
            }
            if (!z && !TextUtils.isEmpty(str)) {
                a(activity, a(activity, strArr, iArr), str);
            }
            f4092c.remove(Integer.valueOf(i));
        }
    }

    public static void a(Activity activity, int i, String[] strArr, int[] iArr, String str, String str2) {
        b bVar;
        boolean z;
        boolean z2;
        if (strArr.length == 0 || iArr.length == 0 || (bVar = f4092c.get(Integer.valueOf(i))) == null) {
            return;
        }
        if (strArr.length == 1) {
            z2 = iArr[0] == 0;
            bVar.a(z2, strArr[0]);
        } else {
            int length = iArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = true;
                    break;
                } else {
                    if (iArr[i2] != 0) {
                        bVar.a(false, strArr, iArr);
                        z = false;
                        break;
                    }
                    i2++;
                }
            }
            if (z) {
                bVar.a(true, strArr, iArr);
            }
            z2 = z;
        }
        if (!z2 && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            a(activity, a(activity, strArr, iArr), str, str2, false);
        }
        f4092c.remove(Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r7[0] == 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Activity activity, String[] strArr, int[] iArr, String str, String str2) {
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        boolean z = false;
        if (strArr.length != 1) {
            for (int i : iArr) {
                if (i != 0) {
                    break;
                }
            }
            z = true;
        }
        if (!z && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            a(activity, a(activity, strArr, iArr), str, str2, true);
        } else {
            activity.finish();
        }
    }

    public static void a(Activity activity, String str, b bVar) {
        a(activity, new String[]{str}, bVar);
    }

    public static void a(Activity activity, String[] strArr, b bVar) {
        if (activity == null || strArr == null || strArr.length <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (ContextCompat.checkSelfPermission(activity, str) != 0) {
                        arrayList.add(str);
                    }
                } catch (Exception unused) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList.isEmpty()) {
            if (bVar != null) {
                if (strArr.length == 1) {
                    bVar.a(true, strArr[0]);
                    return;
                } else {
                    bVar.a(true, strArr, null);
                    return;
                }
            }
            return;
        }
        int i = f4091b + 1;
        f4091b = i;
        if (i > 255) {
            f4091b = 0;
        }
        f4092c.put(Integer.valueOf(f4091b), bVar);
        ActivityCompat.requestPermissions(activity, (String[]) arrayList.toArray(new String[arrayList.size()]), f4091b);
    }

    public static boolean a(Activity activity, String str) {
        return (ContextCompat.checkSelfPermission(activity, str) == 0 || ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) ? false : true;
    }

    public static boolean a(Activity activity, String[] strArr, int[] iArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (iArr[i] != 0 && !ActivityCompat.shouldShowRequestPermissionRationale(activity, strArr[i])) {
                return true;
            }
        }
        return false;
    }

    public static void a(Activity activity, String[] strArr, int[] iArr, boolean[] zArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (iArr[i] != 0) {
                zArr[i] = !ActivityCompat.shouldShowRequestPermissionRationale(activity, strArr[i]);
            }
        }
    }

    public static boolean a(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("android.permission.CAMERA".equals(str)) {
            Toast.makeText(context, context.getString(R.string.gsdk_webview_upload_permission_video), 0).show();
        } else if ("android.permission.WRITE_EXTERNAL_STORAGE".equals(str) || "android.permission.READ_EXTERNAL_STORAGE".equals(str)) {
            Toast.makeText(context, context.getString(R.string.gsdk_webview_upload_permission_file), 0).show();
        }
    }

    public static void a(final Activity activity, boolean z, String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setMessage(str);
        builder.setCancelable(false);
        if (z) {
            builder.setPositiveButton(R.string.gsdk_webview_settings, new DialogInterface.OnClickListener() { // from class: gsdk.impl.webview.isolate.ao.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.fromParts("package", activity.getPackageName(), null));
                    activity.startActivity(intent);
                }
            });
            builder.setNegativeButton(R.string.gsdk_webview_cancel, new DialogInterface.OnClickListener() { // from class: gsdk.impl.webview.isolate.ao.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
        } else {
            builder.setPositiveButton(R.string.gsdk_webview_confirm, new DialogInterface.OnClickListener() { // from class: gsdk.impl.webview.isolate.ao.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
        }
        builder.create().show();
    }

    public static void a(final Activity activity, boolean z, String str, String str2, final boolean z2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        if (z) {
            builder.setMessage(str2);
        } else {
            builder.setMessage(str);
        }
        builder.setCancelable(false);
        if (z) {
            builder.setPositiveButton(activity.getApplicationContext().getString(R.string.gsdk_webview_settings), new DialogInterface.OnClickListener() { // from class: gsdk.impl.webview.isolate.ao.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.fromParts("package", activity.getPackageName(), null));
                    activity.startActivity(intent);
                    if (z2) {
                        activity.finish();
                    }
                }
            });
            builder.setNegativeButton(activity.getApplicationContext().getString(R.string.gsdk_webview_cancel), new DialogInterface.OnClickListener() { // from class: gsdk.impl.webview.isolate.ao.5
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                    if (z2) {
                        activity.finish();
                    }
                }
            });
        } else {
            builder.setPositiveButton(activity.getApplicationContext().getString(R.string.gsdk_webview_confirm), new DialogInterface.OnClickListener() { // from class: gsdk.impl.webview.isolate.ao.6
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                    if (z2) {
                        activity.finish();
                    }
                }
            });
        }
        builder.create().show();
    }

    public static void a(final Activity activity, boolean z, boolean z2, String str, String str2, String str3, final boolean z3) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        if (z) {
            builder.setMessage(str3);
        } else if (z2) {
            builder.setMessage(str);
        } else {
            builder.setMessage(str2);
        }
        builder.setCancelable(false);
        if (z) {
            builder.setPositiveButton(activity.getApplicationContext().getString(R.string.gsdk_webview_settings), new DialogInterface.OnClickListener() { // from class: gsdk.impl.webview.isolate.ao.7
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.fromParts("package", activity.getPackageName(), null));
                    activity.startActivity(intent);
                    if (z3) {
                        activity.finish();
                    }
                }
            });
            builder.setNegativeButton(activity.getApplicationContext().getString(R.string.gsdk_webview_cancel), new DialogInterface.OnClickListener() { // from class: gsdk.impl.webview.isolate.ao.8
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                    if (z3) {
                        activity.finish();
                    }
                }
            });
        } else {
            builder.setPositiveButton(activity.getApplicationContext().getString(R.string.gsdk_webview_confirm), new DialogInterface.OnClickListener() { // from class: gsdk.impl.webview.isolate.ao.9
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                    if (z3) {
                        activity.finish();
                    }
                }
            });
        }
        builder.create().show();
    }
}
