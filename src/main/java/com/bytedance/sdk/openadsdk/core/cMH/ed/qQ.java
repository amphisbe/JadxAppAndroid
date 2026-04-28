package com.bytedance.sdk.openadsdk.core.cMH.ed;

import android.content.Context;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.uLe;
import com.bytedance.sdk.component.adexpress.ed.CjQ;
import com.bytedance.sdk.component.adexpress.ed.TH;
import com.bytedance.sdk.component.adexpress.ed.bzE;
import com.bytedance.sdk.component.adexpress.ed.cMH;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.CjQ.GEA;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class qQ implements cMH {
    private GEA HFI;
    private TH JXf;
    private Context ZAy;
    private com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ScheduledFuture<?> f18521pc;
    private AtomicBoolean ys = new AtomicBoolean(false);

    public class ZAy implements Runnable {
        private int JXf;
        cMH.ZAy ZAy;

        public ZAy(int i7, cMH.ZAy zAy) {
            this.JXf = i7;
            this.ZAy = zAy;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.JXf == 1) {
                qQ.this.ed.ZAy(true);
                qQ.this.ZAy(this.ZAy, 137, "real time out" + qQ.this.JXf.HFI());
            }
        }
    }

    public qQ(Context context, com.bytedance.sdk.openadsdk.core.cMH.HFI.JXf jXf, CjQ cjQ, TH th) {
        this.ZAy = context;
        this.ed = jXf;
        this.JXf = th;
        this.ed.ZAy(cjQ);
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH
    public void ZAy() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed() {
        try {
            ScheduledFuture<?> scheduledFuture = this.f18521pc;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.f18521pc.cancel(false);
            this.f18521pc = null;
        } catch (Throwable th) {
            VN.JXf("RenderInterceptor", "remove ugen time out task fail", th.getMessage());
        }
    }

    public void ZAy(GEA gea) {
        this.HFI = gea;
        this.ed.ZAy(gea);
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH
    public boolean ZAy(final cMH.ZAy zAy) {
        int iHFI = this.JXf.HFI();
        if (iHFI < 0) {
            ZAy(zAy, 137, "time is ".concat(String.valueOf(iHFI)));
        } else {
            this.f18521pc = Dvk.ZAy().schedule(new ZAy(1, zAy), iHFI, TimeUnit.MILLISECONDS);
            this.ed.ZAy(new com.bytedance.sdk.component.adexpress.ed.qQ() { // from class: com.bytedance.sdk.openadsdk.core.cMH.ed.qQ.1
                @Override // com.bytedance.sdk.component.adexpress.ed.qQ
                public void ZAy(View view, bzE bze) {
                    qQ.this.ed();
                    if (zAy.JXf()) {
                        return;
                    }
                    uLe ule = new uLe();
                    ule.ZAy(0);
                    ((com.bytedance.sdk.openadsdk.core.cMH.HFI.ZAy) qQ.this.JXf).ms().ZAy(ule);
                    qQ.this.JXf.ys().cMH();
                    com.bytedance.sdk.component.adexpress.ed.GEA geaEd = zAy.ed();
                    if (geaEd == null) {
                        return;
                    }
                    geaEd.ZAy(qQ.this.ed, bze);
                    zAy.ZAy(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.ed.qQ
                public void ZAy(int i7, String str) {
                    qQ.this.ZAy(zAy, i7, str);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(cMH.ZAy zAy, int i7, String str) {
        com.bytedance.sdk.component.adexpress.ed.GEA geaEd;
        if (zAy.JXf() || this.ys.get()) {
            return;
        }
        ed();
        uLe ule = new uLe();
        ule.ZAy(i7);
        ule.ZAy(str);
        ((com.bytedance.sdk.openadsdk.core.cMH.HFI.ZAy) this.JXf).ms().ZAy(ule);
        if (zAy.ed(this)) {
            zAy.ZAy(this);
        } else {
            if (zAy.JXf() || (geaEd = zAy.ed()) == null) {
                return;
            }
            zAy.ZAy(true);
            geaEd.a_(i7);
        }
        this.ys.getAndSet(true);
    }
}
