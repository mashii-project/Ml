package net.aihelp.core.util.permission;

import android.app.Activity;
import net.aihelp.core.util.permission.Permission;

/* loaded from: classes3.dex */
public class AIHelpPermissions {
    private static AIHelpPermissions sInstance;
    private PermissionHelper helper;
    private Object object;
    private String permission;
    private int requestCode = 0;

    private AIHelpPermissions() {
    }

    public void requestPermissions(Activity activity, String str, int i) {
        setHost(activity).setRequestPermission(str).setRequestCode(i).request();
    }

    public AIHelpPermissions setHost(Object obj) {
        this.object = obj;
        return this;
    }

    public AIHelpPermissions setRequestPermission(String str) {
        this.permission = str;
        return this;
    }

    public AIHelpPermissions setRequestCode(int i) {
        this.requestCode = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: net.aihelp.core.util.permission.AIHelpPermissions$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$net$aihelp$core$util$permission$Permission$State;

        static {
            int[] iArr = new int[Permission.State.values().length];
            $SwitchMap$net$aihelp$core$util$permission$Permission$State = iArr;
            try {
                iArr[Permission.State.AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$net$aihelp$core$util$permission$Permission$State[Permission.State.UNAVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$net$aihelp$core$util$permission$Permission$State[Permission.State.RATIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$net$aihelp$core$util$permission$Permission$State[Permission.State.ASKABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void request() {
        this.helper = PermissionHelper.getInstance(this.object, this.permission, this.requestCode);
        int i = AnonymousClass1.$SwitchMap$net$aihelp$core$util$permission$Permission$State[this.helper.checkPermissionState().ordinal()];
        if (i == 1) {
            this.helper.invokePermissionCallback(Permission.Result.GRANTED);
            return;
        }
        if (i == 2) {
            this.helper.invokePermissionCallback(Permission.Result.NONE);
        } else if (i == 3) {
            this.helper.invokePermissionCallback(Permission.Result.RATIONAL);
        } else {
            if (i != 4) {
                return;
            }
            this.helper.requestPermission();
        }
    }

    public void onRequestPermissionsResult(boolean z) {
        PermissionHelper permissionHelper = this.helper;
        if (permissionHelper != null) {
            permissionHelper.onRequestPermissionsResult(z);
        }
    }

    public static AIHelpPermissions getInstance() {
        if (sInstance == null) {
            synchronized (PermissionHelper.class) {
                if (sInstance == null) {
                    sInstance = new AIHelpPermissions();
                }
            }
        }
        return sInstance;
    }
}
