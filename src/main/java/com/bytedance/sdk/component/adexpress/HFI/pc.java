package com.bytedance.sdk.component.adexpress.HFI;

import Z1.a;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class pc extends View {
    private List<Integer> CjQ;
    private int HFI;
    private List<Integer> JEb;
    private float JXf;
    private float QgL;
    private float TH;
    private int ZAy;
    private int bzE;
    private Paint cMH;
    private int ed;
    private Paint par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18177pc;
    private boolean qQ;
    private float ys;

    public pc(Context context) {
        this(context, null);
    }

    private void JXf() {
        Paint paint = new Paint();
        this.cMH = paint;
        paint.setAntiAlias(true);
        this.cMH.setStrokeWidth(this.bzE);
        this.CjQ.add(255);
        this.JEb.add(0);
        Paint paint2 = new Paint();
        this.par = paint2;
        paint2.setAntiAlias(true);
        this.par.setColor(Color.parseColor("#0FFFFFFF"));
        this.par.setStyle(Paint.Style.FILL);
    }

    public void ZAy() {
        this.qQ = true;
        invalidate();
    }

    public void ed() {
        this.qQ = false;
        this.JEb.clear();
        this.CjQ.clear();
        this.CjQ.add(255);
        this.JEb.add(0);
        invalidate();
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.cMH.setShader(new LinearGradient(this.QgL, 0.0f, this.TH, getMeasuredHeight(), -1, 16777215, Shader.TileMode.CLAMP));
        int i7 = 0;
        while (true) {
            if (i7 >= this.CjQ.size()) {
                break;
            }
            Integer num = this.CjQ.get(i7);
            this.cMH.setAlpha(num.intValue());
            Integer num2 = this.JEb.get(i7);
            if (this.JXf + num2.intValue() < this.ys) {
                canvas.drawCircle(this.QgL, this.TH, this.JXf + num2.intValue(), this.cMH);
            }
            if (num.intValue() > 0 && num2.intValue() < this.ys) {
                this.CjQ.set(i7, Integer.valueOf(num.intValue() - this.HFI > 0 ? num.intValue() - (this.HFI * 3) : 1));
                this.JEb.set(i7, Integer.valueOf(num2.intValue() + this.HFI));
            }
            i7++;
        }
        if (((Integer) a.d(1, this.JEb)).intValue() >= this.ys / this.f18177pc) {
            this.CjQ.add(255);
            this.JEb.add(0);
        }
        if (this.JEb.size() >= 3) {
            this.JEb.remove(0);
            this.CjQ.remove(0);
        }
        this.cMH.setAlpha(255);
        this.cMH.setColor(this.ed);
        canvas.drawCircle(this.QgL, this.TH, this.JXf, this.par);
        if (this.qQ) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        int size = View.MeasureSpec.getSize(i7);
        int size2 = View.MeasureSpec.getSize(i9);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        float f5 = i7 / 2.0f;
        this.QgL = f5;
        this.TH = i9 / 2.0f;
        float f10 = f5 - (this.bzE / 2.0f);
        this.ys = f10;
        this.JXf = f10 / 4.0f;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        if (z3) {
            invalidate();
        }
    }

    public void setColor(int i7) {
        this.ZAy = i7;
    }

    public void setCoreColor(int i7) {
        this.ed = i7;
    }

    public void setCoreRadius(int i7) {
        this.JXf = i7;
    }

    public void setDiffuseSpeed(int i7) {
        this.HFI = i7;
    }

    public void setDiffuseWidth(int i7) {
        this.f18177pc = i7;
    }

    public void setMaxWidth(int i7) {
        this.ys = i7;
    }

    public pc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public pc(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.ZAy = -1;
        this.ed = -65536;
        this.JXf = 18.0f;
        this.f18177pc = 3;
        this.ys = 50.0f;
        this.HFI = 2;
        this.qQ = false;
        this.CjQ = new ArrayList();
        this.JEb = new ArrayList();
        this.bzE = 24;
        JXf();
    }
}
