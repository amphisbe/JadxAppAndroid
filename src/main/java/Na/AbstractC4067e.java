package na;

import Za.c0;
import java.util.List;
import ka.C3802Q;
import ka.C3821p;
import ka.InterfaceC3803S;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import ka.InterfaceC3818m;
import ka.InterfaceC3819n;
import ka.V;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4067e extends AbstractC4075m implements V {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ya.o f35100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3821p f35101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f35102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4066d f35103h;

    static {
        Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbstractC4067e.class), "constructors", "getConstructors()Ljava/util/Collection;"));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC4067e(Ya.o storageManager, InterfaceC3817l containingDeclaration, InterfaceC3861h annotations, Ia.f name, C3821p visibilityImpl) {
        C3802Q sourceElement = InterfaceC3803S.f33984a;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        Intrinsics.checkNotNullParameter(visibilityImpl, "visibilityImpl");
        super(containingDeclaration, annotations, name, sourceElement);
        this.f35100e = storageManager;
        this.f35101f = visibilityImpl;
        ((Ya.l) storageManager).a(new Ka.g(this, 23));
        this.f35103h = new C4066d(this);
    }

    @Override // na.AbstractC4075m
    /* JADX INFO: renamed from: E0 */
    public final InterfaceC3818m a() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return this;
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n visitor, Object obj) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.checkNotNullParameter(this, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Ka.i iVar = (Ka.i) ((A4.i) visitor).f153b;
        iVar.getClass();
        iVar.y(builder, this, null);
        C3821p c3821p = this.f35101f;
        Intrinsics.checkNotNullExpressionValue(c3821p, "getVisibility(...)");
        iVar.h0(c3821p, builder);
        iVar.K(this, builder);
        builder.append(iVar.I("typealias"));
        builder.append(" ");
        iVar.P(this, builder, true);
        List listG = g();
        Intrinsics.checkNotNullExpressionValue(listG, "getDeclaredTypeParameters(...)");
        iVar.d0(listG, builder, false);
        iVar.z(this, builder);
        builder.append(" = ");
        builder.append(iVar.Y(((Xa.w) this).H0()));
        return J9.A.f4453a;
    }

    @Override // ka.InterfaceC3831z
    public final boolean L() {
        return false;
    }

    @Override // ka.InterfaceC3831z
    public final boolean W() {
        return false;
    }

    @Override // na.AbstractC4075m, na.AbstractC4074l, ka.InterfaceC3817l
    public final InterfaceC3814i a() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return this;
    }

    @Override // ka.InterfaceC3815j
    public final List g() {
        List list = this.f35102g;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("declaredTypeParametersImpl");
        return null;
    }

    @Override // ka.InterfaceC3831z, ka.InterfaceC3820o
    public final C3821p getVisibility() {
        return this.f35101f;
    }

    @Override // ka.InterfaceC3831z
    public final boolean isExternal() {
        return false;
    }

    @Override // ka.InterfaceC3814i
    public final Za.P l() {
        return this.f35103h;
    }

    @Override // ka.InterfaceC3815j
    public final boolean q() {
        return c0.c(((Xa.w) this).H0(), new Aa.b(this, 16), null);
    }

    @Override // na.AbstractC4074l
    public final String toString() {
        return "typealias " + getName().b();
    }

    @Override // na.AbstractC4075m, na.AbstractC4074l, ka.InterfaceC3817l
    public final InterfaceC3817l a() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return this;
    }
}
