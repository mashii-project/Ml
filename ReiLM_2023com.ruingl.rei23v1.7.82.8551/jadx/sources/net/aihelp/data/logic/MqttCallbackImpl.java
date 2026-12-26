package net.aihelp.data.logic;

import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.List;
import net.aihelp.common.API;
import net.aihelp.common.Const;
import net.aihelp.common.CustomConfig;
import net.aihelp.core.net.mqtt.AIHelpMqtt;
import net.aihelp.core.net.mqtt.callback.IMqttCallback;
import net.aihelp.core.util.bus.EventBus;
import net.aihelp.core.util.logger.AIHelpLogger;
import net.aihelp.data.event.LoadingElvaEvent;
import net.aihelp.data.event.PrepareMessageTimeStampEvent;
import net.aihelp.data.event.SupportActionEvent;
import net.aihelp.data.model.cs.ConversationMsg;
import net.aihelp.ui.cs.BaseCSFragment;
import net.aihelp.ui.cs.ConversationFragment;
import net.aihelp.ui.cs.ElvaBotFragment;
import net.aihelp.ui.faq.BaseFaqFragment;
import net.aihelp.ui.helper.ConversationHelper;
import net.aihelp.ui.helper.ElvaBotHelper;
import net.aihelp.ui.helper.LoginMqttHelper;
import net.aihelp.ui.helper.LogoutMqttHelper;
import net.aihelp.ui.helper.ResponseMqttHelper;
import net.aihelp.ui.helper.StatisticHelper;
import net.aihelp.utils.TLog;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MqttCallbackImpl implements IMqttCallback {
    private WeakReference<ConversationFragment> csConversation;
    private WeakReference<ElvaBotFragment> csElvaBot;
    private WeakReference<BaseCSFragment<?>> csFragment;
    private WeakReference<BaseFaqFragment<?>> faqFragment;

    @Override // net.aihelp.core.net.mqtt.callback.IMqttCallback
    public void onMqttConnected() {
    }

    @Override // net.aihelp.core.net.mqtt.callback.IMqttCallback
    public void onMqttException() {
    }

    @Override // net.aihelp.core.net.mqtt.callback.IMqttCallback
    public void updateHostView(Fragment fragment) {
        if (fragment instanceof BaseCSFragment) {
            this.csFragment = new WeakReference<>((BaseCSFragment) fragment);
            if (fragment instanceof ElvaBotFragment) {
                this.csElvaBot = new WeakReference<>((ElvaBotFragment) fragment);
                return;
            } else {
                if (fragment instanceof ConversationFragment) {
                    this.csConversation = new WeakReference<>((ConversationFragment) fragment);
                    return;
                }
                return;
            }
        }
        if (fragment instanceof BaseFaqFragment) {
            this.faqFragment = new WeakReference<>((BaseFaqFragment) fragment);
        }
    }

    @Override // net.aihelp.core.net.mqtt.callback.IMqttCallback
    public void onMqttResponse(int i, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int i2 = 200;
            boolean z = jSONObject.has("code") && jSONObject.optInt("code") != 200;
            boolean has = jSONObject.has("errorCode");
            if (!z && !has) {
                char c2 = 65535;
                switch (str.hashCode()) {
                    case -2095617162:
                        if (str.equals(API.TOPIC_SUBMIT_FORM)) {
                            c2 = '\n';
                            break;
                        }
                        break;
                    case -1097329270:
                        if (str.equals(API.TOPIC_LOGOUT)) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case -852954899:
                        if (str.equals(API.TOPIC_CONVERSATION_SEND)) {
                            c2 = 4;
                            break;
                        }
                        break;
                    case -786950230:
                        if (str.equals(API.TOPIC_TICKET_REJECTED)) {
                            c2 = '\b';
                            break;
                        }
                        break;
                    case -439433742:
                        if (str.equals(API.TOPIC_CONVERSATION_FINISHED)) {
                            c2 = 7;
                            break;
                        }
                        break;
                    case -361989849:
                        if (str.equals(API.TOPIC_FAQ_NOTIFICATION)) {
                            c2 = '\f';
                            break;
                        }
                        break;
                    case 103149417:
                        if (str.equals("login")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case 677807901:
                        if (str.equals(API.TOPIC_BOT_FAQ)) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case 785933380:
                        if (str.equals(API.TOPIC_WITHDRAW)) {
                            c2 = 5;
                            break;
                        }
                        break;
                    case 1548795777:
                        if (str.equals(API.TOPIC_CONVERSATION_EVALUATE)) {
                            c2 = '\t';
                            break;
                        }
                        break;
                    case 1579746764:
                        if (str.equals(API.TOPIC_SUBMIT_ORDER)) {
                            c2 = 11;
                            break;
                        }
                        break;
                    case 1775475090:
                        if (str.equals(API.TOPIC_CONVERSATION_RECEIVE)) {
                            c2 = 6;
                            break;
                        }
                        break;
                    case 1883757965:
                        if (str.equals(API.TOPIC_BOT_CHAT)) {
                            c2 = 2;
                            break;
                        }
                        break;
                }
                switch (c2) {
                    case 0:
                        dismissMqttLoading();
                        List<ConversationMsg> loginResponse = LoginMqttHelper.getLoginResponse(str2);
                        WeakReference<BaseCSFragment<?>> weakReference = this.csFragment;
                        if (weakReference == null || weakReference.get() == null) {
                            return;
                        }
                        this.csFragment.get().onMqttLogin(loginResponse);
                        return;
                    case 1:
                        AIHelpMqtt.getInstance().logoutMqttConnection();
                        return;
                    case 2:
                        WeakReference<ElvaBotFragment> weakReference2 = this.csElvaBot;
                        if (weakReference2 == null || weakReference2.get() == null) {
                            return;
                        }
                        this.csElvaBot.get().updateChatList(ElvaBotHelper.getMqttReply(str2, new boolean[0]));
                        return;
                    case 3:
                        WeakReference<ElvaBotFragment> weakReference3 = this.csElvaBot;
                        if (weakReference3 == null || weakReference3.get() == null) {
                            return;
                        }
                        String optString = jSONObject.optString("timeMillis");
                        String optString2 = jSONObject.optString("isLike");
                        String optString3 = jSONObject.optString("ticketId");
                        if (!"1".equals(optString2)) {
                            i2 = 300;
                        }
                        this.csElvaBot.get().updateFAQFeedback(optString, i2, optString3);
                        return;
                    case 4:
                        ResponseMqttHelper.setTicketActive(true);
                        WeakReference<ConversationFragment> weakReference4 = this.csConversation;
                        if (weakReference4 == null || weakReference4.get() == null) {
                            return;
                        }
                        boolean equals = "ok".equals(jSONObject.optString("state"));
                        this.csConversation.get().updateMsgStatus(equals, jSONObject.optLong("timeStamp"));
                        if (equals) {
                            ResponseMqttHelper.tryUploadLog(jSONObject.optBoolean("isUploadLog"));
                            return;
                        }
                        return;
                    case 5:
                        WeakReference<ConversationFragment> weakReference5 = this.csConversation;
                        if (weakReference5 == null || weakReference5.get() == null) {
                            return;
                        }
                        this.csConversation.get().withdrawMsg(ConversationHelper.getWithdrawTimeStamp(str2));
                        return;
                    case 6:
                        WeakReference<ConversationFragment> weakReference6 = this.csConversation;
                        if (weakReference6 != null && weakReference6.get() != null && this.csConversation.get().isVisible()) {
                            ConversationMsg supportReplyMsg = ConversationHelper.getSupportReplyMsg(str2);
                            EventBus.getDefault().post(new PrepareMessageTimeStampEvent(supportReplyMsg));
                            this.csConversation.get().updateChatList(supportReplyMsg);
                            return;
                        } else {
                            WeakReference<ElvaBotFragment> weakReference7 = this.csElvaBot;
                            if (weakReference7 == null || weakReference7.get() == null) {
                                return;
                            }
                            this.csElvaBot.get().markSupportActionUnread();
                            return;
                        }
                    case 7:
                        ResponseMqttHelper.setTicketWaitForAskingResolveStatus(jSONObject.optBoolean("isShowResolve"));
                        ResponseMqttHelper.setTicketWaitForRating(CustomConfig.CustomerService.isTicketRatingEnable);
                        ResponseMqttHelper.setAppRatable("yes".equals(jSONObject.optString("storeReview")));
                        WeakReference<ConversationFragment> weakReference8 = this.csConversation;
                        if (weakReference8 != null && weakReference8.get() != null && this.csConversation.get().isVisible()) {
                            this.csConversation.get().hideInputAfterConversationFinished();
                            return;
                        }
                        WeakReference<ElvaBotFragment> weakReference9 = this.csElvaBot;
                        if (weakReference9 == null || weakReference9.get() == null) {
                            return;
                        }
                        this.csElvaBot.get().markSupportActionUnread();
                        return;
                    case '\b':
                        WeakReference<ConversationFragment> weakReference10 = this.csConversation;
                        if (weakReference10 == null || weakReference10.get() == null || !this.csConversation.get().isVisible()) {
                            return;
                        }
                        ResponseMqttHelper.setTicketRejected(true);
                        this.csConversation.get().hideInputAfterConversationFinished();
                        return;
                    case '\t':
                    default:
                        return;
                    case '\n':
                        ResponseMqttHelper.setFormSubmitStatus(true);
                        ResponseMqttHelper.setTicketActive(true);
                        WeakReference<ConversationFragment> weakReference11 = this.csConversation;
                        if (weakReference11 != null && weakReference11.get() != null) {
                            this.csConversation.get().onFormSubmitted(jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
                        }
                        WeakReference<ElvaBotFragment> weakReference12 = this.csElvaBot;
                        if (weakReference12 != null && weakReference12.get() != null) {
                            this.csElvaBot.get().onFormSubmitted();
                        }
                        LogoutMqttHelper.updateType(LogoutMqttHelper.LOGOUT_TYPE_FORM_SUBMIT);
                        StatisticHelper.whenFormEventHappened(StatisticHelper.getClickedFormTimeStamp().longValue(), 3);
                        ResponseMqttHelper.tryUploadLog(jSONObject.getBoolean("isUploadLog"));
                        if (Const.sSpecificFormSubmittedListener == null || !jSONObject.getBoolean("isSpecificForm")) {
                            return;
                        }
                        Const.sSpecificFormSubmittedListener.onFormSubmitted();
                        return;
                    case 11:
                        ResponseMqttHelper.setTicketActive(true);
                        ResponseMqttHelper.setHasUnreadMsg(true);
                        WeakReference<ElvaBotFragment> weakReference13 = this.csElvaBot;
                        if (weakReference13 == null || weakReference13.get() == null || !this.csElvaBot.get().isVisible()) {
                            return;
                        }
                        EventBus.getDefault().post(new SupportActionEvent(1001, 1007));
                        return;
                    case '\f':
                        WeakReference<BaseFaqFragment<?>> weakReference14 = this.faqFragment;
                        if (weakReference14 == null || weakReference14.get() == null) {
                            return;
                        }
                        this.faqFragment.get().showEntranceWithNotification(true);
                        return;
                }
            }
        } catch (Exception e) {
            TLog.e("onMqttResponse, Exception " + e.toString());
            AIHelpLogger.error(str2, e);
        }
    }

    @Override // net.aihelp.core.net.mqtt.callback.IMqttCallback
    public void onMqttFailure(String str) {
        showMqttLoading();
    }

    @Override // net.aihelp.core.net.mqtt.callback.IMqttCallback
    public void showMqttLoading() {
        EventBus.getDefault().post(new LoadingElvaEvent(1003));
    }

    @Override // net.aihelp.core.net.mqtt.callback.IMqttCallback
    public void dismissMqttLoading() {
        EventBus.getDefault().post(new LoadingElvaEvent(1004));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class LazyHolder {
        static final MqttCallbackImpl INSTANCE = new MqttCallbackImpl();

        private LazyHolder() {
        }
    }

    private MqttCallbackImpl() {
    }

    public static IMqttCallback getInstance() {
        return LazyHolder.INSTANCE;
    }
}
