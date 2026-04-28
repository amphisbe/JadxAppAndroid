package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean ZAy(long r10, boolean r12) {
        /*
            r9 = this;
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r9.ed
            com.bytedance.sdk.openadsdk.component.reward.view.cMH r0 = r0.Vgq
            if (r0 == 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.view.pc r0 = r0.ZAy()
            if (r0 == 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r9.ed
            com.bytedance.sdk.openadsdk.component.reward.view.cMH r0 = r0.Vgq
            com.bytedance.sdk.openadsdk.component.reward.view.pc r0 = r0.ZAy()
            com.bytedance.sdk.openadsdk.pc.qQ r0 = r0.getAdShowTime()
            goto L1e
        L19:
            com.bytedance.sdk.openadsdk.pc.qQ r0 = new com.bytedance.sdk.openadsdk.pc.qQ
            r0.<init>()
        L1e:
            com.bytedance.sdk.openadsdk.component.reward.ed.ed r1 = r9.JXf
            if (r1 == 0) goto L38
            boolean r2 = r1 instanceof com.bytedance.sdk.openadsdk.component.reward.ed.CjQ
            if (r2 == 0) goto L38
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r2 = r9.ed
            boolean r3 = r2.Dh
            if (r3 != 0) goto L38
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r2 = r2.hjQ
            com.bytedance.sdk.openadsdk.component.reward.ed.CjQ r1 = (com.bytedance.sdk.openadsdk.component.reward.ed.CjQ) r1
            android.widget.FrameLayout r1 = r1.lU()
            r2.ZAy(r1, r0)
            goto L45
        L38:
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r1 = r9.ed
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r2 = r1.hjQ
            com.bytedance.sdk.openadsdk.component.reward.view.cMH r1 = r1.Vgq
            android.widget.FrameLayout r1 = r1.ed()
            r2.ZAy(r1, r0)
        L45:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r9.ed
            com.bytedance.sdk.openadsdk.component.reward.view.cMH r0 = r0.Vgq
            if (r0 == 0) goto L80
            int r0 = r0.cMH()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "dynamic_show_type"
            r7.put(r1, r0)
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r9.ed
            com.bytedance.sdk.openadsdk.component.reward.view.cMH r0 = r0.Vgq
            r1 = 0
            org.json.JSONObject r0 = r0.ZAy(r1)
            if (r0 == 0) goto L80
            java.util.Iterator r1 = r0.keys()
        L6c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L80
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r0.get(r2)     // Catch: org.json.JSONException -> L6c
            r7.put(r2, r3)     // Catch: org.json.JSONException -> L6c
            goto L6c
        L80:
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r9.ed
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r0 = r0.hjQ
            com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity$1 r1 = new com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity$1
            r1.<init>()
            r0.ZAy(r1)
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy r0 = r9.ed
            com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ r3 = r0.hjQ
            com.bytedance.sdk.openadsdk.component.reward.ed.ed r8 = r9.JXf
            r4 = r10
            r6 = r12
            boolean r10 = r3.ZAy(r4, r6, r7, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.ZAy(long, boolean):boolean");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        zJF();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean ycf() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void ys() {
    }
}
