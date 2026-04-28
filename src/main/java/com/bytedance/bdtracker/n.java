package com.bytedance.bdtracker;

import com.android.billingclient.api.BillingFlowParams;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b;\u0018\u00002\u00020\u0001:\u0001yB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011R$\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0011R$\u0010%\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\r\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010\u0011R$\u0010(\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\r\u001a\u0004\b)\u0010\u000f\"\u0004\b*\u0010\u0011R$\u0010+\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\r\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010\u0011R$\u0010.\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\r\u001a\u0004\b/\u0010\u000f\"\u0004\b0\u0010\u0011R$\u00101\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\r\u001a\u0004\b2\u0010\u000f\"\u0004\b3\u0010\u0011R\"\u00105\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b5\u00107\"\u0004\b8\u00109R\"\u0010:\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00106\u001a\u0004\b:\u00107\"\u0004\b;\u00109R$\u0010<\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010\r\u001a\u0004\b=\u0010\u000f\"\u0004\b>\u0010\u0011R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010F\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010\r\u001a\u0004\bG\u0010\u000f\"\u0004\bH\u0010\u0011R$\u0010I\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010\r\u001a\u0004\bJ\u0010\u000f\"\u0004\bK\u0010\u0011R$\u0010L\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010\r\u001a\u0004\bM\u0010\u000f\"\u0004\bN\u0010\u0011R$\u0010O\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010\r\u001a\u0004\bP\u0010\u000f\"\u0004\bQ\u0010\u0011R$\u0010R\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010\r\u001a\u0004\bS\u0010\u000f\"\u0004\bT\u0010\u0011R$\u0010U\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010\r\u001a\u0004\bV\u0010\u000f\"\u0004\bW\u0010\u0011R$\u0010X\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010\r\u001a\u0004\bY\u0010\u000f\"\u0004\bZ\u0010\u0011R$\u0010[\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\r\u001a\u0004\b\\\u0010\u000f\"\u0004\b]\u0010\u0011R$\u0010^\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010\r\u001a\u0004\b_\u0010\u000f\"\u0004\b`\u0010\u0011R$\u0010a\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010\r\u001a\u0004\bb\u0010\u000f\"\u0004\bc\u0010\u0011R$\u0010d\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010\r\u001a\u0004\be\u0010\u000f\"\u0004\bf\u0010\u0011R$\u0010g\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010\r\u001a\u0004\bh\u0010\u000f\"\u0004\bi\u0010\u0011R$\u0010j\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010\r\u001a\u0004\bk\u0010\u000f\"\u0004\bl\u0010\u0011R$\u0010m\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010\r\u001a\u0004\bn\u0010\u000f\"\u0004\bo\u0010\u0011R$\u0010p\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010\r\u001a\u0004\bq\u0010\u000f\"\u0004\br\u0010\u0011R$\u0010s\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010\r\u001a\u0004\bt\u0010\u000f\"\u0004\bu\u0010\u0011R$\u0010v\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010\r\u001a\u0004\bw\u0010\u000f\"\u0004\bx\u0010\u0011¨\u0006z"}, d2 = {"Lcom/bytedance/applog/alink/model/AttributionData;", "Lcom/bytedance/applog/alink/model/BaseData;", "<init>", "()V", "Lorg/json/JSONObject;", "json", "LJ9/A;", "initWithJson", "(Lorg/json/JSONObject;)V", "toJson", "()Lorg/json/JSONObject;", "", BillingFlowParams.EXTRA_PARAM_KEY_ACCOUNT_ID, "Ljava/lang/String;", "getAccountId", "()Ljava/lang/String;", "setAccountId", "(Ljava/lang/String;)V", "accountName", "getAccountName", "setAccountName", "activationTimestamp", "getActivationTimestamp", "setActivationTimestamp", "Lcom/bytedance/applog/alink/model/AttributionData$ActivationType;", "activationType", "Lcom/bytedance/applog/alink/model/AttributionData$ActivationType;", "getActivationType", "()Lcom/bytedance/applog/alink/model/AttributionData$ActivationType;", "setActivationType", "(Lcom/bytedance/applog/alink/model/AttributionData$ActivationType;)V", "adId", "getAdId", "setAdId", "adName", "getAdName", "setAdName", "campaignId", "getCampaignId", "setCampaignId", "campaignName", "getCampaignName", "setCampaignName", "creativeId", "getCreativeId", "setCreativeId", "creativeName", "getCreativeName", "setCreativeName", "deeplinkValue", "getDeeplinkValue", "setDeeplinkValue", "", "isFirstLaunch", "Z", "()Z", "setFirstLaunch", "(Z)V", "isRetargeting", "setRetargeting", "name", "getName", "setName", "", "reengagementWindow", "I", "getReengagementWindow", "()I", "setReengagementWindow", "(I)V", "touchTimestamp", "getTouchTimestamp", "setTouchTimestamp", "touchType", "getTouchType", "setTouchType", "trAdmaster", "getTrAdmaster", "setTrAdmaster", "trDp", "getTrDp", "setTrDp", "trInstallType", "getTrInstallType", "setTrInstallType", "trParam1", "getTrParam1", "setTrParam1", "trParam2", "getTrParam2", "setTrParam2", "trParam3", "getTrParam3", "setTrParam3", "trParam4", "getTrParam4", "setTrParam4", "trShareuser", "getTrShareuser", "setTrShareuser", "trSiteId", "getTrSiteId", "setTrSiteId", "trSiteName", "getTrSiteName", "setTrSiteName", "utmCampaign", "getUtmCampaign", "setUtmCampaign", "utmContent", "getUtmContent", "setUtmContent", "utmMedium", "getUtmMedium", "setUtmMedium", "utmSource", "getUtmSource", "setUtmSource", "utmTerm", "getUtmTerm", "setUtmTerm", "ActivationType", "agent_liteGlobalRelease"}, k = 1, mv = {1, 4, 0})
public final class n extends p {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f17775A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public String f17776B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public String f17777C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public String f17778D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public a f17779E = a.PROMOTION;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public String f17780F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f17781G;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f17788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f17789i;
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f17790l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f17791m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f17792n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f17793o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f17794p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f17795q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f17796r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f17797s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f17798t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f17799u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f17800v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f17801w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f17802x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f17803y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f17804z;

