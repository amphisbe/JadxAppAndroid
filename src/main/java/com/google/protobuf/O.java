package com.google.protobuf;

import com.google.protobuf.Internal;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class O extends AbstractC3060b implements Internal.DoubleList, RandomAccess, InterfaceC3101o1 {
    private static final O EMPTY_LIST = new O(new double[0], 0, false);
    private double[] array;
    private int size;

    public O() {
        this(new double[10], 0, true);
    }

    public static O emptyList() {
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
    public boolean addAll(Collection<? extends Double> collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof O)) {
            return super.addAll(collection);
        }
        O o9 = (O) collection;
        int i7 = o9.size;
        if (i7 == 0) {
            return false;
        }
        int i9 = this.size;
        if (Integer.MAX_VALUE - i9 < i7) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i7;
        double[] dArr = this.array;
        if (i10 > dArr.length) {
            this.array = Arrays.copyOf(dArr, i10);
        }
        System.arraycopy(o9.array, 0, this.array, this.size, o9.size);
        this.size = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public void addDouble(double d9) {
        ensureIsMutable();
        int i7 = this.size;
        double[] dArr = this.array;
        if (i7 == dArr.length) {
            double[] dArr2 = new double[Z1.a.A(i7, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i7);
            this.array = dArr2;
        }
        double[] dArr3 = this.array;
        int i9 = this.size;
        this.size = i9 + 1;
        dArr3[i9] = d9;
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
        if (!(obj instanceof O)) {
            return super.equals(obj);
        }
        O o9 = (O) obj;
        if (this.size != o9.size) {
            return false;
        }
        double[] dArr = o9.array;
        for (int i7 = 0; i7 < this.size; i7++) {
            if (Double.doubleToLongBits(this.array[i7]) != Double.doubleToLongBits(dArr[i7])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public double getDouble(int i7) {
        ensureIndexInRange(i7);
        return this.array[i7];
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashLong = 1;
        for (int i7 = 0; i7 < this.size; i7++) {
            iHashLong = (iHashLong * 31) + Internal.hashLong(Double.doubleToLongBits(this.array[i7]));
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.array[i7] == dDoubleValue) {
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
        double[] dArr = this.array;
        System.arraycopy(dArr, i9, dArr, i7, this.size - i9);
        this.size -= i9 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public double setDouble(int i7, double d9) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        double[] dArr = this.array;
        double d10 = dArr[i7];
        dArr[i7] = d9;
        return d10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private O(double[] dArr, int i7, boolean z3) {
        super(z3);
        this.array = dArr;
        this.size = i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public Double get(int i7) {
        return Double.valueOf(getDouble(i7));
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Double> mutableCopyWithCapacity2(int i7) {
        if (i7 >= this.size) {
            return new O(Arrays.copyOf(this.array, i7), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public Double remove(int i7) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        double[] dArr = this.array;
        double d9 = dArr[i7];
        if (i7 < this.size - 1) {
            System.arraycopy(dArr, i7 + 1, dArr, i7, (r3 - i7) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d9);
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public Double set(int i7, Double d9) {
        return Double.valueOf(setDouble(i7, d9.doubleValue()));
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Double d9) {
        addDouble(d9.doubleValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public void add(int i7, Double d9) {
        addDouble(i7, d9.doubleValue());
    }

    private void addDouble(int i7, double d9) {
        int i9;
        ensureIsMutable();
        if (i7 >= 0 && i7 <= (i9 = this.size)) {
            double[] dArr = this.array;
            if (i9 < dArr.length) {
                System.arraycopy(dArr, i7, dArr, i7 + 1, i9 - i7);
            } else {
                double[] dArr2 = new double[Z1.a.A(i9, 3, 2, 1)];
                System.arraycopy(dArr, 0, dArr2, 0, i7);
                System.arraycopy(this.array, i7, dArr2, i7 + 1, this.size - i7);
                this.array = dArr2;
            }
            this.array[i7] = d9;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i7));
    }
}
