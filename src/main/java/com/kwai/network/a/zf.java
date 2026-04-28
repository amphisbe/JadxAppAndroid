package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes3.dex */
public class zf extends vf {
    public zf(pc pcVar, yf yfVar) {
        super(pcVar, yfVar);
    }

    @Override // com.kwai.network.a.vf, com.kwai.network.a.cd
    public void a(RectF rectF, Matrix matrix) {
        this.f23490m.set(matrix);
        this.f23490m.preConcat(this.f23498u.a());
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // com.kwai.network.a.vf
    public void b(Canvas canvas, Matrix matrix, int i7) {
    }
}
