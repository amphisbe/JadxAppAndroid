package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends com.bytedance.sdk.openadsdk.core.ys.pc {
    private float ZAy;
    private int ed;

    public HFI(Context context) {
        super(context);
        this.ZAy = 2.25f;
        this.ed = 12;
        ZAy();
    }

    private void ZAy() {
        setBackground(pc.ZAy());
        setImageResource(hjQ.pc(getContext(), "tt_close_btn"));
        int iEd = DZJ.ed(getContext(), this.ZAy);
        setPadding(iEd, iEd, iEd, iEd);
        setScaleType(ImageView.ScaleType.FIT_XY);
    }

    public static com.bytedance.sdk.openadsdk.core.ys.pc ed(Context context) {
        return new HFI(context, 28, 5.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ys.pc, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            int iEd = DZJ.ed(getContext(), this.ed);
            layoutParams.width = iEd;
            layoutParams.height = iEd;
        }
        super.setLayoutParams(layoutParams);
    }

    public HFI(Context context, int i7, float f5) {
        super(context);
        this.ZAy = f5;
        this.ed = i7;
        ZAy();
    }

    public static com.bytedance.sdk.openadsdk.core.ys.pc ZAy(Context context) {
        return new HFI(context);
    }
}
