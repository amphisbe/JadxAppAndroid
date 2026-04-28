package com.bytedance.sdk.openadsdk.core.model;

import Z1.a;

/* JADX INFO: loaded from: classes.dex */
public class par {
    public boolean ZAy = true;
    public boolean ed = true;
    public boolean JXf = true;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public boolean f18558pc = true;
    public boolean ys = true;
    public boolean HFI = true;

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ClickArea{clickUpperContentArea=");
        sb2.append(this.ZAy);
        sb2.append(", clickUpperNonContentArea=");
        sb2.append(this.ed);
        sb2.append(", clickLowerContentArea=");
        sb2.append(this.JXf);
        sb2.append(", clickLowerNonContentArea=");
        sb2.append(this.f18558pc);
        sb2.append(", clickButtonArea=");
        sb2.append(this.ys);
        sb2.append(", clickVideoArea=");
        return a.o(sb2, this.HFI, '}');
    }
}
