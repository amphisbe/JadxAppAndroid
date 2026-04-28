package O2;

import B2.l;
import D2.B;
import K2.C0512c;
import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class c implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f6073b;

    public c(l lVar) {
        X2.g.c(lVar, "Argument must not be null");
        this.f6073b = lVar;
    }

    @Override // B2.l
    public final B a(com.bumptech.glide.f fVar, B b8, int i7, int i9) {
        b bVar = (b) b8.get();
        B c0512c = new C0512c(com.bumptech.glide.b.b(fVar).f16563a, ((g) bVar.f6064a.f5245b).f6092l);
        l lVar = this.f6073b;
        B bA = lVar.a(fVar, c0512c, i7, i9);
        if (!c0512c.equals(bA)) {
            c0512c.recycle();
        }
        ((g) bVar.f6064a.f5245b).c(lVar, (Bitmap) bA.get());
        return b8;
    }

    @Override // B2.e
    public final void b(MessageDigest messageDigest) {
        this.f6073b.b(messageDigest);
    }

    @Override // B2.e
    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f6073b.equals(((c) obj).f6073b);
        }
        return false;
    }

    @Override // B2.e
    public final int hashCode() {
        return this.f6073b.hashCode();
    }
}
