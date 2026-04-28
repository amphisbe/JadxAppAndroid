package h6;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: renamed from: h6.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3605b0 extends W implements NavigableSet, A0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Comparator f32695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient AbstractC3605b0 f32696e;

    public AbstractC3605b0(Comparator comparator) {
        this.f32695d = comparator;
    }

    public static s0 p(Comparator comparator, int i7, Object... objArr) {
        if (i7 == 0) {
            return q(comparator);
        }
        AbstractC3622t.b(i7, objArr);
        Arrays.sort(objArr, 0, i7, comparator);
        int i9 = 1;
        for (int i10 = 1; i10 < i7; i10++) {
            Object obj = objArr[i10];
            if (comparator.compare(obj, objArr[i9 - 1]) != 0) {
                objArr[i9] = obj;
                i9++;
            }
        }
        Arrays.fill(objArr, i9, i7, (Object) null);
        if (i9 < objArr.length / 2) {
            objArr = Arrays.copyOf(objArr, i9);
        }
        return new s0(M.l(i9, objArr), comparator);
    }

    public static s0 q(Comparator comparator) {
        return j0.f32722a.equals(comparator) ? s0.f32762g : new s0(l0.f32726e, comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.f32695d;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        AbstractC3605b0 abstractC3605b0Q = this.f32696e;
        if (abstractC3605b0Q == null) {
            s0 s0Var = (s0) this;
            Comparator comparatorReverseOrder = Collections.reverseOrder(s0Var.f32695d);
            abstractC3605b0Q = s0Var.isEmpty() ? q(comparatorReverseOrder) : new s0(s0Var.f32763f.s(), comparatorReverseOrder);
            this.f32696e = abstractC3605b0Q;
            abstractC3605b0Q.f32696e = this;
        }
        return abstractC3605b0Q;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z3) {
        obj.getClass();
        s0 s0Var = (s0) this;
        return s0Var.s(0, s0Var.t(obj, z3));
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final s0 subSet(Object obj, boolean z3, Object obj2, boolean z7) {
        obj.getClass();
        obj2.getClass();
        if (this.f32695d.compare(obj, obj2) > 0) {
            throw new IllegalArgumentException();
        }
        s0 s0Var = (s0) this;
        s0 s0VarS = s0Var.s(s0Var.u(obj, z3), s0Var.f32763f.size());
        return s0VarS.s(0, s0VarS.t(obj2, z7));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z3) {
        obj.getClass();
        s0 s0Var = (s0) this;
        return s0Var.s(s0Var.u(obj, z3), s0Var.f32763f.size());
    }

    @Override // h6.W, h6.F
    public Object writeReplace() {
        return new C3603a0(this.f32695d, toArray(F.f32662a));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        s0 s0Var = (s0) this;
        return s0Var.s(0, s0Var.t(obj, false));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        s0 s0Var = (s0) this;
        return s0Var.s(s0Var.u(obj, true), s0Var.f32763f.size());
    }
}
