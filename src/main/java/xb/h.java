package xb;

import J9.A;
import h4.C3598c;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import ob.InterfaceC4153j;
import ob.J0;
import tb.AbstractC4463a;
import tb.AbstractC4469g;
import tb.y;
import wb.C4577e;
import wb.InterfaceC4578f;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f38890c = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f38891d = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f38892e = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f38893f = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f38894g = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3598c f38896b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public h(int i7, int i9) {
        this.f38895a = i7;
        if (i7 <= 0) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i9 < 0 || i9 > i7) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "The number of acquired permits should be in 0..").toString());
        }
        k kVar = new k(0L, null, 2);
        this.head$volatile = kVar;
        this.tail$volatile = kVar;
        this._availablePermits$volatile = i7 - i9;
        this.f38896b = new C3598c(this, 5);
    }

    public final boolean a(J0 j02) {
        Object objA;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f38892e;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f38893f.getAndIncrement(this);
        f fVar = f.f38888a;
        long j = andIncrement / ((long) j.f38902f);
        loop0: while (true) {
            objA = AbstractC4463a.a(kVar, j, fVar);
            if (!AbstractC4469g.f(objA)) {
                y yVarD = AbstractC4469g.d(objA);
                while (true) {
                    y yVar = (y) atomicReferenceFieldUpdater.get(this);
                    if (yVar.f37691c >= yVarD.f37691c) {
                        break loop0;
                    }
                    if (!yVarD.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, yVar, yVarD)) {
                        if (atomicReferenceFieldUpdater.get(this) != yVar) {
                            if (yVarD.f()) {
                                yVarD.e();
                            }
                        }
                    }
                    if (yVar.f()) {
                        yVar.e();
                    }
                }
            } else {
                break;
            }
        }
        k kVar2 = (k) AbstractC4469g.d(objA);
        int i7 = (int) (andIncrement % ((long) j.f38902f));
        AtomicReferenceArray atomicReferenceArray = kVar2.f38903e;
        while (!atomicReferenceArray.compareAndSet(i7, null, j02)) {
            if (atomicReferenceArray.get(i7) != null) {
                G1.a aVar = j.f38898b;
                G1.a aVar2 = j.f38899c;
                while (!atomicReferenceArray.compareAndSet(i7, aVar, aVar2)) {
                    if (atomicReferenceArray.get(i7) != aVar) {
                        return false;
                    }
                }
                boolean z3 = j02 instanceof InterfaceC4153j;
                A a3 = A.f4453a;
                if (z3) {
                    Intrinsics.checkNotNull(j02, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
                    ((InterfaceC4153j) j02).n(a3, this.f38896b);
                } else {
                    if (!(j02 instanceof InterfaceC4578f)) {
                        throw new IllegalStateException(("unexpected: " + j02).toString());
                    }
                    ((C4577e) ((InterfaceC4578f) j02)).f38650e = a3;
                }
                return true;
            }
        }
        j02.c(kVar2, i7);
        return true;
    }

    public final void b() {
        int i7;
        Object objA;
        boolean z3;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f38894g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i9 = this.f38895a;
            if (andIncrement >= i9) {
                do {
                    i7 = atomicIntegerFieldUpdater.get(this);
                    if (i7 <= i9) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i7, i9));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i9).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f38890c;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f38891d.getAndIncrement(this);
            long j = andIncrement2 / ((long) j.f38902f);
            g gVar = g.f38889a;
            while (true) {
                objA = AbstractC4463a.a(kVar, j, gVar);
                if (AbstractC4469g.f(objA)) {
                    break;
                }
                y yVarD = AbstractC4469g.d(objA);
                while (true) {
                    y yVar = (y) atomicReferenceFieldUpdater.get(this);
                    if (yVar.f37691c >= yVarD.f37691c) {
                        break;
                    }
                    if (!yVarD.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, yVar, yVarD)) {
                        if (atomicReferenceFieldUpdater.get(this) != yVar) {
                            if (yVarD.f()) {
                                yVarD.e();
                            }
                        }
                    }
                    if (yVar.f()) {
                        yVar.e();
                    }
                }
            }
            k kVar2 = (k) AbstractC4469g.d(objA);
            kVar2.b();
            z3 = false;
            if (kVar2.f37691c <= j) {
                int i10 = (int) (andIncrement2 % ((long) j.f38902f));
                G1.a aVar = j.f38898b;
                AtomicReferenceArray atomicReferenceArray = kVar2.f38903e;
                Object andSet = atomicReferenceArray.getAndSet(i10, aVar);
                if (andSet == null) {
                    int i11 = j.f38897a;
                    for (int i12 = 0; i12 < i11; i12++) {
                        if (atomicReferenceArray.get(i10) == j.f38899c) {
                            z3 = true;
                            break;
                        }
                    }
                    G1.a aVar2 = j.f38898b;
                    G1.a aVar3 = j.f38900d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i10, aVar2, aVar3)) {
                            if (atomicReferenceArray.get(i10) != aVar2) {
                                break;
                            }
                        } else {
                            z3 = true;
                            break;
                        }
                    }
                    z3 = !z3;
                } else if (andSet != j.f38901e) {
                    boolean z7 = andSet instanceof InterfaceC4153j;
                    A a3 = A.f4453a;
                    if (!z7) {
                        if (!(andSet instanceof InterfaceC4578f)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        if (((C4577e) ((InterfaceC4578f) andSet)).g(this, a3) == 0) {
                            z3 = true;
                            break;
                            break;
                        }
                    } else {
                        Intrinsics.checkNotNull(andSet, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
                        InterfaceC4153j interfaceC4153j = (InterfaceC4153j) andSet;
                        G1.a aVarB = interfaceC4153j.b(a3, this.f38896b);
                        if (aVarB != null) {
                            interfaceC4153j.p(aVarB);
                            z3 = true;
                            break;
                            break;
                        }
                    }
                }
            }
        } while (!z3);
    }
}
