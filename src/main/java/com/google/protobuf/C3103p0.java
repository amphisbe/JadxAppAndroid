package com.google.protobuf;

import com.google.protobuf.Internal;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import m.AbstractC3879d;

/* JADX INFO: renamed from: com.google.protobuf.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3103p0 extends AbstractC3060b implements Internal.FloatList, RandomAccess, InterfaceC3101o1 {
    private static final C3103p0 EMPTY_LIST = new C3103p0(new float[0], 0, false);
    private float[] array;
    private int size;

    public C3103p0() {
        this(new float[10], 0, true);
    }

    public static C3103p0 emptyList() {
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
    public boolean addAll(Collection<? extends Float> collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof C3103p0)) {
            return super.addAll(collection);
        }
        C3103p0 c3103p0 = (C3103p0) collection;
        int i7 = c3103p0.size;
        if (i7 == 0) {
            return false;
        }
        int i9 = this.size;
        if (Integer.MAX_VALUE - i9 < i7) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i7;
        float[] fArr = this.array;
        if (i10 > fArr.length) {
            this.array = Arrays.copyOf(fArr, i10);
        }
        System.arraycopy(c3103p0.array, 0, this.array, this.size, c3103p0.size);
        this.size = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.FloatList
    public void addFloat(float f5) {
        ensureIsMutable();
        int i7 = this.size;
        float[] fArr = this.array;
        if (i7 == fArr.length) {
            float[] fArr2 = new float[Z1.a.A(i7, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i7);
            this.array = fArr2;
        }
        float[] fArr3 = this.array;
        int i9 = this.size;
        this.size = i9 + 1;
        fArr3[i9] = f5;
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
        if (!(obj instanceof C3103p0)) {
            return super.equals(obj);
        }
        C3103p0 c3103p0 = (C3103p0) obj;
        if (this.size != c3103p0.size) {
            return false;
        }
        float[] fArr = c3103p0.array;
        for (int i7 = 0; i7 < this.size; i7++) {
            if (Float.floatToIntBits(this.array[i7]) != Float.floatToIntBits(fArr[i7])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.FloatList
    public float getFloat(int i7) {
        ensureIndexInRange(i7);
        return this.array[i7];
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i7 = 0; i7 < this.size; i7++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.array[i7]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.array[i7] == fFloatValue) {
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
        float[] fArr = this.array;
        System.arraycopy(fArr, i9, fArr, i7, this.size - i9);
        this.size -= i9 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.FloatList
    public float setFloat(int i7, float f5) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        float[] fArr = this.array;
        float f10 = fArr[i7];
        fArr[i7] = f5;
        return f10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private C3103p0(float[] fArr, int i7, boolean z3) {
        super(z3);
        this.array = fArr;
        this.size = i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public Float get(int i7) {
        return Float.valueOf(getFloat(i7));
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Float> mutableCopyWithCapacity2(int i7) {
        if (i7 >= this.size) {
            return new C3103p0(Arrays.copyOf(this.array, i7), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public Float remove(int i7) {
        ensureIsMutable();
        ensureIndexInRange(i7);
        float[] fArr = this.array;
        float f5 = fArr[i7];
        if (i7 < this.size - 1) {
            System.arraycopy(fArr, i7 + 1, fArr, i7, (r2 - i7) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f5);
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public Float set(int i7, Float f5) {
        return Float.valueOf(setFloat(i7, f5.floatValue()));
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Float f5) {
        addFloat(f5.floatValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractC3060b, java.util.AbstractList, java.util.List
    public void add(int i7, Float f5) {
        addFloat(i7, f5.floatValue());
    }

    private void addFloat(int i7, float f5) {
        int i9;
        ensureIsMutable();
        if (i7 >= 0 && i7 <= (i9 = this.size)) {
            float[] fArr = this.array;
            if (i9 < fArr.length) {
                System.arraycopy(fArr, i7, fArr, i7 + 1, i9 - i7);
            } else {
                float[] fArr2 = new float[Z1.a.A(i9, 3, 2, 1)];
                System.arraycopy(fArr, 0, fArr2, 0, i7);
                System.arraycopy(this.array, i7, fArr2, i7 + 1, this.size - i7);
                this.array = fArr2;
            }
            this.array[i7] = f5;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i7));
    }
}
