package com.mbridge.msdk.reward.controller;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.directory.e;
import com.mbridge.msdk.foundation.tools.n0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r0;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f27358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27359b;

    public c(Context context, String str) {
        this.f27358a = context;
        this.f27359b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListC;
        if (this.f27358a == null || TextUtils.isEmpty(this.f27359b)) {
            return;
        }
        try {
            com.mbridge.msdk.reward.report.a.a(this.f27358a, this.f27359b);
            n0.a();
            n0.a(e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_RES));
            n0.a(e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_HTML));
            com.mbridge.msdk.videocommon.setting.b.b().b(this.f27359b);
            if (r0.a().a("c_d_v_w_i", false) || TextUtils.isEmpty(this.f27359b) || (copyOnWriteArrayListC = com.mbridge.msdk.videocommon.cache.a.a().c(this.f27359b, 1)) == null || copyOnWriteArrayListC.size() <= 0) {
                return;
            }
            com.mbridge.msdk.videocommon.download.b.getInstance().createUnitCache(this.f27358a, this.f27359b, copyOnWriteArrayListC, 94, (com.mbridge.msdk.videocommon.listener.a) null);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardVideoControllerInitTask", "initRewardVideoController task ", e2);
            }
        }
    }
}
