package ea;

import Ja.C0506m;
import java.util.Collection;
import ka.InterfaceC3800O;
import kotlin.jvm.internal.Intrinsics;
import qa.AbstractC4285c;
import sa.EnumC4419c;

/* JADX INFO: loaded from: classes4.dex */
public final class V extends G {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f31510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f31511c;

    public V(Class jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f31510b = jClass;
        this.f31511c = C8.a.k(J9.h.f4468b, new P(this, 0));
    }

    @Override // ea.G
    public final Collection d() {
        return K9.w.f4882a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [J9.g, java.lang.Object] */
    @Override // ea.G
    public final Collection e(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        T t10 = (T) this.f31511c.getValue();
        t10.getClass();
        ba.z zVar = T.f31503h[1];
        Object objInvoke = t10.f31505d.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return ((Sa.o) objInvoke).b(name, EnumC4419c.f37288b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof V) {
            if (Intrinsics.areEqual(this.f31510b, ((V) obj).f31510b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [J9.g, java.lang.Object] */
    @Override // ea.G
    public final InterfaceC3800O f(int i7) {
        J9.o oVar = (J9.o) ((T) this.f31511c.getValue()).f31507f.getValue();
        if (oVar == null) {
            return null;
        }
        Ha.g gVar = (Ha.g) oVar.f4481a;
        Da.C c5 = (Da.C) oVar.f4482b;
        Ha.f fVar = (Ha.f) oVar.f4483c;
        C0506m packageLocalVariable = Ga.k.f3401n;
        Intrinsics.checkNotNullExpressionValue(packageLocalVariable, "packageLocalVariable");
        Da.G g10 = (Da.G) M4.l.p(c5, packageLocalVariable, i7);
        if (g10 == null) {
            return null;
        }
        Da.X x3 = c5.f1564g;
        Intrinsics.checkNotNullExpressionValue(x3, "getTypeTable(...)");
        return (InterfaceC3800O) B0.f(this.f31510b, g10, gVar, new Fa.g(x3), fVar, U.f31509a);
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    public final Class getJClass() {
        return this.f31510b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    public final Collection getMembers() {
        T t10 = (T) this.f31511c.getValue();
        t10.getClass();
        ba.z zVar = T.f31503h[2];
        Object objInvoke = t10.f31508g.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (Collection) objInvoke;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [J9.g, java.lang.Object] */
    @Override // ea.G
    public final Class h() {
        Class cls = (Class) ((T) this.f31511c.getValue()).f31506e.getValue();
        return cls == null ? this.f31510b : cls;
    }

    public final int hashCode() {
        return this.f31510b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [J9.g, java.lang.Object] */
    @Override // ea.G
    public final Collection i(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        T t10 = (T) this.f31511c.getValue();
        t10.getClass();
        ba.z zVar = T.f31503h[1];
        Object objInvoke = t10.f31505d.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return ((Sa.o) objInvoke).d(name, EnumC4419c.f37288b);
    }

    public final String toString() {
        return "file class " + AbstractC4285c.a(this.f31510b).a();
    }
}
