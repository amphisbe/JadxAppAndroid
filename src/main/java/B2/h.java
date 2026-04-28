package B2;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class h implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X2.c f477b = new X2.c();

    @Override // B2.e
    public final void b(MessageDigest messageDigest) {
        int i7 = 0;
        while (true) {
            X2.c cVar = this.f477b;
            if (i7 >= cVar.f36573c) {
                return;
            }
            g gVar = (g) cVar.i(i7);
            Object objM = this.f477b.m(i7);
            f fVar = gVar.f474b;
            if (gVar.f476d == null) {
                gVar.f476d = gVar.f475c.getBytes(e.f471a);
            }
            fVar.b(gVar.f476d, objM, messageDigest);
            i7++;
        }
    }

    public final Object c(g gVar) {
        X2.c cVar = this.f477b;
        return cVar.containsKey(gVar) ? cVar.getOrDefault(gVar, null) : gVar.f473a;
    }

    @Override // B2.e
    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f477b.equals(((h) obj).f477b);
        }
        return false;
    }

    @Override // B2.e
    public final int hashCode() {
        return this.f477b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f477b + '}';
    }
}
