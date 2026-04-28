package xa;

import java.util.Collection;
import java.util.Set;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xa.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4607B extends jb.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4619i f38779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Set f38780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W9.l f38781d;

    public C4607B(C4619i c4619i, Set set, W9.l lVar) {
        this.f38779b = c4619i;
        this.f38780c = set;
        this.f38781d = lVar;
    }

    @Override // jb.m
    public final boolean d(Object obj) {
        InterfaceC3811f current = (InterfaceC3811f) obj;
        Intrinsics.checkNotNullParameter(current, "current");
        if (current == this.f38779b) {
            return true;
        }
        Sa.o oVarX = current.X();
        Intrinsics.checkNotNullExpressionValue(oVarX, "getStaticScope(...)");
        if (!(oVarX instanceof AbstractC4609D)) {
            return true;
        }
        this.f38780c.addAll((Collection) this.f38781d.invoke(oVarX));
        return false;
    }

    @Override // jb.m
    public final /* bridge */ /* synthetic */ Object k() {
        return J9.A.f4453a;
    }
}
