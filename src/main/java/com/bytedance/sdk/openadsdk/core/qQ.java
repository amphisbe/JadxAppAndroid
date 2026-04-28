package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.component.utils.uH;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends View implements uH.ZAy {
    private int CjQ;
    private List<View> HFI;
    private final Handler JEb;
    private ZAy JXf;
    private boolean QgL;
    private boolean TH;
    private boolean ZAy;
    private final Runnable bzE;
    private final AtomicBoolean cMH;
    private boolean ed;
    private ViewTreeObserver.OnGlobalLayoutListener par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private View f18586pc;
    private boolean qQ;
    private List<View> ys;

    public interface ZAy {
        void ZAy();

        void ZAy(View view);

        void ZAy(boolean z3);

        void ed();
    }

    public qQ(Context context, View view, boolean z3) {
        super(uLe.ZAy());
        this.JEb = new com.bytedance.sdk.component.utils.uH(bzE.ed().getLooper(), this);
        this.cMH = new AtomicBoolean(true);
        this.TH = false;
        this.bzE = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qQ.3
            @Override // java.lang.Runnable
            public void run() {
                if (qQ.this.JXf != null) {
                    qQ.this.JXf.ZAy(qQ.this.f18586pc);
                }
            }
        };
        this.QgL = z3;
        this.f18586pc = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.par = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.qQ.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (qQ.this.TH) {
                    return;
                }
                qQ.this.ys();
                qQ.this.pc();
            }
        };
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.qQ = false;
        ed();
        if (this.par != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.par);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ys();
        this.qQ = true;
        JXf();
        ZAy(false);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        ed();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        JXf();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        ZAy zAy = this.JXf;
        if (zAy != null) {
            zAy.ZAy(z3);
        }
    }

    public void setAdType(int i7) {
        this.CjQ = i7;
    }

    public void setCallback(ZAy zAy) {
        this.JXf = zAy;
    }

    public void setNeedCheckingShow(boolean z3) {
        this.ed = z3;
        if (!z3 && this.ZAy) {
            ys();
        } else {
            if (!z3 || this.ZAy) {
                return;
            }
            pc();
        }
    }

    public void setRefClickViews(List<View> list) {
        this.ys = list;
    }

    public void setRefCreativeViews(List<View> list) {
        this.HFI = list;
    }

    private boolean HFI() {
        View view = this.f18586pc;
        if (view instanceof com.bytedance.sdk.openadsdk.core.CjQ.VN) {
            return ((com.bytedance.sdk.openadsdk.core.CjQ.VN) view).hjQ();
        }
        return true;
    }

    private void JXf() {
        ZAy zAy;
        if (this.cMH.getAndSet(true) || (zAy = this.JXf) == null) {
            return;
        }
        zAy.ed();
    }

    private void ed() {
        ZAy zAy;
        if (!this.cMH.getAndSet(false) || (zAy = this.JXf) == null) {
            return;
        }
        zAy.ZAy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pc() {
        if (!this.ed || this.ZAy) {
            return;
        }
        this.ZAy = true;
        this.JEb.sendEmptyMessage(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ys() {
        if (this.ZAy) {
            this.JEb.removeCallbacksAndMessages(null);
            this.ZAy = false;
        }
    }

    public void ZAy() {
        ZAy(this.ys, (com.bytedance.sdk.openadsdk.core.ed.JXf) null);
        ZAy(this.HFI, (com.bytedance.sdk.openadsdk.core.ed.JXf) null);
    }

    public void ZAy(List<View> list, com.bytedance.sdk.openadsdk.core.ed.JXf jXf) {
        if (com.bytedance.sdk.component.utils.TH.ed(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(jXf);
                    view.setOnTouchListener(jXf);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        if (message.what == 1 && this.ZAy) {
            if (HFI() && uBq.ZAy(this.f18586pc, 20, this.CjQ, this.QgL)) {
                ys();
                this.TH = true;
                bzE.JXf().post(this.bzE);
                ZAy(true);
                return;
            }
            this.JEb.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    private void ZAy(final boolean z3) {
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        com.bytedance.sdk.component.utils.JEb.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qQ.2
            @Override // java.lang.Runnable
            public void run() {
                ViewTreeObserver viewTreeObserver2;
                if (qQ.this.par != null && (viewTreeObserver2 = viewTreeObserver) != null) {
                    try {
                        viewTreeObserver2.removeOnGlobalLayoutListener(qQ.this.par);
                    } catch (Exception unused) {
                    }
                }
                if (z3) {
                    qQ.this.par = null;
                }
            }
        });
    }
}
