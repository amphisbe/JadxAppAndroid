package la;

import K9.AbstractC0528l;
import K9.t;
import K9.v;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ka.C3794I;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: la.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3862i implements InterfaceC3861h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f34181b;

    public C3862i(List delegates, int i7) {
        this.f34180a = i7;
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(delegates, "delegates");
                this.f34181b = delegates;
                break;
            default:
                Intrinsics.checkNotNullParameter(delegates, "annotations");
                this.f34181b = delegates;
                break;
        }
    }

    @Override // la.InterfaceC3861h
    public final InterfaceC3855b d(Ia.c fqName) {
        switch (this.f34180a) {
            case 0:
                return com.bumptech.glide.c.k(this, fqName);
            case 1:
                Intrinsics.checkNotNullParameter(fqName, "fqName");
                return (InterfaceC3855b) lb.k.P(lb.k.W(t.u0((List) this.f34181b), new C3794I(fqName, 1)));
            default:
                Intrinsics.checkNotNullParameter(fqName, "fqName");
                if (Intrinsics.areEqual(fqName, (Ia.c) this.f34181b)) {
                    return Aa.d.f271a;
                }
                return null;
        }
    }

    @Override // la.InterfaceC3861h
    public final boolean f(Ia.c fqName) {
        switch (this.f34180a) {
            case 1:
                Intrinsics.checkNotNullParameter(fqName, "fqName");
                Iterator it = ((Iterable) t.u0((List) this.f34181b).f4880b).iterator();
                while (it.hasNext()) {
                    if (((InterfaceC3861h) it.next()).f(fqName)) {
                        break;
                    }
                }
                break;
        }
        return com.bumptech.glide.c.p(this, fqName);
    }

    @Override // la.InterfaceC3861h
    public final boolean isEmpty() {
        switch (this.f34180a) {
            case 0:
                return ((List) this.f34181b).isEmpty();
            case 1:
                List list = (List) this.f34181b;
                if ((list instanceof Collection) && list.isEmpty()) {
                    return true;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!((InterfaceC3861h) it.next()).isEmpty()) {
                        return false;
                    }
                }
                return true;
            default:
                return false;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f34180a) {
            case 0:
                return ((List) this.f34181b).iterator();
            case 1:
                return new lb.e(lb.k.Q(t.u0((List) this.f34181b), C3864k.f34186a));
            default:
                return v.f4881a;
        }
    }

    public String toString() {
        switch (this.f34180a) {
            case 0:
                return ((List) this.f34181b).toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3862i(InterfaceC3861h[] delegates) {
        this(AbstractC0528l.F0(delegates), 1);
        this.f34180a = 1;
        Intrinsics.checkNotNullParameter(delegates, "delegates");
    }

    public C3862i(Ia.c fqNameToMatch) {
        this.f34180a = 2;
        Intrinsics.checkNotNullParameter(fqNameToMatch, "fqNameToMatch");
        this.f34181b = fqNameToMatch;
    }
}
