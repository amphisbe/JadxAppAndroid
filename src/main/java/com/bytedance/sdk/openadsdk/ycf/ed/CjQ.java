package com.bytedance.sdk.openadsdk.ycf.ed;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.ycf.ed.ys;

/* JADX INFO: loaded from: classes2.dex */
public class CjQ extends ed {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18694pc;

    public CjQ(Integer num, View view, hjQ hjq, ys.ZAy zAy) {
        super(num, view, hjq, 2000, zAy);
        this.f18694pc = 0;
    }

    @Override // com.bytedance.sdk.openadsdk.ycf.ed.ed
    public int HFI() {
        return 200;
    }

    @Override // com.bytedance.sdk.openadsdk.ycf.ed.ed
    public boolean JXf() {
        return HFI.ZAy(this.ZAy.get(), this.ed.uyq()) && this.f18694pc == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.ycf.ed.ed
    public boolean QgL() {
        int i7 = this.f18694pc;
        boolean z3 = i7 == 2 || i7 == 0;
        if (z3) {
            this.JXf.set(false);
        }
        return !z3 || super.QgL();
    }

    @Override // com.bytedance.sdk.openadsdk.ycf.ed.ed
    public void ZAy() {
        if (this.f18694pc != 1) {
            return;
        }
        super.ZAy();
    }

    @Override // com.bytedance.sdk.openadsdk.ycf.ed.ed
    public void ed(int i7) {
        if (JEb()) {
            return;
        }
        if (i7 == 6 || i7 == 5) {
            this.f18694pc = 0;
            CjQ();
        }
        if (i7 == 3 || i7 == 2) {
            this.f18694pc = 2;
            CjQ();
        }
        if (this.f18694pc == 1 || i7 != 0) {
            return;
        }
        this.f18694pc = 1;
        ZAy();
    }

    @Override // com.bytedance.sdk.openadsdk.ycf.ed.ed
    public void pc() {
        super.pc();
    }
}
