package net.aihelp.core.net.mqtt.client;

/* loaded from: classes3.dex */
public interface Callback<T> {
    void onFailure(Throwable th);

    void onSuccess(T t);
}
