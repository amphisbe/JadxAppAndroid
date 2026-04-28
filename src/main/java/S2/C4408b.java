package s2;

import I4.d;
import J9.j;
import M4.l;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import kotlin.jvm.internal.Intrinsics;
import q2.C4244a;
import q2.C4249f;

/* JADX INFO: renamed from: s2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4408b implements InterfaceC4409c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f37235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f37236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f37237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f37238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37239e;

    public C4408b(float f5, float f10, float f11, float f12) {
        this.f37235a = f5;
        this.f37236b = f10;
        this.f37237c = f11;
        this.f37238d = f12;
        if (f5 < 0.0f || f10 < 0.0f || f11 < 0.0f || f12 < 0.0f) {
            throw new IllegalArgumentException("All radii must be >= 0.");
        }
        this.f37239e = C4408b.class.getName() + '-' + f5 + ',' + f10 + ',' + f11 + ',' + f12;
    }

    @Override // s2.InterfaceC4409c
    public final Bitmap a(Bitmap bitmap, C4249f c4249f) {
        j jVar;
        Paint paint = new Paint(3);
        if (Intrinsics.areEqual(c4249f, C4249f.f36172c)) {
            jVar = new j(Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        } else {
            d dVar = c4249f.f36173a;
            boolean z3 = dVar instanceof C4244a;
            d dVar2 = c4249f.f36174b;
            if (z3 && (dVar2 instanceof C4244a)) {
                jVar = new j(Integer.valueOf(((C4244a) dVar).f36167b), Integer.valueOf(((C4244a) dVar2).f36167b));
            } else {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                d dVar3 = c4249f.f36173a;
                double dB = d.b(width, height, dVar3 instanceof C4244a ? ((C4244a) dVar3).f36167b : Integer.MIN_VALUE, dVar2 instanceof C4244a ? ((C4244a) dVar2).f36167b : Integer.MIN_VALUE, 1);
                jVar = new j(Integer.valueOf(l.A(((double) bitmap.getWidth()) * dB)), Integer.valueOf(l.A(dB * ((double) bitmap.getHeight()))));
            }
        }
        int iIntValue = ((Number) jVar.f4471a).intValue();
        int iIntValue2 = ((Number) jVar.f4472b).intValue();
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iIntValue, iIntValue2, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        Matrix matrix = new Matrix();
        float fB = (float) d.b(bitmap.getWidth(), bitmap.getHeight(), iIntValue, iIntValue2, 1);
        float f5 = 2;
        matrix.setTranslate((iIntValue - (bitmap.getWidth() * fB)) / f5, (iIntValue2 - (bitmap.getHeight() * fB)) / f5);
        matrix.preScale(fB, fB);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        float f10 = this.f37235a;
        float f11 = this.f37236b;
        float f12 = this.f37238d;
        float f13 = this.f37237c;
        float[] fArr = {f10, f10, f11, f11, f12, f12, f13, f13};
        RectF rectF = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        Path path = new Path();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    @Override // s2.InterfaceC4409c
    public final String b() {
        return this.f37239e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4408b) {
            C4408b c4408b = (C4408b) obj;
            if (this.f37235a == c4408b.f37235a && this.f37236b == c4408b.f37236b && this.f37237c == c4408b.f37237c && this.f37238d == c4408b.f37238d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f37238d) + ((Float.hashCode(this.f37237c) + ((Float.hashCode(this.f37236b) + (Float.hashCode(this.f37235a) * 31)) * 31)) * 31);
    }
}
