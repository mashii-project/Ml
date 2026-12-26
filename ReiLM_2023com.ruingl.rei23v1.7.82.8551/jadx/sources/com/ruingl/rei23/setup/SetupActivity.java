package com.ruingl.rei23.setup;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StatFs;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.io.InputStream;
import org.apache.http.protocol.HTTP;

/* loaded from: classes4.dex */
public class SetupActivity extends Activity {
    private TextView percentText;
    private View progressFill;
    private View progressTrack;
    private TextView statusDetail;
    private TextView statusTitle;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private boolean launched = false;
    private boolean errorDialogShown = false;
    private final Runnable pollTask = new Runnable() { // from class: com.ruingl.rei23.setup.SetupActivity.1
        @Override // java.lang.Runnable
        public void run() {
            if (SetupActivity.this.isFinishing() || SetupActivity.this.launched) {
                return;
            }
            SetupActivity.this.syncFromService();
            if (SetupActivity.this.launched || SetupService.state != 1) {
                return;
            }
            SetupActivity.this.mainHandler.postDelayed(this, 250L);
        }
    };

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().addFlags(1152);
        SetupService.clearReadyNotification(this);
        if (SetupService.isReady(this)) {
            launchGame();
            return;
        }
        buildUi();
        if (SetupService.state == 1) {
            syncFromService();
        } else {
            checkAndStart();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        SetupService.activityVisible = true;
        SetupService.clearReadyNotification(this);
        if (SetupService.isReady(this)) {
            launchGame();
        } else {
            this.mainHandler.removeCallbacks(this.pollTask);
            this.mainHandler.post(this.pollTask);
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        SetupService.activityVisible = false;
        this.mainHandler.removeCallbacks(this.pollTask);
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncFromService() {
        String str;
        int i = SetupService.state;
        updateUi(SetupService.title, SetupService.detail, SetupService.percent);
        if (i == 2 || SetupService.isReady(this)) {
            updateUi("Ready!", "Launching ReiLM: 2023...", 100);
            this.mainHandler.postDelayed(new Runnable() { // from class: com.ruingl.rei23.setup.SetupActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    SetupActivity.this.launchGame();
                }
            }, 300L);
            return;
        }
        if (i != 3 || this.errorDialogShown) {
            return;
        }
        this.errorDialogShown = true;
        if (SetupService.errorMessage != null) {
            str = SetupService.errorMessage;
        } else {
            str = "Unknown network or storage error.";
        }
        showError("Setup interrupted:\n\n" + str + "\n\nTap Retry to try again.");
    }

    private void buildUi() {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(Color.parseColor("#0B1020"));
        Bitmap loadAssetBitmap = loadAssetBitmap("reilm23/setup_bg.jpg");
        if (loadAssetBitmap != null) {
            ImageView imageView = new ImageView(this);
            imageView.setImageBitmap(loadAssetBitmap);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
            View view = new View(this);
            view.setBackgroundColor(Color.parseColor("#B0090E1B"));
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        int dp = dp(24);
        linearLayout.setPadding(dp, dp, dp, dp);
        Bitmap loadAssetBitmap2 = loadAssetBitmap("reilm23/setup_logo.png");
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        if (loadAssetBitmap2 != null) {
            ImageView imageView2 = new ImageView(this);
            imageView2.setImageBitmap(loadAssetBitmap2);
            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp(72), dp(72));
            layoutParams.rightMargin = dp(14);
            linearLayout2.addView(imageView2, layoutParams);
        }
        TextView textView = new TextView(this);
        textView.setText("ReiLM: 2023");
        textView.setTextColor(Color.parseColor("#F5D07A"));
        textView.setTextSize(2, 26.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        linearLayout2.addView(textView);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = dp(14);
        linearLayout.addView(linearLayout2, layoutParams2);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(dp(22), dp(18), dp(22), dp(18));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#CC11192E"));
        gradientDrawable.setCornerRadius(dp(14));
        gradientDrawable.setStroke(dp(1), Color.parseColor("#44F5D07A"));
        linearLayout3.setBackground(gradientDrawable);
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        TextView textView2 = new TextView(this);
        this.statusTitle = textView2;
        textView2.setText(SetupService.title);
        this.statusTitle.setTextColor(-1);
        this.statusTitle.setTextSize(2, 16.0f);
        this.statusTitle.setTypeface(Typeface.DEFAULT_BOLD);
        linearLayout4.addView(this.statusTitle, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = new TextView(this);
        this.percentText = textView3;
        textView3.setText(SetupService.percent + "%");
        this.percentText.setTextColor(Color.parseColor("#F5D07A"));
        this.percentText.setTextSize(2, 15.0f);
        this.percentText.setTypeface(Typeface.DEFAULT_BOLD);
        linearLayout4.addView(this.percentText);
        linearLayout3.addView(linearLayout4, new LinearLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(this);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor("#33FFFFFF"));
        gradientDrawable2.setCornerRadius(dp(6));
        frameLayout2.setBackground(gradientDrawable2);
        this.progressTrack = frameLayout2;
        this.progressFill = new View(this);
        GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#D4A143"), Color.parseColor("#F8DC88")});
        gradientDrawable3.setCornerRadius(dp(6));
        this.progressFill.setBackground(gradientDrawable3);
        frameLayout2.addView(this.progressFill, new FrameLayout.LayoutParams(0, -1));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, dp(10));
        layoutParams3.topMargin = dp(12);
        layoutParams3.bottomMargin = dp(10);
        linearLayout3.addView(frameLayout2, layoutParams3);
        TextView textView4 = new TextView(this);
        this.statusDetail = textView4;
        textView4.setText(SetupService.detail);
        this.statusDetail.setTextColor(Color.parseColor("#CFD8EC"));
        this.statusDetail.setTextSize(2, 13.0f);
        linearLayout3.addView(this.statusDetail);
        TextView textView5 = new TextView(this);
        textView5.setText("Streams 1 part at a time (~1 GB temp space). You can switch apps or turn off your screen.");
        textView5.setTextColor(Color.parseColor("#8899BB"));
        textView5.setTextSize(2, 11.0f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = dp(8);
        linearLayout3.addView(textView5, layoutParams4);
        linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(Math.min(dp(500), (int) (getResources().getDisplayMetrics().widthPixels * 0.86f)), -2));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 17;
        frameLayout.addView(linearLayout, layoutParams5);
        setContentView(frameLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndStart() {
        this.errorDialogShown = false;
        File externalFilesDir = getExternalFilesDir(null);
        if (externalFilesDir == null) {
            showError("External app storage is unavailable. Please ensure storage is mounted and tap Retry.");
            return;
        }
        externalFilesDir.mkdirs();
        try {
            long availableBytes = new StatFs(externalFilesDir.getAbsolutePath()).getAvailableBytes();
            if (availableBytes < SetupConfig.MIN_FREE_BYTES) {
                showError("Not enough free storage.\n\nAvailable: " + SetupConfig.formatBytes(availableBytes) + "\nRequired: " + SetupConfig.formatBytes(SetupConfig.MIN_FREE_BYTES) + "\n\nPlease free up space and tap Retry.");
                return;
            }
        } catch (Throwable unused) {
        }
        SharedPreferences sharedPreferences = getSharedPreferences(SetupConfig.PREFS_NAME, 0);
        if (isOnMobileData() && !sharedPreferences.getBoolean(SetupConfig.KEY_MOBILE_OK, false)) {
            new AlertDialog.Builder(this).setTitle("ReiLM: 2023 Setup").setMessage("You are on mobile data. Game resources are 5.13 GB (6 parts). Continue downloading on mobile data?").setCancelable(false).setPositiveButton("Continue", new DialogInterface.OnClickListener() { // from class: com.ruingl.rei23.setup.SetupActivity.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    SetupActivity.this.getSharedPreferences(SetupConfig.PREFS_NAME, 0).edit().putBoolean(SetupConfig.KEY_MOBILE_OK, true).apply();
                    SetupActivity.this.launchServiceAndPoll();
                }
            }).setNegativeButton(HTTP.CONN_CLOSE, new DialogInterface.OnClickListener() { // from class: com.ruingl.rei23.setup.SetupActivity.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    SetupActivity.this.finish();
                }
            }).show();
        } else {
            launchServiceAndPoll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchServiceAndPoll() {
        this.errorDialogShown = false;
        SetupService.start(this);
        this.mainHandler.removeCallbacks(this.pollTask);
        this.mainHandler.post(this.pollTask);
    }

    private void updateUi(String str, String str2, int i) {
        int width;
        TextView textView = this.statusTitle;
        if (textView != null && str != null) {
            textView.setText(str);
        }
        TextView textView2 = this.statusDetail;
        if (textView2 != null && str2 != null) {
            textView2.setText(str2);
        }
        TextView textView3 = this.percentText;
        if (textView3 != null) {
            textView3.setText(i + "%");
        }
        View view = this.progressTrack;
        if (view == null || this.progressFill == null || (width = view.getWidth()) <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.progressFill.getLayoutParams();
        layoutParams.width = (width * i) / 100;
        this.progressFill.setLayoutParams(layoutParams);
    }

    private void showError(String str) {
        if (isFinishing()) {
            return;
        }
        new AlertDialog.Builder(this).setTitle("ReiLM: 2023 Setup").setMessage(str).setCancelable(false).setPositiveButton("Retry", new DialogInterface.OnClickListener() { // from class: com.ruingl.rei23.setup.SetupActivity.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SetupActivity.this.checkAndStart();
            }
        }).setNegativeButton(HTTP.CONN_CLOSE, new DialogInterface.OnClickListener() { // from class: com.ruingl.rei23.setup.SetupActivity.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SetupActivity.this.finish();
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchGame() {
        if (this.launched) {
            return;
        }
        this.launched = true;
        this.mainHandler.removeCallbacks(this.pollTask);
        Intent intent = new Intent();
        intent.setClassName(getPackageName(), SetupConfig.NEXT_ACTIVITY);
        intent.addFlags(67108864);
        startActivity(intent);
        if (Build.VERSION.SDK_INT >= 21) {
            finishAndRemoveTask();
        } else {
            finish();
        }
    }

    private boolean isOnMobileData() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                return (networkCapabilities == null || !networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(1)) ? false : true;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    private Bitmap loadAssetBitmap(String str) {
        try {
            InputStream open = getAssets().open(str);
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(open);
                if (open != null) {
                    open.close();
                }
                return decodeStream;
            } finally {
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    private int dp(int i) {
        return Math.round(i * getResources().getDisplayMetrics().density);
    }
}
