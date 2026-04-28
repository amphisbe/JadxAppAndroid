package com.bytedance.sdk.openadsdk.pc.ZAy;

/* JADX INFO: loaded from: classes2.dex */
class qQ implements com.bytedance.sdk.component.HFI.ZAy.ys.JXf {
    private final com.bytedance.sdk.component.qQ.ed.ed ZAy;

    public qQ() {
        com.bytedance.sdk.component.qQ.ed.ed edVarJXf = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().JXf();
        this.ZAy = edVarJXf;
        edVarJXf.ZAy(7);
        edVarJXf.ZAy("track_url");
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys.JXf
    public void ZAy(String str) {
        this.ZAy.ed(str);
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys.JXf
    public void ZAy(String str, String str2) {
        this.ZAy.ed(str, str2);
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys.JXf
    public com.bytedance.sdk.component.HFI.ZAy.ys.pc ZAy() {
        return new JEb(this.ZAy.ZAy());
    }
}
