package org.apache.commons.codec.language;

import com.facebook.appevents.UserDataStore;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.oplus.ocs.base.utils.c;
import java.util.Locale;
import net.aihelp.ui.helper.LogoutMqttHelper;

/* loaded from: classes3.dex */
public class Caverphone2 extends AbstractCaverphone {
    private static final String TEN_1 = "1111111111";

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        if (str == null || str.length() == 0) {
            return TEN_1;
        }
        return (str.toLowerCase(Locale.ENGLISH).replaceAll("[^a-z]", "").replaceAll("e$", "").replaceAll("^cough", "cou2f").replaceAll("^rough", "rou2f").replaceAll("^tough", "tou2f").replaceAll("^enough", "enou2f").replaceAll("^trough", "trou2f").replaceAll("^gn", "2n").replaceAll("mb$", "m2").replaceAll("cq", "2q").replaceAll("ci", "si").replaceAll("ce", "se").replaceAll("cy", "sy").replaceAll("tch", "2ch").replaceAll(c.f3595a, "k").replaceAll("q", "k").replaceAll("x", "k").replaceAll("v", "f").replaceAll("dg", "2g").replaceAll("tio", "sio").replaceAll("tia", "sia").replaceAll("d", "t").replaceAll(UserDataStore.PHONE, "fh").replaceAll("b", TtmlNode.TAG_P).replaceAll("sh", "s2").replaceAll("z", "s").replaceAll("^[aeiou]", "A").replaceAll("[aeiou]", LogoutMqttHelper.LOGOUT_TYPE_BOT_STUPID).replaceAll("j", "y").replaceAll("^y3", "Y3").replaceAll("^y", "A").replaceAll("y", LogoutMqttHelper.LOGOUT_TYPE_BOT_STUPID).replaceAll("3gh3", "3kh3").replaceAll("gh", "22").replaceAll("g", "k").replaceAll("s+", "S").replaceAll("t+", "T").replaceAll("p+", "P").replaceAll("k+", "K").replaceAll("f+", "F").replaceAll("m+", "M").replaceAll("n+", "N").replaceAll("w3", "W3").replaceAll("wh3", "Wh3").replaceAll("w$", LogoutMqttHelper.LOGOUT_TYPE_BOT_STUPID).replaceAll("w", LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL).replaceAll("^h", "A").replaceAll("h", LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL).replaceAll("r3", "R3").replaceAll("r$", LogoutMqttHelper.LOGOUT_TYPE_BOT_STUPID).replaceAll("r", LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL).replaceAll("l3", "L3").replaceAll("l$", LogoutMqttHelper.LOGOUT_TYPE_BOT_STUPID).replaceAll("l", LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL).replaceAll(LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL, "").replaceAll("3$", "A").replaceAll(LogoutMqttHelper.LOGOUT_TYPE_BOT_STUPID, "") + TEN_1).substring(0, 10);
    }
}