    public enum a {
        PROMOTION,
        ORGANIC
    }

    @Override // com.bytedance.bdtracker.p
    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f17782b = jSONObject.optString("name", null);
            this.f17783c = jSONObject.optString("utm_campaign", null);
            this.f17784d = jSONObject.optString("utm_source", null);
            this.f17785e = jSONObject.optString("utm_medium", null);
            this.f17786f = jSONObject.optString("utm_content", null);
            this.f17787g = jSONObject.optString("utm_term", null);
            this.f17788h = jSONObject.optString("tr_shareuser", null);
            this.f17789i = jSONObject.optString("tr_admaster", null);
            this.j = jSONObject.optString("tr_param1", null);
            this.k = jSONObject.optString("tr_param2", null);
            this.f17790l = jSONObject.optString("tr_param3", null);
            this.f17791m = jSONObject.optString("tr_param4", null);
            this.f17792n = jSONObject.optBoolean("is_retargeting");
            this.f17793o = jSONObject.optInt("reengagement_window");
            this.f17794p = jSONObject.optString("tr_dp", null);
            this.f17795q = jSONObject.optString("deeplink_value", null);
            this.f17796r = jSONObject.optString("tr_site_id", null);
            this.f17797s = jSONObject.optString("tr_site_name", null);
            this.f17798t = jSONObject.optString("account_id", null);
            this.f17799u = jSONObject.optString("account_name", null);
            this.f17800v = jSONObject.optString("campaign_id", null);
            this.f17801w = jSONObject.optString("campaign_name", null);
            this.f17802x = jSONObject.optString("ad_id", null);
            this.f17803y = jSONObject.optString("ad_name", null);
            this.f17804z = jSONObject.optString(CampaignEx.JSON_KEY_CREATIVE_ID, null);
            this.f17775A = jSONObject.optString("creative_name", null);
            this.f17776B = jSONObject.optString("tr_install_type", null);
            this.f17777C = jSONObject.optString("touch_type", null);
            this.f17778D = jSONObject.optString("touch_timestamp", null);
            this.f17779E = Intrinsics.areEqual(jSONObject.optString("activation_type"), "promotion") ? a.PROMOTION : a.ORGANIC;
            this.f17780F = jSONObject.optString("activation_timestamp", null);
            this.f17781G = jSONObject.optBoolean("is_first_launch");
        }
    }

    @Override // com.bytedance.bdtracker.p
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", this.f17782b);
        jSONObject.put("utm_campaign", this.f17783c);
        jSONObject.put("utm_source", this.f17784d);
        jSONObject.put("utm_medium", this.f17785e);
        jSONObject.put("utm_content", this.f17786f);
        jSONObject.put("utm_term", this.f17787g);
        jSONObject.put("tr_shareuser", this.f17788h);
        jSONObject.put("tr_admaster", this.f17789i);
        jSONObject.put("tr_param1", this.j);
        jSONObject.put("tr_param2", this.k);
        jSONObject.put("tr_param3", this.f17790l);
        jSONObject.put("tr_param4", this.f17791m);
        jSONObject.put("is_retargeting", this.f17792n);
        jSONObject.put("reengagement_window", this.f17793o);
        jSONObject.put("tr_dp", this.f17794p);
        jSONObject.put("deeplink_value", this.f17795q);
        jSONObject.put("tr_site_id", this.f17796r);
        jSONObject.put("tr_site_name", this.f17797s);
        jSONObject.put("account_id", this.f17798t);
        jSONObject.put("account_name", this.f17799u);
        jSONObject.put("campaign_id", this.f17800v);
        jSONObject.put("campaign_name", this.f17801w);
        jSONObject.put("ad_id", this.f17802x);
        jSONObject.put("ad_name", this.f17803y);
        jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, this.f17804z);
        jSONObject.put("creative_name", this.f17775A);
        jSONObject.put("tr_install_type", this.f17776B);
        jSONObject.put("touch_type", this.f17777C);
        jSONObject.put("touch_timestamp", this.f17778D);
        String strName = this.f17779E.name();
        Locale locale = Locale.ROOT;
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
        if (strName == null) {
            throw new J9.p("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        jSONObject.put("activation_type", lowerCase);
        jSONObject.put("activation_timestamp", this.f17780F);
        jSONObject.put("is_first_launch", this.f17781G);
        return jSONObject;
    }
}
