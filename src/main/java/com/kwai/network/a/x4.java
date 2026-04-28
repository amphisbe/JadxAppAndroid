package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNPackInfo;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.jvm.internal.Intrinsics;
import l8.C3853c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class x4<T> implements z6<KNAdInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z4 f23672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3853c f23673b;

    public x4(z4 z4Var, C3853c c3853c) {
        this.f23672a = z4Var;
        this.f23673b = c3853c;
    }

    @Override // com.kwai.network.a.z6
    public void a(KNAdInfo kNAdInfo) throws JSONException {
        KNPackInfo.VideoInfo videoInfo;
        KNPackInfo.VideoInfo.CDN cdn;
        KNAdInfo response = kNAdInfo;
        KNPackInfo kNPackInfo = response.knPackInfo;
        String str = null;
        String str2 = kNPackInfo != null ? kNPackInfo.riaidBase64Str : null;
        int i7 = (str2 == null || str2.length() == 0) ? 1 : 0;
        int i9 = i7 ^ 1;
        String str3 = i7 == 0 ? "load success" : "riaid is not valid，empty";
        long j = response.creativeId;
        String str4 = this.f23672a.f23866b;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", 1);
        jSONObject.put("has_riaid", i9);
        jSONObject.put("msg", str3);
        if (str4 != null) {
            jSONObject.put("track_id", str4);
        }
        jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, j);
        b9 b9Var = c9.f21862b;
        ((d9) b9Var).a("alliance_request_finish", jSONObject);
        if (i7 != 0) {
            ((d9) b9Var).b("alliance_riaid_empty", jSONObject);
        }
        a5 a5Var = a5.f21715a;
        a5Var.b(this.f23672a.f23866b, "reward request success");
        z4 z4Var = this.f23672a;
        Intrinsics.checkNotNullExpressionValue(response, "response");
        j4 j4Var = new j4(new b5(response, this.f23672a.f23867c, this.f23673b));
        z4 z4Var2 = this.f23672a;
        z4Var2.f23867c.f35035a.onAdLoadSuccess(z4Var2.f23866b, j4Var);
        z4Var.f23865a = j4Var;
        String str5 = this.f23672a.f23866b;
        KNPackInfo kNPackInfo2 = response.knPackInfo;
        if (kNPackInfo2 != null && (videoInfo = kNPackInfo2.videoInfo) != null && (cdn = videoInfo.cdn) != null) {
            str = cdn.url;
        }
        if (str == null || str.length() == 0) {
            a5Var.b(str5, "video preload url is null or empty");
            return;
        }
        try {
            a5Var.b(str5, "tryPreloadVideo url = " + str);
            a0 a0Var = (a0) ServiceManager.get(a0.class);
            if (a0Var != null) {
                a0Var.a(ServiceManager.getContext(), str, 0L);
            }
        } catch (Exception e2) {
            a5.f21715a.a(str5, "tryPreloadVideo url = " + str, e2);
        }
    }
}
