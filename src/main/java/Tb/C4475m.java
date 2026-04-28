package tb;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;

/* JADX INFO: renamed from: tb.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4475m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37671a = AtomicReferenceFieldUpdater.newUpdater(C4475m.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37672b = AtomicReferenceFieldUpdater.newUpdater(C4475m.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37673c = AtomicReferenceFieldUpdater.newUpdater(C4475m.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final boolean c(C4475m c4475m, int i7) {
        while (true) {
            C4475m c4475mD = d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37672b;
            if (c4475mD == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    c4475mD = (C4475m) obj;
                    if (!c4475mD.g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c4475mD);
                }
            }
            if (c4475mD instanceof C4472j) {
                return (((C4472j) c4475mD).f37670d & i7) == 0 && c4475mD.c(c4475m, i7);
            }
            atomicReferenceFieldUpdater.set(c4475m, c4475mD);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f37671a;
            atomicReferenceFieldUpdater2.set(c4475m, this);
            while (!atomicReferenceFieldUpdater2.compareAndSet(c4475mD, this, c4475m)) {
                if (atomicReferenceFieldUpdater2.get(c4475mD) != this) {
                    break;
                }
            }
            c4475m.e(this);
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        r6 = ((tb.v) r6).f37688a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        if (r5.get(r4) == r3) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final tb.C4475m d() {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = tb.C4475m.f37672b
            java.lang.Object r1 = r0.get(r9)
            tb.m r1 = (tb.C4475m) r1
            r2 = 0
            r3 = r1
        La:
            r4 = r2
        Lb:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = tb.C4475m.f37671a
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L24
            if (r1 != r3) goto L16
            return r3
        L16:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L1d
            return r3
        L1d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L16
            goto L0
        L24:
            boolean r7 = r9.g()
            if (r7 == 0) goto L2b
            return r2
        L2b:
            boolean r7 = r6 instanceof tb.v
            if (r7 == 0) goto L4b
            if (r4 == 0) goto L44
            tb.v r6 = (tb.v) r6
            tb.m r6 = r6.f37688a
        L35:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L3d
            r3 = r4
            goto La
        L3d:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L35
            goto L0
        L44:
            java.lang.Object r3 = r0.get(r3)
            tb.m r3 = (tb.C4475m) r3
            goto Lb
        L4b:
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r4)
            r4 = r6
            tb.m r4 = (tb.C4475m) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: tb.C4475m.d():tb.m");
    }

    public final void e(C4475m c4475m) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37672b;
            C4475m c4475m2 = (C4475m) atomicReferenceFieldUpdater.get(c4475m);
            if (f37671a.get(this) != c4475m) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(c4475m, c4475m2, this)) {
                if (atomicReferenceFieldUpdater.get(c4475m) != c4475m2) {
                    break;
                }
            }
            if (g()) {
                c4475m.d();
                return;
            }
            return;
        }
    }

    public final C4475m f() {
        C4475m c4475m;
        Object obj = f37671a.get(this);
        v vVar = obj instanceof v ? (v) obj : null;
        if (vVar != null && (c4475m = vVar.f37688a) != null) {
            return c4475m;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (C4475m) obj;
    }

    public boolean g() {
        return f37671a.get(this) instanceof v;
    }

    public String toString() {
        return new C4474l(this, AbstractC4133C.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + AbstractC4133C.p(this);
    }
}
