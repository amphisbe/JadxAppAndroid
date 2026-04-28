package com.mbridge.msdk.splash.middle;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.out.MBSplashShowListener;
import com.mbridge.msdk.out.MBridgeIds;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MBSplashShowListener f27843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CampaignEx f27844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f27845c;

    public d(c cVar, MBSplashShowListener mBSplashShowListener, CampaignEx campaignEx) {
        this.f27845c = cVar;
        this.f27843a = mBSplashShowListener;
        this.f27844b = campaignEx;
    }

    public void a(MBridgeIds mBridgeIds, String str) {
        c cVar = this.f27845c;
        if (cVar != null) {
            cVar.f27836x = false;
        }
        j.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f27844b, mBridgeIds.getUnitId(), str);
        MBSplashShowListener mBSplashShowListener = this.f27843a;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onShowFailed(mBridgeIds, str);
        }
    }

    public void b(MBridgeIds mBridgeIds) {
        c cVar = this.f27845c;
        if (cVar != null) {
            cVar.f27836x = true;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_to", this.f27845c.e());
            jSONObject.put("allow_skip", this.f27845c.f() ? 1 : 0);
            jSONObject.put("countdown", this.f27845c.d());
        } catch (JSONException e2) {
            p0.b("SplashShowListenerImpl", "e:" + e2.getMessage());
        }
        j.b(com.mbridge.msdk.foundation.controller.c.m().d(), this.f27844b, mBridgeIds.getUnitId(), jSONObject.toString());
        MBSplashShowListener mBSplashShowListener = this.f27843a;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onShowSuccessed(mBridgeIds);
        }
    }

    public void a(MBridgeIds mBridgeIds) {
        MBSplashShowListener mBSplashShowListener = this.f27843a;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onAdClicked(mBridgeIds);
        }
    }

    public void a(MBridgeIds mBridgeIds, int i7) {
        MBSplashShowListener mBSplashShowListener = this.f27843a;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onDismiss(mBridgeIds, i7);
        }
        c cVar = this.f27845c;
        if (cVar != null) {
            cVar.f27836x = false;
        }
        if (i7 == 6 || i7 == 4 || i7 == 5) {
            com.mbridge.msdk.splash.report.a.a(this.f27844b, mBridgeIds.getUnitId(), i7);
        }
    }

    public void a(MBridgeIds mBridgeIds, long j) {
        MBSplashShowListener mBSplashShowListener = this.f27843a;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onAdTick(mBridgeIds, j);
        }
    }

    public void a(MBridgeIds mBridgeIds, int i7, int i9, int i10) {
        MBSplashShowListener mBSplashShowListener = this.f27843a;
        if (mBSplashShowListener != null) {
            mBSplashShowListener.onZoomOutPlayStart(mBridgeIds);
        }
        com.mbridge.msdk.splash.report.a.a(this.f27844b, mBridgeIds.getUnitId(), i7, i9, i10);
    }
}
