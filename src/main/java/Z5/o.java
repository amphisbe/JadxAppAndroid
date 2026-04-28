package Z5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f8838c;

    public o(q qVar) {
        this.f8838c = qVar;
    }

    @Override // Z5.t
    public final void a(Matrix matrix, Y5.a aVar, int i7, Canvas canvas) {
        q qVar = this.f8838c;
        float f5 = qVar.f8847f;
        float f10 = qVar.f8848g;
        RectF rectF = new RectF(qVar.f8843b, qVar.f8844c, qVar.f8845d, qVar.f8846e);
        aVar.getClass();
        boolean z3 = f10 < 0.0f;
        Path path = aVar.f8638g;
        int[] iArr = Y5.a.k;
        if (z3) {
            iArr[0] = 0;
            iArr[1] = aVar.f8637f;
            iArr[2] = aVar.f8636e;
            iArr[3] = aVar.f8635d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f5, f10);
            path.close();
            float f11 = -i7;
            rectF.inset(f11, f11);
            iArr[0] = 0;
            iArr[1] = aVar.f8635d;
            iArr[2] = aVar.f8636e;
            iArr[3] = aVar.f8637f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f12 = 1.0f - (i7 / fWidth);
        float[] fArr = Y5.a.f8631l;
        fArr[1] = f12;
        fArr[2] = ((1.0f - f12) / 2.0f) + f12;
        RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP);
        Paint paint = aVar.f8633b;
        paint.setShader(radialGradient);
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z3) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, aVar.f8639h);
        }
        canvas.drawArc(rectF, f5, f10, true, paint);
        canvas.restore();
    }
}
