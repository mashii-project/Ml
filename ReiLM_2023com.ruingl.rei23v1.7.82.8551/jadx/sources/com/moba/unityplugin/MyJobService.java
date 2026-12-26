package com.moba.unityplugin;

import android.app.job.JobParameters;
import android.app.job.JobService;

/* loaded from: classes2.dex */
public class MyJobService extends JobService {
    private static final String TAG = "MyJobService";

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (!Utile.isDebug()) {
            return false;
        }
        Utile.LogDebug(TAG, "onStartJob, jobParameters: " + jobParameters.toString());
        return false;
    }
}
