package Z5;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f8839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8841e;

    public p(r rVar, float f5, float f10) {
        this.f8839c = rVar;
        this.f8840d = f5;
        this.f8841e = f10;
    }

    @Override // Z5.t
    public final void a(Matrix matrix, Y5.a aVar, int i7, Canvas canvas) {
        r rVar = this.f8839c;
        float f5 = rVar.f8850c;
        float f10 = this.f8841e;
        float f11 = rVar.f8849b;
        float f12 = this.f8840d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f5 - f10, f11 - f12), 0.0f);
        Matrix matrix2 = this.f8853a;
        matrix2.set(matrix);
        matrix2.preTranslate(f12, f10);
        matrix2.preRotate(b());
        aVar.getClass();
        rectF.bottom += i7;
        rectF.offset(0.0f, -i7);
        int[] iArr = Y5.a.f8630i;
        iArr[0] = aVar.f8637f;
        iArr[1] = aVar.f8636e;
        iArr[2] = aVar.f8635d;
        Paint paint = aVar.f8634c;
        float f13 = rectF.left;
        paint.setShader(new LinearGradient(f13, rectF.top, f13, rectF.bottom, iArr, Y5.a.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        r rVar = this.f8839c;
        return (float) Math.toDegrees(Math.atan((rVar.f8850c - this.f8841e) / (rVar.f8849b - this.f8840d)));
    }
}
