package com.mbridge.msdk.video.signal.impl;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class l extends d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f30314s = true;

    private com.mbridge.msdk.click.a q() {
        if (this.f30283l == null) {
            this.f30283l = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.j);
        }
        return this.f30283l;
    }

    public void a(JSONObject jSONObject) {
        try {
            jSONObject.put("device", new s(com.mbridge.msdk.foundation.controller.c.m().d()).a());
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void b(JSONObject jSONObject) {
    }

    public void a(CampaignEx campaignEx, Context context) {
        String queryParameter;
        try {
            queryParameter = Uri.parse(campaignEx.getNoticeUrl()).getQueryParameter(com.mbridge.msdk.foundation.same.a.f25485m);
        } catch (Throwable unused) {
        }
        this.f30284m.a((!TextUtils.isEmpty(queryParameter) ? Integer.parseInt(queryParameter) : 0) == 2);
        q().a(this.f30284m);
        q().a(campaignEx);
        com.mbridge.msdk.video.module.report.b.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
    }
}
