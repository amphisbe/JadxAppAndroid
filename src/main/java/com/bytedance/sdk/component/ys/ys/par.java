package com.bytedance.sdk.component.ys.ys;

/* JADX INFO: loaded from: classes.dex */
public class par extends ZAy {
    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public void ZAy(final com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        final com.bytedance.sdk.component.ys.JXf.HFI hfiYF = jXf.YF();
        com.bytedance.sdk.component.ys.pc pcVarPc = hfiYF.pc();
        jXf.ZAy(false);
        try {
            com.bytedance.sdk.component.ys.HFI hfiZAy = pcVarPc.ZAy(new com.bytedance.sdk.component.ys.ed.ed(jXf.ZAy(), jXf.TH(), jXf.bzE(), jXf.nZD()));
            int iEd = hfiZAy.ed();
            jXf.ZAy(hfiZAy.ZAy());
            if (hfiZAy.ed() != 200) {
                String.valueOf(hfiZAy);
                Object objJXf = hfiZAy.JXf();
                ZAy(iEd, hfiZAy.pc(), objJXf instanceof Throwable ? (Throwable) objJXf : null, jXf);
                return;
            }
            final byte[] bArr = (byte[]) hfiZAy.JXf();
            jXf.ZAy(new ed(bArr, hfiZAy));
            final String strJEb = jXf.JEb();
            final com.bytedance.sdk.component.ys.ed edVarBlP = jXf.blP();
            if (edVarBlP.ys()) {
                hfiYF.ed(jXf.blP()).ZAy(strJEb, bArr);
            }
            hfiYF.qQ().submit(new Runnable() { // from class: com.bytedance.sdk.component.ys.ys.par.1
                @Override // java.lang.Runnable
                public void run() {
                    if (edVarBlP.qQ()) {
                        hfiYF.JXf(jXf.blP()).ZAy(strJEb, bArr);
                    }
                }
            });
        } catch (Throwable th) {
            ZAy(1004, "net request failed!", th, jXf);
        }
    }

    private void ZAy(int i7, String str, Throwable th, com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        jXf.ZAy(new CjQ(i7, str, th));
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public String ZAy() {
        return "net_request";
    }
}
