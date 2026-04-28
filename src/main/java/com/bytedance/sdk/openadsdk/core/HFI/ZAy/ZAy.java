package com.bytedance.sdk.openadsdk.core.HFI.ZAy;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.adexpress.ed.par;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.model.NJ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends JXf implements com.bytedance.sdk.component.adexpress.dynamic.HFI.ZAy {
    private par JXf;
    protected WeakReference<View> ZAy;
    protected WeakReference<View> ed;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.HFI.ZAy
    public void ZAy(par parVar) {
        this.JXf = parVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.HFI.ZAy
    public void ed(View view) {
        this.ed = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.HFI.ZAy
    public void ZAy(View view) {
        this.ZAy = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ed.JXf
    public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
        ZAy(view, ((Integer) view.getTag()).intValue(), f5, f10, f11, f12, sparseArray);
    }

    private void ZAy(View view, int i7, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray) {
        if (this.JXf != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            WeakReference<View> weakReference = this.ed;
            if (weakReference != null) {
                int[] iArrZAy = DZJ.ZAy(weakReference.get());
                if (iArrZAy != null) {
                    iArr = iArrZAy;
                }
                int[] iArrJXf = DZJ.JXf(this.ed.get());
                if (iArrJXf != null) {
                    iArr2 = iArrJXf;
                }
            }
            String strValueOf = "";
            try {
                int i9 = com.bytedance.sdk.component.adexpress.dynamic.ZAy.nZD;
                if (view.getTag(i9) != null) {
                    strValueOf = String.valueOf(view.getTag(i9));
                }
            } catch (Exception unused) {
            }
            this.JXf.ZAy(view, i7, new NJ.ZAy().pc(f5).JXf(f10).ed(f11).ZAy(f12).ed(this.zJF).ZAy(this.Vgq).pc(iArr[0]).ys(iArr[1]).HFI(iArr2[0]).qQ(iArr2[1]).ZAy(sparseArray).ZAy(this.gp).ZAy(strValueOf).ZAy());
        }
    }
}
