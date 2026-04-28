package ea;

import ba.EnumC0988E;
import ba.InterfaceC0985B;
import ba.InterfaceC0999d;
import d4.C3303a;
import java.util.List;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeParameterReference;
import pa.C4226b;

/* JADX INFO: loaded from: classes4.dex */
public final class s0 implements InterfaceC0985B, InterfaceC3380B {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f31610d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(s0.class), "upperBounds", "getUpperBounds()Ljava/util/List;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ka.W f31611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v0 f31612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t0 f31613c;

    public s0(t0 t0Var, ka.W descriptor) {
        Class cls;
        C3379A c3379aA;
        Object objJ;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f31611a = descriptor;
        this.f31612b = com.bumptech.glide.c.r(null, new Ka.g(this, 18));
        if (t0Var == null) {
            InterfaceC3817l interfaceC3817lD = descriptor.d();
            Intrinsics.checkNotNullExpressionValue(interfaceC3817lD, "getContainingDeclaration(...)");
            if (interfaceC3817lD instanceof InterfaceC3811f) {
                objJ = a((InterfaceC3811f) interfaceC3817lD);
            } else {
                if (!(interfaceC3817lD instanceof InterfaceC3809d)) {
                    throw new V9.a("Unknown type parameter container: " + interfaceC3817lD);
                }
                InterfaceC3817l interfaceC3817lD2 = ((InterfaceC3809d) interfaceC3817lD).d();
                Intrinsics.checkNotNullExpressionValue(interfaceC3817lD2, "getContainingDeclaration(...)");
                if (interfaceC3817lD2 instanceof InterfaceC3811f) {
                    c3379aA = a((InterfaceC3811f) interfaceC3817lD2);
                } else {
                    Xa.n nVar = interfaceC3817lD instanceof Xa.n ? (Xa.n) interfaceC3817lD : null;
                    if (nVar == null) {
                        throw new V9.a("Non-class callable descriptor must be deserialized: " + interfaceC3817lD);
                    }
                    Xa.m mVarY = nVar.y();
                    Ba.h hVar = mVarY instanceof Ba.h ? (Ba.h) mVarY : null;
                    C4226b c4226b = hVar != null ? hVar.f611d : null;
                    C4226b c4226b2 = c4226b instanceof C4226b ? c4226b : null;
                    if (c4226b2 == null || (cls = c4226b2.f36091a) == null) {
                        throw new V9.a("Container of deserialized member is not resolved: " + nVar);
                    }
                    Intrinsics.checkNotNullParameter(cls, "<this>");
                    InterfaceC0999d orCreateKotlinClass = Reflection.getOrCreateKotlinClass(cls);
                    Intrinsics.checkNotNull(orCreateKotlinClass, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                    c3379aA = (C3379A) orCreateKotlinClass;
                }
                objJ = interfaceC3817lD.J(new C3303a(c3379aA), J9.A.f4453a);
            }
            t0Var = (t0) objJ;
        }
        this.f31613c = t0Var;
    }

    public static C3379A a(InterfaceC3811f interfaceC3811f) {
        InterfaceC0999d orCreateKotlinClass;
        Class clsK = B0.k(interfaceC3811f);
        if (clsK != null) {
            Intrinsics.checkNotNullParameter(clsK, "<this>");
            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(clsK);
        } else {
            orCreateKotlinClass = null;
        }
        C3379A c3379a = (C3379A) orCreateKotlinClass;
        if (c3379a != null) {
            return c3379a;
        }
        throw new V9.a("Type parameter container is not resolved: " + interfaceC3811f.d());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s0) {
            s0 s0Var = (s0) obj;
            if (Intrinsics.areEqual(this.f31613c, s0Var.f31613c) && Intrinsics.areEqual(getName(), s0Var.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // ea.InterfaceC3380B
    public final InterfaceC3814i getDescriptor() {
        return this.f31611a;
    }

    @Override // ba.InterfaceC0985B
    public final String getName() {
        String strB = this.f31611a.getName().b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        return strB;
    }

    @Override // ba.InterfaceC0985B
    public final List getUpperBounds() {
        ba.z zVar = f31610d[0];
        Object objInvoke = this.f31612b.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    @Override // ba.InterfaceC0985B
    public final EnumC0988E getVariance() {
        int iOrdinal = this.f31611a.getVariance().ordinal();
        if (iOrdinal == 0) {
            return EnumC0988E.f11829a;
        }
        if (iOrdinal == 1) {
            return EnumC0988E.f11830b;
        }
        if (iOrdinal == 2) {
            return EnumC0988E.f11831c;
        }
        throw new A0.f();
    }

    public final int hashCode() {
        return getName().hashCode() + (this.f31613c.hashCode() * 31);
    }

    public final String toString() {
        return TypeParameterReference.INSTANCE.toString(this);
    }
}
