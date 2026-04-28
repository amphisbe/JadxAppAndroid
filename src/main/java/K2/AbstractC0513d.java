package K2;

import android.graphics.Bitmap;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: K2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0513d implements B2.l {
    @Override // B2.l
    public final D2.B a(com.bumptech.glide.f fVar, D2.B b8, int i7, int i9) {
        if (!X2.m.h(i7, i9)) {
            throw new IllegalArgumentException(AbstractC4549a.f("Cannot apply transformation on width: ", i7, " or height: ", i9, " less than or equal to zero and not Target.SIZE_ORIGINAL"));
        }
        E2.a aVar = com.bumptech.glide.b.b(fVar).f16563a;
        Bitmap bitmap = (Bitmap) b8.get();
        if (i7 == Integer.MIN_VALUE) {
            i7 = bitmap.getWidth();
        }
        if (i9 == Integer.MIN_VALUE) {
            i9 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(aVar, bitmap, i7, i9);
        return bitmap.equals(bitmapC) ? b8 : C0512c.a(aVar, bitmapC);
    }

    public abstract Bitmap c(E2.a aVar, Bitmap bitmap, int i7, int i9);
}
