package ea;

import Za.AbstractC0685y;
import ba.InterfaceC1000e;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.List;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.KTypeBase;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import qa.AbstractC4285c;

/* JADX INFO: loaded from: classes4.dex */
public final class r0 implements KTypeBase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f31603e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(r0.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(r0.class), "arguments", "getArguments()Ljava/util/List;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0685y f31604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v0 f31605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v0 f31606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v0 f31607d;

    public r0(AbstractC0685y type, W9.a aVar) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f31604a = type;
        v0 v0Var = aVar instanceof v0 ? (v0) aVar : null;
        this.f31605b = v0Var == null ? aVar != null ? com.bumptech.glide.c.r(null, aVar) : null : v0Var;
        this.f31606c = com.bumptech.glide.c.r(null, new p0(this, 0));
        this.f31607d = com.bumptech.glide.c.r(null, new Va.A(5, this, aVar));
    }

    public final InterfaceC1000e a(AbstractC0685y abstractC0685y) {
        AbstractC0685y abstractC0685yB;
        InterfaceC3814i interfaceC3814iD = abstractC0685y.h0().d();
        if (!(interfaceC3814iD instanceof InterfaceC3811f)) {
            if (interfaceC3814iD instanceof ka.W) {
                return new s0(null, (ka.W) interfaceC3814iD);
            }
            if (!(interfaceC3814iD instanceof ka.V)) {
                return null;
            }
            Intrinsics.checkNotNullParameter("An operation is not implemented: Type alias classifiers are not yet supported", PglCryptUtils.KEY_MESSAGE);
            throw new J9.i("An operation is not implemented: Type alias classifiers are not yet supported");
        }
        Class clsK = B0.k((InterfaceC3811f) interfaceC3814iD);
        if (clsK == null) {
            return null;
        }
        if (!clsK.isArray()) {
            if (Za.c0.e(abstractC0685y)) {
                return new C3379A(clsK);
            }
            List list = AbstractC4285c.f36411a;
            Intrinsics.checkNotNullParameter(clsK, "<this>");
            Class cls = (Class) AbstractC4285c.f36412b.get(clsK);
            if (cls != null) {
                clsK = cls;
            }
            return new C3379A(clsK);
        }
        Za.U u10 = (Za.U) K9.t.V0(abstractC0685y.b0());
        if (u10 == null || (abstractC0685yB = u10.b()) == null) {
            return new C3379A(clsK);
        }
        InterfaceC1000e interfaceC1000eA = a(abstractC0685yB);
        if (interfaceC1000eA != null) {
            Class clsY = com.bumptech.glide.d.y(I4.d.g(interfaceC1000eA));
            Intrinsics.checkNotNullParameter(clsY, "<this>");
            return new C3379A(Array.newInstance((Class<?>) clsY, 0).getClass());
        }
        throw new V9.a("Cannot determine classifier for array element type: " + this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r0) {
            r0 r0Var = (r0) obj;
            if (Intrinsics.areEqual(this.f31604a, r0Var.f31604a) && Intrinsics.areEqual(getClassifier(), r0Var.getClassifier()) && Intrinsics.areEqual(getArguments(), r0Var.getArguments())) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.jvm.internal.KTypeBase, ba.InterfaceC0997b
    public final List getAnnotations() {
        return B0.d(this.f31604a);
    }

    @Override // kotlin.jvm.internal.KTypeBase, ba.InterfaceC0984A
    public final List getArguments() {
        ba.z zVar = f31603e[1];
        Object objInvoke = this.f31607d.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.jvm.internal.KTypeBase, ba.InterfaceC0984A
    public final InterfaceC1000e getClassifier() {
        ba.z zVar = f31603e[0];
        return (InterfaceC1000e) this.f31606c.invoke();
    }

    @Override // kotlin.jvm.internal.KTypeBase
    public final Type getJavaType() {
        v0 v0Var = this.f31605b;
        if (v0Var != null) {
            return (Type) v0Var.invoke();
        }
        return null;
    }

    public final int hashCode() {
        int iHashCode = this.f31604a.hashCode() * 31;
        InterfaceC1000e classifier = getClassifier();
        return getArguments().hashCode() + ((iHashCode + (classifier != null ? classifier.hashCode() : 0)) * 31);
    }

    @Override // kotlin.jvm.internal.KTypeBase, ba.InterfaceC0984A
    public final boolean isMarkedNullable() {
        return this.f31604a.m0();
    }

    public final String toString() {
        Ka.i iVar = y0.f31636a;
        return y0.d(this.f31604a);
    }
}
