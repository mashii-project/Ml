package com.benchmark.strategy.nativePort;

import android.os.Bundle;
import com.benchmark.ByteBenchBundle;
import com.benchmark.port.BTCFeature;
import com.benchmark.runtime.BTCStrategyManagement;
import com.benchmark.tools.BXByteBenchLibsLoader;

/* loaded from: classes.dex */
public class BXDataProviderPort {
    private native int native_getDeviceFeature(int i, long j);

    private boolean ifEnableNativeEnvironment() {
        return BXByteBenchLibsLoader.isLibsLoaded();
    }

    public int init(String str) {
        return !ifEnableNativeEnvironment() ? -1 : 0;
    }

    public void isOpenRuntimeDecision(boolean z) {
        ifEnableNativeEnvironment();
    }

    public void openRepo(int i) {
        ifEnableNativeEnvironment();
    }

    public void closeRepo(int i) {
        ifEnableNativeEnvironment();
    }

    public Boolean deleteRepo(int i) {
        ifEnableNativeEnvironment();
        return false;
    }

    public void clearRepo(int i) {
        ifEnableNativeEnvironment();
    }

    public void dumpRepo(int i) {
        ifEnableNativeEnvironment();
    }

    public boolean hasValue(int i, String str) {
        if (ifEnableNativeEnvironment()) {
            return BTCStrategyManagement.getInstance().getByteBenchStrategy(i).containsKey(str);
        }
        return false;
    }

    public String getString(int i, String str) {
        if (ifEnableNativeEnvironment()) {
            return BTCStrategyManagement.getInstance().getByteBenchStrategy(i).obtainStrStrategy(str, "");
        }
        return null;
    }

    public int getInt(int i, String str, int i2) {
        return !ifEnableNativeEnvironment() ? i2 : BTCStrategyManagement.getInstance().getByteBenchStrategy(i).obtainIntStrategy(str, i2);
    }

    public long getLong(int i, String str, long j) {
        return !ifEnableNativeEnvironment() ? j : BTCStrategyManagement.getInstance().getByteBenchStrategy(i).obtainLongStrategy(str, j);
    }

    public float getFloat(int i, String str, float f) {
        return !ifEnableNativeEnvironment() ? f : BTCStrategyManagement.getInstance().getByteBenchStrategy(i).obtainFloatStrategy(str, f);
    }

    public boolean getBoolean(int i, String str, boolean z) {
        return !ifEnableNativeEnvironment() ? z : BTCStrategyManagement.getInstance().getByteBenchStrategy(i).obtainBoolStrategy(str, z);
    }

    public void getDeviceFeature(int i, BTCFeature[] bTCFeatureArr, Bundle bundle) {
        if (ifEnableNativeEnvironment()) {
            ByteBenchBundle obtain = ByteBenchBundle.obtain();
            native_getDeviceFeature(i, obtain.getHandle());
            for (BTCFeature bTCFeature : bTCFeatureArr) {
                int i2 = AnonymousClass1.$SwitchMap$com$benchmark$port$BTCFeature$BTCFeatureKind[bTCFeature.mKind.ordinal()];
                if (i2 == 1) {
                    bundle.putFloat(bTCFeature.mKey, obtain.getFloat(bTCFeature.mKey));
                } else if (i2 == 2) {
                    bundle.putString(bTCFeature.mKey, obtain.getString(bTCFeature.mKey));
                } else if (i2 == 3) {
                    bundle.putBoolean(bTCFeature.mKey, obtain.getBool(bTCFeature.mKey));
                }
            }
            obtain.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.benchmark.strategy.nativePort.BXDataProviderPort$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$benchmark$port$BTCFeature$BTCFeatureKind;

        static {
            int[] iArr = new int[BTCFeature.BTCFeatureKind.values().length];
            $SwitchMap$com$benchmark$port$BTCFeature$BTCFeatureKind = iArr;
            try {
                iArr[BTCFeature.BTCFeatureKind.FLOAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$benchmark$port$BTCFeature$BTCFeatureKind[BTCFeature.BTCFeatureKind.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$benchmark$port$BTCFeature$BTCFeatureKind[BTCFeature.BTCFeatureKind.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void storeInt(int i, String str, boolean z, int i2) {
        ifEnableNativeEnvironment();
    }

    public void storeLong(int i, String str, boolean z, long j) {
        ifEnableNativeEnvironment();
    }

    public void storeString(int i, String str, boolean z, String str2) {
        ifEnableNativeEnvironment();
    }

    public void storeBoolean(int i, String str, boolean z, boolean z2) {
        ifEnableNativeEnvironment();
    }

    public void storeFloat(int i, String str, boolean z, float f) {
        ifEnableNativeEnvironment();
    }

    public void storeStrategy(int i, String str) {
        ifEnableNativeEnvironment();
    }

    public void storeDeviceFeatureFloat(String str, float f) {
        ifEnableNativeEnvironment();
    }
}
