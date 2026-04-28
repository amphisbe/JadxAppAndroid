package com.bytedance.sdk.openadsdk.pc.ZAy;

import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.zJF;

/* JADX INFO: loaded from: classes2.dex */
class QgL implements com.bytedance.sdk.openadsdk.GEA.JXf.ed {
    public static final QgL ZAy = new QgL();

    private QgL() {
    }

    @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ed
    public void ZAy(com.bytedance.sdk.openadsdk.GEA.ed edVar) {
        ZAy(edVar, false);
    }

    @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ed
    public void ZAy(final com.bytedance.sdk.openadsdk.GEA.ed edVar, final boolean z3) {
        ZAy(new com.bytedance.sdk.component.CjQ.CjQ("uploadLogEvent") { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.QgL.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.sdk.openadsdk.GEA.ZAy.JXf logStats = edVar.getLogStats();
                    if (logStats == null) {
                        return;
                    }
                    com.bytedance.sdk.component.HFI.ZAy.pc.ZAy.ZAy zAy = new com.bytedance.sdk.component.HFI.ZAy.pc.ZAy.ZAy(zJF.ZAy(), logStats.ZAy());
                    zAy.JXf((byte) 0);
                    zAy.ed(z3 ? (byte) 2 : (byte) 3);
                    zAy.ZAy((byte) 1);
                    if (com.bytedance.sdk.component.HFI.ZAy.ed.ed()) {
                        pc.ZAy(uLe.ZAy(), com.bytedance.sdk.openadsdk.multipro.ed.JXf());
                    }
                    com.bytedance.sdk.component.HFI.ZAy.ed.ZAy(zAy);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void ZAy(com.bytedance.sdk.component.CjQ.CjQ cjQ) {
        if (cjQ == null) {
            return;
        }
        if (!Dvk.qQ()) {
            Dvk.ed(cjQ, 5);
        } else {
            cjQ.run();
        }
    }
}
