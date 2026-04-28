package com.ss.ttvideoengine;

import com.ss.ttvideoengine.utils.Error;

/* JADX INFO: loaded from: classes4.dex */
public interface SubInfoCallBack {
    void onSubInfoCallback(int i7, String str);

    void onSubLoadFinished(int i7);

    void onSubLoadFinished2(int i7, String str);

    void onSubPathInfo(String str, Error error);

    void onSubSwitchCompleted(int i7, int i9);
}
