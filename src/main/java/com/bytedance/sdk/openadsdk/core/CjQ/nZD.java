package com.bytedance.sdk.openadsdk.core.CjQ;

import android.view.View;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class nZD extends com.bytedance.sdk.component.adexpress.ed.ZAy<ZAy> {
    private final com.bytedance.sdk.component.adexpress.ed.TH HFI;
    private final View JXf;
    AtomicBoolean ZAy = new AtomicBoolean(false);
    private ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.ed.JXf f18473pc;
    private com.bytedance.sdk.component.adexpress.ed.qQ ys;

    public nZD(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.component.adexpress.ed.TH th) {
        this.JXf = view;
        this.HFI = th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed() {
        if (this.ZAy.get()) {
            return;
        }
        com.bytedance.sdk.component.adexpress.ed.JXf jXf = this.f18473pc;
        if (jXf == null || !jXf.ZAy((VN) this.JXf, 0)) {
            this.ys.ZAy(107, "backup false");
            return;
        }
        this.HFI.ys().qQ();
        ZAy zAy = (ZAy) this.JXf.findViewWithTag("tt_express_backup_fl_tag_26");
        this.ed = zAy;
        if (zAy == null) {
            this.ys.ZAy(107, "backupview is null");
            return;
        }
        com.bytedance.sdk.component.adexpress.ed.bzE bze = new com.bytedance.sdk.component.adexpress.ed.bzE();
        ZAy zAy2 = this.ed;
        float realWidth = zAy2 == null ? 0.0f : zAy2.getRealWidth();
        ZAy zAy3 = this.ed;
        float realHeight = zAy3 != null ? zAy3.getRealHeight() : 0.0f;
        bze.ZAy(true);
        bze.ZAy(realWidth);
        bze.ed(realHeight);
        this.ys.ZAy(this.ed, bze);
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.pc
    public void ZAy(com.bytedance.sdk.component.adexpress.ed.qQ qQVar) {
        this.ys = qQVar;
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.nZD.1
            @Override // java.lang.Runnable
            public void run() {
                nZD.this.ed();
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.pc
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public ZAy ys() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.ZAy
    public void ZAy(com.bytedance.sdk.component.adexpress.ed.JXf jXf) {
        this.f18473pc = jXf;
    }
}
