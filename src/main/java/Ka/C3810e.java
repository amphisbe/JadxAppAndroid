package ka;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: ka.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3810e implements W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f33997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC3815j f33998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33999c;

    public C3810e(W originalDescriptor, InterfaceC3815j declarationDescriptor, int i7) {
        Intrinsics.checkNotNullParameter(originalDescriptor, "originalDescriptor");
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        this.f33997a = originalDescriptor;
        this.f33998b = declarationDescriptor;
        this.f33999c = i7;
    }

    @Override // ka.W
    public final Ya.o A() {
        Ya.o oVarA = this.f33997a.A();
        Intrinsics.checkNotNullExpressionValue(oVarA, "getStorageManager(...)");
        return oVarA;
    }

    @Override // ka.W
    public final boolean F() {
        return true;
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n interfaceC3819n, Object obj) {
        return this.f33997a.J(interfaceC3819n, obj);
    }

    @Override // ka.InterfaceC3817l
    public final InterfaceC3817l d() {
        return this.f33998b;
    }

    @Override // ka.InterfaceC3814i
    public final Za.B f() {
        Za.B bF = this.f33997a.f();
        Intrinsics.checkNotNullExpressionValue(bF, "getDefaultType(...)");
        return bF;
    }

    @Override // la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        return this.f33997a.getAnnotations();
    }

    @Override // ka.W
    public final int getIndex() {
        return this.f33997a.getIndex() + this.f33999c;
    }

    @Override // ka.InterfaceC3817l
    public final Ia.f getName() {
        Ia.f name = this.f33997a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // ka.InterfaceC3818m
    public final InterfaceC3803S getSource() {
        InterfaceC3803S source = this.f33997a.getSource();
        Intrinsics.checkNotNullExpressionValue(source, "getSource(...)");
        return source;
    }

    @Override // ka.W
    public final List getUpperBounds() {
        List upperBounds = this.f33997a.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // ka.W
    public final Za.f0 getVariance() {
        Za.f0 variance = this.f33997a.getVariance();
        Intrinsics.checkNotNullExpressionValue(variance, "getVariance(...)");
        return variance;
    }

    @Override // ka.InterfaceC3814i
    public final Za.P l() {
        Za.P pL = this.f33997a.l();
        Intrinsics.checkNotNullExpressionValue(pL, "getTypeConstructor(...)");
        return pL;
    }

    @Override // ka.W
    public final boolean n() {
        return this.f33997a.n();
    }

    public final String toString() {
        return this.f33997a + "[inner-copy]";
    }

    @Override // ka.InterfaceC3817l
    public final W a() {
        W wA = this.f33997a.a();
        Intrinsics.checkNotNullExpressionValue(wA, "getOriginal(...)");
        return wA;
    }
}
