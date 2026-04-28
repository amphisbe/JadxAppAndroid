package com.bytedance.sdk.openadsdk.core.ed;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.model.hjQ;

/* JADX INFO: loaded from: classes.dex */
public abstract class ys extends ZAy {
    public ys(Context context, hjQ hjq, String str, int i7) {
        super(context, hjq, str, i7);
    }

    public abstract void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, int i7, int i9, int i10, boolean z3);

    @Override // com.bytedance.sdk.openadsdk.core.ed.ZAy, com.bytedance.sdk.openadsdk.core.ed.ed, com.bytedance.sdk.openadsdk.core.ed.JXf
    public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
        if (ZAy(view, z3)) {
            ZAy(view, f5, f10, f11, f12, sparseArray, this.lU, this.uH, this.Ztl, z3);
        }
        super.ZAy(view, f5, f10, f11, f12, sparseArray, z3);
    }
}
