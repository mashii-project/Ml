package com.google.android.play.core.internal;

import android.content.res.AssetManager;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class au {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.splitcompat.a f3226a;

    /* renamed from: b, reason: collision with root package name */
    private XmlPullParser f3227b;

    public au(com.google.android.play.core.splitcompat.a aVar) {
        this.f3226a = aVar;
    }

    public final void a(AssetManager assetManager, File file) throws IOException {
        this.f3227b = assetManager.openXmlResourceParser(com.google.android.play.core.splitcompat.a.c(assetManager, file), "AndroidManifest.xml");
    }

    public final long b() throws IOException, XmlPullParserException {
        if (this.f3227b == null) {
            throw new XmlPullParserException("Manifest file needs to be loaded before parsing.");
        }
        while (true) {
            int next = this.f3227b.next();
            if (next != 2) {
                if (next == 1) {
                    break;
                }
            } else if (this.f3227b.getName().equals("manifest")) {
                String attributeValue = this.f3227b.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCode");
                String attributeValue2 = this.f3227b.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCodeMajor");
                if (attributeValue == null) {
                    throw new XmlPullParserException("Manifest entry doesn't contain 'versionCode' attribute.");
                }
                try {
                    int parseInt = Integer.parseInt(attributeValue);
                    if (attributeValue2 == null) {
                        return parseInt;
                    }
                    try {
                        return (Integer.parseInt(attributeValue2) << 32) | (parseInt & 4294967295L);
                    } catch (NumberFormatException e) {
                        throw new XmlPullParserException(String.format("Couldn't parse versionCodeMajor to int: %s", e.getMessage()));
                    }
                } catch (NumberFormatException e2) {
                    throw new XmlPullParserException(String.format("Couldn't parse versionCode to int: %s", e2.getMessage()));
                }
            }
        }
        throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
    }
}
