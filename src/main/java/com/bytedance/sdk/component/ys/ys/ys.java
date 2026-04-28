package com.bytedance.sdk.component.ys.ys;

import Z1.a;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class ys extends ZAy {
    private byte[] ZAy;
    private com.bytedance.sdk.component.ys.HFI ed;

    public ys(byte[] bArr, com.bytedance.sdk.component.ys.HFI hfi) {
        this.ZAy = bArr;
        this.ed = hfi;
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public void ZAy(com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        com.bytedance.sdk.component.ys.JXf.HFI hfiYF = jXf.YF();
        com.bytedance.sdk.component.ys.JXf.ed.ZAy ZAy = hfiYF.ZAy(jXf);
        try {
            jXf.nZD();
            Bitmap bitmapZAy = ZAy.ZAy(this.ZAy);
            if (bitmapZAy == null) {
                ZAy(1002, "decode failed bitmap null", null, jXf);
                return;
            }
            jXf.ZAy(new TH(bitmapZAy, this.ed, false));
            hfiYF.ZAy(jXf.blP()).ZAy(jXf.cMH(), bitmapZAy);
        } catch (Throwable th) {
            ZAy(1002, a.n(new StringBuilder("decode failed:"), th), th, jXf);
        }
    }

    private void ZAy(int i7, String str, Throwable th, com.bytedance.sdk.component.ys.JXf.JXf jXf) {
        if (this.ed == null) {
            jXf.ZAy(new par());
        } else {
            jXf.ZAy(new CjQ(i7, str, th));
        }
    }

    @Override // com.bytedance.sdk.component.ys.ys.JEb
    public String ZAy() {
        return "decode";
    }
}
