package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;

/* JADX INFO: loaded from: classes3.dex */
public class b extends d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MBridgeVideoView f29907n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MBridgeContainerView f29908o;

    public b(MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, com.mbridge.msdk.videocommon.entity.c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i7, boolean z3) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i7, z3);
        this.f29907n = mBridgeVideoView;
        this.f29908o = mBridgeContainerView;
        if (mBridgeVideoView == null || mBridgeContainerView == null) {
            this.f29918a = false;
        }
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.d, com.mbridge.msdk.video.module.listener.impl.k, com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
    public void a(int i7, Object obj) {
        if (this.f29918a) {
            if (i7 == 8) {
                MBridgeContainerView mBridgeContainerView = this.f29908o;
                if (mBridgeContainerView == null) {
                    MBridgeVideoView mBridgeVideoView = this.f29907n;
                    if (mBridgeVideoView != null) {
                        mBridgeVideoView.showAlertView();
                    }
                } else if (mBridgeContainerView.showAlertWebView()) {
                    MBridgeVideoView mBridgeVideoView2 = this.f29907n;
                    if (mBridgeVideoView2 != null) {
                        mBridgeVideoView2.alertWebViewShowed();
                    }
                } else {
                    MBridgeVideoView mBridgeVideoView3 = this.f29907n;
                    if (mBridgeVideoView3 != null) {
                        mBridgeVideoView3.showAlertView();
                    }
                }
            } else if (i7 == 107) {
                this.f29908o.showVideoClickView(-1);
                this.f29907n.setCover(false);
                this.f29907n.setMiniEndCardState(false);
                this.f29907n.videoOperate(1);
            } else if (i7 == 112) {
                this.f29907n.setCover(true);
                this.f29907n.setMiniEndCardState(true);
                this.f29907n.videoOperate(2);
            } else if (i7 == 115) {
                this.f29908o.resizeMiniCard(this.f29907n.getBorderViewWidth(), this.f29907n.getBorderViewHeight(), this.f29907n.getBorderViewRadius());
            }
        }
        super.a(i7, obj);
    }
}
