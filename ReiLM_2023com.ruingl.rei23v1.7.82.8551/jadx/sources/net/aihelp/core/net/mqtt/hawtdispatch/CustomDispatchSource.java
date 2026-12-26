package net.aihelp.core.net.mqtt.hawtdispatch;

/* loaded from: classes3.dex */
public interface CustomDispatchSource<Event, MergedEvent> extends DispatchSource {
    MergedEvent getData();

    void merge(Event event);
}
