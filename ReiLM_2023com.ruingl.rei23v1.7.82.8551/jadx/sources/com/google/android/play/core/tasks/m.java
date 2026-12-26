package com.google.android.play.core.tasks;

import com.google.android.play.core.internal.ax;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
final class m<ResultT> extends Task<ResultT> {

    /* renamed from: a, reason: collision with root package name */
    private final Object f3455a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final h<ResultT> f3456b = new h<>();

    /* renamed from: c, reason: collision with root package name */
    private boolean f3457c;
    private ResultT d;
    private Exception e;

    private final void e() {
        ax.c(this.f3457c, "Task is not yet complete");
    }

    private final void f() {
        ax.c(!this.f3457c, "Task is already complete");
    }

    private final void g() {
        synchronized (this.f3455a) {
            if (this.f3457c) {
                this.f3456b.b(this);
            }
        }
    }

    public final void a(ResultT resultt) {
        synchronized (this.f3455a) {
            f();
            this.f3457c = true;
            this.d = resultt;
        }
        this.f3456b.b(this);
    }

    @Override // com.google.android.play.core.tasks.Task
    public final Task<ResultT> addOnCompleteListener(OnCompleteListener<ResultT> onCompleteListener) {
        this.f3456b.a(new b(TaskExecutors.MAIN_THREAD, onCompleteListener));
        g();
        return this;
    }

    @Override // com.google.android.play.core.tasks.Task
    public final Task<ResultT> addOnCompleteListener(Executor executor, OnCompleteListener<ResultT> onCompleteListener) {
        this.f3456b.a(new b(executor, onCompleteListener));
        g();
        return this;
    }

    @Override // com.google.android.play.core.tasks.Task
    public final Task<ResultT> addOnFailureListener(OnFailureListener onFailureListener) {
        addOnFailureListener(TaskExecutors.MAIN_THREAD, onFailureListener);
        return this;
    }

    @Override // com.google.android.play.core.tasks.Task
    public final Task<ResultT> addOnFailureListener(Executor executor, OnFailureListener onFailureListener) {
        this.f3456b.a(new d(executor, onFailureListener));
        g();
        return this;
    }

    @Override // com.google.android.play.core.tasks.Task
    public final Task<ResultT> addOnSuccessListener(OnSuccessListener<? super ResultT> onSuccessListener) {
        addOnSuccessListener(TaskExecutors.MAIN_THREAD, onSuccessListener);
        return this;
    }

    @Override // com.google.android.play.core.tasks.Task
    public final Task<ResultT> addOnSuccessListener(Executor executor, OnSuccessListener<? super ResultT> onSuccessListener) {
        this.f3456b.a(new f(executor, onSuccessListener));
        g();
        return this;
    }

    public final boolean b(ResultT resultt) {
        synchronized (this.f3455a) {
            if (this.f3457c) {
                return false;
            }
            this.f3457c = true;
            this.d = resultt;
            this.f3456b.b(this);
            return true;
        }
    }

    public final void c(Exception exc) {
        synchronized (this.f3455a) {
            f();
            this.f3457c = true;
            this.e = exc;
        }
        this.f3456b.b(this);
    }

    public final boolean d(Exception exc) {
        synchronized (this.f3455a) {
            if (this.f3457c) {
                return false;
            }
            this.f3457c = true;
            this.e = exc;
            this.f3456b.b(this);
            return true;
        }
    }

    @Override // com.google.android.play.core.tasks.Task
    public final Exception getException() {
        Exception exc;
        synchronized (this.f3455a) {
            exc = this.e;
        }
        return exc;
    }

    @Override // com.google.android.play.core.tasks.Task
    public final ResultT getResult() {
        ResultT resultt;
        synchronized (this.f3455a) {
            e();
            Exception exc = this.e;
            if (exc != null) {
                throw new RuntimeExecutionException(exc);
            }
            resultt = this.d;
        }
        return resultt;
    }

    @Override // com.google.android.play.core.tasks.Task
    public final <X extends Throwable> ResultT getResult(Class<X> cls) throws Throwable {
        ResultT resultt;
        synchronized (this.f3455a) {
            e();
            if (cls.isInstance(this.e)) {
                throw cls.cast(this.e);
            }
            Exception exc = this.e;
            if (exc != null) {
                throw new RuntimeExecutionException(exc);
            }
            resultt = this.d;
        }
        return resultt;
    }

    @Override // com.google.android.play.core.tasks.Task
    public final boolean isComplete() {
        boolean z;
        synchronized (this.f3455a) {
            z = this.f3457c;
        }
        return z;
    }

    @Override // com.google.android.play.core.tasks.Task
    public final boolean isSuccessful() {
        boolean z;
        synchronized (this.f3455a) {
            z = false;
            if (this.f3457c && this.e == null) {
                z = true;
            }
        }
        return z;
    }
}
