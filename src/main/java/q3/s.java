package q3;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f36234e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y yVar) {
        super(0);
        this.f36234e = yVar;
    }

    @Override // W9.a
    public final Object invoke() {
        y yVar = this.f36234e;
        if (yVar.f36263M.isEmpty()) {
            yVar.f36264N = -1;
        } else {
            yVar.p(0);
        }
        return J9.A.f4453a;
    }
}
