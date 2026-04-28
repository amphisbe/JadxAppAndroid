package xa;

import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.U;
import Za.a0;
import Za.f0;
import a5.AbstractC0702b;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import na.C4061Q;
import qa.AbstractC4285c;
import qa.C4282D;
import qa.C4286d;
import va.InterfaceC4540g;
import wa.C4568a;
import za.InterfaceC4748a;

/* JADX INFO: renamed from: xa.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4616f implements InterfaceC4540g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f38800h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C4616f.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C4616f.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C4616f.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A5.e f38801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4286d f38802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ya.h f38803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ya.i f38804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final pa.g f38805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ya.i f38806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f38807g;

    public C4616f(A5.e c5, C4286d javaAnnotation, boolean z3) {
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(javaAnnotation, "javaAnnotation");
        this.f38801a = c5;
        this.f38802b = javaAnnotation;
        Ya.l lVar = ((C4568a) c5.f190b).f38600a;
        C4615e c4615e = new C4615e(this, 0);
        lVar.getClass();
        this.f38803c = new Ya.h(lVar, c4615e);
        C4568a c4568a = (C4568a) c5.f190b;
        Ya.l lVar2 = c4568a.f38600a;
        C4615e c4615e2 = new C4615e(this, 1);
        lVar2.getClass();
        this.f38804d = new Ya.i(lVar2, c4615e2);
        this.f38805e = c4568a.j.a(javaAnnotation);
        Ya.l lVar3 = c4568a.f38600a;
        C4615e c4615e3 = new C4615e(this, 2);
        lVar3.getClass();
        this.f38806f = new Ya.i(lVar3, c4615e3);
        this.f38807g = z3;
    }

    @Override // la.InterfaceC3855b
    public final Map a() {
        return (Map) U8.b.v(this.f38806f, f38800h[2]);
    }

    @Override // la.InterfaceC3855b
    public final Ia.c b() {
        Ya.h hVar = this.f38803c;
        ba.z p7 = f38800h[0];
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        Intrinsics.checkNotNullParameter(p7, "p");
        return (Ia.c) hVar.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Na.g c(InterfaceC4748a interfaceC4748a) {
        AbstractC0685y type;
        if (interfaceC4748a instanceof qa.u) {
            return Na.h.f5979a.b(((qa.u) interfaceC4748a).f36434b, null);
        }
        if (interfaceC4748a instanceof qa.s) {
            qa.s sVar = (qa.s) interfaceC4748a;
            Class<?> enclosingClass = sVar.f36432b.getClass();
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            Intrinsics.checkNotNull(enclosingClass);
            return new Na.i(AbstractC4285c.a(enclosingClass), Ia.f.e(sVar.f36432b.name()));
        }
        boolean z3 = interfaceC4748a instanceof qa.g;
        A5.e eVar = this.f38801a;
        if (z3) {
            qa.g gVar = (qa.g) interfaceC4748a;
            Ia.f fVar = gVar.f36416a;
            if (fVar == null) {
                fVar = ta.y.f37612b;
            }
            Intrinsics.checkNotNull(fVar);
            ArrayList arrayListA = gVar.a();
            if (AbstractC0664c.k((Za.B) U8.b.v(this.f38804d, f38800h[1]))) {
                return null;
            }
            InterfaceC3811f interfaceC3811fD = Pa.e.d(this);
            Intrinsics.checkNotNull(interfaceC3811fD);
            C4061Q c4061qP = AbstractC0702b.p(fVar, interfaceC3811fD);
            if (c4061qP == null || (type = c4061qP.getType()) == null) {
                ha.i iVar = ((C4568a) eVar.f190b).f38612o.f35195d;
                f0 f0Var = f0.f8984c;
                type = iVar.g(bb.l.c(bb.k.f11881D, new String[0]));
                Intrinsics.checkNotNullExpressionValue(type, "getArrayType(...)");
            }
            ArrayList value = new ArrayList(K9.q.k0(arrayListA, 10));
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                Na.g gVarC = c((InterfaceC4748a) it.next());
                if (gVarC == null) {
                    gVarC = new Na.u(null);
                }
                value.add(gVarC);
            }
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(type, "type");
            return new Na.x(value, type);
        }
        if (interfaceC4748a instanceof qa.f) {
            C4616f value2 = new C4616f(eVar, new C4286d(((qa.f) interfaceC4748a).f36417b), false);
            Intrinsics.checkNotNullParameter(value2, "value");
            return new Na.a((Object) value2);
        }
        if (!(interfaceC4748a instanceof qa.o)) {
            return null;
        }
        Class type2 = ((qa.o) interfaceC4748a).f36428b;
        Intrinsics.checkNotNullParameter(type2, "type");
        AbstractC0685y argumentType = ((a2.f) eVar.f194f).G(type2.isPrimitive() ? new qa.y(type2) : ((type2 instanceof GenericArrayType) || type2.isArray()) ? new qa.h(type2) : type2 instanceof WildcardType ? new C4282D((WildcardType) type2) : new qa.p(type2), J4.i.x(a0.f8966b, false, false, null, 7));
        Intrinsics.checkNotNullParameter(argumentType, "argumentType");
        if (AbstractC0664c.k(argumentType)) {
            return null;
        }
        AbstractC0685y abstractC0685yB = argumentType;
        int i7 = 0;
        while (ha.i.y(abstractC0685yB)) {
            abstractC0685yB = ((U) K9.t.T0(abstractC0685yB.b0())).b();
            i7++;
        }
        InterfaceC3814i interfaceC3814iD = abstractC0685yB.h0().d();
        if (interfaceC3814iD instanceof InterfaceC3811f) {
            Ia.b bVarF = Pa.e.f(interfaceC3814iD);
            if (bVarF != null) {
                return new Na.s(bVarF, i7);
            }
            Na.p value3 = new Na.p(argumentType);
            Intrinsics.checkNotNullParameter(value3, "value");
            return new Na.s(value3);
        }
        if (!(interfaceC3814iD instanceof W)) {
            return null;
        }
        Ia.c topLevelFqName = ha.o.f32887a.g();
        Intrinsics.checkNotNullExpressionValue(topLevelFqName, "toSafe(...)");
        Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
        Ia.c cVarE = topLevelFqName.e();
        return new Na.s(new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)")), 0);
    }

    @Override // la.InterfaceC3855b
    public final InterfaceC3803S getSource() {
        return this.f38805e;
    }

    @Override // la.InterfaceC3855b
    public final AbstractC0685y getType() {
        return (Za.B) U8.b.v(this.f38804d, f38800h[1]);
    }

    public final String toString() {
        return Ka.f.f4909a.x(this, null);
    }
}
