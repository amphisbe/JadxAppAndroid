package com.bytedance.sdk.component.ed.ZAy.ed;

/* JADX INFO: loaded from: classes.dex */
final class ys {
    ys HFI;
    int JXf;
    final byte[] ZAy;
    int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    boolean f18243pc;
    ys qQ;
    boolean ys;

    public ys() {
        this.ZAy = new byte[8192];
        this.ys = true;
        this.f18243pc = false;
    }

    public final ys ZAy() {
        this.f18243pc = true;
        return new ys(this.ZAy, this.ed, this.JXf, true, false);
    }

    public final ys ed() {
        ys ysVar = this.HFI;
        ys ysVar2 = ysVar != this ? ysVar : null;
        ys ysVar3 = this.qQ;
        if (ysVar3 != null) {
            ysVar3.HFI = ysVar;
        }
        ys ysVar4 = this.HFI;
        if (ysVar4 != null) {
            ysVar4.qQ = ysVar3;
        }
        this.HFI = null;
        this.qQ = null;
        return ysVar2;
    }

    public final ys ZAy(ys ysVar) {
        ysVar.qQ = this;
        ysVar.HFI = this.HFI;
        this.HFI.qQ = ysVar;
        this.HFI = ysVar;
        return ysVar;
    }

    public ys(byte[] bArr, int i7, int i9, boolean z3, boolean z7) {
        this.ZAy = bArr;
        this.ed = i7;
        this.JXf = i9;
        this.f18243pc = z3;
        this.ys = z7;
    }
}
