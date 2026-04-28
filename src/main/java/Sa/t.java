package Sa;

import Za.X;
import Za.Z;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import ka.InterfaceC3805U;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import sa.EnumC4419c;
import sa.InterfaceC4417a;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f7379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z f7380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f7381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J9.n f7382e;

    public t(o workerScope, Z givenSubstitutor) {
        Intrinsics.checkNotNullParameter(workerScope, "workerScope");
        Intrinsics.checkNotNullParameter(givenSubstitutor, "givenSubstitutor");
        this.f7379b = workerScope;
        C8.a.l(new Ka.g(givenSubstitutor, 4));
        X xG = givenSubstitutor.g();
        Intrinsics.checkNotNullExpressionValue(xG, "getSubstitution(...)");
        this.f7380c = android.support.v4.media.session.a.U(xG).c();
        this.f7382e = C8.a.l(new Ka.g(this, 5));
    }

    @Override // Sa.o
    public final Set a() {
        return this.f7379b.a();
    }

    @Override // Sa.o
    public final Collection b(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return h(this.f7379b.b(name, location));
    }

    @Override // Sa.q
    public final Collection c(f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return (Collection) this.f7382e.getValue();
    }

    @Override // Sa.o
    public final Collection d(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return h(this.f7379b.d(name, location));
    }

    @Override // Sa.o
    public final Set e() {
        return this.f7379b.e();
    }

    @Override // Sa.o
    public final Set f() {
        return this.f7379b.f();
    }

    @Override // Sa.q
    public final InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC3814i interfaceC3814iG = this.f7379b.g(name, location);
        if (interfaceC3814iG != null) {
            return (InterfaceC3814i) i(interfaceC3814iG);
        }
        return null;
    }

    public final Collection h(Collection collection) {
        if (this.f7380c.f8962a.f() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(i((InterfaceC3817l) it.next()));
        }
        return linkedHashSet;
    }

    public final InterfaceC3817l i(InterfaceC3817l interfaceC3817l) {
        Z z3 = this.f7380c;
        if (z3.f8962a.f()) {
            return interfaceC3817l;
        }
        if (this.f7381d == null) {
            this.f7381d = new HashMap();
        }
        HashMap map = this.f7381d;
        Intrinsics.checkNotNull(map);
        Object objB = map.get(interfaceC3817l);
        if (objB == null) {
            if (!(interfaceC3817l instanceof InterfaceC3805U)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + interfaceC3817l).toString());
            }
            objB = ((InterfaceC3805U) interfaceC3817l).b(z3);
            if (objB == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + interfaceC3817l + " substitution fails");
            }
            map.put(interfaceC3817l, objB);
        }
        InterfaceC3817l interfaceC3817l2 = (InterfaceC3817l) objB;
        Intrinsics.checkNotNull(interfaceC3817l2, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return interfaceC3817l2;
    }
}
