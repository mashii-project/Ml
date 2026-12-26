package com.moba.unityplugin;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.apm.constant.p;
import com.moba.unityplugin.InetAddressChecker;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes2.dex */
public class LBSManager {
    private static String TAG = "LBSManager";
    private static String UnityFunctionName = "";
    private static String UnityGameObjectName = "";
    public static boolean _bGetLastKnownLocation = true;
    public static boolean _bGetLocation = false;
    private static boolean isChannelHuaweiAG = false;
    private static List<String> listProvider;
    private static Activity mActivity;
    private static LocationListener m_LocationListener;
    private static LocationManager m_LocationManager;
    private static String provider;

    public static void SetLBSManager(String str, String str2) {
        UnityGameObjectName = str;
        UnityFunctionName = str2;
        GoogleLocationUtil.setGoogleLocation(str, str2);
    }

    public static void SetChannelHuaweiAG(boolean z) {
        isChannelHuaweiAG = z;
    }

    public static void GetLocation(Activity activity, boolean z) {
        Location lastKnownLocation;
        mActivity = activity;
        _bGetLocation = false;
        _bGetLastKnownLocation = z;
        LocationManager locationManager = getLocationManager(activity.getApplicationContext());
        m_LocationManager = locationManager;
        List<String> providers = locationManager.getProviders(true);
        listProvider = providers;
        if (providers.size() == 0) {
            UnityBridge.sendMessage(UnityGameObjectName, UnityFunctionName, "");
            return;
        }
        if (listProvider.contains(p.SETTING_NETWORK)) {
            provider = p.SETTING_NETWORK;
        } else if (listProvider.contains("gps")) {
            provider = "gps";
        } else {
            UnityBridge.sendMessage(UnityGameObjectName, UnityFunctionName, "NoProvider");
            return;
        }
        if (provider != null) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "GetLocation, provider: " + provider);
            }
            if (_bGetLastKnownLocation && (lastKnownLocation = m_LocationManager.getLastKnownLocation(provider)) != null) {
                String str = lastKnownLocation.getLatitude() + "|" + lastKnownLocation.getLongitude();
                if (Utile.isDebug()) {
                    Utile.LogWarn(TAG, "GetLocation, Location Result : " + str);
                }
                if (_bGetLocation) {
                    return;
                }
                UnityBridge.sendMessage(UnityGameObjectName, UnityFunctionName, str);
                _bGetLocation = true;
                return;
            }
        }
        RegiestLocationListenner();
    }

    private static void RegiestLocationListenner() {
        new Thread(new Runnable() { // from class: com.moba.unityplugin.LBSManager.1
            @Override // java.lang.Runnable
            public void run() {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.moba.unityplugin.LBSManager.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            LocationListener unused = LBSManager.m_LocationListener = new LocationListener() { // from class: com.moba.unityplugin.LBSManager.1.1.1
                                @Override // android.location.LocationListener
                                public void onStatusChanged(String str, int i, Bundle bundle) {
                                    if (Utile.isDebug()) {
                                        Utile.LogWarn(LBSManager.TAG, "RegiestLocationListenner,LocationListener, onStatusChanged: arg0 :" + str + ",arg1 :" + i + ",arg2 :" + bundle);
                                    }
                                }

                                @Override // android.location.LocationListener
                                public void onProviderEnabled(String str) {
                                    if (Utile.isDebug()) {
                                        Utile.LogWarn(LBSManager.TAG, "RegiestLocationListenner,LocationListener, onProviderEnabled :" + str);
                                    }
                                }

                                @Override // android.location.LocationListener
                                public void onProviderDisabled(String str) {
                                    if (Utile.isDebug()) {
                                        Utile.LogWarn(LBSManager.TAG, "RegiestLocationListenner,LocationListener, onProviderDisabled :" + str);
                                    }
                                }

                                @Override // android.location.LocationListener
                                public void onLocationChanged(Location location) {
                                    String str;
                                    if (Utile.isDebug()) {
                                        Utile.LogWarn(LBSManager.TAG, "RegiestLocationListenner,LocationListener, onLocationChanged : latitude = " + location.getLatitude() + "  longitude = " + location.getLongitude());
                                    }
                                    if (location != null) {
                                        str = location.getLatitude() + "|" + location.getLongitude();
                                    } else {
                                        str = "";
                                    }
                                    if (!LBSManager._bGetLocation) {
                                        UnityBridge.sendMessage(LBSManager.UnityGameObjectName, LBSManager.UnityFunctionName, str);
                                        LBSManager._bGetLocation = true;
                                    }
                                    if (LBSManager.m_LocationManager != null) {
                                        LBSManager.m_LocationManager.removeUpdates(LBSManager.m_LocationListener);
                                    }
                                }
                            };
                            LBSManager.m_LocationManager.requestLocationUpdates(LBSManager.provider, 2000L, 5.0f, LBSManager.m_LocationListener);
                        } catch (Exception e) {
                            if (Utile.isDebug()) {
                                Utile.LogWarn(LBSManager.TAG, "RegiestLocationListenner,requestLocationUpdates, Exception :  " + e);
                            }
                        }
                    }
                });
                if (LBSManager._bGetLocation || LBSManager.mActivity == null) {
                    return;
                }
                if (LBSManager.isChannelHuaweiAG) {
                    LBSManager.startHuaweiLocation();
                    return;
                }
                InetAddressChecker inetAddressChecker = new InetAddressChecker(LBSManager.mActivity, "https://play.google.com", 4500);
                inetAddressChecker.SetJavaCallback(new InetAddressChecker.InetAddressCheckerCallback() { // from class: com.moba.unityplugin.LBSManager.1.2
                    @Override // com.moba.unityplugin.InetAddressChecker.InetAddressCheckerCallback
                    public void onNotify(boolean z) {
                        if (z) {
                            GoogleLocationUtil.getInstance().requestLocation(LBSManager.mActivity);
                        }
                    }
                });
                inetAddressChecker.check();
            }
        }).start();
    }

    private static LocationManager getLocationManager(Context context) {
        return (LocationManager) context.getSystemService("location");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startHuaweiLocation() {
        try {
            Class.forName("com.moba.unityplugin.HwLocationHelper").getMethod("startLocationUpdate", Activity.class, String.class, String.class).invoke(null, mActivity, UnityGameObjectName, UnityFunctionName);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "com.moba.unityplugin.HwLocationHelper class no found, Exception :  " + e);
            }
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (IllegalArgumentException e3) {
            e3.printStackTrace();
        } catch (NoSuchMethodException e4) {
            e4.printStackTrace();
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "com.moba.unityplugin.HwLocationHelper method no found, Exception :  " + e4);
            }
        } catch (SecurityException e5) {
            e5.printStackTrace();
        } catch (InvocationTargetException e6) {
            e6.printStackTrace();
        }
    }
}
