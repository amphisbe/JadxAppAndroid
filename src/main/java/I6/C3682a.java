package i6;

import U8.b;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: i6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3682a extends AbstractList implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f33234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33236c;

    public C3682a(int[] iArr, int i7, int i9) {
        this.f33234a = iArr;
        this.f33235b = i7;
        this.f33236c = i9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i7 = this.f33235b;
            while (true) {
                if (i7 >= this.f33236c) {
                    i7 = -1;
                    break;
                }
                if (this.f33234a[i7] == iIntValue) {
                    break;
                }
                i7++;
            }
            if (i7 != -1) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3682a)) {
            return super.equals(obj);
        }
        C3682a c3682a = (C3682a) obj;
        int size = size();
        if (c3682a.size() != size) {
            return false;
        }
        for (int i7 = 0; i7 < size; i7++) {
            if (this.f33234a[this.f33235b + i7] != c3682a.f33234a[c3682a.f33235b + i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        b.j(i7, size());
        return Integer.valueOf(this.f33234a[this.f33235b + i7]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i7 = 1;
        for (int i9 = this.f33235b; i9 < this.f33236c; i9++) {
            i7 = (i7 * 31) + this.f33234a[i9];
        }
        return i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i7 = this.f33235b;
            int i9 = i7;
            while (true) {
                if (i9 >= this.f33236c) {
                    i9 = -1;
                    break;
                }
                if (this.f33234a[i9] == iIntValue) {
                    break;
                }
                i9++;
            }
            if (i9 >= 0) {
                return i9 - i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i7;
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i9 = this.f33236c;
            while (true) {
                i9--;
                i7 = this.f33235b;
                if (i9 < i7) {
                    i9 = -1;
                    break;
                }
                if (this.f33234a[i9] == iIntValue) {
                    break;
                }
            }
            if (i9 >= 0) {
                return i9 - i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        Integer num = (Integer) obj;
        b.j(i7, size());
        int i9 = this.f33235b + i7;
        int[] iArr = this.f33234a;
        int i10 = iArr[i9];
        num.getClass();
        iArr[i9] = num.intValue();
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33236c - this.f33235b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i7, int i9) {
        b.m(i7, i9, size());
        if (i7 == i9) {
            return Collections.emptyList();
        }
        int i10 = this.f33235b;
        return new C3682a(this.f33234a, i7 + i10, i10 + i9);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(size() * 5);
        sb2.append('[');
        int[] iArr = this.f33234a;
        int i7 = this.f33235b;
        sb2.append(iArr[i7]);
        while (true) {
            i7++;
            if (i7 >= this.f33236c) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(iArr[i7]);
        }
    }
}
