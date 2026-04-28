package p0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;
import q0.C4234a;

/* JADX INFO: loaded from: classes.dex */
public final class r extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4182k f35812b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f35811a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f35813c = 1.0f;

    public r(C4182k c4182k) {
        L.f.d(c4182k, "metadata cannot be null");
        this.f35812b = c4182k;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i7, int i9, float f5, int i10, int i11, int i12, Paint paint) {
        C4179h.a().getClass();
        C4182k c4182k = this.f35812b;
        Y1.h hVar = c4182k.f35785b;
        Typeface typeface = (Typeface) hVar.f8621e;
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        canvas.drawText((char[]) hVar.f8619c, c4182k.f35784a * 2, 2, f5, i11, paint);
        paint.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i7, int i9, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f35811a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        C4182k c4182k = this.f35812b;
        this.f35813c = fAbs / (c4182k.c().a(14) != 0 ? ((ByteBuffer) r8.f5383d).getShort(r1 + r8.f5380a) : (short) 0);
        C4234a c4234aC = c4182k.c();
        int iA = c4234aC.a(14);
        if (iA != 0) {
            ((ByteBuffer) c4234aC.f5383d).getShort(iA + c4234aC.f5380a);
        }
        short s3 = (short) ((c4182k.c().a(12) != 0 ? ((ByteBuffer) r5.f5383d).getShort(r7 + r5.f5380a) : (short) 0) * this.f35813c);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s3;
    }
}
