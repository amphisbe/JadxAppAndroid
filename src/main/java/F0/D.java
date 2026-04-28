package F0;

import L0.C0531c;
import L0.C0549v;
import L0.InterfaceC0548u;
import android.util.Pair;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import r6.C4350b;
import y0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L0.T[] f2613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public E f2616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f2618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AbstractC0458e[] f2619i;
    public final N0.j j;
    public final L k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public D f2620l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Z f2621m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public N0.l f2622n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f2623o;

    public D(AbstractC0458e[] abstractC0458eArr, long j, N0.j jVar, O0.c cVar, L l9, E e2, N0.l lVar) {
        this.f2619i = abstractC0458eArr;
        this.f2623o = j;
        this.j = jVar;
        this.k = l9;
        C0549v c0549v = e2.f2624a;
        this.f2612b = c0549v.f38968a;
        this.f2616f = e2;
        this.f2621m = Z.f39030d;
        this.f2622n = lVar;
        this.f2613c = new L0.T[abstractC0458eArr.length];
        this.f2618h = new boolean[abstractC0458eArr.length];
        l9.getClass();
        Pair pair = (Pair) c0549v.f38968a;
        Object obj = pair.first;
        C0549v c0549vB = c0549v.b(pair.second);
        K k = (K) ((HashMap) l9.f2660d).get(obj);
        k.getClass();
        ((HashSet) l9.f2665i).add(k);
        J j9 = (J) ((HashMap) l9.f2661e).get(k);
        if (j9 != null) {
            j9.f2649a.d(j9.f2650b);
        }
        k.f2654c.add(c0549vB);
        InterfaceC0548u interfaceC0548uA = k.f2652a.a(c0549vB, cVar, e2.f2625b);
        ((IdentityHashMap) l9.f2659c).put(interfaceC0548uA, k);
        l9.e();
        long j10 = e2.f2627d;
        this.f2611a = j10 != -9223372036854775807L ? new C0531c(interfaceC0548uA, true, 0L, j10) : interfaceC0548uA;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [L0.u, java.lang.Object] */
    public final long a(N0.l lVar, long j, boolean z3, boolean[] zArr) {
        AbstractC0458e[] abstractC0458eArr;
        L0.T[] tArr;
        int i7 = 0;
        while (true) {
            boolean z7 = true;
            if (i7 >= lVar.f5918a) {
                break;
            }
            if (z3 || !lVar.a(this.f2622n, i7)) {
                z7 = false;
            }
            this.f2618h[i7] = z7;
            i7++;
        }
        int i9 = 0;
        while (true) {
            abstractC0458eArr = this.f2619i;
            int length = abstractC0458eArr.length;
            tArr = this.f2613c;
            if (i9 >= length) {
                break;
            }
            if (abstractC0458eArr[i9].f2760a == -2) {
                tArr[i9] = null;
            }
            i9++;
        }
        b();
        this.f2622n = lVar;
        c();
        long jP = this.f2611a.p((N0.b[]) lVar.f5920c, this.f2618h, this.f2613c, zArr, j);
        for (int i10 = 0; i10 < abstractC0458eArr.length; i10++) {
            if (abstractC0458eArr[i10].f2760a == -2 && this.f2622n.b(i10)) {
                tArr[i10] = new C4350b();
            }
        }
        this.f2615e = false;
        for (int i11 = 0; i11 < tArr.length; i11++) {
            if (tArr[i11] != null) {
                A0.b.g(lVar.b(i11));
                if (abstractC0458eArr[i11].f2760a != -2) {
                    this.f2615e = true;
                }
            } else {
                A0.b.g(((N0.b[]) lVar.f5920c)[i11] == null);
            }
        }
        return jP;
    }

    public final void b() {
        if (this.f2620l != null) {
            return;
        }
        int i7 = 0;
        while (true) {
            N0.l lVar = this.f2622n;
            if (i7 >= lVar.f5918a) {
                return;
            }
            lVar.b(i7);
            N0.b bVar = ((N0.b[]) this.f2622n.f5920c)[i7];
            i7++;
        }
    }

    public final void c() {
        if (this.f2620l != null) {
            return;
        }
        int i7 = 0;
        while (true) {
            N0.l lVar = this.f2622n;
            if (i7 >= lVar.f5918a) {
                return;
            }
            lVar.b(i7);
            N0.b bVar = ((N0.b[]) this.f2622n.f5920c)[i7];
            i7++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [L0.U, java.lang.Object] */
    public final long d() {
        if (!this.f2614d) {
            return this.f2616f.f2625b;
        }
        long bufferedPositionUs = this.f2615e ? this.f2611a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.f2616f.f2628e : bufferedPositionUs;
    }

    public final long e() {
        return this.f2616f.f2625b + this.f2623o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [L0.u, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void f() {
        b();
        ?? r02 = this.f2611a;
        try {
            boolean z3 = r02 instanceof C0531c;
            L l9 = this.k;
            if (z3) {
                l9.h(((C0531c) r02).f5151a);
            } else {
                l9.h(r02);
            }
        } catch (RuntimeException e2) {
            A0.b.j("MediaPeriodHolder", "Period release failed.", e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02bd A[LOOP:8: B:66:0x017d->B:108:0x02bd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0922 A[EDGE_INSN: B:625:0x0922->B:451:0x0922 BREAK  A[LOOP:38: B:455:0x0932->B:460:0x0943]] */
    /* JADX WARN: Removed duplicated region for block: B:480:0x096f  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x02b4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final N0.l g(float r55, y0.X r56) {
        /*
            Method dump skipped, instruction units count: 2621
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.D.g(float, y0.X):N0.l");
    }

    public final void h() {
        Object obj = this.f2611a;
        if (obj instanceof C0531c) {
            long j = this.f2616f.f2627d;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            C0531c c0531c = (C0531c) obj;
            c0531c.f5155e = 0L;
            c0531c.f5156f = j;
        }
    }
}
