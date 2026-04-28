package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.video.module.MBridgeVideoView;

/* JADX INFO: loaded from: classes3.dex */
public class q extends r {
    public q(MBridgeVideoView mBridgeVideoView) {
        this.f30319a = mBridgeVideoView;
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void alertWebViewShowed() {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.alertWebViewShowed();
        } else {
            super.alertWebViewShowed();
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void closeVideoOperate(int i7, int i9) {
        super.closeVideoOperate(i7, i9);
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.closeVideoOperate(i7, i9);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void dismissAllAlert() {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.dismissAllAlert();
        } else {
            super.dismissAllAlert();
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public int getBorderViewHeight() {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        return mBridgeVideoView != null ? mBridgeVideoView.getBorderViewHeight() : super.getBorderViewHeight();
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public int getBorderViewLeft() {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        return mBridgeVideoView != null ? mBridgeVideoView.getBorderViewLeft() : super.getBorderViewLeft();
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public int getBorderViewRadius() {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        return mBridgeVideoView != null ? mBridgeVideoView.getBorderViewRadius() : super.getBorderViewRadius();
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public int getBorderViewTop() {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        return mBridgeVideoView != null ? mBridgeVideoView.getBorderViewTop() : super.getBorderViewTop();
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public int getBorderViewWidth() {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        return mBridgeVideoView != null ? mBridgeVideoView.getBorderViewWidth() : super.getBorderViewWidth();
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public String getCurrentProgress() {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        return mBridgeVideoView != null ? mBridgeVideoView.getCurrentProgress() : super.getCurrentProgress();
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void hideAlertView(int i7) {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.hideAlertView(i7);
        } else {
            super.hideAlertView(i7);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public boolean isH5Canvas() {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        return mBridgeVideoView != null ? mBridgeVideoView.isH5Canvas() : super.isH5Canvas();
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void progressBarOperate(int i7) {
        super.progressBarOperate(i7);
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.progressBarOperate(i7);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void progressOperate(int i7, int i9) {
        super.progressOperate(i7, i9);
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.progressOperate(i7, i9);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void setCover(boolean z3) {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setCover(z3);
        } else {
            super.setCover(z3);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void setMiniEndCardState(boolean z3) {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setMiniEndCardState(z3);
        } else {
            super.setMiniEndCardState(z3);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void setScaleFitXY(int i7) {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setScaleFitXY(i7);
        } else {
            super.setScaleFitXY(i7);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void setVisible(int i7) {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setVisible(i7);
        } else {
            super.setVisible(i7);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void showAlertView() {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.showAlertView();
        } else {
            super.showAlertView();
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void showIVRewardAlertView(String str) {
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.showIVRewardAlertView(str);
        } else {
            super.showIVRewardAlertView(str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void showVideoLocation(int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        super.showVideoLocation(i7, i9, i10, i11, i12, i13, i14, i15, i16);
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.showVideoLocation(i7, i9, i10, i11, i12, i13, i14, i15, i16);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void soundOperate(int i7, int i9) {
        super.soundOperate(i7, i9);
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.soundOperate(i7, i9);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void videoOperate(int i7) {
        super.videoOperate(i7);
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.videoOperate(i7);
        }
    }

    @Override // com.mbridge.msdk.video.signal.impl.h, com.mbridge.msdk.video.signal.j
    public void soundOperate(int i7, int i9, String str) {
        super.soundOperate(i7, i9, str);
        MBridgeVideoView mBridgeVideoView = this.f30319a;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.soundOperate(i7, i9, str);
        }
    }
}
