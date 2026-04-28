package com.mbridge.msdk.video.bt.module.orglistener;

import com.applovin.impl.N;
import com.mbridge.msdk.foundation.tools.p0;

/* JADX INFO: loaded from: classes3.dex */
public class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f29319a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f29320b = null;

    public void a() {
        this.f29320b = Boolean.TRUE;
    }

    public void b() {
        this.f29319a = Boolean.TRUE;
    }

    public Boolean c() {
        return this.f29320b;
    }

    public Boolean d() {
        return this.f29319a;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        p0.a("ShowRewardListener", "onAdShow");
        this.f29319a = Boolean.TRUE;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void b(String str, String str2) {
        N.C("onVideoComplete: ", str2, "ShowRewardListener");
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, boolean z3, com.mbridge.msdk.videocommon.entity.c cVar2) {
        p0.a("ShowRewardListener", "onAdClose:isCompleteView:" + z3 + ",reward:" + cVar2);
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str) {
        N.C("onShowFail:", str, "ShowRewardListener");
        this.f29320b = Boolean.TRUE;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(boolean z3, String str, String str2) {
        N.C("onVideoAdClicked:", str2, "ShowRewardListener");
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(boolean z3, int i7) {
        p0.a("ShowRewardListener", "onAdCloseWithIVReward: " + z3 + "  " + i7);
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(String str, String str2) {
        N.C("onEndcardShow: ", str2, "ShowRewardListener");
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(int i7, String str, String str2) {
        N.C("onAutoLoad: ", str2, "ShowRewardListener");
    }
}
