package Za;

import java.util.Collection;
import java.util.List;
import ka.C3804T;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Za.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0671j implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ya.d f8998b;

    public AbstractC0671j(Ya.o storageManager) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Ka.g gVar = new Ka.g(this, 10);
        C0669h c0669h = new C0669h(this, 0);
        Ya.l lVar = (Ya.l) storageManager;
        lVar.getClass();
        this.f8998b = new Ya.d(lVar, gVar, c0669h);
    }

    public abstract Collection b();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P) || obj.hashCode() != hashCode()) {
            return false;
        }
        P p7 = (P) obj;
        if (p7.getParameters().size() != getParameters().size()) {
            return false;
        }
        InterfaceC3814i interfaceC3814iD = d();
        InterfaceC3814i interfaceC3814iD2 = p7.d();
        if (interfaceC3814iD2 == null || bb.l.f(interfaceC3814iD) || La.e.o(interfaceC3814iD) || bb.l.f(interfaceC3814iD2) || La.e.o(interfaceC3814iD2)) {
            return false;
        }
        return k(interfaceC3814iD2);
    }

    public abstract AbstractC0685y g();

    public Collection h(boolean z3) {
        return K9.w.f4882a;
    }

    public final int hashCode() {
        int i7 = this.f8997a;
        if (i7 != 0) {
            return i7;
        }
        InterfaceC3814i interfaceC3814iD = d();
        int iIdentityHashCode = (bb.l.f(interfaceC3814iD) || La.e.o(interfaceC3814iD)) ? System.identityHashCode(this) : La.e.g(interfaceC3814iD).f4111a.hashCode();
        this.f8997a = iIdentityHashCode;
        return iIdentityHashCode;
    }

    public abstract C3804T i();

    @Override // Za.P
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final List e() {
        return ((C0670i) this.f8998b.invoke()).f8996b;
    }

    public abstract boolean k(InterfaceC3814i interfaceC3814i);

    public List l(List supertypes) {
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
        return supertypes;
    }

    public void m(AbstractC0685y type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
