package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.signal.factory.IJSFactory;

/* JADX INFO: loaded from: classes3.dex */
public class c extends d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IJSFactory f29909n;

    public c(IJSFactory iJSFactory, CampaignEx campaignEx, com.mbridge.msdk.videocommon.entity.c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i7, boolean z3) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i7, z3);
        this.f29909n = iJSFactory;
        if (iJSFactory == null) {
            this.f29918a = false;
        }
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.d, com.mbridge.msdk.video.module.listener.impl.k, com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
    public void a(int i7, Object obj) {
        if (this.f29918a) {
            if (i7 != 8) {
                if (i7 == 105) {
                    this.f29909n.getJSNotifyProxy().a(3, obj.toString());
                    i7 = -1;
                } else if (i7 == 107) {
                    this.f29909n.getJSContainerModule().showVideoClickView(-1);
                    this.f29909n.getJSVideoModule().setCover(false);
                    this.f29909n.getJSVideoModule().setMiniEndCardState(false);
                    this.f29909n.getJSVideoModule().videoOperate(1);
                } else if (i7 == 112) {
                    this.f29909n.getJSVideoModule().setCover(true);
                    this.f29909n.getJSVideoModule().setMiniEndCardState(true);
                    this.f29909n.getJSVideoModule().videoOperate(2);
                } else if (i7 == 115) {
                    com.mbridge.msdk.video.signal.j jSVideoModule = this.f29909n.getJSVideoModule();
                    this.f29909n.getJSContainerModule().resizeMiniCard(jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
                }
            } else if (this.f29909n.getJSContainerModule().showAlertWebView()) {
                this.f29909n.getJSVideoModule().alertWebViewShowed();
            } else {
                this.f29909n.getJSVideoModule().showAlertView();
            }
        }
        super.a(i7, obj);
    }
}
