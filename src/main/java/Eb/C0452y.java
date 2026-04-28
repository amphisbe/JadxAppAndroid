package Eb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0452y extends Z {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Cb.l f2563l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final J9.n f2564m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0452y(String name, int i7) {
        super(name, null, i7);
        Intrinsics.checkNotNullParameter(name, "name");
        this.f2563l = Cb.l.f1094d;
        this.f2564m = C8.a.l(new C0451x(i7, name, this));
    }

    @Override // Eb.Z
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Cb.g)) {
            return false;
        }
        Cb.g gVar = (Cb.g) obj;
        if (gVar.getKind() != Cb.l.f1094d) {
            return false;
        }
        return Intrinsics.areEqual(this.f2475a, gVar.h()) && Intrinsics.areEqual(X.b(this), X.b(gVar));
    }

    @Override // Eb.Z, Cb.g
    public final Cb.g g(int i7) {
        return ((Cb.g[]) this.f2564m.getValue())[i7];
    }

    @Override // Eb.Z, Cb.g
    public final U8.b getKind() {
        return this.f2563l;
    }

    @Override // Eb.Z
    public final int hashCode() {
        int iHashCode = this.f2475a.hashCode();
        Intrinsics.checkNotNullParameter(this, "<this>");
        Cb.i iVar = new Cb.i(this);
        int iHashCode2 = 1;
        while (iVar.hasNext()) {
            int i7 = iHashCode2 * 31;
            String str = (String) iVar.next();
            iHashCode2 = i7 + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // Eb.Z
    public final String toString() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        return K9.t.J0(new Cb.j(this, 0), ", ", com.applovin.impl.N.n(new StringBuilder(), this.f2475a, '('), ")", null, 56);
    }
}
