package r;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Object[] f36567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f36568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Object[] f36569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f36570g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f36571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f36572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36573c;

    public k() {
        this.f36571a = h.f36559a;
        this.f36572b = h.f36561c;
        this.f36573c = 0;
    }

    public static void d(int[] iArr, Object[] objArr, int i7) {
        if (iArr.length == 8) {
            synchronized (k.class) {
                try {
                    if (f36570g < 10) {
                        objArr[0] = f36569f;
                        objArr[1] = iArr;
                        for (int i9 = (i7 << 1) - 1; i9 >= 2; i9--) {
                            objArr[i9] = null;
                        }
                        f36569f = objArr;
                        f36570g++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (k.class) {
                try {
                    if (f36568e < 10) {
                        objArr[0] = f36567d;
                        objArr[1] = iArr;
                        for (int i10 = (i7 << 1) - 1; i10 >= 2; i10--) {
                            objArr[i10] = null;
                        }
                        f36567d = objArr;
                        f36568e++;
                    }
                } finally {
                }
            }
        }
    }

    public final void a(int i7) {
        if (i7 == 8) {
            synchronized (k.class) {
                try {
                    Object[] objArr = f36569f;
                    if (objArr != null) {
                        this.f36572b = objArr;
                        f36569f = (Object[]) objArr[0];
                        this.f36571a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f36570g--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i7 == 4) {
            synchronized (k.class) {
                try {
                    Object[] objArr2 = f36567d;
                    if (objArr2 != null) {
                        this.f36572b = objArr2;
                        f36567d = (Object[]) objArr2[0];
                        this.f36571a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f36568e--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f36571a = new int[i7];
        this.f36572b = new Object[i7 << 1];
    }

    public final void b(int i7) {
        int i9 = this.f36573c;
        int[] iArr = this.f36571a;
        if (iArr.length < i7) {
            Object[] objArr = this.f36572b;
            a(i7);
            if (this.f36573c > 0) {
                System.arraycopy(iArr, 0, this.f36571a, 0, i9);
                System.arraycopy(objArr, 0, this.f36572b, 0, i9 << 1);
            }
            d(iArr, objArr, i9);
        }
        if (this.f36573c != i9) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i7 = this.f36573c;
        if (i7 > 0) {
            int[] iArr = this.f36571a;
            Object[] objArr = this.f36572b;
            this.f36571a = h.f36559a;
            this.f36572b = h.f36561c;
            this.f36573c = 0;
            d(iArr, objArr, i7);
        }
        if (this.f36573c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return f(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    public final int e(int i7, Object obj) {
        int i9 = this.f36573c;
        if (i9 == 0) {
            return -1;
        }
        try {
            int iA = h.a(i9, i7, this.f36571a);
            if (iA < 0 || obj.equals(this.f36572b[iA << 1])) {
                return iA;
            }
            int i10 = iA + 1;
            while (i10 < i9 && this.f36571a[i10] == i7) {
                if (obj.equals(this.f36572b[i10 << 1])) {
                    return i10;
                }
                i10++;
            }
            for (int i11 = iA - 1; i11 >= 0 && this.f36571a[i11] == i7; i11--) {
                if (obj.equals(this.f36572b[i11 << 1])) {
                    return i11;
                }
            }
            return ~i10;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f36573c != kVar.f36573c) {
                return false;
            }
            for (int i7 = 0; i7 < this.f36573c; i7++) {
                Object objI = i(i7);
                Object objM = m(i7);
                Object orDefault = kVar.getOrDefault(objI, null);
                if (objM == null) {
                    if (orDefault != null || !kVar.containsKey(objI)) {
                        return false;
                    }
                } else if (!objM.equals(orDefault)) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f36573c != map.size()) {
                return false;
            }
            for (int i9 = 0; i9 < this.f36573c; i9++) {
                Object objI2 = i(i9);
                Object objM2 = m(i9);
                Object obj2 = map.get(objI2);
                if (objM2 == null) {
                    if (obj2 != null || !map.containsKey(objI2)) {
                        return false;
                    }
                } else if (!objM2.equals(obj2)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final int f(Object obj) {
        return obj == null ? g() : e(obj.hashCode(), obj);
    }

    public final int g() {
        int i7 = this.f36573c;
        if (i7 == 0) {
            return -1;
        }
        try {
            int iA = h.a(i7, 0, this.f36571a);
            if (iA < 0 || this.f36572b[iA << 1] == null) {
                return iA;
            }
            int i9 = iA + 1;
            while (i9 < i7 && this.f36571a[i9] == 0) {
                if (this.f36572b[i9 << 1] == null) {
                    return i9;
                }
                i9++;
            }
            for (int i10 = iA - 1; i10 >= 0 && this.f36571a[i10] == 0; i10--) {
                if (this.f36572b[i10 << 1] == null) {
                    return i10;
                }
            }
            return ~i9;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iF = f(obj);
        return iF >= 0 ? this.f36572b[(iF << 1) + 1] : obj2;
    }

    public final int h(Object obj) {
        int i7 = this.f36573c * 2;
        Object[] objArr = this.f36572b;
        if (obj == null) {
            for (int i9 = 1; i9 < i7; i9 += 2) {
                if (objArr[i9] == null) {
                    return i9 >> 1;
                }
            }
            return -1;
        }
        for (int i10 = 1; i10 < i7; i10 += 2) {
            if (obj.equals(objArr[i10])) {
                return i10 >> 1;
            }
        }
        return -1;
    }

    public int hashCode() {
        int[] iArr = this.f36571a;
        Object[] objArr = this.f36572b;
        int i7 = this.f36573c;
        int i9 = 1;
        int i10 = 0;
        int iHashCode = 0;
        while (i10 < i7) {
            Object obj = objArr[i9];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i10];
            i10++;
            i9 += 2;
        }
        return iHashCode;
    }

    public final Object i(int i7) {
        return this.f36572b[i7 << 1];
    }

    public final boolean isEmpty() {
        return this.f36573c <= 0;
    }

    public void j(k kVar) {
        int i7 = kVar.f36573c;
        b(this.f36573c + i7);
        if (this.f36573c != 0) {
            for (int i9 = 0; i9 < i7; i9++) {
                put(kVar.i(i9), kVar.m(i9));
            }
        } else if (i7 > 0) {
            System.arraycopy(kVar.f36571a, 0, this.f36571a, 0, i7);
            System.arraycopy(kVar.f36572b, 0, this.f36572b, 0, i7 << 1);
            this.f36573c = i7;
        }
    }

    public Object k(int i7) {
        Object[] objArr = this.f36572b;
        int i9 = i7 << 1;
        Object obj = objArr[i9 + 1];
        int i10 = this.f36573c;
        if (i10 <= 1) {
            clear();
        } else {
            int i11 = i10 - 1;
            int[] iArr = this.f36571a;
            if (iArr.length <= 8 || i10 >= iArr.length / 3) {
                if (i7 < i11) {
                    int i12 = i7 + 1;
                    int i13 = i11 - i7;
                    System.arraycopy(iArr, i12, iArr, i7, i13);
                    Object[] objArr2 = this.f36572b;
                    System.arraycopy(objArr2, i12 << 1, objArr2, i9, i13 << 1);
                }
                Object[] objArr3 = this.f36572b;
                int i14 = i11 << 1;
                objArr3[i14] = null;
                objArr3[i14 + 1] = null;
            } else {
                a(i10 > 8 ? i10 + (i10 >> 1) : 8);
                if (i10 != this.f36573c) {
                    throw new ConcurrentModificationException();
                }
                if (i7 > 0) {
                    System.arraycopy(iArr, 0, this.f36571a, 0, i7);
                    System.arraycopy(objArr, 0, this.f36572b, 0, i9);
                }
                if (i7 < i11) {
                    int i15 = i7 + 1;
                    int i16 = i11 - i7;
                    System.arraycopy(iArr, i15, this.f36571a, i7, i16);
                    System.arraycopy(objArr, i15 << 1, this.f36572b, i9, i16 << 1);
                }
            }
            if (i10 != this.f36573c) {
                throw new ConcurrentModificationException();
            }
            this.f36573c = i11;
        }
        return obj;
    }

    public Object l(int i7, Object obj) {
        int i9 = (i7 << 1) + 1;
        Object[] objArr = this.f36572b;
        Object obj2 = objArr[i9];
        objArr[i9] = obj;
        return obj2;
    }

    public final Object m(int i7) {
        return this.f36572b[(i7 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i7;
        int iE;
        int i9 = this.f36573c;
        if (obj == null) {
            iE = g();
            i7 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i7 = iHashCode;
            iE = e(iHashCode, obj);
        }
        if (iE >= 0) {
            int i10 = (iE << 1) + 1;
            Object[] objArr = this.f36572b;
            Object obj3 = objArr[i10];
            objArr[i10] = obj2;
            return obj3;
        }
        int i11 = ~iE;
        int[] iArr = this.f36571a;
        if (i9 >= iArr.length) {
            int i12 = 8;
            if (i9 >= 8) {
                i12 = (i9 >> 1) + i9;
            } else if (i9 < 4) {
                i12 = 4;
            }
            Object[] objArr2 = this.f36572b;
            a(i12);
            if (i9 != this.f36573c) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f36571a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f36572b, 0, objArr2.length);
            }
            d(iArr, objArr2, i9);
        }
        if (i11 < i9) {
            int[] iArr3 = this.f36571a;
            int i13 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i13, i9 - i11);
            Object[] objArr3 = this.f36572b;
            System.arraycopy(objArr3, i11 << 1, objArr3, i13 << 1, (this.f36573c - i11) << 1);
        }
        int i14 = this.f36573c;
        if (i9 == i14) {
            int[] iArr4 = this.f36571a;
            if (i11 < iArr4.length) {
                iArr4[i11] = i7;
                Object[] objArr4 = this.f36572b;
                int i15 = i11 << 1;
                objArr4[i15] = obj;
                objArr4[i15 + 1] = obj2;
                this.f36573c = i14 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object orDefault = getOrDefault(obj, null);
        return orDefault == null ? put(obj, obj2) : orDefault;
    }

    public final Object remove(Object obj) {
        int iF = f(obj);
        if (iF >= 0) {
            return k(iF);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iF = f(obj);
        if (iF >= 0) {
            return l(iF, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f36573c;
    }

    public final String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb2 = new StringBuilder(this.f36573c * 28);
        sb2.append('{');
        for (int i7 = 0; i7 < this.f36573c; i7++) {
            if (i7 > 0) {
                sb2.append(", ");
            }
            Object objI = i(i7);
            if (objI != this) {
                sb2.append(objI);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object objM = m(i7);
            if (objM != this) {
                sb2.append(objM);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int iF = f(obj);
        if (iF < 0) {
            return false;
        }
        Object objM = m(iF);
        if (obj2 != objM && (obj2 == null || !obj2.equals(objM))) {
            return false;
        }
        k(iF);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iF = f(obj);
        if (iF < 0) {
            return false;
        }
        Object objM = m(iF);
        if (objM != obj2 && (obj2 == null || !obj2.equals(objM))) {
            return false;
        }
        l(iF, obj3);
        return true;
    }

    public k(k kVar) {
        this();
        if (kVar != null) {
            j(kVar);
        }
    }
}
