package com.mbridge.msdk.timer;

import com.applovin.impl.N;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: com.mbridge.msdk.timer.b$b, reason: collision with other inner class name */
    public static class C0283b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static b f28792a = new b();
    }

    public static b getInstance() {
        return C0283b.f28792a;
    }

    public void addInterstitialList(String str, String str2) {
        try {
            com.mbridge.msdk.timer.a.a().a(str, str2);
        } catch (Exception e2) {
            p0.b("TimerController", "addInterstitialList error:" + e2.getMessage());
        }
    }

    public void addRewardList(String str, String str2) {
        try {
            com.mbridge.msdk.timer.a.a().b(str, str2);
        } catch (Exception e2) {
            p0.b("TimerController", "addRewardList error:" + e2.getMessage());
        }
    }

    public void start() {
        g gVarH = N.h(h.b());
        if (gVarH == null) {
            gVarH = h.b().a();
        }
        if (gVarH.h() > 0) {
            com.mbridge.msdk.timer.a.a().b(r0 * 1000);
        }
    }

    private b() {
    }
}
