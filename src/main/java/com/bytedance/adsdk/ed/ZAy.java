package com.bytedance.adsdk.ed;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ZAy<E> implements Collection<E>, Set<E> {
    private static int CjQ;
    private static int HFI;
    private static final int[] JXf = new int[0];

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static final Object[] f17161pc = new Object[0];
    private static Object[] qQ;
    private static Object[] ys;
    private int[] JEb;
    Object[] ZAy;
    private GEA<E, E> cMH;
    int ed;

    public ZAy() {
        this(0);
    }

    private int ZAy(Object obj, int i7) {
        int i9 = this.ed;
        if (i9 == 0) {
            return -1;
        }
        int iZAy = ed.ZAy(this.JEb, i9, i7);
        if (iZAy < 0 || obj.equals(this.ZAy[iZAy])) {
            return iZAy;
        }
        int i10 = iZAy + 1;
        while (i10 < i9 && this.JEb[i10] == i7) {
            if (obj.equals(this.ZAy[i10])) {
                return i10;
            }
            i10++;
        }
        for (int i11 = iZAy - 1; i11 >= 0 && this.JEb[i11] == i7; i11--) {
            if (obj.equals(this.ZAy[i11])) {
                return i11;
            }
        }
        return ~i10;
    }

    private void pc(int i7) {
        if (i7 == 8) {
            synchronized (ZAy.class) {
                Object[] objArr = qQ;
                if (objArr != null) {
                    this.ZAy = objArr;
                    qQ = (Object[]) objArr[0];
                    this.JEb = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    CjQ--;
                    return;
                }
            }
        } else if (i7 == 4) {
            synchronized (ZAy.class) {
                Object[] objArr2 = ys;
                if (objArr2 != null) {
                    this.ZAy = objArr2;
                    ys = (Object[]) objArr2[0];
                    this.JEb = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    HFI--;
                    return;
                }
            }
        }
        this.JEb = new int[i7];
        this.ZAy = new Object[i7];
    }

    public E JXf(int i7) {
        Object[] objArr = this.ZAy;
        E e2 = (E) objArr[i7];
        int i9 = this.ed;
        if (i9 <= 1) {
            ZAy(this.JEb, objArr, i9);
            this.JEb = JXf;
            this.ZAy = f17161pc;
            this.ed = 0;
        } else {
            int[] iArr = this.JEb;
            if (iArr.length <= 8 || i9 >= iArr.length / 3) {
                int i10 = i9 - 1;
                this.ed = i10;
                if (i7 < i10) {
                    int i11 = i7 + 1;
                    System.arraycopy(iArr, i11, iArr, i7, i10 - i7);
                    Object[] objArr2 = this.ZAy;
                    System.arraycopy(objArr2, i11, objArr2, i7, this.ed - i7);
                }
                this.ZAy[this.ed] = null;
            } else {
                pc(i9 > 8 ? i9 + (i9 >> 1) : 8);
                this.ed--;
                if (i7 > 0) {
                    System.arraycopy(iArr, 0, this.JEb, 0, i7);
                    System.arraycopy(objArr, 0, this.ZAy, 0, i7);
                }
                int i12 = this.ed;
                if (i7 < i12) {
                    int i13 = i7 + 1;
                    System.arraycopy(iArr, i13, this.JEb, i7, i12 - i7);
                    System.arraycopy(objArr, i13, this.ZAy, i7, this.ed - i7);
                }
            }
        }
        return e2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e2) {
        int i7;
        int iZAy;
        if (e2 == null) {
            iZAy = ZAy();
            i7 = 0;
        } else {
            int iHashCode = e2.hashCode();
            i7 = iHashCode;
            iZAy = ZAy(e2, iHashCode);
        }
        if (iZAy >= 0) {
            return false;
        }
        int i9 = ~iZAy;
        int i10 = this.ed;
        int[] iArr = this.JEb;
        if (i10 >= iArr.length) {
            int i11 = 8;
            if (i10 >= 8) {
                i11 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i11 = 4;
            }
            Object[] objArr = this.ZAy;
            pc(i11);
            int[] iArr2 = this.JEb;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.ZAy, 0, objArr.length);
            }
            ZAy(iArr, objArr, this.ed);
        }
        int i12 = this.ed;
        if (i9 < i12) {
            int[] iArr3 = this.JEb;
            int i13 = i9 + 1;
            System.arraycopy(iArr3, i9, iArr3, i13, i12 - i9);
            Object[] objArr2 = this.ZAy;
            System.arraycopy(objArr2, i9, objArr2, i13, this.ed - i9);
        }
        this.JEb[i9] = i7;
        this.ZAy[i9] = e2;
        this.ed++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        ZAy(collection.size() + this.ed);
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i7 = this.ed;
        if (i7 != 0) {
            ZAy(this.JEb, this.ZAy, i7);
            this.JEb = JXf;
            this.ZAy = f17161pc;
            this.ed = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return ZAy(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public E ed(int i7) {
        return (E) this.ZAy[i7];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i7 = 0; i7 < this.ed; i7++) {
                try {
                    if (!set.contains(ed(i7))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.JEb;
        int i7 = this.ed;
        int i9 = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            i9 += iArr[i10];
        }
        return i9;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.ed <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return ed().pc().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iZAy = ZAy(obj);
        if (iZAy < 0) {
            return false;
        }
        JXf(iZAy);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z3 = false;
        for (int i7 = this.ed - 1; i7 >= 0; i7--) {
            if (!collection.contains(this.ZAy[i7])) {
                JXf(i7);
                z3 = true;
            }
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.ed;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i7 = this.ed;
        Object[] objArr = new Object[i7];
        System.arraycopy(this.ZAy, 0, objArr, 0, i7);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb2 = new StringBuilder(this.ed * 14);
        sb2.append('{');
        for (int i7 = 0; i7 < this.ed; i7++) {
            if (i7 > 0) {
                sb2.append(", ");
            }
            E eEd = ed(i7);
            if (eEd != this) {
                sb2.append(eEd);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public ZAy(int i7) {
        if (i7 == 0) {
            this.JEb = JXf;
            this.ZAy = f17161pc;
        } else {
            pc(i7);
        }
        this.ed = 0;
    }

    private GEA<E, E> ed() {
        if (this.cMH == null) {
            this.cMH = new GEA<E, E>() { // from class: com.bytedance.adsdk.ed.ZAy.1
                @Override // com.bytedance.adsdk.ed.GEA
                public void JXf() {
                    ZAy.this.clear();
                }

                @Override // com.bytedance.adsdk.ed.GEA
                public int ZAy() {
                    return ZAy.this.ed;
                }

                @Override // com.bytedance.adsdk.ed.GEA
                public Map<E, E> ed() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // com.bytedance.adsdk.ed.GEA
                public Object ZAy(int i7, int i9) {
                    return ZAy.this.ZAy[i7];
                }

                @Override // com.bytedance.adsdk.ed.GEA
                public int ZAy(Object obj) {
                    return ZAy.this.ZAy(obj);
                }

                @Override // com.bytedance.adsdk.ed.GEA
                public void ZAy(int i7) {
                    ZAy.this.JXf(i7);
                }
            };
        }
        return this.cMH;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.ed) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.ed));
        }
        System.arraycopy(this.ZAy, 0, tArr, 0, this.ed);
        int length = tArr.length;
        int i7 = this.ed;
        if (length > i7) {
            tArr[i7] = null;
        }
        return tArr;
    }

    private int ZAy() {
        int i7 = this.ed;
        if (i7 == 0) {
            return -1;
        }
        int iZAy = ed.ZAy(this.JEb, i7, 0);
        if (iZAy < 0 || this.ZAy[iZAy] == null) {
            return iZAy;
        }
        int i9 = iZAy + 1;
        while (i9 < i7 && this.JEb[i9] == 0) {
            if (this.ZAy[i9] == null) {
                return i9;
            }
            i9++;
        }
        for (int i10 = iZAy - 1; i10 >= 0 && this.JEb[i10] == 0; i10--) {
            if (this.ZAy[i10] == null) {
                return i10;
            }
        }
        return ~i9;
    }

    private static void ZAy(int[] iArr, Object[] objArr, int i7) {
        if (iArr.length == 8) {
            synchronized (ZAy.class) {
                try {
                    if (CjQ < 10) {
                        objArr[0] = qQ;
                        objArr[1] = iArr;
                        for (int i9 = i7 - 1; i9 >= 2; i9--) {
                            objArr[i9] = null;
                        }
                        qQ = objArr;
                        CjQ++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (ZAy.class) {
                try {
                    if (HFI < 10) {
                        objArr[0] = ys;
                        objArr[1] = iArr;
                        for (int i10 = i7 - 1; i10 >= 2; i10--) {
                            objArr[i10] = null;
                        }
                        ys = objArr;
                        HFI++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void ZAy(int i7) {
        int[] iArr = this.JEb;
        if (iArr.length < i7) {
            Object[] objArr = this.ZAy;
            pc(i7);
            int i9 = this.ed;
            if (i9 > 0) {
                System.arraycopy(iArr, 0, this.JEb, 0, i9);
                System.arraycopy(objArr, 0, this.ZAy, 0, this.ed);
            }
            ZAy(iArr, objArr, this.ed);
        }
    }

    public int ZAy(Object obj) {
        return obj == null ? ZAy() : ZAy(obj, obj.hashCode());
    }
}
