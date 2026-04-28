package com.bytedance.sdk.openadsdk.ZAy.ed.ZAy;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.CjQ.VN;
import com.bytedance.sdk.openadsdk.core.model.NJ;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.sdk.openadsdk.core.CjQ.ZAy {
    private com.bytedance.sdk.openadsdk.ZAy.ed.ZAy TH;
    private VN ZAy;

    public ZAy(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.ZAy
    public void ZAy(View view, int i7, NJ nj) {
        VN vn = this.ZAy;
        if (vn != null) {
            vn.ZAy(view, i7, nj);
        }
    }

    public void setExtraFuncationHelper(com.bytedance.sdk.openadsdk.ZAy.ed.ZAy zAy) {
        this.TH = zAy;
    }

    public void ZAy(VN vn) {
        this.ZAy = vn;
        vn.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }
}
