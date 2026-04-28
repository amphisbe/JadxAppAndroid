package Eb;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class F implements Cb.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Cb.g f2438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Cb.g f2439c;

    public F(String str, Cb.g gVar, Cb.g gVar2) {
        this.f2437a = str;
        this.f2438b = gVar;
        this.f2439c = gVar2;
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
        throw new IllegalArgumentException(name.concat(" is not a valid map index"));
    }

    @Override // Cb.g
    public final int d() {
        return 2;
    }

    @Override // Cb.g
    public final String e(int i7) {
        return String.valueOf(i7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f5 = (F) obj;
        return Intrinsics.areEqual(this.f2437a, f5.f2437a) && Intrinsics.areEqual(this.f2438b, f5.f2438b) && Intrinsics.areEqual(this.f2439c, f5.f2439c);
    }

    @Override // Cb.g
    public final List f(int i7) {
        if (i7 >= 0) {
            return K9.w.f4882a;
        }
        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.i(AbstractC3879d.q(i7, "Illegal index ", ", "), this.f2437a, " expects only non-negative indices").toString());
    }

    @Override // Cb.g
    public final Cb.g g(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.i(AbstractC3879d.q(i7, "Illegal index ", ", "), this.f2437a, " expects only non-negative indices").toString());
        }
        int i9 = i7 % 2;
        if (i9 == 0) {
            return this.f2438b;
        }
        if (i9 == 1) {
            return this.f2439c;
        }
        throw new IllegalStateException("Unreached");
    }

    @Override // Cb.g
    public final List getAnnotations() {
        return K9.w.f4882a;
    }

    @Override // Cb.g
    public final U8.b getKind() {
        return Cb.m.f1097e;
    }

    @Override // Cb.g
    public final String h() {
        return this.f2437a;
    }

    public final int hashCode() {
        return this.f2439c.hashCode() + ((this.f2438b.hashCode() + (this.f2437a.hashCode() * 31)) * 31);
    }

    @Override // Cb.g
    public final boolean i(int i7) {
        if (i7 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.i(AbstractC3879d.q(i7, "Illegal index ", ", "), this.f2437a, " expects only non-negative indices").toString());
    }

    @Override // Cb.g
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return this.f2437a + '(' + this.f2438b + ", " + this.f2439c + ')';
    }
}
