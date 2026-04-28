package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class JEb implements bzE, Runnable {
    private boolean CjQ;
    private boolean HFI;
    private final AtomicBoolean JEb = new AtomicBoolean(false);
    private final Handler JXf = new Handler(Looper.getMainLooper());
    private View ZAy = pc();
    private final Activity ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private long f18683pc;
    private final ZAy qQ;
    private long ys;

    public interface ZAy {
        View ZAy();

        void ed();
    }

    private JEb(Activity activity, int i7, ZAy zAy) {
        this.qQ = zAy;
        this.ed = activity;
        this.f18683pc = i7;
    }

    private void HFI() {
        Activity activity;
        View childAt;
        if (this.HFI || (activity = this.ed) == null || activity.isFinishing() || this.ed.isDestroyed()) {
            return;
        }
        if (this.ZAy == null) {
            this.ZAy = pc();
        }
        View view = this.ZAy;
        if (view != null) {
            if (ed(view)) {
                ZAy(this.ZAy);
                View view2 = this.ZAy;
                if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0 && (childAt = ((ViewGroup) this.ZAy).getChildAt(0)) != null && ed(childAt)) {
                    ZAy(childAt);
                }
                ZAy zAy = this.qQ;
                if (zAy != null) {
                    zAy.ed();
                }
            }
            qQ();
        }
        this.HFI = true;
    }

    public static bzE ZAy(Activity activity, ZAy zAy) {
        int iTbb = com.bytedance.sdk.openadsdk.core.settings.TH.JA().tbb();
        return iTbb < 0 ? new bzE() { // from class: com.bytedance.sdk.openadsdk.utils.JEb.1
            @Override // com.bytedance.sdk.openadsdk.utils.bzE
            public void JXf() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.bzE
            public void ZAy() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.bzE
            public void ed() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.bzE
            public void ZAy(long j) {
            }
        } : new JEb(activity, Math.min(iTbb, 50) * 1000, zAy);
    }

    private View pc() {
        ZAy zAy = this.qQ;
        if (zAy != null) {
            return zAy.ZAy();
        }
        return null;
    }

    private void qQ() {
        ViewParent parent = this.ZAy.getParent();
        if (parent instanceof ViewGroup) {
            if (((ViewGroup) parent).indexOfChild(this.ZAy) != r0.getChildCount() - 1) {
                this.ZAy.bringToFront();
            }
        }
    }

    private void ys() {
        this.CjQ = false;
        this.ys = SystemClock.elapsedRealtime();
        Handler handler = this.JXf;
        if (handler != null) {
            handler.postDelayed(this, this.f18683pc);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.bzE
    public void JXf() {
        if (this.HFI) {
            return;
        }
        this.HFI = true;
        Handler handler = this.JXf;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.JXf(th.getMessage(), new Object[0]);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.bzE
    public void ed() {
        if (this.ys <= 0 || this.HFI) {
            return;
        }
        if (!this.CjQ) {
            this.f18683pc -= SystemClock.elapsedRealtime() - this.ys;
        }
        this.CjQ = true;
        if (this.f18683pc <= 0) {
            HFI();
            return;
        }
        Handler handler = this.JXf;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.JXf(th.getMessage(), new Object[0]);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        HFI();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.bzE
    public void ZAy(long j) {
        if (this.JEb.compareAndSet(false, true)) {
            if (j < 0) {
                j = 0;
            }
            this.f18683pc += j;
            ys();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.bzE
    public void ZAy() {
        if (this.ys == 0 || !this.CjQ) {
            return;
        }
        ys();
    }

    private void ZAy(View view) {
        view.setVisibility(0);
        view.setAlpha(1.0f);
    }

    private boolean ed(View view) {
        if (view == null) {
            return true;
        }
        return !view.isShown() || ((double) view.getAlpha()) <= 0.9d;
    }
}
