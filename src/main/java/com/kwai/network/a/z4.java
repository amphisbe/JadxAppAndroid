package com.kwai.network.a;

import h8.EnumC3630a;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import l8.C3852b;
import l8.C3853c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class z4 implements p8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j4 f23865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3852b f23867c;

    public z4(C3852b adConfig) {
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        this.f23867c = adConfig;
    }

    @Override // p8.c
    public void loadAd(n8.b bVar) throws JSONException {
        C3853c adRequest = (C3853c) bVar;
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        String str = this.f23866b;
        if (str != null && str.length() != 0) {
            a5 a5Var = a5.f21715a;
            String str2 = this.f23866b;
            EnumC3630a enumC3630a = EnumC3630a.REQUEST_TIMES_ERROR;
            a5Var.a(str2, enumC3630a.f32820b);
            this.f23867c.f35035a.onAdLoadFailed(this.f23866b, enumC3630a);
            return;
        }
        String strA = o5.f22900a.a(adRequest.f35036a);
        this.f23866b = strA;
        this.f23867c.f35035a.onAdLoadStart(strA);
        String str3 = this.f23866b;
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        HashMap map = adRequest.f35037b;
        Intrinsics.checkNotNullExpressionValue(map, "adRequest.extParams");
        String strValueOf = String.valueOf(adRequest.hashCode());
        if (str3 == null) {
            str3 = "";
        }
        map.put(strValueOf, str3);
        a5.f21715a.b(this.f23866b, "reward start loadAd");
        String str4 = this.f23866b;
        JSONObject jSONObject = new JSONObject();
        if (str4 != null) {
            jSONObject.put("track_id", str4);
        }
        jSONObject.put("enable_coppa", C3139f.f22037b.enableCoppaMode);
        Map<String, JSONObject> mapA = r5.a();
        Intrinsics.checkNotNullExpressionValue(mapA, "ParamsHelper.getCommonParams()");
        jSONObject.put("request_params", C3139f.a(mapA));
        ((d9) c9.f21862b).a("alliance_request_start", jSONObject);
        q5 q5Var = q5.f23061a;
        x4 successCallback = new x4(this, adRequest);
        y4 failedCallback = new y4(this);
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        q5Var.a(q5Var.a(q5Var.a(adRequest), adRequest, true, failedCallback), successCallback, failedCallback);
    }

    @Override // p8.c
    public void release() {
        j4 j4Var = this.f23865a;
        b5 b5Var = (b5) e5.a(String.valueOf(j4Var != null ? j4Var.hashCode() : 0), b5.class);
        a5.f21715a.b(b5Var != null ? b5Var.f21773b : null, "release rewardAd");
    }
}
