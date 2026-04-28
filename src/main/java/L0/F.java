package L0;

import h6.AbstractC3622t;
import h6.e0;
import h6.l0;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import y0.C4656s;
import y0.C4658u;
import y0.C4660w;
import y0.C4663z;

/* JADX INFO: loaded from: classes.dex */
public final class F extends AbstractC0537i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C4663z f5019q;
    public final AbstractC0529a[] j;
    public final y0.X[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f5020l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Z5.e f5021m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5022n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long[][] f5023o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public B0.a f5024p;

    static {
        C4656s c4656s = new C4656s();
        h6.I i7 = h6.M.f32673b;
        l0 l0Var = l0.f32726e;
        Collections.emptyList();
        l0 l0Var2 = l0.f32726e;
        f5019q = new C4663z("MergingMediaSource", new C4658u(c4656s), null, new C4660w(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), y0.C.f38937G);
    }

    public F(AbstractC0529a... abstractC0529aArr) {
        Z5.e eVar = new Z5.e(9);
        this.j = abstractC0529aArr;
        this.f5021m = eVar;
        this.f5020l = new ArrayList(Arrays.asList(abstractC0529aArr));
        this.f5022n = -1;
        this.k = new y0.X[abstractC0529aArr.length];
        this.f5023o = new long[0][];
        new HashMap();
        AbstractC3622t.d(8, "expectedKeys");
        new e0().a().r();
    }

    @Override // L0.AbstractC0529a
    public final InterfaceC0548u a(C0549v c0549v, O0.c cVar, long j) {
        AbstractC0529a[] abstractC0529aArr = this.j;
        int length = abstractC0529aArr.length;
        InterfaceC0548u[] interfaceC0548uArr = new InterfaceC0548u[length];
        y0.X[] xArr = this.k;
        int iB = xArr[0].b(c0549v.f38968a);
        for (int i7 = 0; i7 < length; i7++) {
            interfaceC0548uArr[i7] = abstractC0529aArr[i7].a(c0549v.b(xArr[i7].l(iB)), cVar, j - this.f5023o[iB][i7]);
        }
        return new E(this.f5021m, this.f5023o[iB], interfaceC0548uArr);
    }

    @Override // L0.AbstractC0529a
    public final C4663z f() {
        AbstractC0529a[] abstractC0529aArr = this.j;
        return abstractC0529aArr.length > 0 ? abstractC0529aArr[0].f() : f5019q;
    }

    @Override // L0.AbstractC0537i, L0.AbstractC0529a
    public final void g() throws B0.a {
        B0.a aVar = this.f5024p;
        if (aVar != null) {
            throw aVar;
        }
        super.g();
    }

    @Override // L0.AbstractC0529a
    public final void i(O0.e eVar) {
        this.f5178i = eVar;
        this.f5177h = A0.A.l(null);
        int i7 = 0;
        while (true) {
            AbstractC0529a[] abstractC0529aArr = this.j;
            if (i7 >= abstractC0529aArr.length) {
                return;
            }
            r(Integer.valueOf(i7), abstractC0529aArr[i7]);
            i7++;
        }
    }

    @Override // L0.AbstractC0529a
    public final void k(InterfaceC0548u interfaceC0548u) {
        E e2 = (E) interfaceC0548u;
        int i7 = 0;
        while (true) {
            AbstractC0529a[] abstractC0529aArr = this.j;
            if (i7 >= abstractC0529aArr.length) {
                return;
            }
            AbstractC0529a abstractC0529a = abstractC0529aArr[i7];
            InterfaceC0548u interfaceC0548u2 = e2.f5011a[i7];
            if (interfaceC0548u2 instanceof C) {
                interfaceC0548u2 = ((C) interfaceC0548u2).f5006a;
            }
            abstractC0529a.k(interfaceC0548u2);
            i7++;
        }
    }

    @Override // L0.AbstractC0537i, L0.AbstractC0529a
    public final void m() {
        super.m();
        Arrays.fill(this.k, (Object) null);
        this.f5022n = -1;
        this.f5024p = null;
        ArrayList arrayList = this.f5020l;
        arrayList.clear();
        Collections.addAll(arrayList, this.j);
    }

    @Override // L0.AbstractC0537i
    public final C0549v p(Object obj, C0549v c0549v) {
        if (((Integer) obj).intValue() == 0) {
            return c0549v;
        }
        return null;
    }

    @Override // L0.AbstractC0537i
    public final void q(Object obj, AbstractC0529a abstractC0529a, y0.X x3) {
        Integer num = (Integer) obj;
        if (this.f5024p != null) {
            return;
        }
        if (this.f5022n == -1) {
            this.f5022n = x3.h();
        } else if (x3.h() != this.f5022n) {
            this.f5024p = new B0.a();
            return;
        }
        int length = this.f5023o.length;
        y0.X[] xArr = this.k;
        if (length == 0) {
            this.f5023o = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f5022n, xArr.length);
        }
        ArrayList arrayList = this.f5020l;
        arrayList.remove(abstractC0529a);
        xArr[num.intValue()] = x3;
        if (arrayList.isEmpty()) {
            j(xArr[0]);
        }
    }
}
