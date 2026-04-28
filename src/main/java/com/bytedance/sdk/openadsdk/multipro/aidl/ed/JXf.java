package com.bytedance.sdk.openadsdk.multipro.aidl.ed;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends IFullScreenVideoAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.ZAy.JXf.ed ZAy;

    public JXf(com.bytedance.sdk.openadsdk.ZAy.JXf.ed edVar) {
        this.ZAy = edVar;
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ed.JXf.3
            @Override // java.lang.Runnable
            public void run() {
                if (JXf.this.ZAy != null) {
                    JXf.this.ZAy.ed();
                }
                JXf.this.ZAy();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ed.JXf.1
            @Override // java.lang.Runnable
            public void run() {
                if (JXf.this.ZAy != null) {
                    JXf.this.ZAy.ZAy();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ed.JXf.2
            @Override // java.lang.Runnable
            public void run() {
                if (JXf.this.ZAy != null) {
                    JXf.this.ZAy.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onDestroy() throws RemoteException {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy() {
        this.ZAy = null;
    }
}
