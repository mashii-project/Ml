package net.aihelp.core.net.mqtt.hawtdispatch.internal.util;

import java.util.Arrays;
import org.apache.http.message.TokenParser;

/* loaded from: classes3.dex */
public class StringSupport {
    public static String indent(String str, int i) {
        if (str == null) {
            return null;
        }
        return str.replaceAll("(\\r?\\n)", "$1" + fillString(i, TokenParser.SP));
    }

    public static String fillString(int i, char c2) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, c2);
        return new String(cArr);
    }
}
