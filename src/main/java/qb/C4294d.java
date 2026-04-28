package qb;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.C4155k;
import ob.J0;

/* JADX INFO: renamed from: qb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4294d implements J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f36466a = l.f36502p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4155k f36467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f36468c;

    public C4294d(j jVar) {
        this.f36468c = jVar;
    }

    public final Object a(P9.c frame) {
        r rVar;
        Object obj;
        r rVar2;
        boolean z3 = false;
        byte b8 = 0;
        byte b10 = 0;
        Object obj2 = this.f36466a;
        if (obj2 == l.f36502p || obj2 == l.f36498l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j.f36483i;
            j jVar = this.f36468c;
            r rVar3 = (r) atomicReferenceFieldUpdater.get(jVar);
            while (!jVar.w()) {
                long andIncrement = j.f36479e.getAndIncrement(jVar);
                long j = l.f36490b;
                long j9 = andIncrement / j;
                int i7 = (int) (andIncrement % j);
                if (rVar3.f37691c != j9) {
                    r rVarP = jVar.p(j9, rVar3);
                    if (rVarP == null) {
                        continue;
                    } else {
                        rVar = rVarP;
                    }
                } else {
                    rVar = rVar3;
                }
                Object objH = jVar.H(rVar, i7, andIncrement, null);
                G1.a aVar = l.f36499m;
                if (objH == aVar) {
                    throw new IllegalStateException("unreachable");
                }
                G1.a aVar2 = l.f36501o;
                if (objH == aVar2) {
                    if (andIncrement < jVar.t()) {
                        rVar.b();
                    }
                    rVar3 = rVar;
                } else {
                    if (objH == l.f36500n) {
                        j jVar2 = this.f36468c;
                        C4155k c4155kR = AbstractC4133C.r(fc.a.t(frame));
                        try {
                            this.f36467b = c4155kR;
                            tb.y yVar = rVar;
                            Object objH2 = jVar2.H(rVar, i7, andIncrement, this);
                            if (objH2 == aVar) {
                                c(yVar, i7);
                            } else {
                                W9.q c4292b = null;
                                W9.l lVar = jVar2.f36486b;
                                if (objH2 == aVar2) {
                                    if (andIncrement < jVar2.t()) {
                                        yVar.b();
                                    }
                                    r rVar4 = (r) j.f36483i.get(jVar2);
                                    while (true) {
                                        if (jVar2.w()) {
                                            C4155k c4155k = this.f36467b;
                                            Intrinsics.checkNotNull(c4155k);
                                            this.f36467b = null;
                                            this.f36466a = l.f36498l;
                                            Throwable thQ = jVar.q();
                                            if (thQ == null) {
                                                c4155k.resumeWith(Boolean.FALSE);
                                            } else {
                                                c4155k.resumeWith(I4.d.e(thQ));
                                            }
                                        } else {
                                            long andIncrement2 = j.f36479e.getAndIncrement(jVar2);
                                            long j10 = l.f36490b;
                                            long j11 = andIncrement2 / j10;
                                            int i9 = (int) (andIncrement2 % j10);
                                            if (rVar4.f37691c != j11) {
                                                r rVarP2 = jVar2.p(j11, rVar4);
                                                if (rVarP2 != null) {
                                                    rVar2 = rVarP2;
                                                }
                                            } else {
                                                rVar2 = rVar4;
                                            }
                                            Object objH3 = jVar2.H(rVar2, i9, andIncrement2, this);
                                            if (objH3 == l.f36499m) {
                                                c(rVar2, i9);
                                                break;
                                            }
                                            if (objH3 == l.f36501o) {
                                                if (andIncrement2 < jVar2.t()) {
                                                    rVar2.b();
                                                }
                                                rVar4 = rVar2;
                                            } else {
                                                if (objH3 == l.f36500n) {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                                rVar2.b();
                                                this.f36466a = objH3;
                                                this.f36467b = null;
                                                obj = Boolean.TRUE;
                                                if (lVar != null) {
                                                    c4292b = new C4292b(b10 == true ? 1 : 0, lVar, objH3);
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    yVar.b();
                                    this.f36466a = objH2;
                                    this.f36467b = null;
                                    obj = Boolean.TRUE;
                                    if (lVar != null) {
                                        c4292b = new C4292b(b8 == true ? 1 : 0, lVar, objH2);
                                    }
                                }
                                c4155kR.n(obj, c4292b);
                            }
                            Object objR = c4155kR.r();
                            if (objR == O9.a.f6161a) {
                                Intrinsics.checkNotNullParameter(frame, "frame");
                            }
                            return objR;
                        } catch (Throwable th) {
                            c4155kR.z();
                            throw th;
                        }
                    }
                    rVar.b();
                    this.f36466a = objH;
                    z3 = true;
                }
            }
            this.f36466a = l.f36498l;
            Throwable thQ2 = jVar.q();
            if (thQ2 != null) {
                int i10 = tb.z.f37692a;
                throw thQ2;
            }
        } else {
            z3 = true;
        }
        return Boolean.valueOf(z3);
    }

    public final Object b() {
        Object obj = this.f36466a;
        G1.a aVar = l.f36502p;
        if (obj == aVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f36466a = aVar;
        if (obj != l.f36498l) {
            return obj;
        }
        Throwable thR = this.f36468c.r();
        int i7 = tb.z.f37692a;
        throw thR;
    }

    @Override // ob.J0
    public final void c(tb.y yVar, int i7) {
        C4155k c4155k = this.f36467b;
        if (c4155k != null) {
            c4155k.c(yVar, i7);
        }
    }
}
