package K2;

import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class s implements B2.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B2.l f4663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4664c;

    public s(B2.l lVar, boolean z3) {
        this.f4663b = lVar;
        this.f4664c = z3;
    }

    @Override // B2.l
    public final D2.B a(com.bumptech.glide.f fVar, D2.B b8, int i7, int i9) {
        E2.a aVar = com.bumptech.glide.b.b(fVar).f16563a;
        Drawable drawable = (Drawable) b8.get();
        C0512c c0512cA = r.a(aVar, drawable, i7, i9);
        if (c0512cA != null) {
            D2.B bA = this.f4663b.a(fVar, c0512cA, i7, i9);
            if (!bA.equals(c0512cA)) {
                return new C0512c(fVar.getResources(), bA);
            }
            bA.recycle();
            return b8;
        }
        if (!this.f4664c) {
            return b8;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // B2.e
    public final void b(MessageDigest messageDigest) {
        this.f4663b.b(messageDigest);
    }

    @Override // B2.e
    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            return this.f4663b.equals(((s) obj).f4663b);
        }
        return false;
    }

    @Override // B2.e
    public final int hashCode() {
        return this.f4663b.hashCode();
    }
}
