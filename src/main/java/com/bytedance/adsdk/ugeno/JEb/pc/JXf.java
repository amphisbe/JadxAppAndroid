package com.bytedance.adsdk.ugeno.JEb.pc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.ZAy;
import com.bytedance.adsdk.ugeno.core.HFI;
import com.bytedance.adsdk.ugeno.core.par;
import com.bytedance.adsdk.ugeno.qQ.CjQ;
import com.bytedance.adsdk.ugeno.qQ.pc;
import com.bytedance.adsdk.ugeno.ys;
import com.google.android.gms.internal.consent_sdk.a;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends com.bytedance.adsdk.ugeno.ed.JXf<ZAy> {
    protected boolean DE;
    private float JA;
    protected ImageView.ScaleType JJJ;
    protected String NfI;
    protected String ZAy;
    private float gK;
    private int tnr;

    public JXf(Context context) {
        super(context);
        this.JJJ = ImageView.ScaleType.FIT_XY;
        this.tnr = -1;
        this.JA = -1.0f;
        this.gK = -1.0f;
    }

    private void JEb() {
        if (TextUtils.isEmpty(this.ZAy)) {
            return;
        }
        ((ZAy) this.ys).setImageDrawable(null);
        if (this.ZAy.startsWith("local://")) {
            try {
                String strReplace = this.ZAy.replace("local://", "");
                if (TextUtils.equals(JXf(), "raw")) {
                    ((ZAy) this.ys).setImageResource(pc.ZAy(this.ed, strReplace));
                    return;
                } else {
                    ((ZAy) this.ys).setImageResource(pc.ed(this.ed, strReplace));
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        if (!this.ZAy.startsWith("@")) {
            cMH();
            return;
        }
        try {
            ((ZAy) this.ys).setImageResource(Integer.parseInt(this.ZAy.substring(1)));
        } catch (Exception unused2) {
        }
    }

    private void cMH() {
        if (this.JA > 0.0f) {
            ys.ZAy().ed().ZAy(this.JEb, this.ZAy, new ZAy.InterfaceC0058ZAy() { // from class: com.bytedance.adsdk.ugeno.JEb.pc.JXf.1
                @Override // com.bytedance.adsdk.ugeno.ZAy.InterfaceC0058ZAy
                public void ZAy(Bitmap bitmap) {
                    if (bitmap == null) {
                        if (((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).bhT != null) {
                            HFI unused = ((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).bhT;
                            return;
                        }
                        return;
                    }
                    if (((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).bhT != null) {
                        HFI unused2 = ((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).bhT;
                    }
                    final Bitmap bitmapZAy = CjQ.ZAy(((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).ed, bitmap, (int) JXf.this.JA);
                    if (bitmapZAy != null) {
                        CjQ.ZAy(new Runnable() { // from class: com.bytedance.adsdk.ugeno.JEb.pc.JXf.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((ZAy) ((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).ys).setImageBitmap(bitmapZAy);
                            }
                        });
                    }
                    JXf jXf = JXf.this;
                    if (jXf.DE || jXf.gK > 0.0f) {
                        Bitmap bitmapZAy2 = CjQ.ZAy(((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).ed, bitmap, JXf.this.gK > 0.0f ? (int) JXf.this.gK : 10);
                        if (bitmapZAy2 != null) {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).ed.getResources(), bitmapZAy2);
                            CjQ.ZAy(new Runnable() { // from class: com.bytedance.adsdk.ugeno.JEb.pc.JXf.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((ZAy) ((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).ys).setBackground(bitmapDrawable);
                                }
                            });
                        }
                    }
                }
            });
            return;
        }
        com.bytedance.adsdk.ugeno.ZAy zAyEd = ys.ZAy().ed();
        par parVar = this.JEb;
        String str = this.ZAy;
        T t10 = this.ys;
        zAyEd.ZAy(parVar, str, (ImageView) t10, ((ZAy) t10).getWidth(), ((ZAy) this.ys).getHeight(), new ZAy.InterfaceC0058ZAy() { // from class: com.bytedance.adsdk.ugeno.JEb.pc.JXf.2
            @Override // com.bytedance.adsdk.ugeno.ZAy.InterfaceC0058ZAy
            public void ZAy(Bitmap bitmap) {
                if (bitmap == null) {
                    if (((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).bhT != null) {
                        HFI unused = ((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).bhT;
                    }
                } else if (((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).bhT != null) {
                    HFI unused2 = ((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).bhT;
                }
            }
        });
        if (this.DE || this.gK > 0.0f) {
            ys.ZAy().ed().ZAy(this.JEb, this.ZAy, new ZAy.InterfaceC0058ZAy() { // from class: com.bytedance.adsdk.ugeno.JEb.pc.JXf.3
                @Override // com.bytedance.adsdk.ugeno.ZAy.InterfaceC0058ZAy
                public void ZAy(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    final Bitmap bitmapZAy = CjQ.ZAy(((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).ed, bitmap, JXf.this.gK > 0.0f ? (int) JXf.this.gK : 10);
                    CjQ.ZAy(new Runnable() { // from class: com.bytedance.adsdk.ugeno.JEb.pc.JXf.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (bitmapZAy != null) {
                                ((ZAy) ((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).ys).setBackground(new BitmapDrawable(((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).ed.getResources(), bitmapZAy));
                            }
                        }
                    });
                }
            });
        }
    }

    private ImageView.ScaleType par(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.getClass();
        switch (str) {
            case "center":
                return ImageView.ScaleType.CENTER;
            case "fitEnd":
                return ImageView.ScaleType.FIT_END;
            case "fitStart":
                return ImageView.ScaleType.FIT_START;
            case "centerInside":
                return ImageView.ScaleType.CENTER_INSIDE;
            case "fit":
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
            case "fitXY":
            default:
                return scaleType;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf, com.bytedance.adsdk.ugeno.pc
    public void CjQ() {
        super.CjQ();
        Drawable drawable = ((ZAy) this.ys).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !a.s(drawable)) {
            return;
        }
        a.g(drawable).stop();
    }

    public String JXf() {
        return this.NfI;
    }

    public void QgL(String str) {
        this.ZAy = str;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        super.ed();
        JEb();
        ((ZAy) this.ys).setScaleType(this.JJJ);
        ((ZAy) this.ys).setBorderColor(this.Zei);
        ((ZAy) this.ys).setCornerRadius(this.XC);
        ((ZAy) this.ys).setBorderWidth(this.bkN);
        int i7 = this.tnr;
        if (i7 != -1) {
            ((ZAy) this.ys).setColorFilter(i7);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    /* JADX INFO: renamed from: pc, reason: merged with bridge method [inline-methods] */
    public ZAy ZAy() {
        ZAy zAy = new ZAy(this.ed);
        zAy.ZAy(this);
        return zAy;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf, com.bytedance.adsdk.ugeno.pc
    public void qQ() {
        super.qQ();
        ((ZAy) this.ys).post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.JEb.pc.JXf.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawable = ((ZAy) ((com.bytedance.adsdk.ugeno.ed.JXf) JXf.this).ys).getDrawable();
                if (Build.VERSION.SDK_INT < 28 || !a.s(drawable)) {
                    return;
                }
                a.g(drawable).start();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.ZAy(str, str2);
        str.getClass();
        switch (str) {
            case "scaleMode":
            case "scaleType":
                this.JJJ = par(str2);
                break;
            case "imageBlur":
                this.JA = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, -1.0f);
                break;
            case "isBgGaussianBlur":
                this.DE = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, false);
                break;
            case "src":
                this.ZAy = str2;
                break;
            case "tintColor":
                this.tnr = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2);
                break;
            case "imageBgBlur":
                this.gK = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, -1.0f);
                break;
        }
    }
}
