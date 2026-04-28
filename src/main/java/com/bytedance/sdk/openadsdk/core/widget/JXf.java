package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends com.bytedance.sdk.openadsdk.core.ys.pc {
    public JXf(Context context) {
        super(context);
        ZAy();
    }

    private void ZAy() {
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.NJ.If);
    }

    public void ZAy(int i7, hjQ hjq) {
        if (hjq.EuA() || (hjq.Jk() && hjq.YF())) {
            DZJ.ZAy((View) this, 0);
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy((int) DZJ.ZAy(getContext(), i7, true), this, hjq);
        }
    }
}
