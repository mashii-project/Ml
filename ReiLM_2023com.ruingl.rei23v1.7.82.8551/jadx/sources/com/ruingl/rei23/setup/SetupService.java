package com.ruingl.rei23.setup;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import com.bytedance.apm.battery.config.c;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ruingl.rei23.setup.PartStreamingInputStream;
import com.ruingl.rei23.setup.SetupConfig;
import com.ruingl.rei23.setup.TarGzExtractor;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class SetupService extends Service {
    private static final String CHANNEL_ID = "reilm23_setup";
    private static final int NOTIF_PROGRESS_ID = 23001;
    private static final int NOTIF_READY_ID = 23002;
    public static final int STATE_DONE = 2;
    public static final int STATE_ERROR = 3;
    public static final int STATE_IDLE = 0;
    public static final int STATE_RUNNING = 1;
    private long lastNotifAt = 0;
    private PowerManager.WakeLock wakeLock;
    private WifiManager.WifiLock wifiLock;
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    public static volatile int state = 0;
    public static volatile String title = "Preparing ReiLM: 2023";
    public static volatile String detail = "Starting download service...";
    public static volatile int percent = 0;
    public static volatile long filesExtracted = 0;
    public static volatile String errorMessage = null;
    public static volatile boolean activityVisible = false;
    private static final AtomicBoolean workerRunning = new AtomicBoolean(false);
    private static final AtomicBoolean cancelled = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public static int clampPercent(int i) {
        if (i < 0) {
            return 0;
        }
        if (i > 99) {
            return 99;
        }
        return i;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    public static boolean isReady(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            return false;
        }
        return new File(externalFilesDir, SetupConfig.MARKER_FILE).isFile() && new File(externalFilesDir, "dragon2017/android/UpdateFile.xml").isFile() && new File(externalFilesDir, "dragon2017/assets/Document/android/Document.unity3d").isFile();
    }

    public static void start(Context context) {
        if (state == 3) {
            state = 0;
            errorMessage = null;
        }
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) SetupService.class);
        if (Build.VERSION.SDK_INT >= 26) {
            context.getApplicationContext().startForegroundService(intent);
        } else {
            context.getApplicationContext().startService(intent);
        }
    }

    public static void clearReadyNotification(Context context) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(NOTIF_READY_ID);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ensureChannel();
        if (isReady(this)) {
            state = 2;
            percent = 100;
            title = "Ready!";
            detail = "Launching ReiLM: 2023...";
            stopSelf(i2);
            return 2;
        }
        startForeground(NOTIF_PROGRESS_ID, buildProgressNotification(title, detail, percent));
        if (!workerRunning.compareAndSet(false, true)) {
            return 2;
        }
        cancelled.set(false);
        state = 1;
        errorMessage = null;
        percent = 0;
        filesExtracted = 0L;
        title = "Preparing ReiLM: 2023";
        detail = "Connecting to CDN...";
        acquireLocks();
        final Context applicationContext = getApplicationContext();
        new Thread(new Runnable() { // from class: com.ruingl.rei23.setup.SetupService.1
            @Override // java.lang.Runnable
            public void run() {
                SetupService setupService;
                File externalFilesDir = applicationContext.getExternalFilesDir(null);
                File file = externalFilesDir != null ? new File(externalFilesDir, SetupConfig.TMP_DIR_NAME) : null;
                try {
                } catch (Throwable th) {
                    try {
                        SetupService.cleanupDir(file);
                        String message = th.getMessage() != null ? th.getMessage() : th.getClass().getSimpleName();
                        SetupService.errorMessage = message;
                        SetupService.title = "Setup interrupted";
                        SetupService.detail = message;
                        SetupService.state = 3;
                        SetupService.workerRunning.set(false);
                        SetupService.this.releaseLocks();
                        setupService = SetupService.this;
                    } catch (Throwable th2) {
                        SetupService.workerRunning.set(false);
                        SetupService.this.releaseLocks();
                        try {
                            SetupService.this.stopForeground(true);
                        } catch (Throwable unused) {
                        }
                        SetupService.this.stopSelf();
                        throw th2;
                    }
                }
                if (externalFilesDir == null) {
                    throw new IOException("External app storage is unavailable.");
                }
                externalFilesDir.mkdirs();
                SetupService.this.runPipeline(externalFilesDir, file);
                SetupService.title = "Ready!";
                SetupService.detail = "All game files installed.";
                SetupService.percent = 100;
                SetupService.state = 2;
                if (!SetupService.activityVisible) {
                    SetupService.this.postReadyNotification();
                }
                SetupService.workerRunning.set(false);
                SetupService.this.releaseLocks();
                setupService = SetupService.this;
                setupService.stopForeground(true);
                SetupService.this.stopSelf();
            }
        }, "reilm23-setup-svc").start();
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runPipeline(File file, File file2) throws IOException {
        PartStreamingInputStream.Listener listener = new PartStreamingInputStream.Listener() { // from class: com.ruingl.rei23.setup.SetupService.2
            @Override // com.ruingl.rei23.setup.PartStreamingInputStream.Listener
            public void onPartDownloadProgress(int i, int i2, long j, long j2, long j3, long j4) {
                double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                for (int i3 = 0; i3 < i - 1; i3++) {
                    double d2 = SetupConfig.PARTS[i3].expectedBytes;
                    Double.isNaN(d2);
                    d += d2;
                }
                double d3 = j;
                Double.isNaN(d3);
                SetupService.this.updateState(String.format(Locale.US, "Part %d of %d · Downloading", Integer.valueOf(i), Integer.valueOf(i2)), SetupConfig.formatBytes(j) + " / " + SetupConfig.formatBytes(j2) + (j3 > 0 ? " · " + SetupConfig.formatBytes(j3) + "/s" : ""), SetupService.clampPercent((int) Math.round(((d + (d3 * 0.5d)) / 5.50931456E9d) * 100.0d)), false);
            }

            @Override // com.ruingl.rei23.setup.PartStreamingInputStream.Listener
            public void onPartVerifying(int i, int i2) {
                SetupService.this.updateState(String.format(Locale.US, "Part %d of %d · Verifying", Integer.valueOf(i), Integer.valueOf(i2)), "Checking SHA-256 integrity...", SetupService.percent, true);
            }

            @Override // com.ruingl.rei23.setup.PartStreamingInputStream.Listener
            public void onPartExtractStart(int i, int i2, long j) {
                SetupService.this.updateState(String.format(Locale.US, "Part %d of %d · Extracting", Integer.valueOf(i), Integer.valueOf(i2)), String.format(Locale.US, "Unpacking resources (%,d files)...", Long.valueOf(SetupService.filesExtracted)), SetupService.percent, true);
            }

            @Override // com.ruingl.rei23.setup.PartStreamingInputStream.Listener
            public void onPartExtractProgress(int i, int i2, long j, long j2, long j3) {
                double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                for (int i3 = 0; i3 < i - 1; i3++) {
                    double d2 = SetupConfig.PARTS[i3].expectedBytes;
                    Double.isNaN(d2);
                    d += d2;
                }
                double d3 = j2;
                Double.isNaN(d3);
                double d4 = d + (d3 * 0.5d);
                double d5 = j;
                Double.isNaN(d5);
                SetupService.this.updateState(String.format(Locale.US, "Part %d of %d · Extracting", Integer.valueOf(i), Integer.valueOf(i2)), String.format(Locale.US, "%s / %s · %,d files extracted", SetupConfig.formatBytes(j), SetupConfig.formatBytes(j2), Long.valueOf(SetupService.filesExtracted)), SetupService.clampPercent((int) Math.round(((d4 + (d5 * 0.5d)) / 5.50931456E9d) * 100.0d)), false);
            }

            @Override // com.ruingl.rei23.setup.PartStreamingInputStream.Listener
            public void onPartDeleted(int i, int i2) {
                SetupService.this.updateState(String.format(Locale.US, "Part %d of %d · Cleaned up", Integer.valueOf(i), Integer.valueOf(i2)), "Deleted temporary part to save storage...", SetupService.percent, true);
            }
        };
        SetupConfig.Part[] partArr = SetupConfig.PARTS;
        AtomicBoolean atomicBoolean = cancelled;
        TarGzExtractor.extract(new PartStreamingInputStream(partArr, file2, atomicBoolean, listener), file, atomicBoolean, new TarGzExtractor.ExtractListener() { // from class: com.ruingl.rei23.setup.SetupService.3
            @Override // com.ruingl.rei23.setup.TarGzExtractor.ExtractListener
            public void onEntryExtracted(long j, long j2, String str) {
                SetupService.filesExtracted = j;
            }
        });
        cleanupDir(file2);
        File file3 = new File(file, "dragon2017/android/UpdateFile.xml");
        File file4 = new File(file, "dragon2017/assets/Document/android/Document.unity3d");
        if (!file3.isFile() || !file4.isFile()) {
            throw new IOException("Extraction finished but core game files are missing.");
        }
        FileOutputStream fileOutputStream = new FileOutputStream(new File(file, SetupConfig.MARKER_FILE));
        try {
            fileOutputStream.write(SetupConfig.MARKER_CONTENT.getBytes(UTF_8));
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateState(String str, String str2, int i, boolean z) {
        title = str;
        detail = str2;
        percent = i;
        long currentTimeMillis = System.currentTimeMillis();
        if (z || currentTimeMillis - this.lastNotifAt >= 1000) {
            this.lastNotifAt = currentTimeMillis;
            try {
                NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.notify(NOTIF_PROGRESS_ID, buildProgressNotification(str, str2, i));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void ensureChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
                if (notificationManager != null) {
                    NotificationChannel notificationChannel = new NotificationChannel("reilm23_setup", "ReiLM: 2023 Setup", 2);
                    notificationChannel.setDescription("Downloads and extracts ReiLM: 2023 game resources");
                    notificationChannel.setShowBadge(false);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private Notification buildProgressNotification(String str, String str2, int i) {
        Notification.Builder builder;
        PendingIntent makeActivityIntent = makeActivityIntent();
        if (Build.VERSION.SDK_INT >= 26) {
            builder = new Notification.Builder(this, "reilm23_setup");
        } else {
            builder = new Notification.Builder(this);
        }
        builder.setSmallIcon(getApplicationInfo().icon).setContentTitle("ReiLM: 2023 Setup · " + i + "%").setContentText(str + " — you can switch apps or lock screen").setProgress(100, i, i == 0).setOngoing(true).setOnlyAlertOnce(true).setContentIntent(makeActivityIntent);
        builder.setStyle(new Notification.BigTextStyle().bigText(str + "\n" + str2 + "\nSafe to switch apps or turn off screen."));
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postReadyNotification() {
        Notification.Builder builder;
        try {
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            if (notificationManager == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                builder = new Notification.Builder(this, "reilm23_setup");
            } else {
                builder = new Notification.Builder(this);
            }
            builder.setSmallIcon(getApplicationInfo().icon).setContentTitle("ReiLM: 2023 is ready").setContentText("Tap to play").setAutoCancel(true).setContentIntent(makeActivityIntent());
            notificationManager.notify(NOTIF_READY_ID, builder.build());
        } catch (Throwable unused) {
        }
    }

    private PendingIntent makeActivityIntent() {
        Intent intent = new Intent(this, (Class<?>) SetupActivity.class);
        intent.addFlags(603979776);
        return PendingIntent.getActivity(this, 0, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
    }

    private void acquireLocks() {
        try {
            PowerManager powerManager = (PowerManager) getSystemService(c.BATTERY_POWER_LOCK);
            if (powerManager != null && this.wakeLock == null) {
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "reilm23:setup");
                this.wakeLock = newWakeLock;
                newWakeLock.acquire(7200000L);
            }
        } catch (Throwable unused) {
        }
        try {
            WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi");
            if (wifiManager == null || this.wifiLock != null) {
                return;
            }
            WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(Build.VERSION.SDK_INT >= 29 ? 4 : 3, "reilm23:setup-wifi");
            this.wifiLock = createWifiLock;
            createWifiLock.setReferenceCounted(false);
            this.wifiLock.acquire();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseLocks() {
        try {
            PowerManager.WakeLock wakeLock = this.wakeLock;
            if (wakeLock != null && wakeLock.isHeld()) {
                this.wakeLock.release();
            }
        } catch (Throwable unused) {
        }
        this.wakeLock = null;
        try {
            WifiManager.WifiLock wifiLock = this.wifiLock;
            if (wifiLock != null && wifiLock.isHeld()) {
                this.wifiLock.release();
            }
        } catch (Throwable unused2) {
        }
        this.wifiLock = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cleanupDir(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    cleanupDir(file2);
                }
                file2.delete();
            }
        }
        file.delete();
    }

    @Override // android.app.Service
    public void onDestroy() {
        releaseLocks();
        super.onDestroy();
    }
}
