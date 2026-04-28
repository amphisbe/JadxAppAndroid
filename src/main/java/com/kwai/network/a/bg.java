package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class bg extends vf {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final yf f21827A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @Nullable
    public qd<ColorFilter, ColorFilter> f21828B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RectF f21829w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Paint f21830x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float[] f21831y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Path f21832z;

    public bg(pc pcVar, yf yfVar) {
        super(pcVar, yfVar);
        this.f21829w = new RectF();
        Paint paint = new Paint();
        this.f21830x = paint;
        this.f21831y = new float[8];
        this.f21832z = new Path();
        this.f21827A = yfVar;
        paint.setAlpha(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(yfVar.h());
    }

    @Override // com.kwai.network.a.vf, com.kwai.network.a.ne
    public <T> void a(T t10, @Nullable ah<T> ahVar) {
        this.f23498u.a(t10, ahVar);
        if (t10 == tc.f23322x) {
            this.f21828B = ahVar == null ? null : new fe(ahVar);
        }
    }

    @Override // com.kwai.network.a.vf
    public void b(Canvas canvas, Matrix matrix, int i7) {
        int iAlpha = Color.alpha(this.f21827A.f23817l);
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((((iAlpha / 255.0f) * this.f23498u.f22013f.f().intValue()) / 100.0f) * (i7 / 255.0f) * 255.0f);
        this.f21830x.setAlpha(iIntValue);
        qd<ColorFilter, ColorFilter> qdVar = this.f21828B;
        if (qdVar != null) {
            this.f21830x.setColorFilter(qdVar.f());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f21831y;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            yf yfVar = this.f21827A;
            float f5 = yfVar.j;
            fArr[2] = f5;
            fArr[3] = 0.0f;
            fArr[4] = f5;
            float f10 = yfVar.k;
            fArr[5] = f10;
            fArr[6] = 0.0f;
            fArr[7] = f10;
            matrix.mapPoints(fArr);
            this.f21832z.reset();
            Path path = this.f21832z;
            float[] fArr2 = this.f21831y;
            path.moveTo(fArr2[0], fArr2[1]);
            Path path2 = this.f21832z;
            float[] fArr3 = this.f21831y;
            path2.lineTo(fArr3[2], fArr3[3]);
            Path path3 = this.f21832z;
            float[] fArr4 = this.f21831y;
            path3.lineTo(fArr4[4], fArr4[5]);
            Path path4 = this.f21832z;
            float[] fArr5 = this.f21831y;
            path4.lineTo(fArr5[6], fArr5[7]);
            Path path5 = this.f21832z;
            float[] fArr6 = this.f21831y;
            path5.lineTo(fArr6[0], fArr6[1]);
            this.f21832z.close();
            canvas.drawPath(this.f21832z, this.f21830x);
        }
    }

    @Override // com.kwai.network.a.vf, com.kwai.network.a.cd
    public void a(RectF rectF, Matrix matrix) {
        this.f23490m.set(matrix);
        this.f23490m.preConcat(this.f23498u.a());
        RectF rectF2 = this.f21829w;
        yf yfVar = this.f21827A;
        rectF2.set(0.0f, 0.0f, yfVar.j, yfVar.k);
        this.f23490m.mapRect(this.f21829w);
        rectF.set(this.f21829w);
    }
}
