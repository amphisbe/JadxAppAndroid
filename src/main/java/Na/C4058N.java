package na;

import Za.AbstractC0685y;
import Za.Z;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3803S;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3815j;
import ka.InterfaceC3817l;
import ka.InterfaceC3827v;
import ka.V;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.N, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4058N extends AbstractC4081s implements InterfaceC4056L {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final C4057M f35082G;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Ya.o f35083D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final V f35084E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public C4070h f35085F;

    static {
        Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C4058N.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"));
        f35082G = new C4057M();
    }

    public C4058N(Ya.o oVar, V v10, C4070h c4070h, InterfaceC4056L interfaceC4056L, InterfaceC3861h interfaceC3861h, EnumC3808c enumC3808c, InterfaceC3803S interfaceC3803S) {
        super(Ia.h.f4123e, enumC3808c, v10, interfaceC4056L, interfaceC3803S, interfaceC3861h);
        this.f35083D = oVar;
        this.f35084E = v10;
        Va.A a3 = new Va.A(13, this, c4070h);
        Ya.l lVar = (Ya.l) oVar;
        lVar.getClass();
        new Ya.h(lVar, a3);
        this.f35085F = c4070h;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3809d
    public final InterfaceC3809d G(InterfaceC3811f newOwner, EnumC3786A modality, C3821p visibility) {
        EnumC3808c kind = EnumC3808c.f33991b;
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(modality, "modality");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(kind, "kind");
        C4080r c4080rL0 = L0(Z.f8961b);
        c4080rL0.A(newOwner);
        c4080rL0.f35134c = modality;
        c4080rL0.m(visibility);
        c4080rL0.f35137f = kind;
        c4080rL0.f35142m = false;
        Ba.n nVarI0 = c4080rL0.f35153x.I0(c4080rL0);
        Intrinsics.checkNotNull(nVarI0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (InterfaceC4056L) nVarI0;
    }

    @Override // na.AbstractC4081s
    public final AbstractC4081s H0(Ia.f fVar, EnumC3808c kind, InterfaceC3817l newOwner, InterfaceC3827v interfaceC3827v, InterfaceC3803S source, InterfaceC3861h annotations) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        EnumC3808c enumC3808c = EnumC3808c.f33990a;
        if (kind != enumC3808c) {
            EnumC3808c enumC3808c2 = EnumC3808c.f33993d;
        }
        return new C4058N(this.f35083D, this.f35084E, this.f35085F, this, annotations, enumC3808c, source);
    }

    @Override // ka.InterfaceC3816k
    public final boolean Q() {
        return this.f35085F.f35111D;
    }

    @Override // na.AbstractC4081s, na.AbstractC4075m, na.AbstractC4074l, ka.InterfaceC3817l
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC4056L a() {
        InterfaceC3827v interfaceC3827vA = super.a();
        Intrinsics.checkNotNull(interfaceC3827vA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (InterfaceC4056L) interfaceC3827vA;
    }

    @Override // ka.InterfaceC3816k
    public final InterfaceC3811f R() {
        InterfaceC3811f interfaceC3811fR = this.f35085F.R();
        Intrinsics.checkNotNullExpressionValue(interfaceC3811fR, "getConstructedClass(...)");
        return interfaceC3811fR;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3827v, ka.InterfaceC3805U
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public final C4058N b(Z substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        InterfaceC3827v interfaceC3827vB = super.b(substitutor);
        Intrinsics.checkNotNull(interfaceC3827vB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        C4058N c4058n = (C4058N) interfaceC3827vB;
        AbstractC0685y abstractC0685y = c4058n.f35159g;
        Intrinsics.checkNotNull(abstractC0685y);
        Z zD = Z.d(abstractC0685y);
        Intrinsics.checkNotNullExpressionValue(zD, "create(...)");
        C4070h c4070hB = this.f35085F.E0().b(zD);
        if (c4070hB == null) {
            return null;
        }
        c4058n.f35085F = c4070hB;
        return c4058n;
    }

    @Override // na.AbstractC4075m, ka.InterfaceC3817l
    public final InterfaceC3815j d() {
        return this.f35084E;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3807b
    public final AbstractC0685y getReturnType() {
        AbstractC0685y abstractC0685y = this.f35159g;
        Intrinsics.checkNotNull(abstractC0685y);
        return abstractC0685y;
    }

    @Override // na.AbstractC4075m, ka.InterfaceC3817l
    public final InterfaceC3817l d() {
        return this.f35084E;
    }
}
