package bb;

import K9.w;
import K9.y;
import Sa.o;
import a5.AbstractC0702b;
import com.applovin.impl.N;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import ka.AbstractC3822q;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3803S;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import la.C3859f;
import la.C3860g;
import sa.EnumC4419c;
import sa.InterfaceC4417a;

/* JADX INFO: loaded from: classes4.dex */
public class g implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11860b;

    public g(h kind, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        String str = kind.f11867a;
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f11860b = N.m(str, "format(...)", objArrCopyOf.length, objArrCopyOf);
    }

    @Override // Sa.o
    public Set a() {
        return y.f4884a;
    }

    @Override // Sa.q
    public Collection c(Sa.f kindFilter, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return w.f4882a;
    }

    @Override // Sa.o
    public Set e() {
        return y.f4884a;
    }

    @Override // Sa.o
    public Set f() {
        return y.f4884a;
    }

    @Override // Sa.q
    public InterfaceC3814i g(Ia.f name, InterfaceC4417a location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        b[] bVarArr = b.f11853a;
        String str = String.format("<Error class: %s>", Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Ia.f fVarG = Ia.f.g(str);
        Intrinsics.checkNotNullExpressionValue(fVarG, "special(...)");
        return new a(fVarG);
    }

    @Override // Sa.o
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set b(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        a containingDeclaration = l.f11910c;
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        C3859f c3859f = C3860g.f34179a;
        b[] bVarArr = b.f11853a;
        c cVar = new c(containingDeclaration, null, c3859f, Ia.f.g("<Error function>"), EnumC3808c.f33990a, InterfaceC3803S.f33984a);
        w wVar = w.f4882a;
        cVar.K0(null, null, wVar, wVar, wVar, l.c(k.f11886e, new String[0]), EnumC3786A.f33964d, AbstractC3822q.f34021e);
        return AbstractC0702b.A(cVar);
    }

    @Override // Sa.o
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set d(Ia.f name, EnumC4419c location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return l.f11913f;
    }

    public String toString() {
        return N.n(new StringBuilder("ErrorScope{"), this.f11860b, '}');
    }
}
