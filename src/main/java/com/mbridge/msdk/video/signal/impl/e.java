package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.foundation.tools.p0;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class e implements com.mbridge.msdk.video.signal.f, com.mbridge.msdk.video.signal.h {
    @Override // com.mbridge.msdk.video.signal.f
    public void configurationChanged(int i7, int i9, int i10) {
    }

    @Override // com.mbridge.msdk.video.signal.f
    public boolean endCardShowing() {
        p0.a("DefaultJSContainerModule", "endCardShowing");
        return true;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void hideAlertWebview() {
        p0.a("DefaultJSContainerModule", "hideAlertWebview ,msg=");
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void ivRewardAdsWithoutVideo(String str) {
        p0.a("DefaultJSContainerModule", "ivRewardAdsWithoutVideo,params=");
    }

    @Override // com.mbridge.msdk.video.signal.f
    public boolean miniCardShowing() {
        p0.a("DefaultJSContainerModule", "miniCardShowing");
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void readyStatus(int i7) {
        p0.a("DefaultJSContainerModule", "readyStatus:isReady=" + i7);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void resizeMiniCard(int i7, int i9, int i10) {
        StringBuilder sbS = AbstractC3879d.s("showMiniCard width = ", i7, " height = ", i9, " radius = ");
        sbS.append(i10);
        p0.a("DefaultJSContainerModule", sbS.toString());
    }

    @Override // com.mbridge.msdk.video.signal.f
    public boolean showAlertWebView() {
        p0.a("DefaultJSContainerModule", "showAlertWebView ,msg=");
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showEndcard(int i7) {
        p0.a("DefaultJSContainerModule", "showEndcard,type=" + i7);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showMiniCard(int i7, int i9, int i10, int i11, int i12) {
        StringBuilder sbS = AbstractC3879d.s("showMiniCard top = ", i7, " left = ", i9, " width = ");
        com.mbridge.msdk.video.bt.component.e.v(sbS, i10, " height = ", i11, " radius = ");
        sbS.append(i12);
        p0.a("DefaultJSContainerModule", sbS.toString());
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showVideoClickView(int i7) {
        p0.a("DefaultJSContainerModule", "showVideoClickView:" + i7);
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showVideoEndCover() {
        p0.a("DefaultJSContainerModule", "showVideoEndCover");
    }
}
