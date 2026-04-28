package j1;

import A0.A;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements i1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f33367a = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f33368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PriorityQueue f33369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f33370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f33371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f33372f;

    public h() {
        for (int i7 = 0; i7 < 10; i7++) {
            this.f33367a.add(new g(1));
        }
        this.f33368b = new ArrayDeque();
        for (int i9 = 0; i9 < 2; i9++) {
            ArrayDeque arrayDeque = this.f33368b;
            com.ss.ttvideoengine.strategy.f fVar = new com.ss.ttvideoengine.strategy.f(this, 7);
            M0.a aVar = new M0.a();
            aVar.f5593g = fVar;
            arrayDeque.add(aVar);
        }
        this.f33369c = new PriorityQueue();
    }

    public abstract Z6.a a();

    @Override // E0.c
    public final void b(i1.e eVar) {
        A0.b.e(eVar == this.f33370d);
        g gVar = (g) eVar;
        if (gVar.f(Integer.MIN_VALUE)) {
            gVar.o();
            this.f33367a.add(gVar);
        } else {
            long j = this.f33372f;
            this.f33372f = 1 + j;
            gVar.j = j;
            this.f33369c.add(gVar);
        }
        this.f33370d = null;
    }

    public abstract void c(g gVar);

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
    
        return null;
     */
    @Override // E0.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public M0.a dequeueOutputBuffer() {
        /*
            r12 = this;
            java.util.ArrayDeque r0 = r12.f33368b
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto La
            return r2
        La:
            java.util.PriorityQueue r1 = r12.f33369c
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L6d
            java.lang.Object r3 = r1.peek()
            j1.g r3 = (j1.g) r3
            int r4 = A0.A.f7a
            long r3 = r3.f2061f
            long r5 = r12.f33371e
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L6d
            java.lang.Object r1 = r1.poll()
            j1.g r1 = (j1.g) r1
            r3 = 4
            boolean r4 = r1.f(r3)
            java.util.ArrayDeque r5 = r12.f33367a
            if (r4 == 0) goto L41
            java.lang.Object r0 = r0.pollFirst()
            M0.a r0 = (M0.a) r0
            r0.a(r3)
            r1.o()
            r5.add(r1)
            return r0
        L41:
            r12.c(r1)
            boolean r3 = r12.e()
            if (r3 == 0) goto L66
            Z6.a r9 = r12.a()
            java.lang.Object r0 = r0.pollFirst()
            M0.a r0 = (M0.a) r0
            long r7 = r1.f2061f
            r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r6 = r0
            r6.p(r7, r9, r10)
            r1.o()
            r5.add(r1)
            return r0
        L66:
            r1.o()
            r5.add(r1)
            goto La
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.h.dequeueOutputBuffer():M0.a");
    }

    @Override // E0.c
    public final Object dequeueInputBuffer() {
        A0.b.g(this.f33370d == null);
        ArrayDeque arrayDeque = this.f33367a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        g gVar = (g) arrayDeque.pollFirst();
        this.f33370d = gVar;
        return gVar;
    }

    public abstract boolean e();

    @Override // E0.c
    public void flush() {
        ArrayDeque arrayDeque;
        this.f33372f = 0L;
        this.f33371e = 0L;
        while (true) {
            PriorityQueue priorityQueue = this.f33369c;
            boolean zIsEmpty = priorityQueue.isEmpty();
            arrayDeque = this.f33367a;
            if (zIsEmpty) {
                break;
            }
            g gVar = (g) priorityQueue.poll();
            int i7 = A.f7a;
            gVar.o();
            arrayDeque.add(gVar);
        }
        g gVar2 = this.f33370d;
        if (gVar2 != null) {
            gVar2.o();
            arrayDeque.add(gVar2);
            this.f33370d = null;
        }
    }

    @Override // E0.c
    public void release() {
    }

    @Override // i1.c
    public final void setPositionUs(long j) {
        this.f33371e = j;
    }
}
