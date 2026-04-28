package com.mbridge.msdk.video.signal.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.tools.p0;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class h implements com.mbridge.msdk.video.signal.j {
    @Override // com.mbridge.msdk.video.signal.j
    public void alertWebViewShowed() {
        p0.a("DefaultJSVideoModule", "alertWebViewShowed:");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void closeVideoOperate(int i7, int i9) {
        p0.a("DefaultJSVideoModule", "closeOperte:close=" + i7 + "closeViewVisible=" + i9);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void dismissAllAlert() {
        p0.a("DefaultJSVideoModule", "dismissAllAlert");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewHeight() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewLeft() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewRadius() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewTop() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewWidth() {
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public String getCurrentProgress() {
        p0.a("DefaultJSVideoModule", "getCurrentProgress");
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void hideAlertView(int i7) {
        p0.a("DefaultJSVideoModule", "hideAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public boolean isH5Canvas() {
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void notifyCloseBtn(int i7) {
        p0.a("DefaultJSVideoModule", "notifyCloseBtn:" + i7);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void progressBarOperate(int i7) {
        p0.a("DefaultJSVideoModule", "progressBarOperate:progressViewVisible=" + i7);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void progressOperate(int i7, int i9) {
        p0.a("DefaultJSVideoModule", "progressOperate:progress=" + i7 + "progressViewVisible=" + i9);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setCover(boolean z3) {
        p0.a("DefaultJSVideoModule", "setCover:" + z3);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setMiniEndCardState(boolean z3) {
        p0.a("DefaultJSVideoModule", "setMiniEndCardState");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setScaleFitXY(int i7) {
        p0.a("DefaultJSVideoModule", "setScaleFitXY:" + i7);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setVisible(int i7) {
        p0.a("DefaultJSVideoModule", "setVisible:" + i7);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showAlertView() {
        p0.a("DefaultJSVideoModule", "showAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showIVRewardAlertView(String str) {
        p0.a("DefaultJSVideoModule", "showAlertView:");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showVideoLocation(int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        StringBuilder sbS = AbstractC3879d.s("showVideoLocation:marginTop=", i7, ",marginLeft=", i9, ",width=");
        com.mbridge.msdk.video.bt.component.e.v(sbS, i10, ",height=", i11, ",radius=");
        com.mbridge.msdk.video.bt.component.e.v(sbS, i12, ",borderTop=", i13, ",borderTop=");
        com.mbridge.msdk.video.bt.component.e.v(sbS, i13, ",borderLeft=", i14, ",borderWidth=");
        sbS.append(i15);
        sbS.append(",borderHeight=");
        sbS.append(i16);
        p0.a("DefaultJSVideoModule", sbS.toString());
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void soundOperate(int i7, int i9) {
        p0.a("DefaultJSVideoModule", "soundOperate:mute=" + i7 + ",soundViewVisible=" + i9);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void videoOperate(int i7) {
        p0.a("DefaultJSVideoModule", "videoOperate:" + i7);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void soundOperate(int i7, int i9, String str) {
        StringBuilder sbS = AbstractC3879d.s("soundOperate:mute=", i7, ",soundViewVisible=", i9, ",pt=");
        sbS.append(str);
        p0.a("DefaultJSVideoModule", sbS.toString());
    }
}
