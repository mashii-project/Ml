package net.aihelp.ui.helper;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.tracing.internal.e;
import com.facebook.internal.NativeProtocol;
import com.facebook.share.internal.MessengerShareContentUtility;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.util.ArrayList;
import net.aihelp.common.Const;
import net.aihelp.core.net.json.JsonHelper;
import net.aihelp.core.util.elva.ElvaBot;
import net.aihelp.core.util.elva.parser.ElvaBotParser;
import net.aihelp.core.util.elva.util.Searcher;
import net.aihelp.core.util.elva.xml.XML;
import net.aihelp.core.util.logger.AIHelpLogger;
import net.aihelp.data.model.cs.ConversationMsg;
import net.aihelp.data.model.cs.ElvaBotMsg;
import net.aihelp.data.model.cs.storyline.BotFormUrl;
import net.aihelp.data.model.cs.storyline.BotOrderInfo;
import net.aihelp.data.model.cs.storyline.BotTag;
import net.aihelp.data.model.cs.storyline.BotUrl;
import net.aihelp.init.ConfigUtil;
import net.aihelp.utils.TLog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ElvaBotHelper {
    private static ElvaBot sBotInstance;

    private static void logElvaFAQViewed(ElvaBotMsg elvaBotMsg) {
    }

    private ElvaBotHelper() {
    }

    public static void initBot(Context context) {
        ConfigUtil.prepareElvaBotConfigs(context);
        try {
            String absolutePath = context.getFilesDir().getAbsolutePath();
            Searcher searcher = new Searcher();
            ElvaBotParser elvaBotParser = new ElvaBotParser(Const.APP_ID, Const.CORRECT_LANGUAGE);
            FileInputStream fileInputStream = new FileInputStream(absolutePath + "/AIHelp/bot/context.xml");
            FileInputStream fileInputStream2 = new FileInputStream(absolutePath + "/AIHelp/bot/splitters.xml");
            FileInputStream fileInputStream3 = new FileInputStream(absolutePath + "/AIHelp/bot/substitutions.xml");
            sBotInstance = elvaBotParser.parse(fileInputStream, fileInputStream2, fileInputStream3, searcher.search(absolutePath + "/AIHelp/AIML/" + Const.CORRECT_LANGUAGE, ".*\\.aiml"));
            fileInputStream.close();
            fileInputStream2.close();
            fileInputStream3.close();
            if (sBotInstance != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                sBotInstance.getContext().outputStream(byteArrayOutputStream);
                byteArrayOutputStream.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ElvaBotMsg getDefaultReply() {
        return getLocalReply("DEFAULTWELCOMETEXT");
    }

    public static ElvaBotMsg getLocalReply(String str) {
        ElvaBotMsg elvaBotMsg = new ElvaBotMsg();
        elvaBotMsg.setUserInput(str);
        if (isElvaPrepared()) {
            try {
                JSONObject jSONObject = new JSONObject(XML.toJSONObject(sBotInstance.respondXml(str)).optString("msgs"));
                if (jSONObject.length() == 0) {
                    elvaBotMsg.setBotStupid(true);
                }
                if (jSONObject.has(NotificationCompat.CATEGORY_MESSAGE)) {
                    String optString = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                    if (!TextUtils.isEmpty(optString) && !"null".equals(optString)) {
                        elvaBotMsg.setBotMsg(optString);
                    }
                    elvaBotMsg.setBotStupid(true);
                }
                if (jSONObject.has("actions")) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jsonArray = JsonHelper.getJsonArray(JsonHelper.getJsonObject(jSONObject, "actions"), NativeProtocol.WEB_DIALOG_ACTION);
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = JsonHelper.getJsonObject(jsonArray.getJSONObject(i), NativeProtocol.WEB_DIALOG_ACTION);
                        if (!TextUtils.isEmpty(jsonObject.optString("reply"))) {
                            arrayList.add(jsonObject.optString("reply"));
                        }
                    }
                    elvaBotMsg.setActions(arrayList);
                }
                if (jSONObject.has("url")) {
                    JSONObject jsonObject2 = JsonHelper.getJsonObject(jSONObject, "url");
                    String optString2 = jsonObject2.optString("title");
                    String optString3 = jsonObject2.optString(FirebaseAnalytics.Param.CONTENT);
                    if (!TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3)) {
                        elvaBotMsg.setBotUrl(new BotUrl(optString2, optString3));
                    }
                    if (jsonObject2.has("orderInfo")) {
                        String optString4 = jsonObject2.optString("orderInfo");
                        if (!TextUtils.isEmpty(optString4)) {
                            JSONObject jSONObject2 = new JSONObject(optString4);
                            elvaBotMsg.setBotOrderInfo(new BotOrderInfo(jSONObject2.optString("id"), jSONObject2.optString("type"), jSONObject2.optString("externalName"), jSONObject2.optString("interfaceUrl")));
                        }
                    }
                }
                if (jSONObject.has("url2")) {
                    JSONObject jsonObject3 = JsonHelper.getJsonObject(jSONObject, "url2");
                    elvaBotMsg.setBotFormUrl(new BotFormUrl(jsonObject3.optString("title"), jsonObject3.optString("formurl"), jsonObject3.optString("type")));
                }
                if (jSONObject.has(e.KEY_TAGS)) {
                    ArrayList arrayList2 = new ArrayList();
                    JSONArray jsonArray2 = JsonHelper.getJsonArray(JsonHelper.getJsonObject(jSONObject, e.KEY_TAGS), "tag");
                    for (int i2 = 0; i2 < jsonArray2.length(); i2++) {
                        JSONObject jSONObject3 = jsonArray2.getJSONObject(i2);
                        if (jSONObject3.has("tag")) {
                            JSONObject jsonObject4 = JsonHelper.getJsonObject(jSONObject3, "tag");
                            if (!TextUtils.isEmpty(jsonObject4.optString("name"))) {
                                arrayList2.add(new BotTag(jsonObject4.optInt("id"), jsonObject4.optString("name")));
                            }
                        }
                    }
                    elvaBotMsg.setBotTagList(arrayList2);
                }
                if (jSONObject.has("alicekm") && "wildcard".equals(JsonHelper.getJsonObject(jSONObject, "alicekm").optString("type"))) {
                    elvaBotMsg.setBotStupid(true);
                }
            } catch (Exception e) {
                elvaBotMsg.setBotStupid(true);
                TLog.e("ElvaBot getLocalReply() Exception -> " + e.toString());
                AIHelpLogger.error("ElvaBot getLocalReply exception", e);
            }
        } else {
            elvaBotMsg.setBotStupid(true);
        }
        return prepareRawResponseForMsg(elvaBotMsg);
    }

    private static boolean isElvaPrepared() {
        boolean z = sBotInstance != null;
        if (!z) {
            AIHelpLogger.error("isElvaPrepared", new UnknownError("sBotInstance == null"));
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a7 A[Catch: Exception -> 0x01c0, TRY_LEAVE, TryCatch #0 {Exception -> 0x01c0, blocks: (B:5:0x001f, B:7:0x002a, B:8:0x0031, B:10:0x0037, B:11:0x003e, B:13:0x0057, B:14:0x0061, B:16:0x0067, B:18:0x0077, B:19:0x007a, B:22:0x0086, B:24:0x009a, B:26:0x00a0, B:27:0x00a8, B:29:0x00ae, B:31:0x00b8, B:32:0x00d9, B:34:0x00e0, B:35:0x0101, B:37:0x0107, B:38:0x0111, B:40:0x0117, B:43:0x0123, B:45:0x0154, B:46:0x0138, B:48:0x013e, B:50:0x0144, B:55:0x0157, B:56:0x015a, B:58:0x0160, B:59:0x0167, B:61:0x016d, B:70:0x019e, B:71:0x01a7, B:72:0x0185, B:75:0x018e), top: B:4:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ConversationMsg getMqttReply(String str, boolean... zArr) {
        ElvaBotMsg elvaBotMsg = new ElvaBotMsg();
        if (zArr.length == 0) {
            elvaBotMsg.setRawResponse(str);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("timeMillis")) {
                elvaBotMsg.setTimeStamp(jSONObject.getLong("timeMillis"));
            }
            if (jSONObject.has(NotificationCompat.CATEGORY_MESSAGE)) {
                elvaBotMsg.setBotMsg(jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
            }
            elvaBotMsg.setSimilarMatched(jSONObject.has("isSimilarMatch"));
            elvaBotMsg.setUserInput(jSONObject.optString("question"));
            char c2 = 0;
            if (jSONObject.has("actions")) {
                ArrayList arrayList = new ArrayList();
                JSONArray jsonArray = JsonHelper.getJsonArray(jSONObject, "actions");
                for (int i = 0; i < jsonArray.length(); i++) {
                    arrayList.add(jsonArray.getJSONObject(i).optString("reply"));
                }
                elvaBotMsg.setActions(arrayList);
            }
            if (jSONObject.has("url")) {
                JSONObject jsonObject = JsonHelper.getJsonObject(jSONObject, "url");
                String optString = jsonObject.optString("title");
                String optString2 = jsonObject.optString(FirebaseAnalytics.Param.CONTENT);
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                    elvaBotMsg.setBotUrl(new BotUrl(optString, optString2));
                }
                if (jsonObject.has("orderInfo")) {
                    String optString3 = jsonObject.optString("orderInfo");
                    if (!TextUtils.isEmpty(optString3)) {
                        JSONObject jSONObject2 = new JSONObject(optString3);
                        elvaBotMsg.setBotOrderInfo(new BotOrderInfo(jSONObject2.optString("id"), jSONObject2.optString("type"), jSONObject2.optString("externalName"), jSONObject2.optString("interfaceUrl")));
                    }
                }
            }
            if (jSONObject.has("url2")) {
                JSONObject jsonObject2 = JsonHelper.getJsonObject(jSONObject, "url2");
                elvaBotMsg.setBotFormUrl(new BotFormUrl(jsonObject2.optString("title"), jsonObject2.optString("formurl"), jsonObject2.optString("type")));
                StatisticHelper.whenFormEventHappened(elvaBotMsg.getTimeStamp(), 1);
            }
            if (jSONObject.has(e.KEY_TAGS)) {
                ArrayList arrayList2 = new ArrayList();
                JSONArray jsonArray2 = JsonHelper.getJsonArray(jSONObject, e.KEY_TAGS);
                for (int i2 = 0; i2 < jsonArray2.length(); i2++) {
                    JSONObject jSONObject3 = jsonArray2.getJSONObject(i2);
                    if (jSONObject3.has("tag")) {
                        JSONObject jsonObject3 = JsonHelper.getJsonObject(jSONObject3, "tag");
                        arrayList2.add(new BotTag(jsonObject3.optInt("id"), jsonObject3.optString("name")));
                    } else if (jSONObject3.has("id") && jSONObject3.has("name")) {
                        arrayList2.add(new BotTag(jSONObject3.optInt("id"), jSONObject3.optString("name")));
                    }
                }
                elvaBotMsg.setBotTagList(arrayList2);
            }
            if (jSONObject.has(MessengerShareContentUtility.ATTACHMENT_TEMPLATE_TYPE)) {
                elvaBotMsg.setTemplate(jSONObject.optString(MessengerShareContentUtility.ATTACHMENT_TEMPLATE_TYPE));
            }
            if (jSONObject.has("alicekm")) {
                JSONObject jsonObject4 = JsonHelper.getJsonObject(jSONObject, "alicekm");
                String optString4 = jsonObject4.optString("type");
                int hashCode = optString4.hashCode();
                if (hashCode != -1173015078) {
                    if (hashCode == 101142 && optString4.equals("faq")) {
                        if (c2 != 0) {
                            elvaBotMsg.setMsgType(5);
                            elvaBotMsg.setMsgStatus(100);
                            elvaBotMsg.setFaqMainId(jsonObject4.optString("id"));
                            LogoutMqttHelper.updateType(LogoutMqttHelper.LOGOUT_TYPE_FAQ_DISPLAY);
                            logElvaFAQViewed(elvaBotMsg);
                        } else if (c2 == 1) {
                            elvaBotMsg.setBotStupid(true);
                            LogoutMqttHelper.updateType(LogoutMqttHelper.LOGOUT_TYPE_BOT_STUPID);
                        }
                    }
                    c2 = 65535;
                    if (c2 != 0) {
                    }
                } else {
                    if (optString4.equals("wildcard")) {
                        c2 = 1;
                        if (c2 != 0) {
                        }
                    }
                    c2 = 65535;
                    if (c2 != 0) {
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            AIHelpLogger.error("ElvaBot getMqttReply exception", e);
        }
        return elvaBotMsg;
    }

    private static ElvaBotMsg prepareRawResponseForMsg(ElvaBotMsg elvaBotMsg) {
        if (elvaBotMsg.isBotStupid()) {
            elvaBotMsg.setRawResponse("");
            return elvaBotMsg;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timeMillis", elvaBotMsg.getTimeStamp());
            jSONObject.put("question", elvaBotMsg.getUserInput());
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, elvaBotMsg.getBotMsg());
            if (elvaBotMsg.isHasAction()) {
                JSONArray jSONArray = new JSONArray();
                for (String str : elvaBotMsg.getActions()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(NativeProtocol.WEB_DIALOG_ACTION, str);
                    jSONObject2.put("reply", str);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("actions", jSONArray);
            }
            if (elvaBotMsg.isHasUrl()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("title", elvaBotMsg.getBotUrl().getUrlTitle());
                jSONObject3.put(FirebaseAnalytics.Param.CONTENT, elvaBotMsg.getBotUrl().getUrlAddress());
                if (elvaBotMsg.isHasOrderInfo()) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("id", elvaBotMsg.getBotOrderInfo().getId());
                    jSONObject4.put("type", elvaBotMsg.getBotOrderInfo().getType());
                    jSONObject4.put("externalName", elvaBotMsg.getBotOrderInfo().getName());
                    jSONObject4.put("interfaceUrl", elvaBotMsg.getBotOrderInfo().getUrl());
                    jSONObject3.put("orderInfo", jSONObject4.toString());
                }
                jSONObject.put("url", jSONObject3);
            }
            if (elvaBotMsg.isHasFormUrl()) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("title", elvaBotMsg.getBotFormUrl().getFormTitle());
                jSONObject5.put("formurl", elvaBotMsg.getBotFormUrl().getFormAddress());
                jSONObject5.put("type", elvaBotMsg.getBotFormUrl().getFormType());
                jSONObject.put("url2", jSONObject5);
            }
            if (elvaBotMsg.isHasTag()) {
                JSONArray jSONArray2 = new JSONArray();
                for (BotTag botTag : elvaBotMsg.getBotTagList()) {
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("id", botTag.getTagId());
                    jSONObject6.put("name", botTag.getTagName());
                    jSONArray2.put(jSONObject6);
                }
                jSONObject.put(e.KEY_TAGS, jSONArray2);
            }
            elvaBotMsg.setRawResponse(jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
            AIHelpLogger.error("ElvaBot prepareRawResponseForMsg exception", e);
        }
        return elvaBotMsg;
    }
}
