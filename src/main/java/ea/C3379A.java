package ea;

import Ja.C0506m;
import ba.InterfaceC0999d;
import ja.C3716d;
import ja.C3726n;
import java.util.Collection;
import java.util.List;
import ka.EnumC3786A;
import ka.EnumC3812g;
import ka.InterfaceC3800O;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import na.C4072j;
import qa.AbstractC4285c;
import sa.EnumC4419c;

/* JADX INFO: renamed from: ea.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3379A extends G implements InterfaceC0999d, InterfaceC3380B, t0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f31472d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f31473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f31474c;

    public C3379A(Class jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f31473b = jClass;
        this.f31474c = C8.a.k(J9.h.f4468b, new C3401s(this, 0));
    }

    public static C4072j o(Ia.b bVar, pa.f fVar) {
        Va.j jVar = fVar.f36098a;
        C4072j c4072j = new C4072j(new C3726n(jVar.f7996b, bVar.f4102a, 1), bVar.f(), EnumC3786A.f33962b, EnumC3812g.f34002a, Yb.l.X(jVar.f7996b.c().j("Any").f()), jVar.f7995a);
        c4072j.b0(new C3407y(jVar.f7995a, c4072j), K9.y.f4884a, null);
        return c4072j;
    }

    @Override // ea.G
    public final Collection d() {
        InterfaceC3811f descriptor = getDescriptor();
        if (descriptor.getKind() == EnumC3812g.f34003b || descriptor.getKind() == EnumC3812g.f34007f) {
            return K9.w.f4882a;
        }
        Collection collectionM = descriptor.m();
        Intrinsics.checkNotNullExpressionValue(collectionM, "getConstructors(...)");
        return collectionM;
    }

    @Override // ea.G
    public final Collection e(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Sa.o oVarV = getDescriptor().f().v();
        EnumC4419c enumC4419c = EnumC4419c.f37288b;
        Collection collectionB = oVarV.b(name, enumC4419c);
        Sa.o oVarX = getDescriptor().X();
        Intrinsics.checkNotNullExpressionValue(oVarX, "getStaticScope(...)");
        return K9.t.Q0(oVarX.b(name, enumC4419c), collectionB);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C3379A) && Intrinsics.areEqual(com.bumptech.glide.d.z(this), com.bumptech.glide.d.z((InterfaceC0999d) obj));
    }

    @Override // ea.G
    public final InterfaceC3800O f(int i7) {
        Class<?> declaringClass;
        Class cls = this.f31473b;
        if (Intrinsics.areEqual(cls.getSimpleName(), "DefaultImpls") && (declaringClass = cls.getDeclaringClass()) != null && declaringClass.isInterface()) {
            Intrinsics.checkNotNullParameter(declaringClass, "<this>");
            InterfaceC0999d orCreateKotlinClass = Reflection.getOrCreateKotlinClass(declaringClass);
            Intrinsics.checkNotNull(orCreateKotlinClass, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((C3379A) orCreateKotlinClass).f(i7);
        }
        InterfaceC3811f descriptor = getDescriptor();
        Xa.k kVar = descriptor instanceof Xa.k ? (Xa.k) descriptor : null;
        if (kVar == null) {
            return null;
        }
        C0506m classLocalVariable = Ga.k.j;
        Intrinsics.checkNotNullExpressionValue(classLocalVariable, "classLocalVariable");
        Da.G g10 = (Da.G) M4.l.p(kVar.f8513e, classLocalVariable, i7);
        if (g10 == null) {
            return null;
        }
        D6.e eVar = kVar.f8518l;
        return (InterfaceC3800O) B0.f(this.f31473b, g10, (Fa.f) eVar.f1489b, (Fa.g) eVar.f1491d, kVar.f8514f, C3408z.f31637a);
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    public final Class getJClass() {
        return this.f31473b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    public final Collection getMembers() {
        C3405w c3405w = (C3405w) this.f31474c.getValue();
        c3405w.getClass();
        ba.z zVar = C3405w.f31624o[16];
        Object objInvoke = c3405w.f31634n.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (Collection) objInvoke;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.InterfaceC0999d
    public final String getQualifiedName() {
        C3405w c3405w = (C3405w) this.f31474c.getValue();
        c3405w.getClass();
        ba.z zVar = C3405w.f31624o[3];
        return (String) c3405w.f31627e.invoke();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.InterfaceC0999d
    public final String getSimpleName() {
        C3405w c3405w = (C3405w) this.f31474c.getValue();
        c3405w.getClass();
        ba.z zVar = C3405w.f31624o[2];
        return (String) c3405w.f31626d.invoke();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ba.InterfaceC0999d
    public final List getTypeParameters() {
        C3405w c3405w = (C3405w) this.f31474c.getValue();
        c3405w.getClass();
        ba.z zVar = C3405w.f31624o[6];
        Object objInvoke = c3405w.f31629g.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    public final int hashCode() {
        return com.bumptech.glide.d.z(this).hashCode();
    }

    @Override // ea.G
    public final Collection i(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Sa.o oVarV = getDescriptor().f().v();
        EnumC4419c enumC4419c = EnumC4419c.f37288b;
        Collection collectionD = oVarV.d(name, enumC4419c);
        Sa.o oVarX = getDescriptor().X();
        Intrinsics.checkNotNullExpressionValue(oVarX, "getStaticScope(...)");
        return K9.t.Q0(oVarX.d(name, enumC4419c), collectionD);
    }

    @Override // ba.InterfaceC0999d
    public final boolean isInstance(Object obj) {
        List list = AbstractC4285c.f36411a;
        Class cls = this.f31473b;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Integer num = (Integer) AbstractC4285c.f36414d.get(cls);
        if (num != null) {
            return TypeIntrinsics.isFunctionOfArity(obj, num.intValue());
        }
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Class cls2 = (Class) AbstractC4285c.f36413c.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return cls.isInstance(obj);
    }

    @Override // ba.InterfaceC0999d
    public final boolean isValue() {
        return getDescriptor().isValue();
    }

    public final Ia.b p() {
        ha.k kVarD;
        Ia.b bVar;
        Ia.b bVar2 = z0.f31638a;
        Class klass = this.f31473b;
        Intrinsics.checkNotNullParameter(klass, "klass");
        if (klass.isArray()) {
            Class<?> componentType = klass.getComponentType();
            Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
            kVarD = componentType.isPrimitive() ? Qa.c.b(componentType.getSimpleName()).d() : null;
            if (kVarD != null) {
                return new Ia.b(ha.p.f32924l, kVarD.f32852b);
            }
            Ia.c topLevelFqName = ha.o.f32897g.g();
            Intrinsics.checkNotNullExpressionValue(topLevelFqName, "toSafe(...)");
            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
            Ia.c cVarE = topLevelFqName.e();
            bVar = new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)"));
        } else {
            if (Intrinsics.areEqual(klass, Void.TYPE)) {
                return z0.f31638a;
            }
            kVarD = klass.isPrimitive() ? Qa.c.b(klass.getSimpleName()).d() : null;
            if (kVarD != null) {
                return new Ia.b(ha.p.f32924l, kVarD.f32851a);
            }
            Ia.b bVarA = AbstractC4285c.a(klass);
            if (bVarA.f4104c) {
                return bVarA;
            }
            String str = C3716d.f33449a;
            Ia.c fqName = bVarA.a();
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            bVar = (Ia.b) C3716d.f33456h.get(fqName.i());
            if (bVar == null) {
                return bVarA;
            }
        }
        return bVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // ea.InterfaceC3380B
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final InterfaceC3811f getDescriptor() {
        return ((C3405w) this.f31474c.getValue()).a();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("class ");
        Ia.b bVarP = p();
        Ia.c cVar = bVarP.f4102a;
        String strConcat = cVar.d() ? "" : cVar.b().concat(".");
        String strB = bVarP.f4103b.b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        sb2.append(strConcat + mb.u.Z(strB, '.', '$'));
        return sb2.toString();
    }
}
