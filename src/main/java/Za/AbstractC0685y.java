package Za;

import ab.C0716f;
import ab.C0723m;
import db.InterfaceC3329d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3854a;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: Za.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0685y implements InterfaceC3854a, InterfaceC3329d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9021a;

    public abstract List b0();

    public abstract K c0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC0685y)) {
            return false;
        }
        AbstractC0685y abstractC0685y = (AbstractC0685y) obj;
        if (m0() == abstractC0685y.m0()) {
            e0 a3 = t0();
            e0 b8 = abstractC0685y.t0();
            Intrinsics.checkNotNullParameter(a3, "a");
            Intrinsics.checkNotNullParameter(b8, "b");
            C0723m context = C0723m.f9156a;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(a3, "a");
            Intrinsics.checkNotNullParameter(b8, "b");
            if (AbstractC0664c.A(context, a3, b8)) {
                return true;
            }
        }
        return false;
    }

    @Override // la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        return AbstractC0673l.a(c0());
    }

    public abstract P h0();

    public final int hashCode() {
        int iHashCode;
        int i7 = this.f9021a;
        if (i7 != 0) {
            return i7;
        }
        if (AbstractC0664c.k(this)) {
            iHashCode = super.hashCode();
        } else {
            iHashCode = (m0() ? 1 : 0) + ((b0().hashCode() + (h0().hashCode() * 31)) * 31);
        }
        this.f9021a = iHashCode;
        return iHashCode;
    }

    public abstract boolean m0();

    public abstract AbstractC0685y q0(C0716f c0716f);

    public abstract e0 t0();

    public abstract Sa.o v();
}
