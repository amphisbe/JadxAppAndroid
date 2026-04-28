package qb;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends tb.y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f36512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f36513f;

    public r(long j, r rVar, j jVar, int i7) {
        super(j, rVar, i7);
        this.f36512e = jVar;
        this.f36513f = new AtomicReferenceArray(l.f36490b * 2);
    }

    @Override // tb.y
    public final int g() {
        return l.f36490b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x005b, code lost:
    
        n(r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005e, code lost:
    
        if (r1 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0060, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);
        r7 = r4.f36486b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0065, code lost:
    
        if (r7 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0067, code lost:
    
        tb.AbstractC4469g.a(r7, r0, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return;
     */
    @Override // tb.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(int r7, N9.i r8) {
        /*
            r6 = this;
            int r0 = qb.l.f36490b
            if (r7 < r0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            if (r1 == 0) goto La
            int r7 = r7 - r0
        La:
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r6.f36513f
            int r2 = r7 * 2
            java.lang.Object r0 = r0.get(r2)
        L12:
            java.lang.Object r2 = r6.l(r7)
            boolean r3 = r2 instanceof ob.J0
            qb.j r4 = r6.f36512e
            r5 = 0
            if (r3 != 0) goto L6b
            boolean r3 = r2 instanceof qb.F
            if (r3 == 0) goto L22
            goto L6b
        L22:
            G1.a r3 = qb.l.j
            if (r2 == r3) goto L5b
            G1.a r3 = qb.l.k
            if (r2 != r3) goto L2b
            goto L5b
        L2b:
            G1.a r3 = qb.l.f36495g
            if (r2 == r3) goto L12
            G1.a r3 = qb.l.f36494f
            if (r2 != r3) goto L34
            goto L12
        L34:
            G1.a r7 = qb.l.f36497i
            if (r2 == r7) goto L5a
            G1.a r7 = qb.l.f36492d
            if (r2 != r7) goto L3d
            goto L5a
        L3d:
            G1.a r7 = qb.l.f36498l
            if (r2 != r7) goto L42
            return
        L42:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "unexpected state: "
            r8.<init>(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L5a:
            return
        L5b:
            r6.n(r7, r5)
            if (r1 == 0) goto L6a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            W9.l r7 = r4.f36486b
            if (r7 == 0) goto L6a
            tb.AbstractC4469g.a(r7, r0, r8)
        L6a:
            return
        L6b:
            if (r1 == 0) goto L70
            G1.a r3 = qb.l.j
            goto L72
        L70:
            G1.a r3 = qb.l.k
        L72:
            boolean r2 = r6.k(r7, r2, r3)
            if (r2 == 0) goto L12
            r6.n(r7, r5)
            r2 = r1 ^ 1
            r6.m(r7, r2)
            if (r1 == 0) goto L8c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            W9.l r7 = r4.f36486b
            if (r7 == 0) goto L8c
            tb.AbstractC4469g.a(r7, r0, r8)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qb.r.h(int, N9.i):void");
    }

    public final boolean k(int i7, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f36513f;
        int i9 = (i7 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i9, obj, obj2)) {
            if (atomicReferenceArray.get(i9) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object l(int i7) {
        return this.f36513f.get((i7 * 2) + 1);
    }

    public final void m(int i7, boolean z3) {
        if (z3) {
            j jVar = this.f36512e;
            Intrinsics.checkNotNull(jVar);
            jVar.J((this.f37691c * ((long) l.f36490b)) + ((long) i7));
        }
        i();
    }

    public final void n(int i7, Object obj) {
        this.f36513f.set(i7 * 2, obj);
    }

    public final void o(int i7, G1.a aVar) {
        this.f36513f.set((i7 * 2) + 1, aVar);
    }
}
