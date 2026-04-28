package com.bytedance.sdk.openadsdk.pc.ZAy;

/* JADX INFO: loaded from: classes2.dex */
class JEb implements com.bytedance.sdk.component.HFI.ZAy.ys.pc {
    private final com.bytedance.sdk.component.qQ.ed ZAy;

    public JEb(com.bytedance.sdk.component.qQ.ed edVar) {
        this.ZAy = edVar;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys.pc
    public String JXf() {
        com.bytedance.sdk.component.qQ.ed edVar = this.ZAy;
        return edVar != null ? edVar.ed() : "";
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys.pc
    public boolean ZAy() {
        com.bytedance.sdk.component.qQ.ed edVar = this.ZAy;
        if (edVar != null) {
            return edVar.HFI();
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ys.pc
    public int ed() {
        com.bytedance.sdk.component.qQ.ed edVar = this.ZAy;
        if (edVar != null) {
            return edVar.ZAy();
        }
        return -1;
    }
}
