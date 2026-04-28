package wb;

import J9.A;
import K9.t;
import W9.l;
import W9.p;
import W9.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4151i;
import ob.InterfaceC4153j;
import ob.J0;
import tb.y;

/* JADX INFO: renamed from: wb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4577e implements InterfaceC4151i, InterfaceC4578f, J0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f38645f = AtomicReferenceFieldUpdater.newUpdater(C4577e.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N9.i f38646a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f38648c;
    private volatile /* synthetic */ Object state$volatile = AbstractC4580h.f38652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f38647b = new ArrayList(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38649d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f38650e = AbstractC4580h.f38655d;

    public C4577e(N9.i iVar) {
        this.f38646a = iVar;
    }

    @Override // ob.InterfaceC4151i
    public final void a(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f38645f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == AbstractC4580h.f38653b) {
                return;
            }
            G1.a aVar = AbstractC4580h.f38654c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, aVar)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            ArrayList arrayList = this.f38647b;
            if (arrayList == null) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C4575c) it.next()).a();
            }
            this.f38650e = AbstractC4580h.f38655d;
            this.f38647b = null;
            return;
        }
    }

    public final Object b(P9.c cVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f38645f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        C4575c c4575c = (C4575c) obj;
        Object obj2 = this.f38650e;
        ArrayList<C4575c> arrayList = this.f38647b;
        if (arrayList != null) {
            for (C4575c c4575c2 : arrayList) {
                if (c4575c2 != c4575c) {
                    c4575c2.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, AbstractC4580h.f38653b);
            this.f38650e = AbstractC4580h.f38655d;
            this.f38647b = null;
        }
        Object objInvoke = c4575c.f38634c.invoke(c4575c.f38632a, c4575c.f38635d, obj2);
        G1.a aVar = AbstractC4580h.f38656e;
        N9.d dVar = c4575c.f38636e;
        if (c4575c.f38635d == aVar) {
            Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((l) dVar).invoke(cVar);
        }
        Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
        return ((p) dVar).invoke(objInvoke, cVar);
    }

    @Override // ob.J0
    public final void c(y yVar, int i7) {
        this.f38648c = yVar;
        this.f38649d = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(P9.c r11) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wb.C4577e.d(P9.c):java.lang.Object");
    }

    public final C4575c e(Object obj) {
        ArrayList arrayList = this.f38647b;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C4575c) next).f38632a == obj) {
                obj2 = next;
                break;
            }
        }
        C4575c c4575c = (C4575c) obj2;
        if (c4575c != null) {
            return c4575c;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    public final void f(C4575c c4575c, boolean z3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f38645f;
        if (atomicReferenceFieldUpdater.get(this) instanceof C4575c) {
            return;
        }
        Object obj = c4575c.f38632a;
        if (!z3) {
            ArrayList arrayList = this.f38647b;
            Intrinsics.checkNotNull(arrayList);
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((C4575c) it.next()).f38632a == obj) {
                        throw new IllegalStateException(com.mbridge.msdk.video.bt.component.e.g(obj, "Cannot use select clauses on the same object: ").toString());
                    }
                }
            }
        }
        c4575c.f38633b.invoke(obj, this, c4575c.f38635d);
        if (this.f38650e != AbstractC4580h.f38655d) {
            atomicReferenceFieldUpdater.set(this, c4575c);
            return;
        }
        if (!z3) {
            ArrayList arrayList2 = this.f38647b;
            Intrinsics.checkNotNull(arrayList2);
            arrayList2.add(c4575c);
        }
        c4575c.f38638g = this.f38648c;
        c4575c.f38639h = this.f38649d;
        this.f38648c = null;
        this.f38649d = -1;
    }

    public final int g(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f38645f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof InterfaceC4153j)) {
                if (Intrinsics.areEqual(obj3, AbstractC4580h.f38653b) || (obj3 instanceof C4575c)) {
                    return 3;
                }
                if (Intrinsics.areEqual(obj3, AbstractC4580h.f38654c)) {
                    return 2;
                }
                if (Intrinsics.areEqual(obj3, AbstractC4580h.f38652a)) {
                    List listX = Yb.l.X(obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, listX)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                            break;
                        }
                    }
                    return 1;
                }
                if (!(obj3 instanceof List)) {
                    throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                }
                ArrayList arrayListR0 = t.R0((Collection) obj3, obj);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, arrayListR0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        break;
                    }
                }
                return 1;
            }
            C4575c c4575cE = e(obj);
            if (c4575cE != null) {
                q qVar = c4575cE.f38637f;
                q qVar2 = qVar != null ? (q) qVar.invoke(this, c4575cE.f38635d, obj2) : null;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, c4575cE)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        break;
                    }
                }
                InterfaceC4153j interfaceC4153j = (InterfaceC4153j) obj3;
                this.f38650e = obj2;
                G1.a aVarB = interfaceC4153j.b(A.f4453a, qVar2);
                if (aVarB == null) {
                    this.f38650e = AbstractC4580h.f38655d;
                    return 2;
                }
                interfaceC4153j.p(aVarB);
                return 0;
            }
            continue;
        }
    }
}
