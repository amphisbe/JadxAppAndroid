package P9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends a {
    private final N9.i _context;
    private transient N9.d intercepted;

    public c(N9.d dVar, N9.i iVar) {
        super(dVar);
        this._context = iVar;
    }

    @Override // N9.d
    public N9.i getContext() {
        N9.i iVar = this._context;
        Intrinsics.checkNotNull(iVar);
        return iVar;
    }

    public final N9.d intercepted() {
        N9.d dVarInterceptContinuation = this.intercepted;
        if (dVarInterceptContinuation == null) {
            N9.f fVar = (N9.f) getContext().get(N9.e.f5970a);
            if (fVar == null || (dVarInterceptContinuation = fVar.interceptContinuation(this)) == null) {
                dVarInterceptContinuation = this;
            }
            this.intercepted = dVarInterceptContinuation;
        }
        return dVarInterceptContinuation;
    }

    @Override // P9.a
    public void releaseIntercepted() {
        N9.d dVar = this.intercepted;
        if (dVar != null && dVar != this) {
            N9.g gVar = getContext().get(N9.e.f5970a);
            Intrinsics.checkNotNull(gVar);
            ((N9.f) gVar).releaseInterceptedContinuation(dVar);
        }
        this.intercepted = b.f6383a;
    }

    public c(N9.d dVar) {
        this(dVar, dVar != null ? dVar.getContext() : null);
    }
}
