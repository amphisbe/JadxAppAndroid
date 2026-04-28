package com.mbridge.msdk.newinterstitial.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.out.BaseExtraInterfaceForHandler;
import com.mbridge.msdk.reward.controller.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class MBBidInterstitialVideoHandler implements BaseExtraInterfaceForHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f26918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f26919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f26920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private NewInterstitialListener f26921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f26922h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f26923i = false;
    private boolean j = false;
    private boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f26924l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f26925m;
    public String mUnitId;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f26926n;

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
        this.mUnitId = str2;
        this.f26915a = str;
        a();
    }

    private void b(String str, String str2) {
        try {
            if (this.f26920f == null) {
                a aVar = new a();
                this.f26920f = aVar;
                aVar.d(true);
                this.f26920f.e(true);
                this.f26920f.c(str, str2);
            }
        } catch (Throwable th) {
            p0.b("MBBidInterstitialVideoHandler", th.getMessage(), th);
        }
    }

    private void c() {
        a aVar = this.f26920f;
        if (aVar != null) {
            aVar.a(this.f26924l, this.f26926n, this.f26925m);
        }
    }

    public void clearVideoCache() {
        try {
            a aVar = this.f26920f;
            if (aVar != null) {
                aVar.e();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        a aVar = this.f26920f;
        return aVar != null ? aVar.j() : "";
    }

    public String getRequestId() {
        a aVar = this.f26920f;
        return aVar != null ? aVar.m() : "";
    }

    public boolean isBidReady() {
        a();
        a aVar = this.f26920f;
        if (aVar != null) {
            return aVar.c(true);
        }
        return false;
    }

    public void loadFormSelfFilling() {
        a();
        if (this.f26920f != null) {
            this.f26920f.a(false, d.b().a(1, 287, this.mUnitId, true, 1));
        }
    }

    public void loadFromBid(String str) {
        a();
        if (this.f26920f != null) {
            this.f26920f.a(true, str, d.b().a(1, 287, this.mUnitId, true, 2));
        }
    }

    public void playVideoMute(int i7) {
        this.f26922h = i7;
        a aVar = this.f26920f;
        if (aVar != null) {
            aVar.a(i7);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.f26917c = str;
        this.f26916b = str2;
        this.f26918d = str3;
        this.f26919e = str4;
        this.j = true;
        MBridgeGlobalCommon.setAlertDialogText(this.mUnitId, str, str2, str3, str4);
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        c.m().a(this.mUnitId, jSONObject);
    }

    public void setIVRewardEnable(int i7, int i9) {
        this.f26924l = i7;
        this.f26925m = i9;
        this.f26926n = com.mbridge.msdk.foundation.same.a.f25461K;
        this.k = true;
        c();
    }

    public void setInterstitialVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f26921g = newInterstitialListener;
        this.f26923i = true;
        a aVar = this.f26920f;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f26920f.a(new com.mbridge.msdk.newinterstitial.listener.a(newInterstitialListener));
        this.f26923i = false;
    }

    @Deprecated
    public void setRewardVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f26921g = newInterstitialListener;
        this.f26923i = true;
        a aVar = this.f26920f;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f26920f.a(new com.mbridge.msdk.newinterstitial.listener.a(newInterstitialListener));
        this.f26923i = false;
    }

    public void showFromBid() {
        a();
        if (this.f26920f != null) {
            this.f26920f.a((String) null, (String) null, (String) null, d.b().a(1, 287, this.mUnitId, false, -1));
        }
    }

    public void setIVRewardEnable(int i7, double d9) {
        this.f26924l = i7;
        this.f26925m = (int) (d9 * 100.0d);
        this.f26926n = com.mbridge.msdk.foundation.same.a.f25460J;
        this.k = true;
        c();
    }

    private void a() {
        if (this.f26920f == null) {
            b(this.f26915a, this.mUnitId);
        }
        b();
    }

    private void b() {
        a aVar;
        if (this.f26923i) {
            a aVar2 = this.f26920f;
            if (aVar2 != null) {
                aVar2.a(new com.mbridge.msdk.newinterstitial.listener.a(this.f26921g));
            }
            this.f26923i = false;
        }
        if (this.j) {
            a aVar3 = this.f26920f;
            if (aVar3 != null) {
                aVar3.a(this.f26917c, this.f26916b, this.f26918d, this.f26919e);
            }
            this.j = false;
        }
        if (!this.k || (aVar = this.f26920f) == null) {
            return;
        }
        aVar.a(this.f26924l, this.f26926n, this.f26925m);
        this.k = false;
    }

    public MBBidInterstitialVideoHandler(String str, String str2) {
        a(str, str2);
    }
}
