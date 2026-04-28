package com.kwai.network.a;

import h8.EnumC3630a;
import j8.C3711b;
import j8.C3712c;
import j8.InterfaceC3710a;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class f4 implements p8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC3710a f22057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3711b f22058c;

    public f4(C3711b adConfig) {
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        this.f22058c = adConfig;
    }

    @Override // p8.c
    public void loadAd(n8.b bVar) throws JSONException {
        C3712c adRequest = (C3712c) bVar;
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        String str = this.f22056a;
        if (str != null && str.length() != 0) {
            g4 g4Var = g4.f22139a;
            String str2 = this.f22056a;
            StringBuilder sb2 = new StringBuilder("loadAd error:");
            EnumC3630a enumC3630a = EnumC3630a.REQUEST_TIMES_ERROR;
            sb2.append(enumC3630a.f32820b);
            g4Var.a(str2, sb2.toString());
            this.f22058c.f35035a.onAdLoadFailed(this.f22056a, enumC3630a);
            return;
        }
        String strA = o5.f22900a.a(adRequest.f35036a);
        this.f22056a = strA;
        this.f22058c.f35035a.onAdLoadStart(strA);
        String str3 = this.f22056a;
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        HashMap map = adRequest.f35037b;
        Intrinsics.checkNotNullExpressionValue(map, "adRequest.extParams");
        String strValueOf = String.valueOf(adRequest.hashCode());
        if (str3 == null) {
            str3 = "";
        }
        map.put(strValueOf, str3);
        g4.f22139a.b(this.f22056a, "interstitial start loadAd");
        String str4 = this.f22056a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("track_id", str4);
        jSONObject.put("enable_coppa", C3139f.f22037b.enableCoppaMode);
        Map<String, JSONObject> mapA = r5.a();
        Intrinsics.checkNotNullExpressionValue(mapA, "ParamsHelper.getCommonParams()");
        jSONObject.put("request_params", C3139f.a(mapA));
        ((d9) c9.f21863c).a("alliance_request_start", jSONObject);
        q5 q5Var = q5.f23061a;
        d4 successCallback = new d4(this, adRequest);
        e4 failedCallback = new e4(this);
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        q5Var.a(q5Var.a(q5Var.a(adRequest), adRequest, false, failedCallback), successCallback, failedCallback);
    }

    @Override // p8.c
    public void release() {
        InterfaceC3710a interfaceC3710a = this.f22057b;
        e5.a(String.valueOf(interfaceC3710a != null ? interfaceC3710a.hashCode() : 0), h4.class);
    }
}
