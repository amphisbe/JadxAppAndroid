package com.mbridge.msdk.newinterstitial.out;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.out.BaseExtraInterfaceForHandler;
import com.mbridge.msdk.reward.controller.a;
import com.mbridge.msdk.setting.h;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MBNewInterstitialHandler implements BaseExtraInterfaceForHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f26943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f26944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f26945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f26946g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private NewInterstitialListener f26947h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f26948i = 2;
    private boolean j = false;
    private boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26949l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f26950m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f26951n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f26952o;

    public MBNewInterstitialHandler(Context context, String str, String str2) {
        if (c.m().d() == null && context != null) {
            c.m().b(context);
        }
        if (context instanceof Activity) {
            c.m().a(context);
        }
        a(str, str2);
    }

    private void a(String str, String str2) {
        String strE = u0.e(str2);
        if (!TextUtils.isEmpty(strE)) {
            u0.b(str2, strE);
        }
        this.f26940a = str;
        this.f26946g = str2;
        a();
    }

    private void b(String str, String str2) {
        try {
            if (this.f26945f == null) {
                a aVar = new a();
                this.f26945f = aVar;
                aVar.d(true);
                this.f26945f.c(str, str2);
                h.b().g(str2);
            }
        } catch (Throwable th) {
            p0.b("MBRewardVideoHandler", th.getMessage(), th);
        }
    }

    public void clearVideoCache() {
        try {
            a aVar = this.f26945f;
            if (aVar != null) {
                aVar.e();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        a aVar = this.f26945f;
        return aVar != null ? aVar.j() : "";
    }

    public String getRequestId() {
        a aVar = this.f26945f;
        return aVar != null ? aVar.m() : "";
    }

    public boolean isReady() {
        a();
        a aVar = this.f26945f;
        if (aVar != null) {
            return aVar.c(true);
        }
        return false;
    }

    public void load() {
        a();
        if (this.f26945f != null) {
            this.f26945f.a(true, d.b().a(0, 287, this.f26946g, true, 2));
        }
    }

    public void loadFormSelfFilling() {
        a();
        if (this.f26945f != null) {
            this.f26945f.a(false, d.b().a(0, 287, this.f26946g, true, 1));
        }
    }

    public void playVideoMute(int i7) {
        this.f26948i = i7;
        a aVar = this.f26945f;
        if (aVar != null) {
            aVar.a(i7);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.f26941b = str;
        this.f26942c = str2;
        this.f26943d = str3;
        this.f26944e = str4;
        this.k = true;
        MBridgeGlobalCommon.setAlertDialogText(this.f26946g, str, str2, str3, str4);
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        c.m().a(this.f26946g, jSONObject);
    }

    public void setIVRewardEnable(int i7, int i9) {
        this.f26950m = i7;
        this.f26951n = i9;
        this.f26952o = com.mbridge.msdk.foundation.same.a.f25461K;
        this.f26949l = true;
        b();
    }

    public void setInterstitialVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f26947h = newInterstitialListener;
        this.j = true;
        a aVar = this.f26945f;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f26945f.a(new com.mbridge.msdk.newinterstitial.listener.a(newInterstitialListener, this.f26946g, false));
        this.j = false;
    }

    @Deprecated
    public void setRewardVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f26947h = newInterstitialListener;
        this.j = true;
        a aVar = this.f26945f;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f26945f.a(new com.mbridge.msdk.newinterstitial.listener.a(newInterstitialListener, this.f26946g, false));
        this.j = false;
    }

    public void show() {
        a();
        if (this.f26945f != null) {
            this.f26945f.a((String) null, (String) null, (String) null, d.b().a(0, 287, this.f26946g, false, -1));
        }
    }

    public void setIVRewardEnable(int i7, double d9) {
        this.f26950m = i7;
        this.f26951n = (int) (d9 * 100.0d);
        this.f26952o = com.mbridge.msdk.foundation.same.a.f25460J;
        this.f26949l = true;
        b();
    }

    private void a() {
        a aVar;
        if (this.f26945f == null) {
            b(this.f26940a, this.f26946g);
        }
        if (this.j) {
            a aVar2 = this.f26945f;
            if (aVar2 != null) {
                aVar2.a(new com.mbridge.msdk.newinterstitial.listener.a(this.f26947h, this.f26946g, false));
            }
            this.j = false;
        }
        if (this.k) {
            a aVar3 = this.f26945f;
            if (aVar3 != null) {
                aVar3.a(this.f26941b, this.f26942c, this.f26943d, this.f26944e);
            }
            this.k = false;
        }
        if (!this.f26949l || (aVar = this.f26945f) == null) {
            return;
        }
        aVar.a(this.f26950m, this.f26952o, this.f26951n);
        this.f26949l = false;
    }

    private void b() {
        a aVar = this.f26945f;
        if (aVar != null) {
            aVar.a(this.f26950m, this.f26952o, this.f26951n);
        }
    }

    public MBNewInterstitialHandler(String str, String str2) {
        a(str, str2);
    }
}
