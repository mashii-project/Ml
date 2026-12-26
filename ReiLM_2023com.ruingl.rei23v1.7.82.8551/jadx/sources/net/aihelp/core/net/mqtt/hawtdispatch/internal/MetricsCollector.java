package net.aihelp.core.net.mqtt.hawtdispatch.internal;

import net.aihelp.core.net.mqtt.hawtdispatch.Metrics;
import net.aihelp.core.net.mqtt.hawtdispatch.Task;

/* loaded from: classes3.dex */
public abstract class MetricsCollector {
    public abstract Metrics metrics();

    public abstract Task track(Task task);
}
