package Ja;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Ja.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0504k extends AbstractC0507n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0501h f4555a;

    public AbstractC0504k() {
        this.f4555a = new C0501h();
    }

    public final boolean g() {
        int i7 = 0;
        while (true) {
            A a3 = this.f4555a.f4550a;
            if (i7 >= a3.f4499b.size()) {
                Iterator it = a3.d().iterator();
                while (it.hasNext()) {
                    if (!C0501h.e((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            }
            if (!C0501h.e((Map.Entry) a3.f4499b.get(i7))) {
                return false;
            }
            i7++;
        }
    }

    public final int h() {
        A a3;
        int i7 = 0;
        int iD = 0;
        while (true) {
            a3 = this.f4555a.f4550a;
            if (i7 >= a3.f4499b.size()) {
                break;
            }
            Map.Entry entry = (Map.Entry) a3.f4499b.get(i7);
            iD += C0501h.d((C0505l) entry.getKey(), entry.getValue());
            i7++;
        }
        for (Map.Entry entry2 : a3.d()) {
            iD += C0501h.d((C0505l) entry2.getKey(), entry2.getValue());
        }
        return iD;
    }

    public final Object i(C0506m c0506m) {
        m(c0506m);
        A a3 = this.f4555a.f4550a;
        C0505l c0505l = c0506m.f4562d;
        Object obj = a3.get(c0505l);
        if (obj == null) {
            return c0506m.f4560b;
        }
        if (!c0505l.f4558c) {
            return c0506m.a(obj);
        }
        if (c0505l.f4557b.f4525a != P.ENUM) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(c0506m.a(it.next()));
        }
        return arrayList;
    }

    public final boolean j(C0506m c0506m) {
        m(c0506m);
        C0501h c0501h = this.f4555a;
        c0501h.getClass();
        C0505l c0505l = c0506m.f4562d;
        if (c0505l.f4558c) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return c0501h.f4550a.get(c0505l) != null;
    }

    public final void k() {
        this.f4555a.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean l(H0.v r9, A0.x r10, Ja.C0500g r11, int r12) throws Ja.q {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Ja.AbstractC0504k.l(H0.v, A0.x, Ja.g, int):boolean");
    }

    public final void m(C0506m c0506m) {
        if (c0506m.f4559a != getDefaultInstanceForType()) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }

    public AbstractC0504k(AbstractC0503j abstractC0503j) {
        abstractC0503j.f4553b.f();
        abstractC0503j.f4554c = false;
        this.f4555a = abstractC0503j.f4553b;
    }
}
