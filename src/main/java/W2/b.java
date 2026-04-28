package W2;

import B2.e;
import X2.g;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class b implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8086b;

    public b(Object obj) {
        g.c(obj, "Argument must not be null");
        this.f8086b = obj;
    }

    @Override // B2.e
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(this.f8086b.toString().getBytes(e.f471a));
    }

    @Override // B2.e
    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f8086b.equals(((b) obj).f8086b);
        }
        return false;
    }

    @Override // B2.e
    public final int hashCode() {
        return this.f8086b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f8086b + '}';
    }
}
