package na;

import Za.AbstractC0685y;
import ia.C3689f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import ka.AbstractC3822q;
import ka.C3802Q;
import ka.C3821p;
import ka.EnumC3808c;
import ka.InterfaceC3798M;
import ka.InterfaceC3803S;
import ka.InterfaceC3807b;
import ka.InterfaceC3809d;
import ka.InterfaceC3817l;
import ka.InterfaceC3818m;
import ka.InterfaceC3819n;
import ka.Z;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.Q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4061Q extends AbstractC4062S implements InterfaceC3798M, Z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f35090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f35091i;
    public final AbstractC0685y j;
    public final C4061Q k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4061Q(InterfaceC3807b containingDeclaration, C4061Q c4061q, int i7, InterfaceC3861h annotations, Ia.f name, AbstractC0685y outType, boolean z3, boolean z7, boolean z10, AbstractC0685y abstractC0685y, InterfaceC3803S source) {
        super(containingDeclaration, annotations, name, outType, source);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(outType, "outType");
        Intrinsics.checkNotNullParameter(source, "source");
        this.f35088f = i7;
        this.f35089g = z3;
        this.f35090h = z7;
        this.f35091i = z10;
        this.j = abstractC0685y;
        this.k = c4061q == null ? this : c4061q;
    }

    @Override // ka.Z
    public final boolean B() {
        return false;
    }

    public C4061Q F0(C3689f newOwner, Ia.f newName, int i7) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(newName, "newName");
        InterfaceC3861h annotations = getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        AbstractC0685y type = getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        boolean zG0 = G0();
        C3802Q NO_SOURCE = InterfaceC3803S.f33984a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return new C4061Q(newOwner, null, i7, annotations, newName, type, zG0, this.f35090h, this.f35091i, this.j, NO_SOURCE);
    }

    public final boolean G0() {
        if (this.f35089g) {
            InterfaceC3807b interfaceC3807bD = d();
            Intrinsics.checkNotNull(interfaceC3807bD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
            EnumC3808c kind = ((InterfaceC3809d) interfaceC3807bD).getKind();
            kind.getClass();
            if (kind != EnumC3808c.f33991b) {
                return true;
            }
        }
        return false;
    }

    @Override // na.AbstractC4075m, ka.InterfaceC3817l
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC3807b d() {
        InterfaceC3817l interfaceC3817lD = super.d();
        Intrinsics.checkNotNull(interfaceC3817lD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (InterfaceC3807b) interfaceC3817lD;
    }

    @Override // na.AbstractC4075m, na.AbstractC4074l, ka.InterfaceC3817l
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public final C4061Q a() {
        C4061Q c4061q = this.k;
        return c4061q == this ? this : c4061q.a();
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n visitor, Object obj) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.checkNotNullParameter(this, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        ((Ka.i) ((A4.i) visitor).f153b).f0(this, true, builder, true);
        return J9.A.f4453a;
    }

    @Override // ka.Z
    public final /* bridge */ /* synthetic */ Na.g a0() {
        return null;
    }

    @Override // ka.InterfaceC3805U
    public final InterfaceC3818m b(Za.Z substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        if (substitutor.f8962a.f()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // ka.InterfaceC3807b
    public final Collection e() {
        Collection collectionE = d().e();
        Intrinsics.checkNotNullExpressionValue(collectionE, "getOverriddenDescriptors(...)");
        Collection collection = collectionE;
        ArrayList arrayList = new ArrayList(K9.q.k0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((C4061Q) ((InterfaceC3807b) it.next()).w().get(this.f35088f));
        }
        return arrayList;
    }

    @Override // ka.InterfaceC3820o
    public final C3821p getVisibility() {
        C3821p LOCAL = AbstractC3822q.f34022f;
        Intrinsics.checkNotNullExpressionValue(LOCAL, "LOCAL");
        return LOCAL;
    }
}
