package com.bytedance.sdk.openadsdk.ycf.ed;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.ycf.ed.ys;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ed {
    private final Integer CjQ;
    private final ys.ZAy HFI;
    private volatile boolean JEb = false;
    protected final AtomicBoolean JXf;
    protected WeakReference<View> ZAy;
    protected hjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final AtomicLong f18696pc;
    private final int qQ;
    private final AtomicBoolean ys;

    public ed(Integer num, View view, hjQ hjq, int i7, ys.ZAy zAy) {
        this.CjQ = num;
        this.qQ = i7;
        this.ed = hjq;
        this.HFI = zAy;
        ZAy(view);
        this.JXf = new AtomicBoolean(false);
        this.f18696pc = new AtomicLong(-1L);
        this.ys = new AtomicBoolean(false);
    }

    public static ed ZAy(boolean z3, Integer num, View view, hjQ hjq, ys.ZAy zAy) {
        return z3 ? new CjQ(num, view, hjq, zAy) : new JXf(num, view, hjq, zAy);
    }

    public void CjQ() {
        this.f18696pc.set(-1L);
    }

    public abstract int HFI();

    public boolean JEb() {
        return this.ys.get();
    }

    public abstract boolean JXf();

    public boolean QgL() {
        return this.JXf.get();
    }

    public void TH() {
        this.JXf.set(false);
        CjQ();
    }

    public void cMH() {
        this.JEb = true;
        qQ.ed(this);
    }

    public int ed() {
        if (JEb()) {
            return 1;
        }
        WeakReference<View> weakReference = this.ZAy;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null || this.JEb) {
            return 3;
        }
        if (par().equals(view.getTag(33554433))) {
            return (par().equals(view.getTag(33554433)) && JXf()) ? 1 : 2;
        }
        cMH();
        ys.ed(par());
        return 3;
    }

    public abstract void ed(int i7);

    public Integer par() {
        return this.CjQ;
    }

    public void pc() {
        if (this.ys.compareAndSet(false, true)) {
            pc.ZAy(this.ed, ys(), this.HFI);
        }
    }

    public void qQ() {
        if (JEb()) {
            return;
        }
        if (!this.JXf.get()) {
            CjQ();
        } else if (!this.f18696pc.compareAndSet(-1L, System.currentTimeMillis()) && System.currentTimeMillis() - this.f18696pc.get() >= this.qQ) {
            pc();
        }
    }

    public ZAy ys() {
        WeakReference<View> weakReference = this.ZAy;
        if (weakReference == null) {
            return new ZAy(-1, -1, -1.0f);
        }
        View view = weakReference.get();
        return view == null ? new ZAy(0, 0, 0.0f) : new ZAy(view.getWidth(), view.getHeight(), view.getAlpha());
    }

    public void ZAy() {
        if (this.JXf.compareAndSet(false, true)) {
            qQ.ZAy(this);
        }
    }

    public void ZAy(int i7) {
        if (i7 == 4) {
            ZAy();
            return;
        }
        if (i7 == 8) {
            TH();
        } else if (i7 == 9) {
            pc();
        } else {
            ed(i7);
        }
    }

    public void ZAy(View view) {
        if (view != null) {
            view.setTag(33554433, par());
        }
        this.ZAy = new WeakReference<>(view);
    }
}
