package com.bytedance.sdk.openadsdk.multipro.aidl.ed;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends IAppOpenAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.ZAy.pc.ed ZAy;

    public ZAy(com.bytedance.sdk.openadsdk.ZAy.pc.ed edVar) {
        this.ZAy = edVar;
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdClicked() throws RemoteException {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ed.ZAy.2
            @Override // java.lang.Runnable
            public void run() {
                if (ZAy.this.ZAy != null) {
                    ZAy.this.ZAy.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ed.ZAy.1
            @Override // java.lang.Runnable
            public void run() {
                if (ZAy.this.ZAy != null) {
                    ZAy.this.ZAy.ZAy();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdSkip() throws RemoteException {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ed.ZAy.3
            @Override // java.lang.Runnable
            public void run() {
                if (ZAy.this.ZAy != null) {
                    ZAy.this.ZAy.ed();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdTimeOver() throws RemoteException {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ed.ZAy.4
            @Override // java.lang.Runnable
            public void run() {
                if (ZAy.this.ZAy != null) {
                    ZAy.this.ZAy.JXf();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onDestroy() throws RemoteException {
        ZAy();
    }

    private void ZAy() {
        this.ZAy = null;
    }
}
