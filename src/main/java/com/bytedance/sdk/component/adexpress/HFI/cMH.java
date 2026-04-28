package com.bytedance.sdk.component.adexpress.HFI;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class cMH extends com.bytedance.adsdk.ed.HFI {
    private Map<String, Bitmap> ZAy;
    private String ed;

    public static class ZAy implements com.bytedance.sdk.component.ys.NJ {
        private final String JXf;
        private final WeakReference<cMH> ZAy;
        private final com.bytedance.adsdk.ed.cMH ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final Map<String, Bitmap> f18171pc;

        public ZAy(cMH cmh, com.bytedance.adsdk.ed.cMH cmh2, String str, Map<String, Bitmap> map) {
            this.ZAy = new WeakReference<>(cmh);
            this.ed = cmh2;
            this.JXf = str;
            this.f18171pc = map;
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(int i7, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(com.bytedance.sdk.component.ys.par parVar) {
            Object objEd = parVar.ed();
            if (objEd instanceof Bitmap) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap((Bitmap) objEd, this.ed.ZAy(), this.ed.ed(), false);
                this.f18171pc.put(this.JXf, bitmapCreateScaledBitmap);
                cMH cmh = this.ZAy.get();
                if (cmh != null) {
                    cmh.ZAy(this.ed.CjQ(), bitmapCreateScaledBitmap);
                }
            }
        }
    }

    public cMH(Context context) {
        super(context);
        this.ZAy = new HashMap();
    }

    public void CjQ() {
        if (TextUtils.isEmpty(this.ed)) {
            return;
        }
        setProgress(0.0f);
        ZAy(true);
        setAnimationFromUrl(this.ed);
        setImageAssetDelegate(new com.bytedance.adsdk.ed.pc() { // from class: com.bytedance.sdk.component.adexpress.HFI.cMH.1
            @Override // com.bytedance.adsdk.ed.pc
            public Bitmap ZAy(final com.bytedance.adsdk.ed.cMH cmh) {
                final String strCjQ = cmh.CjQ();
                String strCMH = cmh.cMH();
                String strJEb = cmh.JEb();
                if (TextUtils.equals(strCjQ, "image_0") && TextUtils.equals(strJEb, "Lark20201123-180048_2.png")) {
                    strJEb = "hand.png";
                }
                Bitmap bitmap = (Bitmap) cMH.this.ZAy.get(strCjQ);
                if (bitmap != null) {
                    return bitmap;
                }
                if (TextUtils.isEmpty(strCMH) || !TextUtils.isEmpty(strJEb)) {
                    strCMH = (TextUtils.isEmpty(strJEb) || !TextUtils.isEmpty(strCMH)) ? (TextUtils.isEmpty(strJEb) || TextUtils.isEmpty(strCMH)) ? "" : AbstractC3879d.m(strCMH, strJEb) : strJEb;
                }
                if (TextUtils.isEmpty(strCMH)) {
                    return null;
                }
                com.bytedance.sdk.component.ys.cMH cmhZAy = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().ys().ZAy(strCMH).JXf(2).ZAy(new com.bytedance.sdk.component.ys.CjQ() { // from class: com.bytedance.sdk.component.adexpress.HFI.cMH.1.1
                    @Override // com.bytedance.sdk.component.ys.CjQ
                    public Bitmap ZAy(Bitmap bitmap2) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, cmh.ZAy(), cmh.ed(), false);
                        cMH.this.ZAy.put(strCjQ, bitmapCreateScaledBitmap);
                        return bitmapCreateScaledBitmap;
                    }
                });
                cMH cmh2 = cMH.this;
                cmhZAy.ZAy(new ZAy(cmh2, cmh, strCjQ, cmh2.ZAy));
                return (Bitmap) cMH.this.ZAy.get(strCjQ);
            }
        });
        ZAy();
    }

    public void setAnimationsLoop(boolean z3) {
    }

    public void setData(Map<String, String> map) {
    }

    public void setImageLottieTosPath(String str) {
        this.ed = str;
    }

    public void setLottieAdDescMaxLength(int i7) {
    }

    public void setLottieAdTitleMaxLength(int i7) {
    }

    public void setLottieAppNameMaxLength(int i7) {
    }
}
