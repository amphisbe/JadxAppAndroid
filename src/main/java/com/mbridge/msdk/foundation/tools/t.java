package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class t extends d {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f25979w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f25980x;

    public t(Context context) {
        super(context);
        this.f25980x = l0.v();
        this.f25979w = l0.h();
    }

    @Override // com.mbridge.msdk.foundation.tools.d
    public JSONObject a() {
        JSONObject jSONObjectA = super.a();
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dmt", this.f25980x + "");
                jSONObject.put("dmf", this.f25979w);
            }
        } catch (JSONException e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("DomainDeviceInfo", e2.getMessage());
            }
        }
        return jSONObjectA;
    }
}
