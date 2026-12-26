package com.oplus.ocs.base.common.api;

import android.os.Looper;
import android.os.Message;
import com.oplus.ocs.base.common.constant.CommonStatusCodes;
import com.oplus.ocs.base.task.TaskImpl;

/* loaded from: classes2.dex */
public class TaskListenerHolder<T> {

    /* renamed from: a, reason: collision with root package name */
    private final String f3492a = "TaskListenerHolder";

    /* renamed from: b, reason: collision with root package name */
    private Looper f3493b;

    /* renamed from: c, reason: collision with root package name */
    private TaskImpl<T> f3494c;
    private int d;
    private SuccessNotifier<T> e;
    private FailureNotifier<T> f;

    /* renamed from: g, reason: collision with root package name */
    private TaskListenerHolder<T>.TaskListenerHandler f3495g;

    /* loaded from: classes2.dex */
    public interface FailureNotifier<T> {
        void onNotifyListenerFailed(TaskImpl<T> taskImpl, int i, String str);
    }

    /* loaded from: classes2.dex */
    public interface SuccessNotifier<T> {
        void notifyListener(TaskImpl<T> taskImpl);
    }

    /* loaded from: classes2.dex */
    public class TaskListenerHandler extends com.oplus.ocs.base.common.a {
        public TaskListenerHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                TaskListenerHolder.a(TaskListenerHolder.this, message.arg1);
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    public TaskListenerHolder(Looper looper, TaskImpl<T> taskImpl, SuccessNotifier<T> successNotifier, FailureNotifier<T> failureNotifier) {
        this.f3493b = looper;
        this.f3494c = taskImpl;
        this.e = successNotifier;
        this.f = failureNotifier;
        this.f3495g = new TaskListenerHandler(this.f3493b);
    }

    public static /* synthetic */ void a(TaskListenerHolder taskListenerHolder, int i) {
        if (i == 0) {
            SuccessNotifier<T> successNotifier = taskListenerHolder.e;
            if (successNotifier != null) {
                successNotifier.notifyListener(taskListenerHolder.f3494c);
                return;
            }
            return;
        }
        FailureNotifier<T> failureNotifier = taskListenerHolder.f;
        if (failureNotifier != null) {
            failureNotifier.onNotifyListenerFailed(taskListenerHolder.f3494c, i, CommonStatusCodes.getStatusCodeString(i));
        }
    }

    public FailureNotifier<T> getFailureNotifier() {
        return this.f;
    }

    public Looper getLooper() {
        return this.f3493b;
    }

    public SuccessNotifier getOnTaskSuccessListener() {
        return this.e;
    }

    public TaskImpl<T> getTask() {
        return this.f3494c;
    }

    public void setErrorCode(int i) {
        this.d = i;
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.arg1 = this.d;
        this.f3495g.sendMessage(obtain);
    }
}
