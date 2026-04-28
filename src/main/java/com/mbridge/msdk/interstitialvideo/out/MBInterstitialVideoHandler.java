package com.mbridge.msdk.interstitialvideo.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.reward.controller.a;
import com.mbridge.msdk.setting.h;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class MBInterstitialVideoHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f26158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f26160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f26161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f26162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f26163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterstitialVideoListener f26164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f26165i = 2;
    private boolean j = false;
    private boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26166l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f26167m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f26168n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f26169o;

    public MBInterstitialVideoHandler(Context context, String str, String str2) {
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
        this.f26159c = str2;
        this.f26157a = str;
        a();
    }

    private void b(String str, String str2) {
        try {
            if (this.f26158b == null) {
                a aVar = new a();
                this.f26158b = aVar;
                aVar.d(true);
                this.f26158b.c(str, str2);
                h.b().g(str2);
            }
        } catch (Throwable th) {
            p0.b("MBRewardVideoHandler", th.getMessage(), th);
        }
    }

    public void clearVideoCache() {
        try {
            a aVar = this.f26158b;
            if (aVar != null) {
                aVar.e();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        a aVar = this.f26158b;
        return aVar != null ? aVar.j() : "";
    }

    public String getRequestId() {
        a aVar = this.f26158b;
        return aVar != null ? aVar.m() : "";
    }

    public boolean isReady() {
        a();
        a aVar = this.f26158b;
        if (aVar != null) {
            return aVar.c(true);
        }
        return false;
    }

    public void load() {
        a();
        if (this.f26158b != null) {
            this.f26158b.a(true, d.b().a(0, 287, this.f26159c, true, 2));
        }
    }

    public void loadFormSelfFilling() {
        a();
        if (this.f26158b != null) {
            this.f26158b.a(false, d.b().a(0, 287, this.f26159c, true, 1));
        }
    }

    public void playVideoMute(int i7) {
        this.f26165i = i7;
        a aVar = this.f26158b;
        if (aVar != null) {
            aVar.a(i7);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.f26160d = str;
        this.f26161e = str2;
        this.f26162f = str3;
        this.f26163g = str4;
        this.k = true;
        MBridgeGlobalCommon.setAlertDialogText(this.f26159c, str, str2, str3, str4);
    }

    public void setIVRewardEnable(int i7, int i9) {
        this.f26167m = i7;
        this.f26168n = i9;
        this.f26169o = com.mbridge.msdk.foundation.same.a.f25461K;
        this.f26166l = true;
        b();
    }

    public void setInterstitialVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.f26164h = interstitialVideoListener;
        this.j = true;
        a aVar = this.f26158b;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f26158b.a(new com.mbridge.msdk.interstitialvideo.listener.a(interstitialVideoListener));
        this.j = false;
    }

    @Deprecated
    public void setRewardVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.f26164h = interstitialVideoListener;
        this.j = true;
        a aVar = this.f26158b;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f26158b.a(new com.mbridge.msdk.interstitialvideo.listener.a(interstitialVideoListener));
        this.j = false;
    }

    public void show() {
        a();
        if (this.f26158b != null) {
            this.f26158b.a((String) null, (String) null, (String) null, d.b().a(0, 287, this.f26159c, false, -1));
        }
    }

    public void setIVRewardEnable(int i7, double d9) {
        this.f26167m = i7;
        this.f26168n = (int) (d9 * 100.0d);
        this.f26169o = com.mbridge.msdk.foundation.same.a.f25460J;
        this.f26166l = true;
        b();
    }

    private void a() {
        a aVar;
        if (this.f26158b == null) {
            b(this.f26157a, this.f26159c);
        }
        if (this.j) {
            this.f26158b.a(new com.mbridge.msdk.interstitialvideo.listener.a(this.f26164h, this.f26159c, false));
            this.j = false;
        }
        if (this.k) {
            this.f26158b.a(this.f26160d, this.f26161e, this.f26162f, this.f26163g);
            this.k = false;
        }
        if (!this.f26166l || (aVar = this.f26158b) == null) {
            return;
        }
        aVar.a(this.f26167m, this.f26169o, this.f26168n);
        this.f26166l = false;
    }

    private void b() {
        a aVar = this.f26158b;
        if (aVar != null) {
            aVar.a(this.f26167m, this.f26169o, this.f26168n);
        }
    }

    public MBInterstitialVideoHandler(String str, String str2) {
        a(str, str2);
    }
}
