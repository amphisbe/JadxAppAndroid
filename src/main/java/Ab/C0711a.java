package ab;

import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.B;
import Za.O;
import Za.Z;
import Za.f0;
import db.InterfaceC3329d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ab.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0711a extends AbstractC0664c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0712b f9134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z f9135b;

    public C0711a(InterfaceC0712b interfaceC0712b, Z z3) {
        this.f9134a = interfaceC0712b;
        this.f9135b = z3;
    }

    @Override // Za.AbstractC0664c
    public final db.e E(O state, InterfaceC3329d type) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC0712b interfaceC0712b = this.f9134a;
        B bV0 = interfaceC0712b.v0(type);
        Intrinsics.checkNotNull(bV0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
        AbstractC0685y abstractC0685yH = this.f9135b.h(bV0, f0.f8984c);
        Intrinsics.checkNotNullExpressionValue(abstractC0685yH, "safeSubstitute(...)");
        B bN0 = interfaceC0712b.n0(abstractC0685yH);
        Intrinsics.checkNotNull(bN0);
        return bN0;
    }
}
