package net.aihelp.ui.helper;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.aihelp.common.CustomConfig;
import net.aihelp.data.model.cs.ChatHistoryEntity;
import net.aihelp.data.model.cs.ConversationMsg;
import net.aihelp.data.model.cs.ElvaBotMsg;
import net.aihelp.utils.TLog;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ConversationHelper {
    private static final String REGEX_IMAGE = "(http:|https:)(//)((?!\").)*?.(PNG|png|JPG|jpg|JPEG|jpeg)";
    private static final String REGEX_RICH_TEXT = "(http:|https:)(//)\\S*?((?=\\s+http)|\\.(PNG|png|JPG|jpg|JPEG|jpeg))|(http:|https:)(//)((?!\").)*";
    private static final String REGEX_VIDEO = "(http:|https:)(//)((?!\").)*?.(mp4|MP4)";
    private static int sFakeTimeStamp = 10;

    public static ConversationMsg getSupportReplyMsg(String str) {
        ConversationMsg conversationMsg = new ConversationMsg();
        int i = 1;
        conversationMsg.setMessageFromServer(true);
        conversationMsg.setMsgStatus(1003);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("time")) {
                conversationMsg.setTimeStamp(jSONObject.optLong("time"));
            }
            if (jSONObject.has(NotificationCompat.CATEGORY_MESSAGE)) {
                String optString = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                conversationMsg.setMsgContent(optString);
                if (Pattern.compile(REGEX_IMAGE).matcher(optString).matches()) {
                    i = 8;
                } else if (Pattern.compile(REGEX_RICH_TEXT).matcher(optString).find()) {
                    i = 10;
                }
                conversationMsg.setMsgType(i);
            }
            if (jSONObject.has("nickname")) {
                conversationMsg.setNickname(jSONObject.optString("nickname"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conversationMsg;
    }

    public static ConversationMsg getUserTextMsg(boolean z, String str) {
        ConversationMsg conversationMsg = new ConversationMsg();
        conversationMsg.setMsgType(z ? 3 : 2);
        conversationMsg.setMsgStatus(z ? 1003 : 1001);
        conversationMsg.setMsgContent(str);
        return conversationMsg;
    }

    private static List<ChatHistoryEntity> getChatTimeStampList(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        Pattern compile = Pattern.compile("[0-9]*");
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (CustomConfig.CustomerService.isMessageTimestampVisible && "chatTimestamp".equals(next)) {
                prepareHistoryTimeStamp(arrayList, jSONObject.optString("chatTimestamp"));
            } else {
                String[] split = next.split("\\|");
                if (compile.matcher(split[0]).matches()) {
                    ChatHistoryEntity chatHistoryEntity = new ChatHistoryEntity();
                    chatHistoryEntity.setTimeStamp(Long.parseLong(split[0]));
                    if (split.length == 2) {
                        chatHistoryEntity.setMsgType(1);
                        chatHistoryEntity.setSupportName(split[1]);
                        prepareSupportNickname(jSONObject, chatHistoryEntity);
                    } else {
                        chatHistoryEntity.setMsgType(2);
                        chatHistoryEntity.setSupportName("");
                    }
                    arrayList.add(chatHistoryEntity);
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static void prepareHistoryTimeStamp(ArrayList<ChatHistoryEntity> arrayList, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : str.split(",")) {
            if (Pattern.compile("[0-9]*").matcher(str2).matches()) {
                ChatHistoryEntity chatHistoryEntity = new ChatHistoryEntity();
                chatHistoryEntity.setMsgType(3);
                chatHistoryEntity.setTimeStamp(Long.parseLong(str2) - 1);
                arrayList.add(chatHistoryEntity);
            }
        }
    }

    private static void prepareSupportNickname(JSONObject jSONObject, ChatHistoryEntity chatHistoryEntity) {
        if (jSONObject.has("assigneeinfo")) {
            try {
                JSONArray jSONArray = new JSONArray(jSONObject.optString("assigneeinfo"));
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        if (chatHistoryEntity.getSupportName().equals(jSONObject2.optString("username"))) {
                            chatHistoryEntity.setSupportNickname(jSONObject2.optString("nickname"));
                            return;
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static String getConversationJSONObjectKey(ChatHistoryEntity chatHistoryEntity) {
        String valueOf = String.valueOf(chatHistoryEntity.getTimeStamp());
        if (TextUtils.isEmpty(chatHistoryEntity.getSupportName())) {
            return valueOf;
        }
        return valueOf + "|" + chatHistoryEntity.getSupportName();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<ConversationMsg> getSupportMsgAfterLogin(ChatHistoryEntity chatHistoryEntity, String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        ConversationMsg conversationMsg = new ConversationMsg();
        conversationMsg.setTimeStamp(chatHistoryEntity.getTimeStamp());
        int i = 1;
        conversationMsg.setMessageFromServer(true);
        if (TextUtils.isEmpty(str)) {
            if (chatHistoryEntity.getMsgType() == 3) {
                conversationMsg.setMsgType(4);
                conversationMsg.setMsgStatus(1003);
                conversationMsg.setMsgContent(String.valueOf(chatHistoryEntity.getTimeStamp()));
                arrayList.add(conversationMsg);
            }
            return arrayList;
        }
        Matcher matcher = Pattern.compile(REGEX_IMAGE).matcher(str);
        Matcher matcher2 = Pattern.compile(REGEX_VIDEO).matcher(str);
        if (chatHistoryEntity.getMsgType() == 1) {
            conversationMsg.setNickname(chatHistoryEntity.getSupportNickname());
            if (Pattern.compile(REGEX_IMAGE).matcher(str).matches()) {
                i = 8;
            } else if (Pattern.compile(REGEX_RICH_TEXT).matcher(str).find()) {
                i = 10;
            }
        } else if (matcher.matches()) {
            i = 6;
        } else {
            if (!matcher2.matches()) {
                str2 = str;
                while (matcher.find()) {
                    str2 = str2.replace(matcher.group(), "");
                }
                Matcher matcher3 = Pattern.compile(REGEX_VIDEO).matcher(str2);
                while (matcher3.find()) {
                    str2 = str2.replace(matcher3.group(), "");
                }
                i = 2;
                conversationMsg.setMsgType(i);
                conversationMsg.setMsgStatus(1003);
                conversationMsg.setMsgContent(str2.replace(";", ""));
                arrayList.add(conversationMsg);
                if (conversationMsg.getMsgType() == 2) {
                    replaceMediaUrls(str, arrayList, conversationMsg);
                }
                return arrayList;
            }
            i = 7;
        }
        str2 = str;
        conversationMsg.setMsgType(i);
        conversationMsg.setMsgStatus(1003);
        conversationMsg.setMsgContent(str2.replace(";", ""));
        arrayList.add(conversationMsg);
        if (conversationMsg.getMsgType() == 2) {
        }
        return arrayList;
    }

    public static List<ConversationMsg> getUserFormMsgList(String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile(REGEX_IMAGE).matcher(str);
        String str2 = str;
        while (matcher.find()) {
            str2 = str2.replace(matcher.group(), "");
        }
        Matcher matcher2 = Pattern.compile(REGEX_VIDEO).matcher(str2);
        while (matcher2.find()) {
            str2 = str2.replace(matcher2.group(), "");
        }
        ConversationMsg conversationMsg = new ConversationMsg();
        conversationMsg.setMsgType(2);
        conversationMsg.setMsgStatus(1003);
        conversationMsg.setMsgContent(str2.replace(";", ""));
        arrayList.add(conversationMsg);
        replaceMediaUrls(str, arrayList, conversationMsg);
        return arrayList;
    }

    private static void replaceMediaUrls(String str, ArrayList<ConversationMsg> arrayList, ConversationMsg conversationMsg) {
        for (String str2 : str.split(";")) {
            Matcher matcher = Pattern.compile(REGEX_IMAGE).matcher(str2.trim());
            while (matcher.find()) {
                String group = matcher.group();
                ConversationMsg conversationMsg2 = new ConversationMsg();
                long timeStamp = conversationMsg.getTimeStamp();
                int i = sFakeTimeStamp;
                sFakeTimeStamp = i + 1;
                conversationMsg2.setTimeStamp(timeStamp + i);
                conversationMsg2.setMessageFromServer(true);
                conversationMsg2.setMsgType(6);
                conversationMsg2.setMsgStatus(1003);
                conversationMsg2.setMsgContent(group);
                arrayList.add(conversationMsg2);
                str = str.replace(group, "");
            }
            Matcher matcher2 = Pattern.compile(REGEX_VIDEO).matcher(str);
            while (matcher2.find()) {
                String group2 = matcher2.group();
                ConversationMsg conversationMsg3 = new ConversationMsg();
                long timeStamp2 = conversationMsg.getTimeStamp();
                int i2 = sFakeTimeStamp;
                sFakeTimeStamp = i2 + 1;
                conversationMsg3.setTimeStamp(timeStamp2 + i2);
                conversationMsg3.setMessageFromServer(true);
                conversationMsg3.setMsgType(7);
                conversationMsg3.setMsgStatus(1003);
                conversationMsg3.setMsgContent(group2);
                arrayList.add(conversationMsg3);
                str = str.replace(group2, "");
            }
        }
    }

    public static List<ConversationMsg> getRetrievedMsgList(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            try {
                if (jSONObject.length() > 0) {
                    for (ChatHistoryEntity chatHistoryEntity : getChatTimeStampList(jSONObject)) {
                        arrayList.addAll(getSupportMsgAfterLogin(chatHistoryEntity, jSONObject.optString(getConversationJSONObjectKey(chatHistoryEntity))));
                    }
                }
            } catch (Exception e) {
                TLog.e("getRetrievedMsgList, Exception " + e.toString());
            }
        }
        return arrayList;
    }

    public static ElvaBotMsg getDefaultMsg() {
        return ElvaBotHelper.getDefaultReply();
    }

    public static ElvaBotMsg getBotReply(String str) {
        return ElvaBotHelper.getLocalReply(str);
    }

    public static long getWithdrawTimeStamp(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("withdrawkey")) {
                return jSONObject.getLong("withdrawkey");
            }
            return 0L;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }
}
