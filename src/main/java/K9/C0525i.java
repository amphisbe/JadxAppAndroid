package K9;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K9.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0525i extends AbstractC0521e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f4874d = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f4876b = f4874d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4877c;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        int length;
        int i9 = this.f4877c;
        if (i7 < 0 || i7 > i9) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
        }
        if (i7 == i9) {
            addLast(obj);
            return;
        }
        if (i7 == 0) {
            addFirst(obj);
            return;
        }
        n();
        i(this.f4877c + 1);
        int iM = m(this.f4875a + i7);
        int i10 = this.f4877c;
        if (i7 < ((i10 + 1) >> 1)) {
            if (iM == 0) {
                Object[] objArr = this.f4876b;
                Intrinsics.checkNotNullParameter(objArr, "<this>");
                iM = objArr.length;
            }
            int i11 = iM - 1;
            int i12 = this.f4875a;
            if (i12 == 0) {
                Object[] objArr2 = this.f4876b;
                Intrinsics.checkNotNullParameter(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i12 - 1;
            }
            int i13 = this.f4875a;
            if (i11 >= i13) {
                Object[] objArr3 = this.f4876b;
                objArr3[length] = objArr3[i13];
                Yb.d.L(objArr3, i13, objArr3, i13 + 1, i11 + 1);
            } else {
                Object[] objArr4 = this.f4876b;
                Yb.d.L(objArr4, i13 - 1, objArr4, i13, objArr4.length);
                Object[] objArr5 = this.f4876b;
                objArr5[objArr5.length - 1] = objArr5[0];
                Yb.d.L(objArr5, 0, objArr5, 1, i11 + 1);
            }
            this.f4876b[i11] = obj;
            this.f4875a = length;
        } else {
            int iM2 = m(i10 + this.f4875a);
            if (iM < iM2) {
                Object[] objArr6 = this.f4876b;
                Yb.d.L(objArr6, iM + 1, objArr6, iM, iM2);
            } else {
                Object[] objArr7 = this.f4876b;
                Yb.d.L(objArr7, 1, objArr7, 0, iM2);
                Object[] objArr8 = this.f4876b;
                objArr8[0] = objArr8[objArr8.length - 1];
                Yb.d.L(objArr8, iM + 1, objArr8, iM, objArr8.length - 1);
            }
            this.f4876b[iM] = obj;
        }
        this.f4877c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i7, Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int i9 = this.f4877c;
        if (i7 < 0 || i7 > i9) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
        }
        if (elements.isEmpty()) {
            return false;
        }
        if (i7 == this.f4877c) {
            return addAll(elements);
        }
        n();
        i(elements.size() + this.f4877c);
        int iM = m(this.f4877c + this.f4875a);
        int iM2 = m(this.f4875a + i7);
        int size = elements.size();
        if (i7 < ((this.f4877c + 1) >> 1)) {
            int i10 = this.f4875a;
            int length = i10 - size;
            if (iM2 < i10) {
                Object[] objArr = this.f4876b;
                Yb.d.L(objArr, length, objArr, i10, objArr.length);
                if (size >= iM2) {
                    Object[] objArr2 = this.f4876b;
                    Yb.d.L(objArr2, objArr2.length - size, objArr2, 0, iM2);
                } else {
                    Object[] objArr3 = this.f4876b;
                    Yb.d.L(objArr3, objArr3.length - size, objArr3, 0, size);
                    Object[] objArr4 = this.f4876b;
                    Yb.d.L(objArr4, 0, objArr4, size, iM2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f4876b;
                Yb.d.L(objArr5, length, objArr5, i10, iM2);
            } else {
                Object[] objArr6 = this.f4876b;
                length += objArr6.length;
                int i11 = iM2 - i10;
                int length2 = objArr6.length - length;
                if (length2 >= i11) {
                    Yb.d.L(objArr6, length, objArr6, i10, iM2);
                } else {
                    Yb.d.L(objArr6, length, objArr6, i10, i10 + length2);
                    Object[] objArr7 = this.f4876b;
                    Yb.d.L(objArr7, 0, objArr7, this.f4875a + length2, iM2);
                }
            }
            this.f4875a = length;
            h(k(iM2 - size), elements);
        } else {
            int i12 = iM2 + size;
            if (iM2 < iM) {
                int i13 = size + iM;
                Object[] objArr8 = this.f4876b;
                if (i13 <= objArr8.length) {
                    Yb.d.L(objArr8, i12, objArr8, iM2, iM);
                } else if (i12 >= objArr8.length) {
                    Yb.d.L(objArr8, i12 - objArr8.length, objArr8, iM2, iM);
                } else {
                    int length3 = iM - (i13 - objArr8.length);
                    Yb.d.L(objArr8, 0, objArr8, length3, iM);
                    Object[] objArr9 = this.f4876b;
                    Yb.d.L(objArr9, i12, objArr9, iM2, length3);
                }
            } else {
                Object[] objArr10 = this.f4876b;
                Yb.d.L(objArr10, size, objArr10, 0, iM);
                Object[] objArr11 = this.f4876b;
                if (i12 >= objArr11.length) {
                    Yb.d.L(objArr11, i12 - objArr11.length, objArr11, iM2, objArr11.length);
                } else {
                    Yb.d.L(objArr11, 0, objArr11, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f4876b;
                    Yb.d.L(objArr12, i12, objArr12, iM2, objArr12.length - size);
                }
            }
            h(iM2, elements);
        }
        return true;
    }

    public final void addFirst(Object obj) {
        n();
        i(this.f4877c + 1);
        int length = this.f4875a;
        if (length == 0) {
            Object[] objArr = this.f4876b;
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            length = objArr.length;
        }
        int i7 = length - 1;
        this.f4875a = i7;
        this.f4876b[i7] = obj;
        this.f4877c++;
    }

    public final void addLast(Object obj) {
        n();
        i(b() + 1);
        this.f4876b[m(b() + this.f4875a)] = obj;
        this.f4877c = b() + 1;
    }

    @Override // K9.AbstractC0521e
    public final int b() {
        return this.f4877c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            n();
            l(this.f4875a, m(b() + this.f4875a));
        }
        this.f4875a = 0;
        this.f4877c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // K9.AbstractC0521e
    public final Object g(int i7) {
        int i9 = this.f4877c;
        if (i7 < 0 || i7 >= i9) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "index: ", ", size: "));
        }
        if (i7 == p.e0(this)) {
            return removeLast();
        }
        if (i7 == 0) {
            return removeFirst();
        }
        n();
        int iM = m(this.f4875a + i7);
        Object[] objArr = this.f4876b;
        Object obj = objArr[iM];
        if (i7 < (this.f4877c >> 1)) {
            int i10 = this.f4875a;
            if (iM >= i10) {
                Yb.d.L(objArr, i10 + 1, objArr, i10, iM);
            } else {
                Yb.d.L(objArr, 1, objArr, 0, iM);
                Object[] objArr2 = this.f4876b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i11 = this.f4875a;
                Yb.d.L(objArr2, i11 + 1, objArr2, i11, objArr2.length - 1);
            }
            Object[] objArr3 = this.f4876b;
            int i12 = this.f4875a;
            objArr3[i12] = null;
            this.f4875a = j(i12);
        } else {
            int iM2 = m(p.e0(this) + this.f4875a);
            if (iM <= iM2) {
                Object[] objArr4 = this.f4876b;
                Yb.d.L(objArr4, iM, objArr4, iM + 1, iM2 + 1);
            } else {
                Object[] objArr5 = this.f4876b;
                Yb.d.L(objArr5, iM, objArr5, iM + 1, objArr5.length);
                Object[] objArr6 = this.f4876b;
                objArr6[objArr6.length - 1] = objArr6[0];
                Yb.d.L(objArr6, 0, objArr6, 1, iM2 + 1);
            }
            this.f4876b[iM2] = null;
        }
        this.f4877c--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        int iB = b();
        if (i7 < 0 || i7 >= iB) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, iB, "index: ", ", size: "));
        }
        return this.f4876b[m(this.f4875a + i7)];
    }

    public final void h(int i7, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f4876b.length;
        while (i7 < length && it.hasNext()) {
            this.f4876b[i7] = it.next();
            i7++;
        }
        int i9 = this.f4875a;
        for (int i10 = 0; i10 < i9 && it.hasNext(); i10++) {
            this.f4876b[i10] = it.next();
        }
        this.f4877c = collection.size() + b();
    }

    public final void i(int i7) {
        if (i7 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f4876b;
        if (i7 <= objArr.length) {
            return;
        }
        if (objArr == f4874d) {
            if (i7 < 10) {
                i7 = 10;
            }
            this.f4876b = new Object[i7];
            return;
        }
        int length = objArr.length;
        int i9 = length + (length >> 1);
        if (i9 - i7 < 0) {
            i9 = i7;
        }
        if (i9 - 2147483639 > 0) {
            i9 = i7 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i9];
        Yb.d.L(objArr, 0, objArr2, this.f4875a, objArr.length);
        Object[] objArr3 = this.f4876b;
        int length2 = objArr3.length;
        int i10 = this.f4875a;
        Yb.d.L(objArr3, length2 - i10, objArr2, 0, i10);
        this.f4875a = 0;
        this.f4876b = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i7;
        int iM = m(b() + this.f4875a);
        int length = this.f4875a;
        if (length < iM) {
            while (length < iM) {
                if (Intrinsics.areEqual(obj, this.f4876b[length])) {
                    i7 = this.f4875a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM) {
            return -1;
        }
        int length2 = this.f4876b.length;
        while (true) {
            if (length >= length2) {
                for (int i9 = 0; i9 < iM; i9++) {
                    if (Intrinsics.areEqual(obj, this.f4876b[i9])) {
                        length = i9 + this.f4876b.length;
                        i7 = this.f4875a;
                    }
                }
                return -1;
            }
            if (Intrinsics.areEqual(obj, this.f4876b[length])) {
                i7 = this.f4875a;
                break;
            }
            length++;
        }
        return length - i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return b() == 0;
    }

    public final int j(int i7) {
        Intrinsics.checkNotNullParameter(this.f4876b, "<this>");
        if (i7 == r0.length - 1) {
            return 0;
        }
        return i7 + 1;
    }

    public final int k(int i7) {
        return i7 < 0 ? i7 + this.f4876b.length : i7;
    }

    public final void l(int i7, int i9) {
        if (i7 < i9) {
            Yb.d.V(null, this.f4876b, i7, i9);
            return;
        }
        Object[] objArr = this.f4876b;
        Yb.d.V(null, objArr, i7, objArr.length);
        Yb.d.V(null, this.f4876b, 0, i9);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i7;
        int iM = m(this.f4877c + this.f4875a);
        int i9 = this.f4875a;
        if (i9 < iM) {
            length = iM - 1;
            if (i9 <= length) {
                while (!Intrinsics.areEqual(obj, this.f4876b[length])) {
                    if (length != i9) {
                        length--;
                    }
                }
                i7 = this.f4875a;
                return length - i7;
            }
            return -1;
        }
        if (i9 > iM) {
            int i10 = iM - 1;
            while (true) {
                if (-1 >= i10) {
                    Object[] objArr = this.f4876b;
                    Intrinsics.checkNotNullParameter(objArr, "<this>");
                    length = objArr.length - 1;
                    int i11 = this.f4875a;
                    if (i11 <= length) {
                        while (!Intrinsics.areEqual(obj, this.f4876b[length])) {
                            if (length != i11) {
                                length--;
                            }
                        }
                        i7 = this.f4875a;
                    }
                } else {
                    if (Intrinsics.areEqual(obj, this.f4876b[i10])) {
                        length = i10 + this.f4876b.length;
                        i7 = this.f4875a;
                        break;
                    }
                    i10--;
                }
            }
        }
        return -1;
    }

    public final int m(int i7) {
        Object[] objArr = this.f4876b;
        return i7 >= objArr.length ? i7 - objArr.length : i7;
    }

    public final void n() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        g(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        int iM;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f4876b.length != 0) {
            int iM2 = m(b() + this.f4875a);
            int i7 = this.f4875a;
            if (i7 < iM2) {
                iM = i7;
                while (i7 < iM2) {
                    Object obj = this.f4876b[i7];
                    if (elements.contains(obj)) {
                        z3 = true;
                    } else {
                        this.f4876b[iM] = obj;
                        iM++;
                    }
                    i7++;
                }
                Yb.d.V(null, this.f4876b, iM, iM2);
            } else {
                int length = this.f4876b.length;
                boolean z7 = false;
                int i9 = i7;
                while (i7 < length) {
                    Object[] objArr = this.f4876b;
                    Object obj2 = objArr[i7];
                    objArr[i7] = null;
                    if (elements.contains(obj2)) {
                        z7 = true;
                    } else {
                        this.f4876b[i9] = obj2;
                        i9++;
                    }
                    i7++;
                }
                iM = m(i9);
                for (int i10 = 0; i10 < iM2; i10++) {
                    Object[] objArr2 = this.f4876b;
                    Object obj3 = objArr2[i10];
                    objArr2[i10] = null;
                    if (elements.contains(obj3)) {
                        z7 = true;
                    } else {
                        this.f4876b[iM] = obj3;
                        iM = j(iM);
                    }
                }
                z3 = z7;
            }
            if (z3) {
                n();
                this.f4877c = k(iM - this.f4875a);
            }
        }
        return z3;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        n();
        Object[] objArr = this.f4876b;
        int i7 = this.f4875a;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f4875a = j(i7);
        this.f4877c = b() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        n();
        int iM = m(p.e0(this) + this.f4875a);
        Object[] objArr = this.f4876b;
        Object obj = objArr[iM];
        objArr[iM] = null;
        this.f4877c = b() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i7, int i9) {
        U8.b.n(i7, i9, this.f4877c);
        int i10 = i9 - i7;
        if (i10 == 0) {
            return;
        }
        if (i10 == this.f4877c) {
            clear();
            return;
        }
        if (i10 == 1) {
            g(i7);
            return;
        }
        n();
        if (i7 < this.f4877c - i9) {
            int iM = m((i7 - 1) + this.f4875a);
            int iM2 = m((i9 - 1) + this.f4875a);
            while (i7 > 0) {
                int i11 = iM + 1;
                int iMin = Math.min(i7, Math.min(i11, iM2 + 1));
                Object[] objArr = this.f4876b;
                int i12 = iM2 - iMin;
                int i13 = iM - iMin;
                Yb.d.L(objArr, i12 + 1, objArr, i13 + 1, i11);
                iM = k(i13);
                iM2 = k(i12);
                i7 -= iMin;
            }
            int iM3 = m(this.f4875a + i10);
            l(this.f4875a, iM3);
            this.f4875a = iM3;
        } else {
            int iM4 = m(this.f4875a + i9);
            int iM5 = m(this.f4875a + i7);
            int i14 = this.f4877c;
            while (true) {
                i14 -= i9;
                if (i14 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f4876b;
                i9 = Math.min(i14, Math.min(objArr2.length - iM4, objArr2.length - iM5));
                Object[] objArr3 = this.f4876b;
                int i15 = iM4 + i9;
                Yb.d.L(objArr3, iM5, objArr3, iM4, i15);
                iM4 = m(i15);
                iM5 = m(iM5 + i9);
            }
            int iM6 = m(this.f4877c + this.f4875a);
            l(k(iM6 - i10), iM6);
        }
        this.f4877c -= i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        int iM;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f4876b.length != 0) {
            int iM2 = m(b() + this.f4875a);
            int i7 = this.f4875a;
            if (i7 < iM2) {
                iM = i7;
                while (i7 < iM2) {
                    Object obj = this.f4876b[i7];
                    if (elements.contains(obj)) {
                        this.f4876b[iM] = obj;
                        iM++;
                    } else {
                        z3 = true;
                    }
                    i7++;
                }
                Yb.d.V(null, this.f4876b, iM, iM2);
            } else {
                int length = this.f4876b.length;
                boolean z7 = false;
                int i9 = i7;
                while (i7 < length) {
                    Object[] objArr = this.f4876b;
                    Object obj2 = objArr[i7];
                    objArr[i7] = null;
                    if (elements.contains(obj2)) {
                        this.f4876b[i9] = obj2;
                        i9++;
                    } else {
                        z7 = true;
                    }
                    i7++;
                }
                iM = m(i9);
                for (int i10 = 0; i10 < iM2; i10++) {
                    Object[] objArr2 = this.f4876b;
                    Object obj3 = objArr2[i10];
                    objArr2[i10] = null;
                    if (elements.contains(obj3)) {
                        this.f4876b[iM] = obj3;
                        iM = j(iM);
                    } else {
                        z7 = true;
                    }
                }
                z3 = z7;
            }
            if (z3) {
                n();
                this.f4877c = k(iM - this.f4875a);
            }
        }
        return z3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        int iB = b();
        if (i7 < 0 || i7 >= iB) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, iB, "index: ", ", size: "));
        }
        int iM = m(this.f4875a + i7);
        Object[] objArr = this.f4876b;
        Object obj2 = objArr[iM];
        objArr[iM] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[b()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        int length = array.length;
        int i7 = this.f4877c;
        if (length < i7) {
            Intrinsics.checkNotNullParameter(array, "reference");
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), i7);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (Object[]) objNewInstance;
        }
        int iM = m(this.f4877c + this.f4875a);
        int i9 = this.f4875a;
        if (i9 < iM) {
            Yb.d.L(this.f4876b, 0, array, i9, iM);
        } else if (!isEmpty()) {
            Object[] objArr = this.f4876b;
            Yb.d.L(objArr, 0, array, this.f4875a, objArr.length);
            Object[] objArr2 = this.f4876b;
            Yb.d.L(objArr2, objArr2.length - this.f4875a, array, 0, iM);
        }
        int i10 = this.f4877c;
        Intrinsics.checkNotNullParameter(array, "array");
        if (i10 < array.length) {
            array[i10] = null;
        }
        return array;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        n();
        i(elements.size() + b());
        h(m(b() + this.f4875a), elements);
        return true;
    }
}
