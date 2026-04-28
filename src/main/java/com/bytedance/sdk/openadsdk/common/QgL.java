package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.model.nZD;
import com.bytedance.sdk.openadsdk.utils.Ztl;

/* JADX INFO: loaded from: classes.dex */
public class QgL extends com.bytedance.sdk.openadsdk.core.ys.JXf {
    private int CjQ;
    private Runnable HFI;
    private int JXf;
    protected par ZAy;
    protected boolean ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private long f18386pc;
    private boolean qQ;
    private Runnable ys;

    public QgL(Context context) {
        super(context);
        this.f18386pc = 10L;
        this.ed = true;
        this.qQ = false;
        this.CjQ = 1;
        JXf();
    }

    private void JXf() {
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(int i7) {
        par parVar = this.ZAy;
        if (parVar != null) {
            parVar.ZAy(i7);
        }
        if (i7 == 100 && this.ed) {
            ed();
        }
    }

    public par getLoadingStyle() {
        return this.ZAy;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        JXf(configuration.orientation);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.ys;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.ys = null;
        }
    }

    public void setOnlyLoading(boolean z3) {
        this.qQ = z3;
    }

    private void JXf(int i7) {
        if (this.CjQ != i7) {
            this.CjQ = i7;
        }
    }

    public void ZAy(hjQ hjq) {
        nZD nzdBlP;
        if (hjq != null && (nzdBlP = hjq.blP()) != null) {
            this.f18386pc = nzdBlP.ZAy();
        }
        par parVar = new par(getContext());
        this.ZAy = parVar;
        View viewZAy = parVar.ZAy();
        if (viewZAy.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewZAy.getParent()).removeView(viewZAy);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        viewZAy.setLayoutParams(layoutParams);
        if (hjq != null) {
            boolean zMr = hjq.Mr();
            com.bytedance.sdk.openadsdk.core.widget.uLe uleEd = this.ZAy.ed();
            if (uleEd != null) {
                if (!this.qQ && !zMr) {
                    com.bytedance.sdk.openadsdk.core.model.YF yfDX = (hjq.DX() == null || TextUtils.isEmpty(hjq.DX().ZAy())) ? null : hjq.DX();
                    if (yfDX != null && !TextUtils.isEmpty(yfDX.ZAy())) {
                        try {
                            com.bytedance.sdk.openadsdk.JEb.pc.ZAy(yfDX).JXf(1).ZAy(new com.bytedance.sdk.openadsdk.JEb.ed(hjq, yfDX.ZAy(), new Ztl(uleEd)));
                        } catch (Throwable unused) {
                            uleEd.setVisibility(8);
                        }
                    } else {
                        uleEd.setVisibility(8);
                    }
                } else {
                    uleEd.setVisibility(8);
                }
            }
            com.bytedance.sdk.openadsdk.core.ys.CjQ cjQJXf = this.ZAy.JXf();
            if (cjQJXf != null) {
                if (!this.qQ && !zMr) {
                    if (!TextUtils.isEmpty(hjq.BVN())) {
                        cjQJXf.setText(hjq.BVN());
                    } else {
                        cjQJXf.setVisibility(8);
                    }
                } else {
                    cjQJXf.setText("Loading");
                }
            }
        }
        addView(viewZAy);
        JXf(getResources().getConfiguration().orientation);
    }

    public void ed() {
        this.JXf = 0;
        par parVar = this.ZAy;
        if (parVar != null) {
            removeView(parVar.ZAy);
            this.ZAy.pc();
        }
        setVisibility(8);
        this.ZAy = null;
        Runnable runnable = this.ys;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.HFI;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        this.HFI = null;
        this.ys = null;
    }

    public void ZAy() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.QgL.1
            @Override // java.lang.Runnable
            public void run() {
                QgL qgL = QgL.this;
                if (qgL.ZAy != null) {
                    qgL.setVisibility(0);
                }
            }
        });
        if (this.ys == null) {
            this.ys = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.QgL.2
                @Override // java.lang.Runnable
                public void run() {
                    QgL.this.ed();
                }
            };
        }
        postDelayed(this.ys, this.f18386pc * 1000);
    }

    public void ZAy(int i7) {
        if (i7 == 100 || Math.abs(i7 - this.JXf) >= 7) {
            this.JXf = i7;
            if (com.bykv.vk.openvk.ZAy.ZAy.ed.ed.ZAy.ZAy()) {
                ed(this.JXf);
                return;
            }
            if (this.HFI == null) {
                this.HFI = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.QgL.3
                    @Override // java.lang.Runnable
                    public void run() {
                        QgL qgL = QgL.this;
                        qgL.ed(qgL.JXf);
                    }
                };
            }
            post(this.HFI);
        }
    }
}
