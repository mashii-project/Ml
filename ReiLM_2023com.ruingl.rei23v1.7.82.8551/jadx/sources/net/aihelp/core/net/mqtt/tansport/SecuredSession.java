package net.aihelp.core.net.mqtt.tansport;

import java.security.cert.X509Certificate;

/* loaded from: classes3.dex */
public interface SecuredSession {
    X509Certificate[] getPeerX509Certificates();
}
