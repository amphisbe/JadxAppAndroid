package com.bytedance.sdk.component.ys.ys;

/* JADX INFO: loaded from: classes.dex */
public class ed implements JEb {
    private byte[] ZAy;
    private com.bytedance.sdk.component.ys.HFI ed;

    public ed(byte[] bArr, com.bytedance.sdk.component.ys.HFI hfi) {
        this.ZAy = bArr;
        this.ed = hfi;
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public void ZAy(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        JEb ysVar;
        int iQgL = jXf.QgL();
        jXf.ZAy(this.ZAy.length);
        if (iQgL == 2) {
            ysVar = com.bytedance.sdk.component.utils.HFI.ZAy(this.ZAy) ? new ys(this.ZAy, this.ed) : this.ed == null ? new par() : new CjQ(1001, "not image format", null);
        } else if (iQgL != 3) {
            boolean zEd = com.bytedance.sdk.component.utils.HFI.ed(this.ZAy);
            ysVar = (!zEd && com.bytedance.sdk.component.utils.HFI.ZAy(this.ZAy)) ? new ys(this.ZAy, this.ed) : new TH(this.ZAy, this.ed, zEd);
        } else {
            byte[] bArr = this.ZAy;
            ysVar = new TH(bArr, this.ed, com.bytedance.sdk.component.utils.HFI.ed(bArr));
        }
        jXf.ZAy(ysVar);
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public String ZAy() {
        return "image_type";
    }
}
