package com.bytedance.sdk.component.ys.pc.ed;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.ys.blP;

/* JADX INFO: loaded from: classes.dex */
public class ZAy<T> implements HFI {
    @Override // com.bytedance.sdk.component.ys.pc.ed.HFI
    public boolean ZAy(com.bytedance.sdk.component.ys.pc.JXf.JXf jXf, blP blp, com.bytedance.sdk.component.ys.pc.JXf.ZAy zAy) {
        Bitmap bitmapZAy;
        String strCMH = jXf.cMH();
        jXf.ZAy();
        com.bytedance.sdk.component.ys.ed edVarYF = jXf.YF();
        com.bytedance.sdk.component.ys.pc.JXf.HFI hfiULe = jXf.uLe();
        if (edVarYF == null || hfiULe == null || !edVarYF.ys() || !ZAy(jXf) || (bitmapZAy = hfiULe.ZAy(edVarYF).ZAy(strCMH)) == null) {
            return true;
        }
        jXf.ZAy();
        zAy.ZAy(new com.bytedance.sdk.component.ys.pc.JXf.pc().ZAy(jXf, bitmapZAy, null, false));
        return false;
    }

    private boolean ZAy(com.bytedance.sdk.component.ys.pc.JXf.JXf jXf) {
        int iQgL = jXf.QgL();
        return iQgL == 1 || iQgL == 2;
    }

    @Override // com.bytedance.sdk.component.ys.pc.ed.HFI
    public String ZAy() {
        return "bitmap_cache";
    }
}
