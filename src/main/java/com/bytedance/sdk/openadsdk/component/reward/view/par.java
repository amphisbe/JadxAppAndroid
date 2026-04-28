package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;

/* JADX INFO: loaded from: classes.dex */
public class par extends QgL {
    public par(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        super(zAy);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.QgL
    public boolean ZAy() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.QgL
    public void ZAy(int i7, int i9) {
        super.ZAy(i7, i9);
        if (hjQ.ys(this.f18446pc) && this.f18446pc.Gse() == 3 && this.f18446pc.TGa() == 0) {
            try {
                FrameLayout frameLayout = (FrameLayout) this.JXf.pOH.findViewById(NJ.cMH);
                frameLayout.setBackgroundColor(Color.parseColor("#000000"));
                if (this.f18446pc.lAz() == 1) {
                    int iEd = DZJ.ed(uLe.ZAy(), 90.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.bottomMargin = iEd;
                    frameLayout.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
