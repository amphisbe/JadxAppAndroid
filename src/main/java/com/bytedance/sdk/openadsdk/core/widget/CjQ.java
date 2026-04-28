package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends View {
    private static final int[] ZAy = {Color.parseColor("#1AFFFFFF"), Color.parseColor("#4DFFFFFF"), Color.parseColor("#99FFFFFF")};
    private int CjQ;
    private final Paint HFI;
    private int JEb;
    private final RectF JXf;
    private final RectF ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final ArrayList<ZAy> f18595pc;
    private int qQ;
    private final Paint ys;

    public static final class ZAy {
        float JXf;
        public Paint ZAy;
        public float ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        float f18596pc;

        public ZAy(Paint paint, float f5, float f10, float f11) {
            this.ZAy = paint;
            this.ed = f5;
            this.JXf = f10;
            this.f18596pc = f11;
        }
    }

    public CjQ(Context context) {
        super(context);
        this.ed = new RectF();
        this.JXf = new RectF();
        this.f18595pc = new ArrayList<>();
        this.HFI = new Paint();
        Paint paint = new Paint();
        this.ys = paint;
        paint.setColor(Color.parseColor("#D9D9D9"));
    }

    private void ZAy() {
        if (this.qQ <= 0) {
            return;
        }
        int width = (int) (((this.CjQ * 1.0f) / 100.0f) * getWidth());
        this.JXf.right = Math.max(this.JEb, width);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.ed;
        int i7 = this.qQ;
        canvas.drawRoundRect(rectF, i7, i7, this.ys);
        RectF rectF2 = this.JXf;
        int i9 = this.qQ;
        canvas.drawRoundRect(rectF2, i9, i9, this.HFI);
        int iSave = canvas.save();
        canvas.translate(this.JXf.right - this.JEb, 0.0f);
        for (ZAy zAy : this.f18595pc) {
            canvas.drawCircle(zAy.JXf, zAy.f18596pc, zAy.ed, zAy.ZAy);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        int i12 = i9 / 2;
        this.qQ = i12;
        this.JEb = i12 * 5;
        float f5 = i7;
        float f10 = i9;
        this.ed.set(0.0f, 0.0f, f5, f10);
        this.JXf.set(0.0f, 0.0f, 0.0f, f10);
        this.HFI.setShader(new LinearGradient(0.0f, 0.0f, f5, f10, new int[]{Color.parseColor("#90C0FF"), Color.parseColor("#196BE4")}, (float[]) null, Shader.TileMode.CLAMP));
        this.f18595pc.clear();
        float f11 = this.qQ / 4.0f;
        for (int i13 : ZAy) {
            Paint paint = new Paint();
            paint.setColor(i13);
            this.f18595pc.add(new ZAy(paint, this.qQ / 2.0f, f11, f10 / 2.0f));
            f11 += (this.qQ / 2.0f) * 3.0f;
        }
        ZAy();
    }

    public void setProgress(int i7) {
        int i9 = this.CjQ;
        if (i9 == i7) {
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        } else if (i7 > 100) {
            i7 = 100;
        }
        if (i9 == i7) {
            return;
        }
        this.CjQ = i7;
        ZAy();
    }
}
