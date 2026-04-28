package com.applovin.impl;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.ss.ttvideoengine.DataLoaderHelper;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1119s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JSONObject f15444a;

    /* JADX INFO: renamed from: com.applovin.impl.s0$a */
    public enum a {
        NEUTRAL,
        POSITIVE,
        NEGATIVE
    }

    private C1119s0(JSONObject jSONObject) {
        this.f15444a = jSONObject;
    }

    public static C1119s0 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        String string = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, CampaignEx.JSON_KEY_TITLE, (JSONObject) null), "key", null);
        if ("TOS".equalsIgnoreCase(string) && kVar.y().h() == null) {
            return null;
        }
        if ("PP".equalsIgnoreCase(string) && kVar.y().f() == null) {
            return null;
        }
        return new C1119s0(jSONObject);
    }

    public String b() {
        return JsonUtils.getString(this.f15444a, NotificationCompat.CATEGORY_EVENT, null);
    }

    public a c() {
        String string = JsonUtils.getString(this.f15444a, TtmlNode.TAG_STYLE, null);
        return DataLoaderHelper.PRELOAD_DEFAULT_SCENE.equalsIgnoreCase(string) ? a.POSITIVE : ("destructive".equalsIgnoreCase(string) || "cancel".equalsIgnoreCase(string)) ? a.NEGATIVE : a.NEUTRAL;
    }

    public String d() {
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f15444a, CampaignEx.JSON_KEY_TITLE, (JSONObject) null);
        return com.applovin.impl.sdk.k.a(JsonUtils.getString(jSONObject, "key", ""), JsonUtils.optList(JsonUtils.getJSONArray(jSONObject, "replacements", null), null));
    }

    public String toString() {
        return "ConsentFlowStateAlertAction{title=" + d() + ", destinationStateId=" + a() + ", event=" + b() + "}";
    }

    public int a() {
        return JsonUtils.getInt(this.f15444a, "destination_state_id", -1);
    }
}
