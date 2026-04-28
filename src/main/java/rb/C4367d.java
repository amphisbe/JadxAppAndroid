package rb;

import java.util.ArrayList;
import ob.AbstractC4133C;
import qb.EnumC4291a;

/* JADX INFO: renamed from: rb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4367d implements sb.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N9.i f37071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC4291a f37073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f37075e;

    public C4367d(N9.i iVar, int i7, EnumC4291a enumC4291a) {
        this.f37071a = iVar;
        this.f37072b = i7;
        this.f37073c = enumC4291a;
    }

    public final Object a(InterfaceC4369f interfaceC4369f, N9.d dVar) throws Throwable {
        Object objJ = AbstractC4133C.j(new sb.e(interfaceC4369f, this, null), dVar);
        return objJ == O9.a.f6161a ? objJ : J9.A.f4453a;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [P9.j, W9.p] */
    public Object b(qb.x xVar, N9.d dVar) {
        switch (this.f37074d) {
            case 0:
                Object objInvoke = ((P9.j) this.f37075e).invoke(xVar, dVar);
                if (objInvoke != O9.a.f6161a) {
                    break;
                }
                break;
            default:
                Object objD = d(new sb.v(xVar), dVar);
                if (objD != O9.a.f6161a) {
                    break;
                }
                break;
        }
        return J9.A.f4453a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [P9.j, W9.p] */
    public C4367d c(N9.i iVar, int i7, EnumC4291a enumC4291a) {
        switch (this.f37074d) {
            case 0:
                return new C4367d((W9.p) this.f37075e, iVar, i7, enumC4291a);
            default:
                return new C4367d(i7, iVar, enumC4291a, (InterfaceC4368e) this.f37075e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    @Override // rb.InterfaceC4368e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object collect(rb.InterfaceC4369f r6, N9.d r7) throws java.lang.Throwable {
        /*
            r5 = this;
            int r0 = r5.f37074d
            switch(r0) {
                case 1: goto La;
                default: goto L5;
            }
        L5:
            java.lang.Object r6 = r5.a(r6, r7)
            return r6
        La:
            J9.A r0 = J9.A.f4453a
            int r1 = r5.f37072b
            r2 = -3
            if (r1 != r2) goto L7b
            N9.i r1 = r7.getContext()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            o4.f r3 = new o4.f
            r4 = 2
            r3.<init>(r4)
            N9.i r4 = r5.f37071a
            java.lang.Object r2 = r4.fold(r2, r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L30
            N9.i r2 = r1.plus(r4)
            goto L35
        L30:
            r2 = 0
            N9.i r2 = ob.AbstractC4165u.a(r1, r4, r2)
        L35:
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r3 == 0) goto L45
            java.lang.Object r6 = r5.d(r6, r7)
            O9.a r7 = O9.a.f6161a
            if (r6 != r7) goto L84
        L43:
            r0 = r6
            goto L84
        L45:
            N9.e r3 = N9.e.f5970a
            N9.g r4 = r2.get(r3)
            N9.g r1 = r1.get(r3)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r1 == 0) goto L7b
            N9.i r1 = r7.getContext()
            boolean r3 = r6 instanceof sb.v
            if (r3 != 0) goto L68
            boolean r3 = r6 instanceof sb.r
            if (r3 == 0) goto L62
            goto L68
        L62:
            sb.z r3 = new sb.z
            r3.<init>(r6, r1)
            r6 = r3
        L68:
            sb.g r1 = new sb.g
            r3 = 0
            r1.<init>(r5, r3)
            java.lang.Object r3 = tb.AbstractC4469g.l(r2)
            java.lang.Object r6 = sb.AbstractC4422c.b(r2, r6, r3, r1, r7)
            O9.a r7 = O9.a.f6161a
            if (r6 != r7) goto L84
            goto L43
        L7b:
            java.lang.Object r6 = r5.a(r6, r7)
            O9.a r7 = O9.a.f6161a
            if (r6 != r7) goto L84
            goto L43
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.C4367d.collect(rb.f, N9.d):java.lang.Object");
    }

    public Object d(InterfaceC4369f interfaceC4369f, N9.d dVar) {
        Object objCollect = ((InterfaceC4368e) this.f37075e).collect(interfaceC4369f, dVar);
        return objCollect == O9.a.f6161a ? objCollect : J9.A.f4453a;
    }

    public final String f() {
        ArrayList arrayList = new ArrayList(4);
        N9.j jVar = N9.j.f5971a;
        N9.i iVar = this.f37071a;
        if (iVar != jVar) {
            arrayList.add("context=" + iVar);
        }
        int i7 = this.f37072b;
        if (i7 != -3) {
            arrayList.add("capacity=" + i7);
        }
        EnumC4291a enumC4291a = EnumC4291a.f36456a;
        EnumC4291a enumC4291a2 = this.f37073c;
        if (enumC4291a2 != enumC4291a) {
            arrayList.add("onBufferOverflow=" + enumC4291a2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        return com.applovin.impl.N.n(sb2, K9.t.J0(arrayList, ", ", null, null, null, 62), ']');
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // sb.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final rb.InterfaceC4368e j(N9.i r5, int r6, qb.EnumC4291a r7) {
        /*
            r4 = this;
            N9.i r0 = r4.f37071a
            N9.i r5 = r5.plus(r0)
            qb.a r1 = qb.EnumC4291a.f36456a
            qb.a r2 = r4.f37073c
            int r3 = r4.f37072b
            if (r7 == r1) goto Lf
            goto L26
        Lf:
            r7 = -3
            if (r3 != r7) goto L13
            goto L25
        L13:
            if (r6 != r7) goto L17
        L15:
            r6 = r3
            goto L25
        L17:
            r7 = -2
            if (r3 != r7) goto L1b
            goto L25
        L1b:
            if (r6 != r7) goto L1e
            goto L15
        L1e:
            int r6 = r6 + r3
            if (r6 < 0) goto L22
            goto L25
        L22:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L25:
            r7 = r2
        L26:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L31
            if (r6 != r3) goto L31
            if (r7 != r2) goto L31
            return r4
        L31:
            rb.d r5 = r4.c(r5, r6, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.C4367d.j(N9.i, int, qb.a):rb.e");
    }

    public final String toString() {
        switch (this.f37074d) {
            case 0:
                return "block[" + ((P9.j) this.f37075e) + "] -> " + f();
            default:
                return ((InterfaceC4368e) this.f37075e) + " -> " + f();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4367d(int i7, N9.i iVar, EnumC4291a enumC4291a, InterfaceC4368e interfaceC4368e) {
        this(iVar, i7, enumC4291a);
        this.f37074d = 1;
        this.f37075e = interfaceC4368e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4367d(W9.p pVar, N9.i iVar, int i7, EnumC4291a enumC4291a) {
        this(iVar, i7, enumC4291a);
        this.f37074d = 0;
        this.f37075e = (P9.j) pVar;
    }
}
