package com.mbridge.msdk.foundation.same.report.campaignreport;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.h;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.tracker.e;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f25683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected h f25684b;

    public a(h hVar) {
        this.f25684b = hVar;
        Context contextD = c.m().d();
        this.f25683a = contextD;
        if (this.f25684b == null || contextD == null) {
            return;
        }
        int iS = l0.s(contextD);
        this.f25684b.c(iS);
        this.f25684b.a(l0.a(this.f25683a, iS));
    }

    public void a() {
        if (this.f25684b != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("time", this.f25684b.f());
                jSONObject.put(CampaignEx.JSON_KEY_HB, this.f25684b.i());
                jSONObject.put("fb", this.f25684b.b());
                jSONObject.put("num", this.f25684b.e());
                jSONObject.put(CampaignEx.JSON_KEY_AD_SOURCE_ID, this.f25684b.a());
                jSONObject.put("timeout", this.f25684b.g());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f25684b.h());
                if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_type", this.f25684b.d());
                    jSONObject.put("network_str", this.f25684b.c());
                }
                e eVar = new e("2000006");
                eVar.a(0);
                eVar.b(0);
                eVar.a(jSONObject);
                eVar.a(com.mbridge.msdk.foundation.same.report.c.d());
                d.b().d().d(eVar);
            } catch (Throwable unused) {
            }
        }
    }

    public void b(int i7) {
        h hVar = this.f25684b;
        if (hVar != null) {
            hVar.a(i7);
        }
    }

    public void c(int i7) {
        h hVar = this.f25684b;
        if (hVar != null) {
            hVar.b(i7);
        }
    }

    public void b(String str) {
        h hVar = this.f25684b;
        if (hVar != null) {
            hVar.c(str);
        }
    }

    public void a(int i7) {
        h hVar = this.f25684b;
        if (hVar != null) {
            hVar.d(i7);
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f25684b.b(str);
    }
}
