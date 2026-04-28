package com.bytedance.sdk.openadsdk.par.ZAy;

import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.ZAy.uLe;
import com.bytedance.sdk.openadsdk.core.ms;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends com.bytedance.sdk.component.ZAy.ys<JSONObject, JSONObject> {
    private final String ZAy;
    private final ms ed;

    public qQ(String str, ms msVar) {
        this.ed = msVar;
        this.ZAy = str;
    }

    public static void ZAy(uLe ule, ms msVar) {
        ule.ZAy("appInfo", new qQ("appInfo", msVar));
        ule.ZAy("adInfo", new qQ("adInfo", msVar));
        ule.ZAy("sendLog", new qQ("sendLog", msVar));
        ule.ZAy("playable_style", new qQ("playable_style", msVar));
        ule.ZAy("getTemplateInfo", new qQ("getTemplateInfo", msVar));
        ule.ZAy("getTeMaiAds", new qQ("getTeMaiAds", msVar));
        ule.ZAy("isViewable", new qQ("isViewable", msVar));
        ule.ZAy("getScreenSize", new qQ("getScreenSize", msVar));
        ule.ZAy("getCloseButtonInfo", new qQ("getCloseButtonInfo", msVar));
        ule.ZAy("getVolume", new qQ("getVolume", msVar));
        ule.ZAy("removeLoading", new qQ("removeLoading", msVar));
        ule.ZAy("sendReward", new qQ("sendReward", msVar));
        ule.ZAy("subscribe_app_ad", new qQ("subscribe_app_ad", msVar));
        ule.ZAy("download_app_ad", new qQ("download_app_ad", msVar));
        ule.ZAy("cancel_download_app_ad", new qQ("cancel_download_app_ad", msVar));
        ule.ZAy("unsubscribe_app_ad", new qQ("unsubscribe_app_ad", msVar));
        ule.ZAy("landscape_click", new qQ("landscape_click", msVar));
        ule.ZAy("clickEvent", new qQ("clickEvent", msVar));
        ule.ZAy("renderDidFinish", new qQ("renderDidFinish", msVar));
        ule.ZAy("dynamicTrack", new qQ("dynamicTrack", msVar));
        ule.ZAy("skipVideo", new qQ("skipVideo", msVar));
        ule.ZAy("muteVideo", new qQ("muteVideo", msVar));
        ule.ZAy("changeVideoState", new qQ("changeVideoState", msVar));
        ule.ZAy("getCurrentVideoState", new qQ("getCurrentVideoState", msVar));
        ule.ZAy("send_temai_product_ids", new qQ("send_temai_product_ids", msVar));
        ule.ZAy("getMaterialMeta", new qQ("getMaterialMeta", msVar));
        ule.ZAy("endcard_load", new qQ("endcard_load", msVar));
        ule.ZAy("pauseWebView", new qQ("pauseWebView", msVar));
        ule.ZAy("pauseWebViewTimers", new qQ("pauseWebViewTimers", msVar));
        ule.ZAy("webview_time_track", new qQ("webview_time_track", msVar));
        ule.ZAy("openPrivacy", new qQ("openPrivacy", msVar));
        ule.ZAy("openAdLandPageLinks", new qQ("openAdLandPageLinks", msVar));
        ule.ZAy("getNativeSiteCustomData", new qQ("getNativeSiteCustomData", msVar));
        ule.ZAy("close", new qQ("close", msVar));
    }

    @Override // com.bytedance.sdk.component.ZAy.ys
    public JSONObject ZAy(JSONObject jSONObject, com.bytedance.sdk.component.ZAy.HFI hfi) throws Exception {
        ms.ed edVar = new ms.ed();
        edVar.ZAy = NotificationCompat.CATEGORY_CALL;
        edVar.JXf = this.ZAy;
        edVar.f18565pc = jSONObject;
        return this.ed.ZAy(edVar, 3);
    }
}
