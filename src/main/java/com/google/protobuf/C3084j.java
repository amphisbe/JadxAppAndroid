package com.google.protobuf;

import com.google.protobuf.Internal;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import m.AbstractC3879d;

/* JADX INFO: renamed from: com.google.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3084j extends AbstractC3060b implements Internal.BooleanList, RandomAccess, InterfaceC3101o1 {
    private static final C3084j EMPTY_LIST = new C3084j(new boolean[0], 0, false);
    private boolean[] array;
    private int size;

    public C3084j() {
        this(new boolean[10], 0, true);
    }

    public static C3084j emptyList() {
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
    public boolean addAll(Collection<? extends Boolean> collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof C3084j)) {
            return super.addAll(collection);
        }
        C3084j c3084j = (C3084j) collection;
        int i7 = c3084j.size;
        if (i7 == 0) {
            return false;
        }
        int i9 = this.size;
        if (Integer.MAX_VALUE - i9 < i7) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i7;
        boolean[] zArr = this.array;
        if (i10 > zArr.length) {
            this.array = Arrays.copyOf(zArr, i10);
        }
        System.arraycopy(c3084j.array, 0, this.array, this.size, c3084j.size);
        this.size = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public void addBoolean(boolean z3) {
        ensureIsMutable();
        int i7 = this.size;
        boolean[] zArr = this.array;
        if (i7 == zArr.length) {
            boolean[] zArr2 = new boolean[Z1.a.A(i7, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i7);
            this.array = zArr2;
        }
        boolean[] zArr3 = this.array;
        int i9 = this.size;
        this.size = i9 + 1;
        zArr3[i9] = z3;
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
        if (!(obj instanceof C3084j)) {
            return super.equals(obj);
        }
        C3084j c3084j = (C3084j) obj;
        if (this.size != c3084j.size) {
            return false;
        }
        boolean[] zArr = c3084j.array;
        for (int i7 = 0; i7 < this.size; i7++) {
            if (this.array[i7] != zArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public boolean getBoolean(int i7) {
        ensureIndexInRange(i7);
        return this.array[i7];
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashBoolean = 1;
        for (int i7 = 0; i7 < this.size; i7++) {
            iHashBoolean = (iHashBoolean * 31) + Internal.hashBoolean(this.array[i7]);
        }
        return iHashBoolean;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.array[i7] == zBooleanValue) {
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
        boolean[] zArr = this.array;
        System.arraycopy(zArr, i9, zArr, i7, this.size - i9);
        this.size -= i9 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public boolean setBoolean(int i7, boolean z3) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        boolean[] zArr = this.array;
        boolean z7 = zArr[i7];
        zArr[i7] = z3;
        return z7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private C3084j(boolean[] zArr, int i7, boolean z3) {
        super(z3);
        this.array = zArr;
        this.size = i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public Boolean get(int i7) {
        return Boolean.valueOf(getBoolean(i7));
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Boolean> mutableCopyWithCapacity2(int i7) {
        if (i7 >= this.size) {
            return new C3084j(Arrays.copyOf(this.array, i7), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public Boolean remove(int i7) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        boolean[] zArr = this.array;
        boolean z3 = zArr[i7];
        if (i7 < this.size - 1) {
            System.arraycopy(zArr, i7 + 1, zArr, i7, (r2 - i7) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z3);
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public Boolean set(int i7, Boolean bool) {
        return Boolean.valueOf(setBoolean(i7, bool.booleanValue()));
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Boolean bool) {
        addBoolean(bool.booleanValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public void add(int i7, Boolean bool) {
        addBoolean(i7, bool.booleanValue());
    }

    private void addBoolean(int i7, boolean z3) {
        int i9;
        ensureIsMutable();
        if (i7 >= 0 && i7 <= (i9 = this.size)) {
            boolean[] zArr = this.array;
            if (i9 < zArr.length) {
                System.arraycopy(zArr, i7, zArr, i7 + 1, i9 - i7);
            } else {
                boolean[] zArr2 = new boolean[Z1.a.A(i9, 3, 2, 1)];
                System.arraycopy(zArr, 0, zArr2, 0, i7);
                System.arraycopy(this.array, i7, zArr2, i7 + 1, this.size - i7);
                this.array = zArr2;
            }
            this.array[i7] = z3;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i7));
    }
}
