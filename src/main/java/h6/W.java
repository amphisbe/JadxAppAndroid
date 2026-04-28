package h6;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes3.dex */
public abstract class W extends F implements Set {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f32686c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient M f32687b;

    public static int l(int i7) {
        int iMax = Math.max(i7, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static W m(int i7, Object... objArr) {
        if (i7 == 0) {
            return r0.j;
        }
        if (i7 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new z0(obj);
        }
        int iL = l(i7);
        Object[] objArr2 = new Object[iL];
        int i9 = iL - 1;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < i7; i12++) {
            Object obj2 = objArr[i12];
            if (obj2 == null) {
                throw new NullPointerException(AbstractC4653o.a(20, i12, "at index "));
            }
            int iHashCode = obj2.hashCode();
            int iN = AbstractC3622t.n(iHashCode);
            while (true) {
                int i13 = iN & i9;
                Object obj3 = objArr2[i13];
                if (obj3 == null) {
                    objArr[i11] = obj2;
                    objArr2[i13] = obj2;
                    i10 += iHashCode;
                    i11++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iN++;
            }
        }
        Arrays.fill(objArr, i11, i7, (Object) null);
        if (i11 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new z0(obj4);
        }
        if (l(i11) < iL / 2) {
            return m(i11, objArr);
        }
        int length = objArr.length;
        if (i11 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i11);
        }
        return new r0(objArr, i10, objArr2, i9, i11);
    }

    public static W n(Collection collection) {
        if ((collection instanceof W) && !(collection instanceof SortedSet)) {
            W w9 = (W) collection;
            if (!w9.j()) {
                return w9;
            }
        }
        Object[] array = collection.toArray();
        return m(array.length, array);
    }

    @Override // h6.F
    public M b() {
        M m3 = this.f32687b;
        if (m3 != null) {
            return m3;
        }
        M mO = o();
        this.f32687b = mO;
        return mO;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof W) && (this instanceof r0)) {
            W w9 = (W) obj;
            w9.getClass();
            if ((w9 instanceof r0) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC3622t.i(this);
    }

    public M o() {
        Object[] array = toArray(F.f32662a);
        I i7 = M.f32673b;
        return M.l(array.length, array);
    }

    @Override // h6.F
    public Object writeReplace() {
        return new V(toArray(F.f32662a));
    }
}
