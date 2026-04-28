package ua;

import La.n;
import Va.m;
import java.util.Collection;
import java.util.LinkedHashSet;
import ka.EnumC3808c;
import ka.InterfaceC3809d;

/* JADX INFO: renamed from: ua.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4509a extends C8.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f37867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedHashSet f37868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f37869d;

    public C4509a(m mVar, LinkedHashSet linkedHashSet, boolean z3) {
        this.f37867b = mVar;
        this.f37868c = linkedHashSet;
        this.f37869d = z3;
    }

    public static /* synthetic */ void C(int i7) {
        Object[] objArr = new Object[3];
        if (i7 == 1) {
            objArr[0] = "fromSuper";
        } else if (i7 == 2) {
            objArr[0] = "fromCurrent";
        } else if (i7 == 3) {
            objArr[0] = "member";
        } else if (i7 != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i7 == 1 || i7 == 2) {
            objArr[2] = "conflict";
        } else if (i7 == 3 || i7 == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // C8.a
    public final void a(InterfaceC3809d interfaceC3809d) {
        if (interfaceC3809d == null) {
            C(0);
            throw null;
        }
        n.r(interfaceC3809d, new Aa.b(this, 23));
        this.f37868c.add(interfaceC3809d);
    }

    @Override // C8.a
    public final void f(InterfaceC3809d interfaceC3809d, InterfaceC3809d interfaceC3809d2) {
        if (interfaceC3809d2 != null) {
            return;
        }
        C(2);
        throw null;
    }

    @Override // C8.a
    public final void v(InterfaceC3809d interfaceC3809d, Collection collection) {
        if (interfaceC3809d == null) {
            C(3);
            throw null;
        }
        if (!this.f37869d || interfaceC3809d.getKind() == EnumC3808c.f33991b) {
            super.v(interfaceC3809d, collection);
        }
    }
}
