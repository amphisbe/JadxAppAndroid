package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends AbstractC0725b implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Y f9777d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f9778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9779c;

    static {
        Y y10 = new Y(new Object[0], 0);
        f9777d = y10;
        y10.f9784a = false;
    }

    public Y(Object[] objArr, int i7) {
        this.f9778b = objArr;
        this.f9779c = i7;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0725b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        int i7 = this.f9779c;
        Object[] objArr = this.f9778b;
        if (i7 == objArr.length) {
            this.f9778b = Arrays.copyOf(objArr, ((i7 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f9778b;
        int i9 = this.f9779c;
        this.f9779c = i9 + 1;
        objArr2[i9] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(int i7) {
        if (i7 < 0 || i7 >= this.f9779c) {
            StringBuilder sbQ = AbstractC3879d.q(i7, "Index:", ", Size:");
            sbQ.append(this.f9779c);
            throw new IndexOutOfBoundsException(sbQ.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        c(i7);
        return this.f9778b[i7];
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0745w
    public final InterfaceC0745w mutableCopyWithCapacity(int i7) {
        if (i7 >= this.f9779c) {
            return new Y(Arrays.copyOf(this.f9778b, i7), this.f9779c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i7) {
        b();
        c(i7);
        Object[] objArr = this.f9778b;
        Object obj = objArr[i7];
        if (i7 < this.f9779c - 1) {
            System.arraycopy(objArr, i7 + 1, objArr, i7, (r2 - i7) - 1);
        }
        this.f9779c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        b();
        c(i7);
        Object[] objArr = this.f9778b;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9779c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        int i9;
        b();
        if (i7 >= 0 && i7 <= (i9 = this.f9779c)) {
            Object[] objArr = this.f9778b;
            if (i9 < objArr.length) {
                System.arraycopy(objArr, i7, objArr, i7 + 1, i9 - i7);
            } else {
                Object[] objArr2 = new Object[Z1.a.A(i9, 3, 2, 1)];
                System.arraycopy(objArr, 0, objArr2, 0, i7);
                System.arraycopy(this.f9778b, i7, objArr2, i7 + 1, this.f9779c - i7);
                this.f9778b = objArr2;
            }
            this.f9778b[i7] = obj;
            this.f9779c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbQ = AbstractC3879d.q(i7, "Index:", ", Size:");
        sbQ.append(this.f9779c);
        throw new IndexOutOfBoundsException(sbQ.toString());
    }
}
