package r;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Collection, Set {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Object[] f36546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f36547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Object[] f36548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f36549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f36550h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f36551i = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f36552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f36553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36554c;

    public f(int i7) {
        if (i7 == 0) {
            this.f36552a = h.f36559a;
            this.f36553b = h.f36561c;
        } else {
            b(i7);
        }
        this.f36554c = 0;
    }

    public static void c(int[] iArr, Object[] objArr, int i7) {
        if (iArr.length == 8) {
            synchronized (f36551i) {
                try {
                    if (f36549g < 10) {
                        objArr[0] = f36548f;
                        objArr[1] = iArr;
                        for (int i9 = i7 - 1; i9 >= 2; i9--) {
                            objArr[i9] = null;
                        }
                        f36548f = objArr;
                        f36549g++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (f36550h) {
                try {
                    if (f36547e < 10) {
                        objArr[0] = f36546d;
                        objArr[1] = iArr;
                        for (int i10 = i7 - 1; i10 >= 2; i10--) {
                            objArr[i10] = null;
                        }
                        f36546d = objArr;
                        f36547e++;
                    }
                } finally {
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i7;
        int iG;
        int i9 = this.f36554c;
        if (obj == null) {
            iG = h();
            i7 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i7 = iHashCode;
            iG = g(iHashCode, obj);
        }
        if (iG >= 0) {
            return false;
        }
        int i10 = ~iG;
        int[] iArr = this.f36552a;
        if (i9 >= iArr.length) {
            int i11 = 8;
            if (i9 >= 8) {
                i11 = (i9 >> 1) + i9;
            } else if (i9 < 4) {
                i11 = 4;
            }
            Object[] objArr = this.f36553b;
            b(i11);
            if (i9 != this.f36554c) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f36552a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f36553b, 0, objArr.length);
            }
            c(iArr, objArr, i9);
        }
        if (i10 < i9) {
            int[] iArr3 = this.f36552a;
            int i12 = i10 + 1;
            int i13 = i9 - i10;
            System.arraycopy(iArr3, i10, iArr3, i12, i13);
            Object[] objArr2 = this.f36553b;
            System.arraycopy(objArr2, i10, objArr2, i12, i13);
        }
        int i14 = this.f36554c;
        if (i9 == i14) {
            int[] iArr4 = this.f36552a;
            if (i10 < iArr4.length) {
                iArr4[i10] = i7;
                this.f36553b[i10] = obj;
                this.f36554c = i14 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.f36554c;
        int i7 = this.f36554c;
        int[] iArr = this.f36552a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f36553b;
            b(size);
            int i9 = this.f36554c;
            if (i9 > 0) {
                System.arraycopy(iArr, 0, this.f36552a, 0, i9);
                System.arraycopy(objArr, 0, this.f36553b, 0, this.f36554c);
            }
            c(iArr, objArr, this.f36554c);
        }
        if (this.f36554c != i7) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final void b(int i7) {
        if (i7 == 8) {
            synchronized (f36551i) {
                try {
                    Object[] objArr = f36548f;
                    if (objArr != null) {
                        try {
                            this.f36553b = objArr;
                            f36548f = (Object[]) objArr[0];
                            int[] iArr = (int[]) objArr[1];
                            this.f36552a = iArr;
                            if (iArr != null) {
                                objArr[1] = null;
                                objArr[0] = null;
                                f36549g--;
                                return;
                            }
                        } catch (ClassCastException unused) {
                        }
                        System.out.println("ArraySet Found corrupt ArraySet cache: [0]=" + objArr[0] + " [1]=" + objArr[1]);
                        f36548f = null;
                        f36549g = 0;
                    }
                } finally {
                }
            }
        } else if (i7 == 4) {
            synchronized (f36550h) {
                try {
                    Object[] objArr2 = f36546d;
                    if (objArr2 != null) {
                        try {
                            this.f36553b = objArr2;
                            f36546d = (Object[]) objArr2[0];
                            int[] iArr2 = (int[]) objArr2[1];
                            this.f36552a = iArr2;
                            if (iArr2 != null) {
                                objArr2[1] = null;
                                objArr2[0] = null;
                                f36547e--;
                                return;
                            }
                        } catch (ClassCastException unused2) {
                        }
                        System.out.println("ArraySet Found corrupt ArraySet cache: [0]=" + objArr2[0] + " [1]=" + objArr2[1]);
                        f36546d = null;
                        f36547e = 0;
                    }
                } finally {
                }
            }
        }
        this.f36552a = new int[i7];
        this.f36553b = new Object[i7];
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i7 = this.f36554c;
        if (i7 != 0) {
            int[] iArr = this.f36552a;
            Object[] objArr = this.f36553b;
            this.f36552a = h.f36559a;
            this.f36553b = h.f36561c;
            this.f36554c = 0;
            c(iArr, objArr, i7);
        }
        if (this.f36554c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? h() : g(obj.hashCode(), obj)) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f36554c != set.size()) {
                return false;
            }
            for (int i7 = 0; i7 < this.f36554c; i7++) {
                try {
                    if (!set.contains(this.f36553b[i7])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public final int g(int i7, Object obj) {
        int i9 = this.f36554c;
        if (i9 == 0) {
            return -1;
        }
        try {
            int iA = h.a(i9, i7, this.f36552a);
            if (iA < 0 || obj.equals(this.f36553b[iA])) {
                return iA;
            }
            int i10 = iA + 1;
            while (i10 < i9 && this.f36552a[i10] == i7) {
                if (obj.equals(this.f36553b[i10])) {
                    return i10;
                }
                i10++;
            }
            for (int i11 = iA - 1; i11 >= 0 && this.f36552a[i11] == i7; i11--) {
                if (obj.equals(this.f36553b[i11])) {
                    return i11;
                }
            }
            return ~i10;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int h() {
        int i7 = this.f36554c;
        if (i7 == 0) {
            return -1;
        }
        try {
            int iA = h.a(i7, 0, this.f36552a);
            if (iA < 0 || this.f36553b[iA] == null) {
                return iA;
            }
            int i9 = iA + 1;
            while (i9 < i7 && this.f36552a[i9] == 0) {
                if (this.f36553b[i9] == null) {
                    return i9;
                }
                i9++;
            }
            for (int i10 = iA - 1; i10 >= 0 && this.f36552a[i10] == 0; i10--) {
                if (this.f36553b[i10] == null) {
                    return i10;
                }
            }
            return ~i9;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f36552a;
        int i7 = this.f36554c;
        int i9 = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            i9 += iArr[i10];
        }
        return i9;
    }

    public final void i(int i7) {
        int i9 = this.f36554c;
        Object[] objArr = this.f36553b;
        Object obj = objArr[i7];
        if (i9 <= 1) {
            clear();
            return;
        }
        int i10 = i9 - 1;
        int[] iArr = this.f36552a;
        if (iArr.length <= 8 || i9 >= iArr.length / 3) {
            if (i7 < i10) {
                int i11 = i7 + 1;
                int i12 = i10 - i7;
                System.arraycopy(iArr, i11, iArr, i7, i12);
                Object[] objArr2 = this.f36553b;
                System.arraycopy(objArr2, i11, objArr2, i7, i12);
            }
            this.f36553b[i10] = null;
        } else {
            b(i9 > 8 ? i9 + (i9 >> 1) : 8);
            if (i7 > 0) {
                System.arraycopy(iArr, 0, this.f36552a, 0, i7);
                System.arraycopy(objArr, 0, this.f36553b, 0, i7);
            }
            if (i7 < i10) {
                int i13 = i7 + 1;
                int i14 = i10 - i7;
                System.arraycopy(iArr, i13, this.f36552a, i7, i14);
                System.arraycopy(objArr, i13, this.f36553b, i7, i14);
            }
        }
        if (i9 != this.f36554c) {
            throw new ConcurrentModificationException();
        }
        this.f36554c = i10;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f36554c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C4297a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iH = obj == null ? h() : g(obj.hashCode(), obj);
        if (iH < 0) {
            return false;
        }
        i(iH);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z3 = false;
        for (int i7 = this.f36554c - 1; i7 >= 0; i7--) {
            if (!collection.contains(this.f36553b[i7])) {
                i(i7);
                z3 = true;
            }
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f36554c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i7 = this.f36554c;
        Object[] objArr = new Object[i7];
        System.arraycopy(this.f36553b, 0, objArr, 0, i7);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb2 = new StringBuilder(this.f36554c * 14);
        sb2.append('{');
        for (int i7 = 0; i7 < this.f36554c; i7++) {
            if (i7 > 0) {
                sb2.append(", ");
            }
            Object obj = this.f36553b[i7];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f36554c) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f36554c);
        }
        System.arraycopy(this.f36553b, 0, objArr, 0, this.f36554c);
        int length = objArr.length;
        int i7 = this.f36554c;
        if (length > i7) {
            objArr[i7] = null;
        }
        return objArr;
    }
}
