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
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MBBidNewInterstitialHandler implements BaseExtraInterfaceForHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f26930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f26931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f26932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f26933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private NewInterstitialListener f26934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f26935i = 2;
    private boolean j = false;
    private boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26936l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f26937m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f26938n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f26939o;

    public MBBidNewInterstitialHandler(Context context, String str, String str2) {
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
        this.f26927a = str;
        this.f26933g = str2;
        a();
    }

    private void b(String str, String str2) {
        try {
            if (this.f26932f == null) {
                a aVar = new a();
                this.f26932f = aVar;
                aVar.d(true);
                this.f26932f.e(true);
                this.f26932f.c(str, str2);
            }
        } catch (Throwable th) {
            p0.b("MBBidNewInterstitialHandler", th.getMessage(), th);
        }
    }

    public void clearVideoCache() {
        try {
            a aVar = this.f26932f;
            if (aVar != null) {
                aVar.e();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        a aVar = this.f26932f;
        return aVar != null ? aVar.j() : "";
    }

    public String getRequestId() {
        a aVar = this.f26932f;
        return aVar != null ? aVar.m() : "";
    }

    public boolean isBidReady() {
        a();
        a aVar = this.f26932f;
        if (aVar != null) {
            return aVar.c(true);
        }
        return false;
    }

    public void loadFormSelfFilling() {
        a();
        if (this.f26932f != null) {
            this.f26932f.a(false, d.b().a(1, 287, this.f26933g, true, 1));
        }
    }

    public void loadFromBid(String str) {
        a();
        if (this.f26932f != null) {
            this.f26932f.a(true, str, d.b().a(1, 287, this.f26933g, true, 2));
        }
    }

    public void playVideoMute(int i7) {
        this.f26935i = i7;
        a aVar = this.f26932f;
        if (aVar != null) {
            aVar.a(i7);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.f26929c = str;
        this.f26928b = str2;
        this.f26930d = str3;
        this.f26931e = str4;
        this.k = true;
        MBridgeGlobalCommon.setAlertDialogText(this.f26933g, str, str2, str3, str4);
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        c.m().a(this.f26933g, jSONObject);
    }

    public void setIVRewardEnable(int i7, int i9) {
        this.f26937m = i7;
        this.f26938n = i9;
        this.f26939o = com.mbridge.msdk.foundation.same.a.f25461K;
        this.f26936l = true;
        b();
    }

    public void setInterstitialVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f26934h = newInterstitialListener;
        this.j = true;
        a aVar = this.f26932f;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f26932f.a(new com.mbridge.msdk.newinterstitial.listener.a(newInterstitialListener, this.f26933g, true));
        this.j = false;
    }

    @Deprecated
    public void setRewardVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f26934h = newInterstitialListener;
        this.j = true;
        a aVar = this.f26932f;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f26932f.a(new com.mbridge.msdk.newinterstitial.listener.a(newInterstitialListener, this.f26933g, true));
        this.j = false;
    }

    public void showFromBid() {
        a();
        if (this.f26932f != null) {
            this.f26932f.a((String) null, (String) null, (String) null, d.b().a(1, 287, this.f26933g, false, -1));
        }
    }

    public void setIVRewardEnable(int i7, double d9) {
        this.f26937m = i7;
        this.f26938n = (int) (d9 * 100.0d);
        this.f26939o = com.mbridge.msdk.foundation.same.a.f25460J;
        this.f26936l = true;
        b();
    }

    private void a() {
        a aVar;
        if (this.f26932f == null) {
            b(this.f26927a, this.f26933g);
        }
        if (this.j) {
            a aVar2 = this.f26932f;
            if (aVar2 != null) {
                aVar2.a(new com.mbridge.msdk.newinterstitial.listener.a(this.f26934h, this.f26933g, true));
            }
            this.j = false;
        }
        if (this.k) {
            a aVar3 = this.f26932f;
            if (aVar3 != null) {
                aVar3.a(this.f26929c, this.f26928b, this.f26930d, this.f26931e);
            }
            this.k = false;
        }
        if (!this.f26936l || (aVar = this.f26932f) == null) {
            return;
        }
        aVar.a(this.f26937m, this.f26939o, this.f26938n);
        this.f26936l = false;
    }

    private void b() {
        a aVar = this.f26932f;
        if (aVar != null) {
            aVar.a(this.f26937m, this.f26939o, this.f26938n);
        }
    }

    public MBBidNewInterstitialHandler(String str, String str2) {
        a(str, str2);
    }
}
