package com.bytedance.sdk.openadsdk.component.ZAy;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.ycf.ed.ys;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.sdk.openadsdk.core.ed.ZAy {
    private final com.bytedance.sdk.openadsdk.component.CjQ.ZAy ZAy;

    public ZAy(Context context, hjQ hjq, String str, int i7, com.bytedance.sdk.openadsdk.component.CjQ.ZAy zAy) {
        super(context, hjq, str, i7);
        this.ZAy = zAy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ed.ZAy, com.bytedance.sdk.openadsdk.core.ed.ed, com.bytedance.sdk.openadsdk.core.ed.JXf
    public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
        if (view.getTag() == "open_ad_click_button_tag") {
            ZAy("click_bar");
        } else {
            ZAy("click_material");
        }
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(this.ZAy.JXf()));
        ZAy(map);
        super.ZAy(view, f5, f10, f11, f12, sparseArray, z3);
        ys.ZAy(((com.bytedance.sdk.openadsdk.core.ed.ed) this).HFI, 9);
    }
}
