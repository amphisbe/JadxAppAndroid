package com.kwai.network.a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import h8.EnumC3630a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class y4 extends Lambda implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z4 f23740a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(z4 z4Var) {
        super(1);
        this.f23740a = z4Var;
    }

    @Override // W9.l
    public Object invoke(Object obj) throws JSONException {
        EnumC3630a it = (EnumC3630a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        a5.f21715a.b(this.f23740a.f23866b, "reward request failed code = " + it.f32819a + " msg = " + it.f32820b);
        String str = this.f23740a.f23866b;
        String str2 = it.f32820b;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", 0);
        jSONObject.put("has_riaid", 0);
        if (str2 != null) {
            jSONObject.put("msg", str2);
        }
        if (str != null) {
            jSONObject.put("track_id", str);
        }
        jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, 0L);
        ((d9) c9.f21862b).a("alliance_request_finish", jSONObject);
        z4 z4Var = this.f23740a;
        z4Var.f23867c.f35035a.onAdLoadFailed(z4Var.f23866b, it);
        return J9.A.f4453a;
    }
}
