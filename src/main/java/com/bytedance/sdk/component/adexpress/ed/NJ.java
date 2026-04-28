package com.bytedance.sdk.component.adexpress.ed;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.ed.cMH;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class NJ implements cMH {
    private AtomicBoolean HFI = new AtomicBoolean(false);
    private CjQ JXf;
    private Context ZAy;
    private com.bytedance.sdk.component.adexpress.ys.ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private TH f18224pc;
    private ScheduledFuture<?> ys;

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
                NJ.this.ed.ZAy(true);
                NJ.this.ZAy(this.ZAy, 107, null);
            }
        }
    }

    public NJ(Context context, TH th, com.bytedance.sdk.component.adexpress.ys.ZAy zAy, CjQ cjQ) {
        this.ZAy = context;
        this.f18224pc = th;
        this.JXf = cjQ;
        this.ed = zAy;
        zAy.ZAy(this.JXf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf() {
        try {
            ScheduledFuture<?> scheduledFuture = this.ys;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.ys.cancel(false);
            this.ys = null;
        } catch (Throwable unused) {
        }
    }

    public com.bytedance.sdk.component.adexpress.ys.ZAy ed() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH
    public boolean ZAy(final cMH.ZAy zAy) {
        int iHFI = this.f18224pc.HFI();
        if (iHFI < 0) {
            ZAy(zAy, 107, "time is ".concat(String.valueOf(iHFI)));
        } else {
            this.ys = com.bytedance.sdk.component.adexpress.pc.pc.ZAy(new ZAy(1, zAy), iHFI, TimeUnit.MILLISECONDS);
            this.ed.ZAy(new qQ() { // from class: com.bytedance.sdk.component.adexpress.ed.NJ.1
                @Override // com.bytedance.sdk.component.adexpress.ed.qQ
                public void ZAy(View view, bzE bze) {
                    GEA geaEd;
                    NJ.this.JXf();
                    if (zAy.JXf() || (geaEd = zAy.ed()) == null) {
                        return;
                    }
                    geaEd.ZAy(NJ.this.ed, bze);
                    zAy.ZAy(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.ed.qQ
                public void ZAy(int i7, String str) {
                    NJ.this.ZAy(zAy, i7, str);
                }
            });
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.cMH
    public void ZAy() {
        this.ed.pc();
        JXf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(cMH.ZAy zAy, int i7, String str) {
        GEA geaEd;
        if (zAy.JXf() || this.HFI.get()) {
            return;
        }
        JXf();
        this.f18224pc.ys().ZAy(i7, str);
        if (zAy.ed(this)) {
            zAy.ZAy(this);
        } else {
            if (zAy.JXf() || (geaEd = zAy.ed()) == null) {
                return;
            }
            zAy.ZAy(true);
            geaEd.a_(i7);
        }
        this.HFI.getAndSet(true);
    }
}
