package com.bytedance.sdk.component.ys.pc.ed;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.sdk.component.utils.par;
import com.bytedance.sdk.component.ys.blP;
import com.bytedance.sdk.component.ys.pc.JXf.ed.ZAy;

/* JADX INFO: loaded from: classes.dex */
public class pc<T> implements HFI {
    private void ed(final com.bytedance.sdk.component.ys.pc.JXf.JXf jXf, final byte[] bArr, final com.bytedance.sdk.component.ys.pc.JXf.ZAy zAy) {
        try {
            new com.bytedance.sdk.component.ys.pc.JXf.ed.ZAy().ZAy(bArr, jXf.uLe(), new ZAy.InterfaceC0093ZAy() { // from class: com.bytedance.sdk.component.ys.pc.ed.pc.2
                @Override // com.bytedance.sdk.component.ys.pc.JXf.ed.ZAy.InterfaceC0093ZAy
                public void ZAy(Drawable drawable) {
                    zAy.ZAy(new com.bytedance.sdk.component.ys.pc.JXf.pc().ZAy(jXf, drawable, null, true));
                }

                @Override // com.bytedance.sdk.component.ys.pc.JXf.ed.ZAy.InterfaceC0093ZAy
                public void ZAy() {
                    zAy.ZAy(1002, "decode gif fail", new Exception("decode gif fail"));
                }

                @Override // com.bytedance.sdk.component.ys.pc.JXf.ed.ZAy.InterfaceC0093ZAy
                public void ZAy(byte[] bArr2) {
                    if (com.bytedance.sdk.component.utils.HFI.ZAy(bArr)) {
                        pc.this.ZAy(jXf, bArr, true, zAy);
                    } else {
                        zAy.ZAy(1001, "result type is gif but data not image", new Exception("gif not image format"));
                    }
                }
            });
        } catch (Throwable th) {
            zAy.ZAy(2000, "decode gif error", th);
        }
    }

    @Override // com.bytedance.sdk.component.ys.pc.ed.HFI
    public boolean ZAy(com.bytedance.sdk.component.ys.pc.JXf.JXf jXf, blP blp, com.bytedance.sdk.component.ys.pc.JXf.ZAy zAy) {
        byte[] bArrBzE = jXf.bzE();
        if (bArrBzE == null) {
            zAy.ZAy(2000, "imageData is empty", new Exception("imageData is empty"));
            return false;
        }
        int iQgL = jXf.QgL();
        jXf.ZAy(bArrBzE.length);
        if (iQgL == 2) {
            boolean z3 = (com.bytedance.sdk.component.utils.HFI.ed(bArrBzE) || par.ZAy(bArrBzE, 0)) ? false : true;
            if (com.bytedance.sdk.component.utils.HFI.ZAy(bArrBzE)) {
                ZAy(jXf, bArrBzE, z3, zAy);
            } else {
                zAy.ZAy(1001, "result type is bit but data not image", new Exception("not image format"));
            }
        } else if (iQgL == 3) {
            zAy.ZAy(new com.bytedance.sdk.component.ys.pc.JXf.pc().ZAy(jXf, bArrBzE, null, com.bytedance.sdk.component.utils.HFI.ed(bArrBzE)));
        } else if (com.bytedance.sdk.component.utils.HFI.ed(bArrBzE)) {
            ed(jXf, bArrBzE, zAy);
        } else if (par.ZAy(bArrBzE, 0)) {
            ZAy(jXf, bArrBzE, zAy);
        } else if (com.bytedance.sdk.component.utils.HFI.ZAy(bArrBzE)) {
            ZAy(jXf, bArrBzE, true, zAy);
        } else {
            zAy.ZAy(1001, "is not supprot image type", new Exception("not supprot image type"));
        }
        return false;
    }

    private void ZAy(final com.bytedance.sdk.component.ys.pc.JXf.JXf jXf, final byte[] bArr, final com.bytedance.sdk.component.ys.pc.JXf.ZAy zAy) {
        try {
            new com.bytedance.sdk.component.ys.pc.JXf.ed.ZAy().ZAy(bArr, new ZAy.InterfaceC0093ZAy() { // from class: com.bytedance.sdk.component.ys.pc.ed.pc.1
                @Override // com.bytedance.sdk.component.ys.pc.JXf.ed.ZAy.InterfaceC0093ZAy
                public void ZAy(Drawable drawable) {
                    zAy.ZAy(new com.bytedance.sdk.component.ys.pc.JXf.pc().ZAy(jXf, drawable, null, false));
                }

                @Override // com.bytedance.sdk.component.ys.pc.JXf.ed.ZAy.InterfaceC0093ZAy
                public void ZAy() {
                    zAy.ZAy(1002, "decode webp animate fail", new Exception("decode webp animate fail"));
                }

                @Override // com.bytedance.sdk.component.ys.pc.JXf.ed.ZAy.InterfaceC0093ZAy
                public void ZAy(byte[] bArr2) {
                    if (com.bytedance.sdk.component.utils.HFI.ZAy(bArr)) {
                        pc.this.ZAy(jXf, bArr, true, zAy);
                    } else {
                        zAy.ZAy(1001, "result type is webp animated but data not image", new Exception("webp animated not image format"));
                    }
                }
            });
        } catch (Throwable th) {
            zAy.ZAy(2000, "decode webp animation error", th);
        }
    }

    @Override // com.bytedance.sdk.component.ys.pc.ed.HFI
    public String ZAy() {
        return "decode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.component.ys.pc.JXf.JXf jXf, byte[] bArr, boolean z3, com.bytedance.sdk.component.ys.pc.JXf.ZAy zAy) {
        try {
            com.bytedance.sdk.component.ys.pc.JXf.HFI hfiULe = jXf.uLe();
            Bitmap bitmapZAy = hfiULe.ZAy(jXf).ZAy(bArr);
            if (bitmapZAy != null) {
                jXf.cMH();
                jXf.ZAy();
                bitmapZAy.getWidth();
                bitmapZAy.getHeight();
                bitmapZAy.getByteCount();
                zAy.ZAy(new com.bytedance.sdk.component.ys.pc.JXf.pc().ZAy(jXf, bitmapZAy, null, false));
                if (z3) {
                    ZAy(jXf.YF(), hfiULe, jXf.cMH(), bitmapZAy);
                    return;
                }
                return;
            }
            jXf.cMH();
            jXf.ZAy();
            zAy.ZAy(1002, "decode failed bitmap null", new Exception("decode failed bitmap null"));
        } catch (Throwable th) {
            jXf.cMH();
            jXf.ZAy();
            zAy.ZAy(1002, "decode failed:" + th.getMessage(), th);
        }
    }

    private void ZAy(com.bytedance.sdk.component.ys.ed edVar, com.bytedance.sdk.component.ys.pc.JXf.HFI hfi, String str, Bitmap bitmap) {
        if (edVar == null || hfi == null || !edVar.ys()) {
            return;
        }
        hfi.ZAy(edVar).ZAy(str, bitmap);
    }
}
