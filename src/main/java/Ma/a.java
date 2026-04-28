package Ma;

import K9.w;
import Sa.o;
import Za.AbstractC0685y;
import Za.B;
import Za.K;
import Za.P;
import Za.U;
import Za.e0;
import ab.C0716f;
import bb.h;
import bb.l;
import db.InterfaceC3328c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends B implements InterfaceC3328c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f5819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f5820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f5822e;

    public a(U typeProjection, b constructor, boolean z3, K attributes) {
        Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f5819b = typeProjection;
        this.f5820c = constructor;
        this.f5821d = z3;
        this.f5822e = attributes;
    }

    @Override // Za.AbstractC0685y
    public final List b0() {
        return w.f4882a;
    }

    @Override // Za.AbstractC0685y
    public final K c0() {
        return this.f5822e;
    }

    @Override // Za.AbstractC0685y
    public final P h0() {
        return this.f5820c;
    }

    @Override // Za.AbstractC0685y
    public final boolean m0() {
        return this.f5821d;
    }

    @Override // Za.AbstractC0685y
    /* JADX INFO: renamed from: q0 */
    public final AbstractC0685y v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        U uD = this.f5819b.d(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(uD, "refine(...)");
        return new a(uD, this.f5820c, this.f5821d, this.f5822e);
    }

    @Override // Za.B
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Captured(");
        sb2.append(this.f5819b);
        sb2.append(')');
        sb2.append(this.f5821d ? "?" : "");
        return sb2.toString();
    }

    @Override // Za.B, Za.e0
    public final e0 u0(boolean z3) {
        if (z3 == this.f5821d) {
            return this;
        }
        return new a(this.f5819b, this.f5820c, z3, this.f5822e);
    }

    @Override // Za.AbstractC0685y
    public final o v() {
        return l.a(h.f11861b, true, new String[0]);
    }

    @Override // Za.e0
    public final e0 v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        U uD = this.f5819b.d(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(uD, "refine(...)");
        return new a(uD, this.f5820c, this.f5821d, this.f5822e);
    }

    @Override // Za.B
    /* JADX INFO: renamed from: x0 */
    public final B u0(boolean z3) {
        if (z3 == this.f5821d) {
            return this;
        }
        return new a(this.f5819b, this.f5820c, z3, this.f5822e);
    }

    @Override // Za.B
    /* JADX INFO: renamed from: y0 */
    public final B w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new a(this.f5819b, this.f5820c, this.f5821d, newAttributes);
    }
}
