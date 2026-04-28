package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.video.module.MBridgeContainerView;

/* JADX INFO: loaded from: classes3.dex */
public class m extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MBridgeContainerView f30315a;

    public m(MBridgeContainerView mBridgeContainerView) {
        this.f30315a = mBridgeContainerView;
    }

    @Override // com.mbridge.msdk.video.signal.impl.e, com.mbridge.msdk.video.signal.f
    public void configurationChanged(int i7, int i9, int i10) {
        super.configurationChanged(i7, i9, i10);
        try {
            MBridgeContainerView mBridgeContainerView = this.f30315a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.configurationChanged(i7, i9, i10);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.e, com.mbridge.msdk.video.signal.f
    public boolean endCardShowing() {
        try {
            MBridgeContainerView mBridgeContainerView = this.f30315a;
            if (mBridgeContainerView != null) {
                return mBridgeContainerView.endCardShowing();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return super.endCardShowing();
    }

    @Override // com.mbridge.msdk.video.signal.impl.e, com.mbridge.msdk.video.signal.f
    public void hideAlertWebview() {
        super.hideAlertWebview();
        MBridgeContainerView mBridgeContainerView = this.f30315a;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.hideAlertWebview();
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.e, com.mbridge.msdk.video.signal.f
    public void ivRewardAdsWithoutVideo(String str) {
        super.ivRewardAdsWithoutVideo(str);
        MBridgeContainerView mBridgeContainerView = this.f30315a;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.ivRewardAdsWithoutVideo(str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.e, com.mbridge.msdk.video.signal.f
    public boolean miniCardShowing() {
        try {
            MBridgeContainerView mBridgeContainerView = this.f30315a;
            if (mBridgeContainerView != null) {
                return mBridgeContainerView.miniCardShowing();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return super.miniCardShowing();
    }

    @Override // com.mbridge.msdk.video.signal.impl.e, com.mbridge.msdk.video.signal.f
    public void readyStatus(int i7) {
        try {
            MBridgeContainerView mBridgeContainerView = this.f30315a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.readyStatus(i7);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.readyStatus(i7);
    }

    @Override // com.mbridge.msdk.video.signal.impl.e, com.mbridge.msdk.video.signal.f
    public void resizeMiniCard(int i7, int i9, int i10) {
        super.resizeMiniCard(i7, i9, i10);
        try {
            MBridgeContainerView mBridgeContainerView = this.f30315a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.resizeMiniCard(i7, i9, i10);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.e, com.mbridge.msdk.video.signal.f
    public boolean showAlertWebView() {
        super.showAlertWebView();
        MBridgeContainerView mBridgeContainerView = this.f30315a;
        if (mBridgeContainerView != null) {
            return mBridgeContainerView.showAlertWebView();
        }
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.impl.e, com.mbridge.msdk.video.signal.f
    public void showEndcard(int i7) {
        super.showEndcard(i7);
        try {
            MBridgeContainerView mBridgeContainerView = this.f30315a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.showEndcard(i7);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.e, com.mbridge.msdk.video.signal.f
    public void showMiniCard(int i7, int i9, int i10, int i11, int i12) {
        super.showMiniCard(i7, i9, i10, i11, i12);
        try {
            MBridgeContainerView mBridgeContainerView = this.f30315a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.showMiniCard(i7, i9, i10, i11, i12);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.e, com.mbridge.msdk.video.signal.f
    public void showVideoClickView(int i7) {
        super.showVideoClickView(i7);
        MBridgeContainerView mBridgeContainerView = this.f30315a;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.showVideoClickView(i7);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.e, com.mbridge.msdk.video.signal.f
    public void showVideoEndCover() {
        super.showVideoEndCover();
        try {
            MBridgeContainerView mBridgeContainerView = this.f30315a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.showVideoEndCover();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
