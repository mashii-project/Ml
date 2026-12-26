package com.adjust.sdk.oaid;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.adjust.sdk.ILogger;
import com.adjust.sdk.oaid.OpenDeviceIdentifierService;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class OpenDeviceIdentifierConnector implements ServiceConnection, IBinder.DeathRecipient {
    private static volatile OpenDeviceIdentifierConnector instance;
    private static final Object lockObject = new Object();
    private BlockingQueue<IBinder> binders;
    private Context context;
    private ILogger logger;
    private boolean shouldUnbind = false;

    private OpenDeviceIdentifierConnector(Context context, ILogger iLogger) {
        this.binders = null;
        this.binders = new LinkedBlockingQueue(1);
        this.context = context;
        this.logger = iLogger;
    }

    public static OpenDeviceIdentifierConnector getInstance(Context context, ILogger iLogger) {
        if (instance == null) {
            synchronized (OpenDeviceIdentifierConnector.class) {
                if (instance == null) {
                    instance = new OpenDeviceIdentifierConnector(context, iLogger);
                }
            }
        }
        return instance;
    }

    public boolean isServiceConnected() {
        return !this.binders.isEmpty();
    }

    public OpenDeviceIdentifierService getOpenDeviceIdentifierService(long j, TimeUnit timeUnit) {
        try {
            IBinder poll = this.binders.poll(j, timeUnit);
            if (poll == null) {
                this.logger.warn("Timed out waiting for OpenDeviceIdentifier service connection", new Object[0]);
                return null;
            }
            set(poll);
            return OpenDeviceIdentifierService.Stub.asInterface(poll);
        } catch (InterruptedException e) {
            this.logger.error("Waiting for OpenDeviceIdentifier Service interrupted: %s", e.getMessage());
            return null;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        set(iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        reset();
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        unbindAndReset();
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        unbindAndReset();
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        unbindAndReset();
    }

    public synchronized void unbindAndReset() {
        if (this.shouldUnbind) {
            try {
                this.shouldUnbind = false;
                reset();
                this.context.unbindService(this);
            } catch (Exception e) {
                this.logger.error("Fail to unbind %s", e.getMessage());
            }
        }
    }

    public void shouldUnbind() {
        this.shouldUnbind = true;
    }

    private void reset() {
        try {
            synchronized (lockObject) {
                this.binders.clear();
            }
        } catch (Exception e) {
            this.logger.debug("Fail to reset queue %s", e.getMessage());
        }
    }

    private void set(IBinder iBinder) {
        try {
            synchronized (lockObject) {
                this.binders.clear();
                this.binders.add(iBinder);
            }
        } catch (Exception e) {
            this.logger.debug("Fail to add in queue %s", e.getMessage());
        }
    }
}
