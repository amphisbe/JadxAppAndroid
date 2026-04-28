package ab;

import K9.w;
import Va.A;
import Za.B;
import Za.K;
import Za.P;
import Za.U;
import Za.e0;
import db.EnumC3327b;
import db.InterfaceC3328c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ab.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0718h extends B implements InterfaceC3328c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnumC3327b f9140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0719i f9141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f9142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f9143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9145g;

    public C0718h(EnumC3327b captureStatus, C0719i constructor, e0 e0Var, K attributes, boolean z3, boolean z7) {
        Intrinsics.checkNotNullParameter(captureStatus, "captureStatus");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f9140b = captureStatus;
        this.f9141c = constructor;
        this.f9142d = e0Var;
        this.f9143e = attributes;
        this.f9144f = z3;
        this.f9145g = z7;
    }

    @Override // Za.AbstractC0685y
    public final List b0() {
        return w.f4882a;
    }

    @Override // Za.AbstractC0685y
    public final K c0() {
        return this.f9143e;
    }

    @Override // Za.AbstractC0685y
    public final P h0() {
        return this.f9141c;
    }

    @Override // Za.AbstractC0685y
    public final boolean m0() {
        return this.f9144f;
    }

    @Override // Za.B, Za.e0
    public final e0 u0(boolean z3) {
        return new C0718h(this.f9140b, this.f9141c, this.f9142d, this.f9143e, z3, 32);
    }

    @Override // Za.AbstractC0685y
    public final Sa.o v() {
        return bb.l.a(bb.h.f11861b, true, new String[0]);
    }

    @Override // Za.B
    /* JADX INFO: renamed from: x0 */
    public final B u0(boolean z3) {
        return new C0718h(this.f9140b, this.f9141c, this.f9142d, this.f9143e, z3, 32);
    }

    @Override // Za.B
    /* JADX INFO: renamed from: y0 */
    public final B w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C0718h(this.f9140b, this.f9141c, this.f9142d, newAttributes, this.f9144f, this.f9145g);
    }

    @Override // Za.e0
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public final C0718h v0(C0716f kotlinTypeRefiner) {
        e0 e0Var;
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        C0719i c0719i = this.f9141c;
        c0719i.getClass();
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        U uD = c0719i.f9146a.d(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(uD, "refine(...)");
        A a3 = c0719i.f9147b != null ? new A(3, c0719i, kotlinTypeRefiner) : null;
        C0719i c0719i2 = c0719i.f9148c;
        if (c0719i2 == null) {
            c0719i2 = c0719i;
        }
        C0719i c0719i3 = new C0719i(uD, a3, c0719i2, c0719i.f9149d);
        e0 type = this.f9142d;
        if (type != null) {
            Intrinsics.checkNotNullParameter(type, "type");
            e0Var = type;
        } else {
            e0Var = null;
        }
        return new C0718h(this.f9140b, c0719i3, e0Var, this.f9143e, this.f9144f, 32);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0718h(EnumC3327b enumC3327b, C0719i c0719i, e0 e0Var, K k, boolean z3, int i7) {
        if ((i7 & 8) != 0) {
            K.f8938b.getClass();
            k = K.f8939c;
        }
        this(enumC3327b, c0719i, e0Var, k, (i7 & 16) != 0 ? false : z3, false);
    }
}
