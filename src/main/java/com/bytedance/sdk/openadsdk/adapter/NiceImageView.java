package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import com.bytedance.sdk.openadsdk.core.ys.pc;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class NiceImageView extends pc {
    private int CjQ;
    private int GEA;
    private int HFI;
    private int JEb;
    private boolean JXf;
    private int NJ;
    private int QgL;
    private int TH;
    private RectF VN;
    private final float[] YF;
    private final Context ZAy;
    private final float[] blP;
    private final Xfermode bzE;
    private int cMH;
    private boolean ed;
    private final Path hjQ;
    private final Paint lw;
    private final RectF nZD;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18372pc;
    private int qQ;
    private float uLe;
    private Path ycf;
    private int ys;

    public NiceImageView(Context context) {
        this(context, null);
    }

    private void JXf() {
        if (this.ed) {
            return;
        }
        int i7 = 0;
        if (this.CjQ <= 0) {
            float[] fArr = this.YF;
            int i9 = this.JEb;
            float f5 = i9;
            fArr[1] = f5;
            fArr[0] = f5;
            int i10 = this.cMH;
            float f10 = i10;
            fArr[3] = f10;
            fArr[2] = f10;
            int i11 = this.QgL;
            float f11 = i11;
            fArr[5] = f11;
            fArr[4] = f11;
            int i12 = this.par;
            float f12 = i12;
            fArr[7] = f12;
            fArr[6] = f12;
            float[] fArr2 = this.blP;
            int i13 = this.f18372pc;
            float f13 = i9 - (i13 / 2.0f);
            fArr2[1] = f13;
            fArr2[0] = f13;
            float f14 = i10 - (i13 / 2.0f);
            fArr2[3] = f14;
            fArr2[2] = f14;
            float f15 = i11 - (i13 / 2.0f);
            fArr2[5] = f15;
            fArr2[4] = f15;
            float f16 = i12 - (i13 / 2.0f);
            fArr2[7] = f16;
            fArr2[6] = f16;
            return;
        }
        while (true) {
            float[] fArr3 = this.YF;
            if (i7 >= fArr3.length) {
                return;
            }
            int i14 = this.CjQ;
            fArr3[i7] = i14;
            this.blP[i7] = i14 - (this.f18372pc / 2.0f);
            i7++;
        }
    }

    private void ZAy(Canvas canvas) {
        if (!this.ed) {
            int i7 = this.f18372pc;
            if (i7 > 0) {
                ZAy(canvas, i7, this.ys, this.nZD, this.YF);
                return;
            }
            return;
        }
        int i9 = this.f18372pc;
        if (i9 > 0) {
            ZAy(canvas, i9, this.ys, this.uLe - (i9 / 2.0f));
        }
        int i10 = this.HFI;
        if (i10 > 0) {
            ZAy(canvas, i10, this.qQ, (this.uLe - this.f18372pc) - (i10 / 2.0f));
        }
    }

    private void ed() {
        if (!this.ed) {
            this.VN.set(0.0f, 0.0f, this.GEA, this.NJ);
            if (this.JXf) {
                this.VN = this.nZD;
                return;
            }
            return;
        }
        float fMin = Math.min(this.GEA, this.NJ) / 2.0f;
        this.uLe = fMin;
        RectF rectF = this.VN;
        int i7 = this.GEA;
        int i9 = this.NJ;
        rectF.set((i7 / 2.0f) - fMin, (i9 / 2.0f) - fMin, (i7 / 2.0f) + fMin, (i9 / 2.0f) + fMin);
    }

    private void pc() {
        if (this.ed) {
            return;
        }
        this.HFI = 0;
    }

    public void isCircle(boolean z3) {
        this.ed = z3;
        pc();
        ed();
        invalidate();
    }

    public void isCoverSrc(boolean z3) {
        this.JXf = z3;
        ed();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.saveLayer(this.VN, null, 31);
        if (!this.JXf) {
            int i7 = this.GEA;
            int i9 = this.f18372pc;
            int i10 = this.HFI;
            int i11 = this.NJ;
            canvas.scale((((i7 - (i9 * 2)) - (i10 * 2)) * 1.0f) / i7, (((i11 - (i9 * 2)) - (i10 * 2)) * 1.0f) / i11, i7 / 2.0f, i11 / 2.0f);
        }
        super.onDraw(canvas);
        this.lw.reset();
        this.hjQ.reset();
        if (this.ed) {
            this.hjQ.addCircle(this.GEA / 2.0f, this.NJ / 2.0f, this.uLe, Path.Direction.CCW);
        } else {
            this.hjQ.addRoundRect(this.VN, this.blP, Path.Direction.CCW);
        }
        this.lw.setAntiAlias(true);
        this.lw.setStyle(Paint.Style.FILL);
        this.lw.setXfermode(this.bzE);
        if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.hjQ, this.lw);
        } else {
            this.ycf.addRect(this.VN, Path.Direction.CCW);
            this.ycf.op(this.hjQ, Path.Op.DIFFERENCE);
            canvas.drawPath(this.ycf, this.lw);
        }
        this.lw.setXfermode(null);
        int i12 = this.TH;
        if (i12 != 0) {
            this.lw.setColor(i12);
            canvas.drawPath(this.hjQ, this.lw);
        }
        canvas.restore();
        ZAy(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        this.GEA = i7;
        this.NJ = i9;
        ZAy();
        ed();
    }

    public void setBorderColor(int i7) {
        this.ys = i7;
        invalidate();
    }

    public void setBorderWidth(int i7) {
        this.f18372pc = DZJ.ed(this.ZAy, i7);
        ZAy(false);
    }

    public void setCornerBottomLeftRadius(int i7) {
        this.par = DZJ.ed(this.ZAy, i7);
        ZAy(true);
    }

    public void setCornerBottomRightRadius(int i7) {
        this.QgL = DZJ.ed(this.ZAy, i7);
        ZAy(true);
    }

    public void setCornerRadius(int i7) {
        this.CjQ = DZJ.ed(this.ZAy, i7);
        ZAy(false);
    }

    public void setCornerTopLeftRadius(int i7) {
        this.JEb = DZJ.ed(this.ZAy, i7);
        ZAy(true);
    }

    public void setCornerTopRightRadius(int i7) {
        this.cMH = DZJ.ed(this.ZAy, i7);
        ZAy(true);
    }

    public void setInnerBorderColor(int i7) {
        this.qQ = i7;
        invalidate();
    }

    public void setInnerBorderWidth(int i7) {
        this.HFI = DZJ.ed(this.ZAy, i7);
        pc();
        invalidate();
    }

    public void setMaskColor(int i7) {
        this.TH = i7;
        invalidate();
    }

    public NiceImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NiceImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.ys = -1;
        this.qQ = -1;
        this.ZAy = context;
        this.CjQ = DZJ.ed(context, 10.0f);
        this.YF = new float[8];
        this.blP = new float[8];
        this.nZD = new RectF();
        this.VN = new RectF();
        this.lw = new Paint();
        this.hjQ = new Path();
        if (Build.VERSION.SDK_INT <= 27) {
            this.bzE = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        } else {
            this.bzE = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            this.ycf = new Path();
        }
        JXf();
        pc();
    }

    private void ZAy(Canvas canvas, int i7, int i9, float f5) {
        ZAy(i7, i9);
        this.hjQ.addCircle(this.GEA / 2.0f, this.NJ / 2.0f, f5, Path.Direction.CCW);
        canvas.drawPath(this.hjQ, this.lw);
    }

    private void ZAy(Canvas canvas, int i7, int i9, RectF rectF, float[] fArr) {
        ZAy(i7, i9);
        this.hjQ.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.hjQ, this.lw);
    }

    private void ZAy(int i7, int i9) {
        this.hjQ.reset();
        this.lw.setStrokeWidth(i7);
        this.lw.setColor(i9);
        this.lw.setStyle(Paint.Style.STROKE);
    }

    private void ZAy() {
        if (this.ed) {
            return;
        }
        RectF rectF = this.nZD;
        int i7 = this.f18372pc;
        rectF.set(i7 / 2.0f, i7 / 2.0f, this.GEA - (i7 / 2.0f), this.NJ - (i7 / 2.0f));
    }

    private void ZAy(boolean z3) {
        if (z3) {
            this.CjQ = 0;
        }
        JXf();
        ZAy();
        invalidate();
    }
}
