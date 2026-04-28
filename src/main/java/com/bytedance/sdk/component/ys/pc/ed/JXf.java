package com.bytedance.sdk.component.ys.pc.ed;

import com.bytedance.sdk.component.ys.YF;
import com.bytedance.sdk.component.ys.blP;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements HFI {
    private void ed(final com.bytedance.sdk.component.ys.ed edVar, final com.bytedance.sdk.component.ys.pc.JXf.HFI hfi, final String str, final byte[] bArr) {
        if (edVar == null || !edVar.qQ()) {
            return;
        }
        hfi.CjQ().submit(new Runnable() { // from class: com.bytedance.sdk.component.ys.pc.ed.JXf.1
            @Override // java.lang.Runnable
            public void run() {
                hfi.JXf(edVar).ZAy(str, bArr);
            }
        });
    }

    @Override // com.bytedance.sdk.component.ys.pc.ed.HFI
    public boolean ZAy(com.bytedance.sdk.component.ys.pc.JXf.JXf jXf, blP blp, com.bytedance.sdk.component.ys.pc.JXf.ZAy zAy) {
        com.bytedance.sdk.component.ys.ed edVarYF = jXf.YF();
        com.bytedance.sdk.component.ys.pc.JXf.HFI hfiULe = jXf.uLe();
        if (edVarYF != null && hfiULe != null) {
            if (edVarYF.HFI()) {
                if (blp != null) {
                    blp.ZAy("data_cache", jXf);
                }
                YF yfEd = hfiULe.ed(edVarYF);
                bArrZAy = yfEd != null ? yfEd.ZAy(jXf.JEb()) : null;
                if (blp != null) {
                    blp.ed("data_cache", jXf);
                }
                jXf.JEb();
                jXf.ZAy();
            }
            if (edVarYF.qQ() && bArrZAy == null) {
                if (blp != null) {
                    blp.ZAy("disk_cache", jXf);
                }
                byte[] bArrZAy = ZAy(edVarYF, hfiULe, jXf.JEb());
                if (bArrZAy != null) {
                    ZAy(jXf.YF(), hfiULe, jXf.JEb(), bArrZAy);
                }
                if (blp != null) {
                    blp.ed("disk_cache", jXf);
                }
                jXf.JEb();
                jXf.ZAy();
                bArrZAy = bArrZAy;
            }
        }
        if (hfiULe != null && bArrZAy == null) {
            if (blp != null) {
                blp.ZAy("net_request", jXf);
            }
            bArrZAy = ZAy(hfiULe, jXf, zAy);
            jXf.JEb();
            jXf.ZAy();
            if (blp != null) {
                blp.ed("net_request", jXf);
            }
        }
        if (bArrZAy != null) {
            jXf.ZAy(bArrZAy);
            return true;
        }
        jXf.JEb();
        jXf.ZAy();
        return false;
    }

    @Override // com.bytedance.sdk.component.ys.pc.ed.HFI
    public String ZAy() {
        return "data_intercept";
    }

    private byte[] ZAy(com.bytedance.sdk.component.ys.pc.JXf.HFI hfi, com.bytedance.sdk.component.ys.pc.JXf.JXf jXf, com.bytedance.sdk.component.ys.pc.JXf.ZAy zAy) {
        com.bytedance.sdk.component.ys.pc pcVarPc = hfi.pc();
        jXf.ZAy(false);
        try {
            com.bytedance.sdk.component.ys.HFI hfiZAy = pcVarPc.ZAy(new com.bytedance.sdk.component.ys.ed.ed(jXf.ZAy(), false, false, jXf.blP()));
            if (hfiZAy == null) {
                zAy.ZAy(1004, "call is empty", new Exception("call is empty"));
                return null;
            }
            int iEd = hfiZAy.ed();
            if (iEd == 200) {
                byte[] bArr = (byte[]) hfiZAy.JXf();
                if (bArr == null) {
                    zAy.ZAy(iEd, hfiZAy.pc(), new Exception("net data is empty"));
                    return null;
                }
                ZAy(jXf.YF(), hfi, jXf.JEb(), bArr);
                ed(jXf.YF(), hfi, jXf.JEb(), bArr);
                return bArr;
            }
            Object objJXf = hfiZAy.JXf();
            zAy.ZAy(iEd, hfiZAy.pc(), objJXf instanceof Throwable ? (Throwable) objJXf : null);
            return null;
        } catch (Throwable th) {
            zAy.ZAy(1004, "net request failed!", th);
            return null;
        }
    }

    private byte[] ZAy(com.bytedance.sdk.component.ys.ed edVar, com.bytedance.sdk.component.ys.pc.JXf.HFI hfi, String str) {
        hfi.JXf(edVar);
        Collection<com.bytedance.sdk.component.ys.JXf> collectionJXf = hfi.JXf();
        if (collectionJXf == null) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.ys.JXf> it = collectionJXf.iterator();
        while (it.hasNext()) {
            byte[] bArrZAy = it.next().ZAy(str);
            if (bArrZAy != null) {
                return bArrZAy;
            }
        }
        return null;
    }

    private void ZAy(com.bytedance.sdk.component.ys.ed edVar, com.bytedance.sdk.component.ys.pc.JXf.HFI hfi, String str, byte[] bArr) {
        if (edVar == null || !edVar.HFI()) {
            return;
        }
        hfi.ed(edVar).ZAy(str, bArr);
    }
}
