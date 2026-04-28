package com.bytedance.sdk.openadsdk.core.CjQ;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends com.bytedance.sdk.component.adexpress.dynamic.ZAy.ZAy {
    private final com.bytedance.sdk.component.CjQ.CjQ JXf;
    private final com.bytedance.sdk.component.adexpress.ed.TH ZAy;
    private com.bytedance.sdk.component.adexpress.ed.qQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Runnable f18461pc;

    public HFI(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z3, com.bytedance.sdk.component.adexpress.dynamic.ys.CjQ cjQ, com.bytedance.sdk.component.adexpress.ed.TH th, com.bytedance.sdk.component.adexpress.dynamic.HFI.ZAy zAy) {
        super(context, themeStatusBroadcastReceiver, z3, cjQ, th, zAy);
        this.JXf = new com.bytedance.sdk.component.CjQ.CjQ("dynamic_render_template") { // from class: com.bytedance.sdk.openadsdk.core.CjQ.HFI.1
            @Override // java.lang.Runnable
            public void run() {
                HFI.this.ZAy.JXf();
                com.bytedance.sdk.openadsdk.core.bzE.JXf().post(HFI.this.f18461pc);
            }
        };
        this.f18461pc = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.HFI.2
            @Override // java.lang.Runnable
            public void run() {
                if (HFI.this.ed != null) {
                    HFI hfi = HFI.this;
                    HFI.super.ZAy(hfi.ed);
                }
            }
        };
        this.ZAy = th;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ZAy.ZAy
    public void ed() {
        super.ed();
        com.bytedance.sdk.openadsdk.core.bzE.JXf().removeCallbacks(this.f18461pc);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ZAy.ZAy, com.bytedance.sdk.component.adexpress.ed.pc
    public void ZAy(com.bytedance.sdk.component.adexpress.ed.qQ qQVar) {
        this.ed = qQVar;
        Dvk.ed(this.JXf);
    }
}
