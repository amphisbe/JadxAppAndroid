package bb;

import com.applovin.impl.N;
import java.util.Collection;
import java.util.Set;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import sa.EnumC4419c;
import sa.InterfaceC4417a;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends g {
    @Override // bb.g, Sa.o
    public final Set a() {
        throw new IllegalStateException();
    }

    @Override // bb.g, Sa.o
    public final /* bridge */ /* synthetic */ Collection b(Ia.f fVar, InterfaceC4417a interfaceC4417a) {
        b(fVar, (EnumC4419c) interfaceC4417a);
        throw null;
    }

    @Override // bb.g, Sa.q
    public final Collection c(Sa.f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        throw new IllegalStateException(this.f11860b);
    }

    @Override // bb.g, Sa.o
    public final /* bridge */ /* synthetic */ Collection d(Ia.f fVar, EnumC4419c enumC4419c) {
        d(fVar, enumC4419c);
        throw null;
    }

    @Override // bb.g, Sa.o
    public final Set e() {
        throw new IllegalStateException();
    }

    @Override // bb.g, Sa.o
    public final Set f() {
        throw new IllegalStateException();
    }

    @Override // bb.g, Sa.q
    public final InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        throw new IllegalStateException(this.f11860b + ", required name: " + name);
    }

    @Override // bb.g
    /* JADX INFO: renamed from: h */
    public final Set b(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        throw new IllegalStateException(this.f11860b + ", required name: " + name);
    }

    @Override // bb.g
    /* JADX INFO: renamed from: i */
    public final Set d(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        throw new IllegalStateException(this.f11860b + ", required name: " + name);
    }

    @Override // bb.g
    public final String toString() {
        return N.n(new StringBuilder("ThrowingScope{"), this.f11860b, '}');
    }
}
