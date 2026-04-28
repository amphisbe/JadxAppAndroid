package com.mbridge.msdk.splash.middle;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MBSplashLoadListener f27806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f27807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f27808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f27809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MBridgeIds f27810e;

    public b(c cVar, MBridgeIds mBridgeIds) {
        this.f27807b = cVar;
        this.f27810e = mBridgeIds;
        if (mBridgeIds != null) {
            this.f27808c = mBridgeIds.getUnitId();
        }
    }

    public void a(MBSplashLoadListener mBSplashLoadListener) {
        this.f27806a = mBSplashLoadListener;
    }

    public void a(String str) {
        this.f27809d = str;
    }

    public void a(CampaignEx campaignEx, int i7) {
        c cVar;
        c cVar2 = this.f27807b;
        if (cVar2 == null || !cVar2.g() || campaignEx == null) {
            return;
        }
        MBSplashLoadListener mBSplashLoadListener = this.f27806a;
        if (mBSplashLoadListener != null) {
            mBSplashLoadListener.onLoadSuccessed(this.f27810e, i7);
            this.f27806a.isSupportZoomOut(this.f27810e, campaignEx.getFlb() == 1);
        }
        this.f27807b.b(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        j.a(com.mbridge.msdk.foundation.controller.c.m().d(), arrayList, this.f27808c, campaignEx.isBidCampaign());
        if (i7 != 2 || (cVar = this.f27807b) == null) {
            return;
        }
        cVar.b(campaignEx, 0, true);
    }

    public void a(com.mbridge.msdk.foundation.error.b bVar, int i7) {
        c cVar = this.f27807b;
        if (cVar == null || !cVar.g()) {
            return;
        }
        String str = "";
        if (bVar != null) {
            String strG = bVar.g();
            if (!TextUtils.isEmpty(strG)) {
                str = strG;
            }
        }
        MBSplashLoadListener mBSplashLoadListener = this.f27806a;
        if (mBSplashLoadListener != null) {
            mBSplashLoadListener.onLoadFailed(this.f27810e, str, i7);
        }
        this.f27807b.b(false);
        j.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, this.f27808c, !TextUtils.isEmpty(this.f27809d), bVar != null ? bVar.a() : null);
    }
}
