package com.mbridge.msdk.scheme.applet;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.p0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AppletSchemeCallBack implements IAppletSchemeCallBack {
    private static final String TAG = "AppletSchemeCallBack";

    @Override // com.mbridge.msdk.scheme.applet.IAppletSchemeCallBack
    public void onAppletSchemeRequestFailed(int i7, String str, String str2) {
        try {
            onRequestFailed(i7, str, str2);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b(TAG, e2.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.scheme.applet.IAppletSchemeCallBack
    public void onAppletSchemeRequestStart() {
        try {
            onRequestStart();
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b(TAG, e2.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.scheme.applet.IAppletSchemeCallBack
    public void onAppletSchemeRequestSuccess(String str) {
        try {
            onRequestSuccess(str);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b(TAG, e2.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.scheme.applet.IAppletSchemeCallBack
    public void onNetworkError(int i7, String str, String str2) {
        try {
            onRequestFailed(i7, str, str2);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b(TAG, e2.getMessage());
            }
        }
    }

    public abstract void onRequestFailed(int i7, String str, String str2);

    public abstract void onRequestStart();

    public abstract void onRequestSuccess(String str);
}
