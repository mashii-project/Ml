package net.aihelp.utils;

import com.bytedance.librarian.c;
import com.just.agentweb.DefaultWebClient;
import net.aihelp.common.API;
import net.aihelp.common.Const;
import net.aihelp.config.enums.PublishCountryOrRegion;

/* loaded from: classes3.dex */
public class DomainSupportHelper {
    public static String correctDomain(String str) {
        if (Const.countryOrRegion == null) {
            return str;
        }
        String substring = API.HOST_URL.substring(API.HOST_URL.indexOf(c.a.DOT) + 1);
        return !str.contains(substring) ? str.replace("aihelp.net", substring) : str;
    }

    public static String getCorrectDomain(String str) {
        String replace = str.replace("https://", "").replace(DefaultWebClient.HTTP_SCHEME, "");
        if (!replace.endsWith("aihelp.net")) {
            return replace;
        }
        if (Const.countryOrRegion == PublishCountryOrRegion.CN) {
            return replace + ".cn";
        }
        if (Const.countryOrRegion != PublishCountryOrRegion.IN) {
            return replace;
        }
        return replace + ".in";
    }
}
