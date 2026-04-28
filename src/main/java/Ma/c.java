package Ma;

import K9.w;
import Yb.l;
import Za.AbstractC0685y;
import Za.U;
import Za.f0;
import ab.C0719i;
import ha.i;
import java.util.Collection;
import java.util.List;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f5823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0719i f5824b;

    public c(U projection) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        this.f5823a = projection;
        projection.a();
        f0 f0Var = f0.f8984c;
    }

    @Override // Ma.b
    public final U a() {
        return this.f5823a;
    }

    @Override // Za.P
    public final i c() {
        i iVarC = this.f5823a.b().h0().c();
        Intrinsics.checkNotNullExpressionValue(iVarC, "getBuiltIns(...)");
        return iVarC;
    }

    @Override // Za.P
    public final /* bridge */ /* synthetic */ InterfaceC3814i d() {
        return null;
    }

    @Override // Za.P
    public final Collection e() {
        U u10 = this.f5823a;
        AbstractC0685y abstractC0685yB = u10.a() == f0.f8986e ? u10.b() : c().o();
        Intrinsics.checkNotNull(abstractC0685yB);
        return l.X(abstractC0685yB);
    }

    @Override // Za.P
    public final boolean f() {
        return false;
    }

    @Override // Za.P
    public final List getParameters() {
        return w.f4882a;
    }

    public final String toString() {
        return "CapturedTypeConstructor(" + this.f5823a + ')';
    }
}
