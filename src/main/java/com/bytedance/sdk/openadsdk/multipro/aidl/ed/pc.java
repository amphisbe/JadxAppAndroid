package com.bytedance.sdk.openadsdk.multipro.aidl.ed;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class pc extends IRewardAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.ZAy.ys.ZAy ZAy;

    public pc(com.bytedance.sdk.openadsdk.ZAy.ys.ZAy zAy) {
        this.ZAy = zAy;
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ed.pc.3
            @Override // java.lang.Runnable
            public void run() {
                if (pc.this.ZAy != null) {
                    pc.this.ZAy.ed();
                }
                pc.this.ZAy();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ed.pc.1
            @Override // java.lang.Runnable
            public void run() {
                if (pc.this.ZAy != null) {
                    pc.this.ZAy.ZAy();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ed.pc.2
            @Override // java.lang.Runnable
            public void run() {
                if (pc.this.ZAy != null) {
                    pc.this.ZAy.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onDestroy() throws RemoteException {
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onRewardVerify(final boolean z3, final int i7, final String str, final int i9, final String str2) throws RemoteException {
        if (this.ZAy == null) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ed.pc.4
            @Override // java.lang.Runnable
            public void run() {
                if (pc.this.ZAy != null) {
                    pc.this.ZAy.ZAy(z3, i7, str, i9, str2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy() {
        this.ZAy = null;
    }
}
