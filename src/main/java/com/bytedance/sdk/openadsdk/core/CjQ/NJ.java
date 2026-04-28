package com.bytedance.sdk.openadsdk.core.CjQ;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class NJ extends com.bytedance.sdk.openadsdk.core.QgL.ed.HFI implements View.OnClickListener {
    private boolean uLe;

    public NJ(Context context, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str, com.bytedance.sdk.openadsdk.pc.qQ qQVar, boolean z3) {
        super(context, hjq, false, str, false, false, qQVar);
        this.uLe = false;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
        setNeedSelfManagerVideo(!z3);
    }

    private void YF() {
        DZJ.ZAy((View) this.qQ, 0);
        DZJ.ZAy((View) this.CjQ, 0);
        DZJ.ZAy((View) this.cMH, 8);
    }

    private void blP() {
        qQ();
        RelativeLayout relativeLayout = this.qQ;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            } else {
                com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.ZAy.JA().cMH(), this.ZAy.JA().JXf(), this.ZAy.JA().ed(), this.CjQ, this.ZAy);
            }
        }
        YF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.HFI
    public void JXf() {
        if (this.uLe) {
            super.JXf();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.HFI
    public void ZAy(boolean z3) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.HFI
    public void ed() {
        if (!this.ys || !ycf.ed(this.QgL)) {
            this.f18495pc = false;
        }
        super.ed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.JEb;
        if (imageView != null && imageView.getVisibility() == 0) {
            DZJ.ys(this.qQ);
        }
        JXf();
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.HFI, android.view.View
    public void onWindowFocusChanged(boolean z3) {
        ImageView imageView = this.JEb;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowFocusChanged(z3);
        } else {
            blP();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.ed.HFI, android.view.View
    public void onWindowVisibilityChanged(int i7) {
        ImageView imageView = this.JEb;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowVisibilityChanged(i7);
        } else {
            blP();
        }
    }

    public void pc() {
        ImageView imageView = this.cMH;
        if (imageView != null) {
            DZJ.ZAy((View) imageView, 8);
        }
    }

    public void setCanInterruptVideoPlay(boolean z3) {
        this.uLe = z3;
    }

    public void setShouldCheckNetChange(boolean z3) {
        com.bytedance.sdk.openadsdk.core.QgL.ed.JXf jXf = this.ed;
        if (jXf != null) {
            jXf.ys(z3);
        }
    }

    public void setShowAdInteractionView(boolean z3) {
        com.bytedance.sdk.openadsdk.core.QgL.ed.ys ysVarQgL;
        com.bytedance.sdk.openadsdk.core.QgL.ed.JXf jXf = this.ed;
        if (jXf == null || (ysVarQgL = jXf.QgL()) == null) {
            return;
        }
        ysVarQgL.ZAy(z3);
    }

    public void ys() {
        qQ();
        DZJ.ZAy((View) this.qQ, 0);
    }

    public void ZAy(int i7, int i9) {
        com.bytedance.sdk.openadsdk.core.QgL.ed.JXf jXf = this.ed;
        if (jXf != null) {
            jXf.ed(i7, i9);
        }
    }
}
