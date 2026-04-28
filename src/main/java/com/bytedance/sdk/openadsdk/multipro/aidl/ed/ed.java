package com.bytedance.sdk.openadsdk.multipro.aidl.ed;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.JXf.cMH;
import com.bytedance.sdk.openadsdk.core.JXf.qQ;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class ed extends IDislikeClosedListener.Stub {
    private final qQ.ZAy ZAy;
    private final String ed;

    public ed(String str, qQ.ZAy zAy) {
        this.ed = str;
        this.ZAy = zAy;
    }

    @Override // com.bytedance.sdk.openadsdk.IDislikeClosedListener
    public void onItemClickClosed() throws RemoteException {
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.ed.ed.1
            @Override // java.lang.Runnable
            public void run() {
                if (ed.this.ZAy != null) {
                    ed.this.ZAy.ZAy();
                    cMH.ZAy(6, ed.this.ed);
                }
            }
        });
    }
}
