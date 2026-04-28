package com.google.protobuf;

import com.google.protobuf.Internal;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import m.AbstractC3879d;

/* JADX INFO: renamed from: com.google.protobuf.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3123w0 extends AbstractC3060b implements Internal.IntList, RandomAccess, InterfaceC3101o1 {
    private static final C3123w0 EMPTY_LIST = new C3123w0(new int[0], 0, false);
    private int[] array;
    private int size;

    public C3123w0() {
        this(new int[10], 0, true);
    }

    public static C3123w0 emptyList() {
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

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof C3123w0)) {
            return super.addAll(collection);
        }
        C3123w0 c3123w0 = (C3123w0) collection;
        int i7 = c3123w0.size;
        if (i7 == 0) {
            return false;
        }
        int i9 = this.size;
        if (Integer.MAX_VALUE - i9 < i7) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i7;
        int[] iArr = this.array;
        if (i10 > iArr.length) {
            this.array = Arrays.copyOf(iArr, i10);
        }
        System.arraycopy(c3123w0.array, 0, this.array, this.size, c3123w0.size);
        this.size = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.IntList
    public void addInt(int i7) {
        ensureIsMutable();
        int i9 = this.size;
        int[] iArr = this.array;
        if (i9 == iArr.length) {
            int[] iArr2 = new int[Z1.a.A(i9, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i9);
            this.array = iArr2;
        }
        int[] iArr3 = this.array;
        int i10 = this.size;
        this.size = i10 + 1;
        iArr3[i10] = i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3123w0)) {
            return super.equals(obj);
        }
        C3123w0 c3123w0 = (C3123w0) obj;
        if (this.size != c3123w0.size) {
            return false;
        }
        int[] iArr = c3123w0.array;
        for (int i7 = 0; i7 < this.size; i7++) {
            if (this.array[i7] != iArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.IntList
    public int getInt(int i7) {
        ensureIndexInRange(i7);
        return this.array[i7];
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i7 = 1;
        for (int i9 = 0; i9 < this.size; i9++) {
            i7 = (i7 * 31) + this.array[i9];
        }
        return i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.array[i7] == iIntValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i7, int i9) {
        ensureIsMutable();
        if (i9 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.array;
        System.arraycopy(iArr, i9, iArr, i7, this.size - i9);
        this.size -= i9 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.IntList
    public int setInt(int i7, int i9) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        int[] iArr = this.array;
        int i10 = iArr[i7];
        iArr[i7] = i9;
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private C3123w0(int[] iArr, int i7, boolean z3) {
        super(z3);
        this.array = iArr;
        this.size = i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer get(int i7) {
        return Integer.valueOf(getInt(i7));
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Integer> mutableCopyWithCapacity2(int i7) {
        if (i7 >= this.size) {
            return new C3123w0(Arrays.copyOf(this.array, i7), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public Integer remove(int i7) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        int[] iArr = this.array;
        int i9 = iArr[i7];
        if (i7 < this.size - 1) {
            System.arraycopy(iArr, i7 + 1, iArr, i7, (r2 - i7) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i9);
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public Integer set(int i7, Integer num) {
        return Integer.valueOf(setInt(i7, num.intValue()));
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Integer num) {
        addInt(num.intValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public void add(int i7, Integer num) {
        addInt(i7, num.intValue());
    }

    private void addInt(int i7, int i9) {
        int i10;
        ensureIsMutable();
        if (i7 >= 0 && i7 <= (i10 = this.size)) {
            int[] iArr = this.array;
            if (i10 < iArr.length) {
                System.arraycopy(iArr, i7, iArr, i7 + 1, i10 - i7);
            } else {
                int[] iArr2 = new int[Z1.a.A(i10, 3, 2, 1)];
                System.arraycopy(iArr, 0, iArr2, 0, i7);
                System.arraycopy(this.array, i7, iArr2, i7 + 1, this.size - i7);
                this.array = iArr2;
            }
            this.array[i7] = i9;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i7));
    }
}
