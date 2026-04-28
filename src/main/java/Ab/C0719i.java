package ab;

import K9.w;
import Za.AbstractC0685y;
import Za.U;
import java.util.Collection;
import java.util.List;
import ka.InterfaceC3814i;
import ka.W;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ab.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0719i implements Ma.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f9146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public W9.a f9147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0719i f9148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W f9149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f9150e;

    public C0719i(U projection, W9.a aVar, C0719i c0719i, W w9) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        this.f9146a = projection;
        this.f9147b = aVar;
        this.f9148c = c0719i;
        this.f9149d = w9;
        this.f9150e = C8.a.k(J9.h.f4468b, new Ka.g(this, 13));
    }

    @Override // Ma.b
    public final U a() {
        return this.f9146a;
    }

    @Override // Za.P
    public final ha.i c() {
        AbstractC0685y abstractC0685yB = this.f9146a.b();
        Intrinsics.checkNotNullExpressionValue(abstractC0685yB, "getType(...)");
        return com.bumptech.glide.e.n(abstractC0685yB);
    }

    @Override // Za.P
    public final InterfaceC3814i d() {
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // Za.P
    public final Collection e() {
        Collection collection = (List) this.f9150e.getValue();
        if (collection == null) {
            collection = w.f4882a;
        }
        return collection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C0719i.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        C0719i c0719i = (C0719i) obj;
        C0719i c0719i2 = this.f9148c;
        if (c0719i2 == null) {
            c0719i2 = this;
        }
        C0719i c0719i3 = c0719i.f9148c;
        if (c0719i3 != null) {
            obj = c0719i3;
        }
        return c0719i2 == obj;
    }

    @Override // Za.P
    public final boolean f() {
        return false;
    }

    @Override // Za.P
    public final List getParameters() {
        return w.f4882a;
    }

    public final int hashCode() {
        C0719i c0719i = this.f9148c;
        return c0719i != null ? c0719i.hashCode() : super.hashCode();
    }

    public final String toString() {
        return "CapturedType(" + this.f9146a + ')';
    }

    public /* synthetic */ C0719i(U u10, Xa.e eVar, C0719i c0719i, W w9, int i7) {
        this(u10, (i7 & 2) != 0 ? null : eVar, (i7 & 4) != 0 ? null : c0719i, (i7 & 8) != 0 ? null : w9);
    }
}
