package com.bytedance.sdk.openadsdk.core.JXf;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.uBq;
import com.bytedance.sdk.openadsdk.utils.Dvk;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends com.bytedance.adsdk.ugeno.HFI.ZAy<View> implements uH.ZAy {
    private ed CjQ;
    private boolean HFI;
    private ZAy JEb;
    private final Runnable cMH;
    private final ViewTreeObserver.OnScrollChangedListener par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Handler f18480pc;
    private boolean qQ;
    private long ys;

    public interface ZAy {
        void ZAy(boolean z3);
    }

    public interface ed {
        void ZAy(boolean z3);
    }

    public HFI(Context context) {
        super(context);
        this.f18480pc = new uH(bzE.ed().getLooper(), this);
        this.HFI = true;
        this.qQ = true;
        this.cMH = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.JXf.HFI.1
            @Override // java.lang.Runnable
            public void run() {
                if (HFI.this.JEb != null) {
                    HFI.this.JEb.ZAy(HFI.this.qQ);
                }
            }
        };
        this.par = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.JXf.HFI.2
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - HFI.this.ys > 500) {
                    HFI.this.ys = jElapsedRealtime;
                    HFI.this.f18480pc.sendEmptyMessageDelayed(1, 500L);
                }
            }
        };
    }

    private void qQ() {
        boolean zZAy = uBq.ZAy(this, 50, -1, false);
        this.qQ = zZAy;
        if (zZAy == this.HFI) {
            return;
        }
        this.HFI = zZAy;
        Dvk.ZAy(this.cMH);
    }

    @Override // com.bytedance.adsdk.ugeno.HFI.ZAy
    public View cMH(int i7) {
        return (View) this.ZAy.get(i7);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.par);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnScrollChangedListener(this.par);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        ed edVar = this.CjQ;
        if (edVar != null) {
            edVar.ZAy(z3);
        }
    }

    public void setSwiperVisibleChangeListener(ZAy zAy) {
        this.JEb = zAy;
    }

    public void setSwiperWindowFocusChangedListener(ed edVar) {
        this.CjQ = edVar;
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        if (message.what == 1) {
            qQ();
        }
    }
}
