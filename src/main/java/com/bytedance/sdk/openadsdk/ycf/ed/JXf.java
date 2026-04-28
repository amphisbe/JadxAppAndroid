package com.bytedance.sdk.openadsdk.ycf.ed;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.ycf.ed.ys;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class JXf extends ed {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18695pc;

    public JXf(Integer num, View view, hjQ hjq, ys.ZAy zAy) {
        super(num, view, hjq, 1000, zAy);
        this.f18695pc = -1;
        ed(view);
    }

    @Override // com.bytedance.sdk.openadsdk.ycf.ed.ed
    public int HFI() {
        hjQ hjq = this.ed;
        return (hjq != null && hjq.pOH() && this.ed.GQ() == 1) ? 1000 : 100;
    }

    @Override // com.bytedance.sdk.openadsdk.ycf.ed.ed
    public boolean JXf() {
        WeakReference<View> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        View view = this.ZAy.get();
        if (this.f18695pc == -1) {
            ed(view);
        }
        return HFI.ZAy(view, this.f18695pc == 1, this.ed.uyq());
    }

    @Override // com.bytedance.sdk.openadsdk.ycf.ed.ed
    public void ed(int i7) {
    }

    @Override // com.bytedance.sdk.openadsdk.ycf.ed.ed
    public void pc() {
        super.pc();
    }

    private void ed(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.f18695pc = width * height >= 242500 ? 1 : 0;
        }
    }
}
