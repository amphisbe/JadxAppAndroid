package com.mbridge.msdk.video.signal;

/* JADX INFO: loaded from: classes3.dex */
public interface j {
    void alertWebViewShowed();

    void closeVideoOperate(int i7, int i9);

    void dismissAllAlert();

    int getBorderViewHeight();

    int getBorderViewLeft();

    int getBorderViewRadius();

    int getBorderViewTop();

    int getBorderViewWidth();

    String getCurrentProgress();

    void hideAlertView(int i7);

    boolean isH5Canvas();

    void notifyCloseBtn(int i7);

    void progressBarOperate(int i7);

    void progressOperate(int i7, int i9);

    void setCover(boolean z3);

    void setMiniEndCardState(boolean z3);

    void setScaleFitXY(int i7);

    void setVisible(int i7);

    void showAlertView();

    void showIVRewardAlertView(String str);

    void showVideoLocation(int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16);

    void soundOperate(int i7, int i9);

    void soundOperate(int i7, int i9, String str);

    void videoOperate(int i7);
}
