package net.aihelp.core.net.mqtt.client;

/* loaded from: classes3.dex */
public class ProxyCallback<T> implements Callback<T> {
    public final Callback<T> next;

    public ProxyCallback(Callback<T> callback) {
        this.next = callback;
    }

    @Override // net.aihelp.core.net.mqtt.client.Callback
    public void onSuccess(T t) {
        Callback<T> callback = this.next;
        if (callback != null) {
            callback.onSuccess(t);
        }
    }

    @Override // net.aihelp.core.net.mqtt.client.Callback
    public void onFailure(Throwable th) {
        Callback<T> callback = this.next;
        if (callback != null) {
            callback.onFailure(th);
        }
    }
}
