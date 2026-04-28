package com.bytedance.sdk.component.adexpress.ZAy.ed;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy;
import com.bytedance.sdk.component.utils.nZD;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class ys extends JXf {
    private static File ZAy;
    private static volatile ys ed;
    private AtomicBoolean JXf = new AtomicBoolean(true);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private AtomicBoolean f18187pc = new AtomicBoolean(false);
    private boolean ys = false;
    private AtomicBoolean HFI = new AtomicBoolean(false);
    private AtomicInteger qQ = new AtomicInteger(0);
    private AtomicLong CjQ = new AtomicLong();

    private ys() {
        cMH();
    }

    public static File CjQ() {
        if (ZAy == null) {
            try {
                File file = new File(new File(pc.ZAy(), "tt_tmpl_pkg"), "template");
                file.mkdirs();
                ZAy = file;
            } catch (Throwable unused) {
            }
        }
        return ZAy;
    }

    private void cMH() {
        com.bytedance.sdk.component.adexpress.pc.pc.ed(new com.bytedance.sdk.component.CjQ.CjQ("init") { // from class: com.bytedance.sdk.component.adexpress.ZAy.ed.ys.1
            @Override // java.lang.Runnable
            public void run() {
                CjQ.ZAy();
                ys.this.JXf.set(false);
                ys.this.pc();
                ys.this.qQ();
                if (com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf() == null || !nZD.ZAy(com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().ed()) || com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf() == null) {
                    return;
                }
                com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().pc();
            }
        }, 10);
    }

    public static ys ed() {
        if (ed == null) {
            synchronized (ys.class) {
                try {
                    if (ed == null) {
                        ed = new ys();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ed;
    }

    private void par() {
        if (this.qQ.getAndSet(0) <= 0 || System.currentTimeMillis() - this.CjQ.get() <= TTAdConstant.AD_MAX_EVENT_TIME) {
            return;
        }
        qQ();
    }

    public com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy HFI() {
        return CjQ.ed();
    }

    public void JEb() {
        this.HFI.set(true);
        this.ys = false;
        this.f18187pc.set(false);
    }

    public void JXf() {
        cMH();
    }

    public void pc() {
        com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAyEd = CjQ.ed();
        if (zAyEd == null || !zAyEd.CjQ()) {
            return;
        }
        boolean zZAy = ZAy(zAyEd);
        if (!zZAy) {
            CjQ.pc();
        }
        this.ys = zZAy;
    }

    public void qQ() {
        ZAy(false);
    }

    public boolean ys() {
        return this.ys;
    }

    public boolean ZAy(com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy) {
        if (zAy == null) {
            return false;
        }
        return ZAy(zAy.ZAy()) || ZAy(zAy.ys()) || ZAy(zAy.HFI());
    }

    @Override // com.bytedance.sdk.component.adexpress.ZAy.ed.JXf
    public File ZAy() {
        return CjQ();
    }

    public void ZAy(boolean z3) {
        List<ZAy.C0082ZAy> listZAy;
        boolean z7;
        if (this.JXf.get()) {
            return;
        }
        try {
            if (this.f18187pc.get()) {
                if (z3) {
                    this.qQ.getAndIncrement();
                    return;
                }
                return;
            }
            boolean z10 = true;
            this.f18187pc.set(true);
            com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAyYs = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().ys();
            com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAyEd = CjQ.ed();
            if (zAyYs != null && zAyYs.CjQ()) {
                if (!CjQ.ed(zAyYs)) {
                    this.f18187pc.set(false);
                    this.CjQ.set(System.currentTimeMillis());
                    return;
                }
                if (com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf() != null) {
                    com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().JXf().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.ZAy.ed.ys.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.component.adexpress.ys.ys.ZAy().ed();
                        }
                    });
                }
                CjQ.ZAy(zAyYs);
                boolean zZAy = (zAyYs.ys() == null || TextUtils.isEmpty(zAyYs.ys().ZAy())) ? false : ZAy(zAyYs.ys().ZAy());
                if (zAyYs.ZAy().size() != 0) {
                    listZAy = ZAy(zAyYs, zAyEd);
                    z7 = listZAy != null;
                } else {
                    listZAy = null;
                    z7 = zZAy;
                }
                if (!zZAy) {
                    List<ZAy.C0082ZAy> listEd = ed(zAyYs, zAyEd);
                    if (listZAy == null || listEd == null) {
                        listZAy = listEd;
                    } else {
                        listZAy.addAll(listEd);
                    }
                    if (listEd == null) {
                        z10 = false;
                    }
                    if (listEd == null) {
                        this.f18187pc.set(false);
                    }
                    z7 = z10;
                }
                if (z7 && ZAy(zAyYs)) {
                    CjQ.ZAy(zAyYs);
                    CjQ.JXf();
                    ed(listZAy);
                }
                pc();
                this.f18187pc.set(false);
                this.CjQ.set(System.currentTimeMillis());
                par();
                return;
            }
            this.f18187pc.set(false);
            ZAy(109);
        } catch (Throwable unused) {
        }
    }

    public void ed(boolean z3) {
        this.HFI.set(z3);
    }
}
