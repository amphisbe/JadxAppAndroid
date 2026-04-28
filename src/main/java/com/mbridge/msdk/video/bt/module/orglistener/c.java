package com.mbridge.msdk.video.bt.module.orglistener;

import com.mbridge.msdk.foundation.tools.p0;

/* JADX INFO: loaded from: classes3.dex */
public class c extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.video.bt.module.listener.b f29321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f29322d;

    public c(com.mbridge.msdk.video.bt.module.listener.b bVar, String str) {
        this.f29321c = bVar;
        this.f29322d = str;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f29321c != null) {
            p0.a("H5ShowRewardListener", "onAdShow");
            this.f29321c.a(this.f29322d);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void b(String str, String str2) {
        if (this.f29321c != null) {
            p0.a("H5ShowRewardListener", "onVideoComplete");
            this.f29321c.a(this.f29322d, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, boolean z3, com.mbridge.msdk.videocommon.entity.c cVar2) {
        if (this.f29321c != null) {
            p0.a("H5ShowRewardListener", "onAdClose");
            this.f29321c.a(this.f29322d, z3, cVar2);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str) {
        if (this.f29321c != null) {
            p0.a("H5ShowRewardListener", "onShowFail");
            this.f29321c.a(this.f29322d, str);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(boolean z3, String str, String str2) {
        if (this.f29321c != null) {
            p0.a("H5ShowRewardListener", "onVideoAdClicked");
            this.f29321c.b(this.f29322d, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(String str, String str2) {
        if (this.f29321c != null) {
            p0.a("H5ShowRewardListener", "onEndcardShow");
            this.f29321c.c(this.f29322d, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(int i7, String str, String str2) {
        if (this.f29321c != null) {
            p0.a("H5ShowRewardListener", "onAutoLoad");
            this.f29321c.a(this.f29322d, i7, str, str2);
        }
    }
}
