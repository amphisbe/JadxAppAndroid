package com.mbridge.msdk.interstitialvideo.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.reward.controller.a;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class MBBidInterstitialVideoHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f26143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f26146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f26147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f26148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f26149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterstitialVideoListener f26150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f26151i = 2;
    private boolean j = false;
    private boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26152l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f26153m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f26154n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f26155o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f26156p;

    public MBBidInterstitialVideoHandler(Context context, String str, String str2) {
        if (c.m().d() == null && context != null) {
            c.m().b(context);
        }
        a(str, str2);
    }

    private void a(String str, String str2) {
        String strE = u0.e(str2);
        if (!TextUtils.isEmpty(strE)) {
            u0.b(str2, strE);
        }
        this.f26144b = str2;
        this.f26145c = str;
        a();
    }

    private void b(String str, String str2) {
        try {
            if (this.f26143a == null) {
                a aVar = new a();
                this.f26143a = aVar;
                aVar.d(true);
                this.f26143a.e(true);
                this.f26143a.c(str, str2);
            }
        } catch (Throwable th) {
            p0.b("MBBidRewardVideoHandler", th.getMessage(), th);
        }
    }

    public void clearVideoCache() {
        try {
            a aVar = this.f26143a;
            if (aVar != null) {
                aVar.e();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        a aVar = this.f26143a;
        return aVar != null ? aVar.j() : "";
    }

    public String getRequestId() {
        a aVar = this.f26143a;
        return aVar != null ? aVar.m() : "";
    }

    public boolean isBidReady() {
        a();
        a aVar = this.f26143a;
        if (aVar != null) {
            return aVar.c(true);
        }
        return false;
    }

    public void loadFormSelfFilling() {
        a();
        if (this.f26143a != null) {
            this.f26143a.a(false, d.b().a(1, 287, this.f26144b, true, 1));
        }
    }

    public void loadFromBid(String str) {
        a();
        if (this.f26143a != null) {
            this.f26143a.a(true, str, d.b().a(1, 287, this.f26144b, true, 2));
        }
    }

    public void playVideoMute(int i7) {
        this.f26151i = i7;
        a aVar = this.f26143a;
        if (aVar != null) {
            aVar.a(i7);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.f26146d = str;
        this.f26147e = str2;
        this.f26148f = str3;
        this.f26149g = str4;
        this.k = true;
        this.f26152l = true;
        MBridgeGlobalCommon.setAlertDialogText(this.f26144b, str, str2, str3, str4);
    }

    public void setIVRewardEnable(int i7, int i9) {
        this.f26154n = i7;
        this.f26155o = i9;
        this.f26156p = com.mbridge.msdk.foundation.same.a.f25461K;
        this.f26153m = true;
        b();
    }

    public void setInterstitialVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.f26150h = interstitialVideoListener;
        this.j = true;
        a aVar = this.f26143a;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f26143a.a(new com.mbridge.msdk.interstitialvideo.listener.a(interstitialVideoListener, this.f26144b, true));
        this.j = false;
    }

    @Deprecated
    public void setRewardVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.f26150h = interstitialVideoListener;
        this.j = true;
        a aVar = this.f26143a;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f26143a.a(new com.mbridge.msdk.interstitialvideo.listener.a(interstitialVideoListener, this.f26144b, true));
        this.j = false;
    }

    public void showFromBid() {
        a();
        if (this.f26143a != null) {
            this.f26143a.a((String) null, (String) null, (String) null, d.b().a(1, 287, this.f26144b, false, -1));
        }
    }

    public void setIVRewardEnable(int i7, double d9) {
        this.f26154n = i7;
        this.f26155o = (int) (d9 * 100.0d);
        this.f26156p = com.mbridge.msdk.foundation.same.a.f25460J;
        this.f26153m = true;
        b();
    }

    private void a() {
        a aVar;
        if (this.f26143a == null) {
            b(this.f26145c, this.f26144b);
        }
        if (this.j) {
            a aVar2 = this.f26143a;
            if (aVar2 != null) {
                aVar2.a(new com.mbridge.msdk.interstitialvideo.listener.a(this.f26150h, this.f26144b, true));
            }
            this.j = false;
        }
        if (this.k) {
            a aVar3 = this.f26143a;
            if (aVar3 != null) {
                aVar3.a(this.f26146d, this.f26147e, this.f26148f, this.f26149g);
            }
            this.k = false;
        }
        if (!this.f26153m || (aVar = this.f26143a) == null) {
            return;
        }
        aVar.a(this.f26154n, this.f26156p, this.f26155o);
        this.f26153m = false;
    }

    private void b() {
        a aVar = this.f26143a;
        if (aVar != null) {
            aVar.a(this.f26154n, this.f26156p, this.f26155o);
        }
    }

    public MBBidInterstitialVideoHandler(String str, String str2) {
        a(str, str2);
    }
}
