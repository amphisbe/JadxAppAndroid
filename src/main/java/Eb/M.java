package Eb;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public abstract class M implements Cb.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Cb.g f2451a;

    public M(Cb.g gVar) {
        this.f2451a = gVar;
    }

    @Override // Cb.g
    public final boolean b() {
        return false;
    }

    @Override // Cb.g
    public final int c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer numQ0 = mb.u.q0(name);
        if (numQ0 != null) {
            return numQ0.intValue();
        }
        throw new IllegalArgumentException(name.concat(" is not a valid list index"));
    }

    @Override // Cb.g
    public final int d() {
        return 1;
    }

    @Override // Cb.g
    public final String e(int i7) {
        return String.valueOf(i7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m3 = (M) obj;
        return Intrinsics.areEqual(this.f2451a, m3.f2451a) && Intrinsics.areEqual(h(), m3.h());
    }

    @Override // Cb.g
    public final List f(int i7) {
        if (i7 >= 0) {
            return K9.w.f4882a;
        }
        StringBuilder sbQ = AbstractC3879d.q(i7, "Illegal index ", ", ");
        sbQ.append(h());
        sbQ.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbQ.toString().toString());
    }

    @Override // Cb.g
    public final Cb.g g(int i7) {
        if (i7 >= 0) {
            return this.f2451a;
        }
        StringBuilder sbQ = AbstractC3879d.q(i7, "Illegal index ", ", ");
        sbQ.append(h());
        sbQ.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbQ.toString().toString());
    }

    @Override // Cb.g
    public final List getAnnotations() {
        return K9.w.f4882a;
    }

    @Override // Cb.g
    public final U8.b getKind() {
        return Cb.m.f1096d;
    }

    public final int hashCode() {
        return h().hashCode() + (this.f2451a.hashCode() * 31);
    }

    @Override // Cb.g
    public final boolean i(int i7) {
        if (i7 >= 0) {
            return false;
        }
        StringBuilder sbQ = AbstractC3879d.q(i7, "Illegal index ", ", ");
        sbQ.append(h());
        sbQ.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbQ.toString().toString());
    }

    @Override // Cb.g
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return h() + '(' + this.f2451a + ')';
    }
}
