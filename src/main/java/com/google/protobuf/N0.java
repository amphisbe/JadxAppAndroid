package com.google.protobuf;

import com.google.protobuf.Internal;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class N0 extends AbstractC3060b implements Internal.LongList, RandomAccess, InterfaceC3101o1 {
    private static final N0 EMPTY_LIST = new N0(new long[0], 0, false);
    private long[] array;
    private int size;

    public N0() {
        this(new long[10], 0, true);
    }

    public static N0 emptyList() {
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
    public boolean addAll(Collection<? extends Long> collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof N0)) {
            return super.addAll(collection);
        }
        N0 n02 = (N0) collection;
        int i7 = n02.size;
        if (i7 == 0) {
            return false;
        }
        int i9 = this.size;
        if (Integer.MAX_VALUE - i9 < i7) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i7;
        long[] jArr = this.array;
        if (i10 > jArr.length) {
            this.array = Arrays.copyOf(jArr, i10);
        }
        System.arraycopy(n02.array, 0, this.array, this.size, n02.size);
        this.size = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.LongList
    public void addLong(long j) {
        ensureIsMutable();
        int i7 = this.size;
        long[] jArr = this.array;
        if (i7 == jArr.length) {
            long[] jArr2 = new long[Z1.a.A(i7, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i7);
            this.array = jArr2;
        }
        long[] jArr3 = this.array;
        int i9 = this.size;
        this.size = i9 + 1;
        jArr3[i9] = j;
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
        if (!(obj instanceof N0)) {
            return super.equals(obj);
        }
        N0 n02 = (N0) obj;
        if (this.size != n02.size) {
            return false;
        }
        long[] jArr = n02.array;
        for (int i7 = 0; i7 < this.size; i7++) {
            if (this.array[i7] != jArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.LongList
    public long getLong(int i7) {
        ensureIndexInRange(i7);
        return this.array[i7];
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashLong = 1;
        for (int i7 = 0; i7 < this.size; i7++) {
            iHashLong = (iHashLong * 31) + Internal.hashLong(this.array[i7]);
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.array[i7] == jLongValue) {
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
        long[] jArr = this.array;
        System.arraycopy(jArr, i9, jArr, i7, this.size - i9);
        this.size -= i9 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.LongList
    public long setLong(int i7, long j) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        long[] jArr = this.array;
        long j9 = jArr[i7];
        jArr[i7] = j;
        return j9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private N0(long[] jArr, int i7, boolean z3) {
        super(z3);
        this.array = jArr;
        this.size = i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int i7) {
        return Long.valueOf(getLong(i7));
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Long> mutableCopyWithCapacity2(int i7) {
        if (i7 >= this.size) {
            return new N0(Arrays.copyOf(this.array, i7), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public Long remove(int i7) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        long[] jArr = this.array;
        long j = jArr[i7];
        if (i7 < this.size - 1) {
            System.arraycopy(jArr, i7 + 1, jArr, i7, (r3 - i7) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public Long set(int i7, Long l9) {
        return Long.valueOf(setLong(i7, l9.longValue()));
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Long l9) {
        addLong(l9.longValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public void add(int i7, Long l9) {
        addLong(i7, l9.longValue());
    }

    private void addLong(int i7, long j) {
        int i9;
        ensureIsMutable();
        if (i7 >= 0 && i7 <= (i9 = this.size)) {
            long[] jArr = this.array;
            if (i9 < jArr.length) {
                System.arraycopy(jArr, i7, jArr, i7 + 1, i9 - i7);
            } else {
                long[] jArr2 = new long[Z1.a.A(i9, 3, 2, 1)];
                System.arraycopy(jArr, 0, jArr2, 0, i7);
                System.arraycopy(this.array, i7, jArr2, i7 + 1, this.size - i7);
                this.array = jArr2;
            }
            this.array[i7] = j;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i7));
    }
}
