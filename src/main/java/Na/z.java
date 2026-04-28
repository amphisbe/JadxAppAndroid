package na;

import K9.AbstractC0528l;
import java.util.List;
import java.util.Map;
import ka.AbstractC3830y;
import ka.C3829x;
import ka.InterfaceC3787B;
import ka.InterfaceC3793H;
import ka.InterfaceC3797L;
import ka.InterfaceC3817l;
import ka.InterfaceC3819n;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends AbstractC4074l implements InterfaceC3787B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ya.l f35194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ha.i f35195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f35196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC4049E f35197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Fa.g f35198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC3793H f35199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f35200i;
    public final Ya.e j;
    public final J9.n k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Ia.f moduleName, Ya.l storageManager, ha.i builtIns, int i7) {
        super(C3860g.f34179a, moduleName);
        K9.F.x();
        K9.x capabilities = K9.x.f4883a;
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        this.f35194c = storageManager;
        this.f35195d = builtIns;
        if (!moduleName.f4116b) {
            throw new IllegalArgumentException("Module name must be special: " + moduleName);
        }
        this.f35196e = capabilities;
        InterfaceC4049E.f35050a.getClass();
        InterfaceC4049E interfaceC4049E = (InterfaceC4049E) n0(C4047C.f35048b);
        this.f35197f = interfaceC4049E == null ? C4048D.f35049b : interfaceC4049E;
        this.f35200i = true;
        this.j = storageManager.b(new Aa.b(this, 19));
        this.k = C8.a.l(new ha.l(this, 2));
    }

    public final void E0() {
        if (this.f35200i) {
            return;
        }
        D6.b bVar = AbstractC3830y.f34040a;
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (n0(AbstractC3830y.f34040a) != null) {
            throw new ClassCastException();
        }
        String message = "Accessing invalid module descriptor " + this;
        Intrinsics.checkNotNullParameter(message, "message");
        throw new C3829x(message);
    }

    public final void F0(z... descriptors) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        List descriptors2 = AbstractC0528l.F0(descriptors);
        Intrinsics.checkNotNullParameter(descriptors2, "descriptors");
        K9.y friends = K9.y.f4884a;
        Intrinsics.checkNotNullParameter(descriptors2, "descriptors");
        Intrinsics.checkNotNullParameter(friends, "friends");
        Fa.g dependencies = new Fa.g(descriptors2, 4);
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        this.f35198g = dependencies;
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n visitor, Object obj) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.checkNotNullParameter(this, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        ((Ka.i) ((A4.i) visitor).f153b).P(this, builder, true);
        return J9.A.f4453a;
    }

    @Override // ka.InterfaceC3787B
    public final boolean N(InterfaceC3787B targetModule) {
        Intrinsics.checkNotNullParameter(targetModule, "targetModule");
        if (Intrinsics.areEqual(this, targetModule)) {
            return true;
        }
        Fa.g gVar = this.f35198g;
        Intrinsics.checkNotNull(gVar);
        gVar.getClass();
        if (K9.t.v0(K9.y.f4884a, targetModule)) {
            return true;
        }
        j0();
        K9.w.f4882a.contains(targetModule);
        return targetModule.j0().contains(this);
    }

    @Override // ka.InterfaceC3787B
    public final ha.i c() {
        return this.f35195d;
    }

    @Override // ka.InterfaceC3817l
    public final InterfaceC3817l d() {
        return null;
    }

    @Override // ka.InterfaceC3787B
    public final InterfaceC3797L d0(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        E0();
        return (InterfaceC3797L) this.j.invoke(fqName);
    }

    @Override // ka.InterfaceC3787B
    public final List j0() {
        if (this.f35198g != null) {
            return K9.w.f4882a;
        }
        StringBuilder sb2 = new StringBuilder("Dependencies of module ");
        String str = getName().f4115a;
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        sb2.append(str);
        sb2.append(" were not set");
        throw new AssertionError(sb2.toString());
    }

    @Override // ka.InterfaceC3787B
    public final Object n0(D6.b capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        Object obj = this.f35196e.get(capability);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    @Override // na.AbstractC4074l
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractC4074l.D0(this));
        if (!this.f35200i) {
            sb2.append(" !isValid");
        }
        sb2.append(" packageFragmentProvider: ");
        InterfaceC3793H interfaceC3793H = this.f35199h;
        sb2.append(interfaceC3793H != null ? interfaceC3793H.getClass().getSimpleName() : null);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
