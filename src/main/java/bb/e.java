package bb;

import J9.n;
import K9.w;
import java.util.List;
import ka.InterfaceC3787B;
import ka.InterfaceC3797L;
import ka.InterfaceC3817l;
import ka.InterfaceC3819n;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import la.InterfaceC3861h;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements InterfaceC3787B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f11855a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ia.f f11856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f11857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f11858d;

    static {
        b[] bVarArr = b.f11853a;
        Ia.f fVarG = Ia.f.g("<Error module>");
        Intrinsics.checkNotNullExpressionValue(fVarG, "special(...)");
        f11856b = fVarG;
        f11857c = w.f4882a;
        f11858d = C8.a.l(d.f11854a);
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n visitor, Object obj) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return null;
    }

    @Override // ka.InterfaceC3787B
    public final boolean N(InterfaceC3787B targetModule) {
        Intrinsics.checkNotNullParameter(targetModule, "targetModule");
        return false;
    }

    @Override // ka.InterfaceC3817l
    public final InterfaceC3817l a() {
        return this;
    }

    @Override // ka.InterfaceC3787B
    public final ha.i c() {
        return (ha.i) f11858d.getValue();
    }

    @Override // ka.InterfaceC3817l
    public final InterfaceC3817l d() {
        return null;
    }

    @Override // ka.InterfaceC3787B
    public final InterfaceC3797L d0(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        return C3860g.f34179a;
    }

    @Override // ka.InterfaceC3817l
    public final Ia.f getName() {
        return f11856b;
    }

    @Override // ka.InterfaceC3787B
    public final List j0() {
        return f11857c;
    }

    @Override // ka.InterfaceC3787B
    public final Object n0(D6.b capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        return null;
    }
}
