package Sa;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W9.a f7361b;

    public /* synthetic */ j(W9.a aVar, int i7) {
        this.f7360a = i7;
        this.f7361b = aVar;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f7360a) {
            case 0:
                W9.a getScope = this.f7361b;
                Intrinsics.checkNotNullParameter(getScope, "$getScope");
                o oVar = (o) getScope.invoke();
                return oVar instanceof k ? ((k) oVar).h() : oVar;
            default:
                W9.a classNames = this.f7361b;
                Intrinsics.checkNotNullParameter(classNames, "$classNames");
                return K9.t.g1((Iterable) classNames.invoke());
        }
    }
}
