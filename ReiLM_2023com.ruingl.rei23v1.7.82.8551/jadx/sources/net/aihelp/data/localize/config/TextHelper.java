package net.aihelp.data.localize.config;

import android.text.TextUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import net.aihelp.common.CustomConfig;
import net.aihelp.core.net.json.JsonHelper;
import net.aihelp.data.localize.util.LocalizeUtil;
import net.aihelp.utils.FileUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public enum TextHelper {
    INSTANCE;

    private static final int TEXT_COMMON_NEGATIVE_HINT = 2;
    private static final int TEXT_COMMON_POSITIVE_HINT = 1;
    private static final int TEXT_CS_INPUT_HINT = 3;
    private static final int TEXT_CS_INVITE_EVALUATE = 4;
    private static final int TEXT_CS_NAVIGATION_TITLE = 1;
    private static final int TEXT_CS_WELCOME_MESSAGE = 2;
    private static final int TEXT_FAQ_CS_ENTRANCE = 5;
    private static final int TEXT_FAQ_HOT_TOPIC_TITLE = 3;
    private static final int TEXT_FAQ_NAVIGATION_TITLE = 1;
    private static final int TEXT_FAQ_SEARCH_HINT = 2;
    private static final int TEXT_FAQ_SECTION_TITLE = 4;
    private static final int TYPE_COMMON_SETTINGS = 3;
    private static final int TYPE_CUSTOMER_SERVICE = 2;
    private static final int TYPE_HELP_CENTER = 1;

    public void reset() {
        CustomConfig.HelpCenter.faqNavigationTitle = "";
        CustomConfig.HelpCenter.faqSearchHint = "";
        CustomConfig.HelpCenter.faqHotTopicsTitle = "";
        CustomConfig.HelpCenter.faqSectionTitle = "";
        CustomConfig.HelpCenter.faqCSEntranceText = "";
        CustomConfig.CustomerService.csNavigationTitle = "";
        CustomConfig.CustomerService.csWelcomeMessage = "";
        CustomConfig.CustomerService.csInputHint = "";
        CustomConfig.CustomerService.csInviteEvaluate = "";
        CustomConfig.CommonSetting.commonPositiveFeedbackHint = "";
        CustomConfig.CommonSetting.commonNegativeFeedbackHint = "";
    }

    public void prepareDataSource() {
        try {
            String contentFromFile = FileUtil.getContentFromFile(LocalizeUtil.getFileLocation(1011));
            if (TextUtils.isEmpty(contentFromFile)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(contentFromFile);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jsonObject = JsonHelper.getJsonObject(jSONArray, i);
                int optInt = jsonObject.optInt("textType");
                int optInt2 = jsonObject.optInt("contentType");
                String optString = jsonObject.optString(FirebaseAnalytics.Param.CONTENT);
                if (optInt == 1) {
                    if (optInt2 == 1) {
                        CustomConfig.HelpCenter.faqNavigationTitle = optString;
                    } else if (optInt2 == 2) {
                        CustomConfig.HelpCenter.faqSearchHint = optString;
                    } else if (optInt2 == 3) {
                        CustomConfig.HelpCenter.faqHotTopicsTitle = optString;
                    } else if (optInt2 == 4) {
                        CustomConfig.HelpCenter.faqSectionTitle = optString;
                    } else if (optInt2 == 5) {
                        CustomConfig.HelpCenter.faqCSEntranceText = optString;
                    }
                } else if (optInt == 2) {
                    if (optInt2 == 1) {
                        CustomConfig.CustomerService.csNavigationTitle = optString;
                    } else if (optInt2 == 2) {
                        CustomConfig.CustomerService.csWelcomeMessage = optString;
                    } else if (optInt2 == 3) {
                        CustomConfig.CustomerService.csInputHint = optString;
                    } else if (optInt2 == 4) {
                        CustomConfig.CustomerService.csInviteEvaluate = optString;
                    }
                } else if (optInt == 3) {
                    if (optInt2 == 1) {
                        CustomConfig.CommonSetting.commonPositiveFeedbackHint = optString;
                    } else if (optInt2 == 2) {
                        CustomConfig.CommonSetting.commonNegativeFeedbackHint = optString;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
