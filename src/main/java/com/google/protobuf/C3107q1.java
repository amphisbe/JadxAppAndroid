package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import m.AbstractC3879d;

/* JADX INFO: renamed from: com.google.protobuf.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3107q1 extends AbstractC3060b implements RandomAccess {
    private static final C3107q1 EMPTY_LIST = new C3107q1(new Object[0], 0, false);
    private Object[] array;
    private int size;

    public C3107q1() {
        this(new Object[10], 0, true);
    }

    private static <E> E[] createArray(int i7) {
        return (E[]) new Object[i7];
    }

    public static <E> C3107q1 emptyList() {
        return EMPTY_LIST;
    }

    private void ensureIndexInRange(int i7) {
        if (i7 < 0 || i7 >= this.size) {
            throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i7));
        }
    }

    private String makeOutOfBoundsExceptionMessage(int i7) {
        StringBuilder sbQ = AbstractC3879d.q(i7, "Index:", ", Size:");
        sbQ.append(this.size);
        return sbQ.toString();
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ensureIsMutable();
        int i7 = this.size;
        Object[] objArr = this.array;
        if (i7 == objArr.length) {
            this.array = Arrays.copyOf(objArr, ((i7 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.array;
        int i9 = this.size;
        this.size = i9 + 1;
        objArr2[i9] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i7) {
        ensureIndexInRange(i7);
        return this.array[i7];
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public Object remove(int i7) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        Object[] objArr = this.array;
        Object obj = objArr[i7];
        if (i7 < this.size - 1) {
            System.arraycopy(objArr, i7 + 1, objArr, i7, (r2 - i7) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public Object set(int i7, Object obj) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        Object[] objArr = this.array;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private C3107q1(Object[] objArr, int i7, boolean z3) {
        super(z3);
        this.array = objArr;
        this.size = i7;
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public C3107q1 mutableCopyWithCapacity2(int i7) {
        if (i7 >= this.size) {
            return new C3107q1(Arrays.copyOf(this.array, i7), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public void add(int i7, Object obj) {
        int i9;
        ensureIsMutable();
        if (i7 >= 0 && i7 <= (i9 = this.size)) {
            Object[] objArr = this.array;
            if (i9 < objArr.length) {
                System.arraycopy(objArr, i7, objArr, i7 + 1, i9 - i7);
            } else {
                Object[] objArrCreateArray = createArray(Z1.a.A(i9, 3, 2, 1));
                System.arraycopy(this.array, 0, objArrCreateArray, 0, i7);
                System.arraycopy(this.array, i7, objArrCreateArray, i7 + 1, this.size - i7);
                this.array = objArrCreateArray;
            }
            this.array[i7] = obj;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i7));
    }
}
