package com.moba.unityplugin;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import com.facebook.login.widget.ToolTipPopup;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* loaded from: classes2.dex */
public class PushNotifacationJobReceiver extends BroadcastReceiver {
    private static final String TAG = "PushNotifacationJobReceiver";
    private int mJobId = 0;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                return;
            }
            String string = extras.getString("name");
            String string2 = extras.getString("title");
            String string3 = extras.getString(TtmlNode.TAG_BODY);
            String string4 = extras.getString("pic_addr");
            String string5 = extras.getString("pic_addr_local");
            String string6 = extras.getString("end_time");
            try {
                String string7 = extras.getString("test_id");
                String string8 = extras.getString("usr_label");
                if (string3 != null && string3.length() != 0) {
                    if (string2 != null && string2.length() != 0) {
                        PersistableBundle persistableBundle = new PersistableBundle();
                        persistableBundle.putString("name", string);
                        persistableBundle.putString(TtmlNode.TAG_BODY, string3);
                        persistableBundle.putString("title", string2);
                        persistableBundle.putString("pic_addr", string4);
                        persistableBundle.putString("pic_addr_local", string5);
                        persistableBundle.putString("end_time", string6);
                        persistableBundle.putString("test_id", string7);
                        persistableBundle.putString("usr_label", string8);
                        ComponentName componentName = new ComponentName(context.getPackageName(), PushNotifacationJobService.class.getName());
                        try {
                            int i = this.mJobId;
                            this.mJobId = i + 1;
                            JobInfo.Builder builder = new JobInfo.Builder(i, componentName);
                            builder.setMinimumLatency(5000L);
                            builder.setOverrideDeadline(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME);
                            builder.setExtras(persistableBundle);
                            ((JobScheduler) context.getSystemService("jobscheduler")).schedule(builder.build());
                            if (isOrderedBroadcast()) {
                                setResultCode(-1);
                            }
                        } catch (Exception e) {
                            e = e;
                            if (Utile.isDebug()) {
                                Utile.LogDebug(TAG, "onReceive,Exception :" + e);
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
