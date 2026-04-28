package lb;

import K9.AbstractC0528l;
import K9.C0527k;
import K9.w;
import i4.C3670a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k extends l {
    public static C3868a J(Iterator it) {
        Intrinsics.checkNotNullParameter(it, "<this>");
        return K(new C0527k(it, 3));
    }

    public static C3868a K(i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        if (!(iVar instanceof C3868a)) {
            iVar = new C3868a(iVar);
        }
        return (C3868a) iVar;
    }

    public static int L(i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Iterator it = iVar.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            it.next();
            i7++;
            if (i7 < 0) {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        return i7;
    }

    public static i M(i iVar, int i7) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        if (i7 >= 0) {
            return i7 == 0 ? iVar : iVar instanceof c ? ((c) iVar).a(i7) : new C3869b(iVar, i7, 0);
        }
        throw new IllegalArgumentException(AbstractC4549a.e(i7, "Requested element count ", " is less than zero.").toString());
    }

    public static f N(i iVar, W9.l predicate) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new f(iVar, true, predicate);
    }

    public static f O(i iVar, W9.l predicate) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new f(iVar, false, predicate);
    }

    public static Object P(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        e eVar = new e(fVar);
        if (eVar.hasNext()) {
            return eVar.next();
        }
        return null;
    }

    public static g Q(i iVar, W9.l transform) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new g(iVar, transform, m.f34251a);
    }

    public static final g R(i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        C3670a iterator = new C3670a(13);
        if (!(iVar instanceof q)) {
            return new g(iVar, new C3670a(14), iterator);
        }
        q qVar = (q) iVar;
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        return new g(qVar.f34264a, qVar.f34265b, iterator);
    }

    public static C3868a S(W9.a nextFunction) {
        Intrinsics.checkNotNullParameter(nextFunction, "nextFunction");
        return K(new U9.h(nextFunction, new C4.l(nextFunction, 3)));
    }

    public static i T(W9.l nextFunction, Object obj) {
        Intrinsics.checkNotNullParameter(nextFunction, "nextFunction");
        return obj == null ? d.f34231a : new U9.h(new C4.i(obj, 10), nextFunction);
    }

    public static String U(i iVar, String separator) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter("", "prefix");
        Intrinsics.checkNotNullParameter("", "postfix");
        Intrinsics.checkNotNullParameter("...", "truncated");
        StringBuilder buffer = new StringBuilder();
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter("", "prefix");
        Intrinsics.checkNotNullParameter("", "postfix");
        Intrinsics.checkNotNullParameter("...", "truncated");
        buffer.append((CharSequence) "");
        int i7 = 0;
        for (Object obj : iVar) {
            i7++;
            if (i7 > 1) {
                buffer.append((CharSequence) separator);
            }
            AbstractC4550a.c(buffer, obj, null);
        }
        buffer.append((CharSequence) "");
        return buffer.toString();
    }

    public static q V(i iVar, W9.l transform) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new q(iVar, transform);
    }

    public static f W(i iVar, W9.l transform) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        q qVar = new q(iVar, transform);
        Intrinsics.checkNotNullParameter(qVar, "<this>");
        f fVarO = O(qVar, new C3670a(15));
        Intrinsics.checkNotNull(fVarO, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return fVarO;
    }

    public static g X(q qVar, Object obj) {
        Intrinsics.checkNotNullParameter(qVar, "<this>");
        Object[] elements = {obj};
        Intrinsics.checkNotNullParameter(elements, "elements");
        i[] elements2 = {qVar, AbstractC0528l.n0(elements)};
        Intrinsics.checkNotNullParameter(elements2, "elements");
        return R(AbstractC0528l.n0(elements2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static i Y(C0527k c0527k, int i7) {
        Intrinsics.checkNotNullParameter(c0527k, "<this>");
        if (i7 >= 0) {
            return i7 == 0 ? d.f34231a : c0527k instanceof c ? ((c) c0527k).b(i7) : new C3869b(c0527k, i7, 1);
        }
        throw new IllegalArgumentException(AbstractC4549a.e(i7, "Requested element count ", " is less than zero.").toString());
    }

    public static List Z(i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Iterator it = iVar.iterator();
        if (!it.hasNext()) {
            return w.f4882a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Yb.l.X(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
