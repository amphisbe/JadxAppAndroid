package h6;

import d4.C3303a;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: renamed from: h6.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3622t {
    public static void b(int i7, Object[] objArr) {
        for (int i9 = 0; i9 < i7; i9++) {
            if (objArr[i9] == null) {
                throw new NullPointerException(AbstractC4653o.a(20, i9, "at index "));
            }
        }
    }

    public static void c(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 != null) {
                return;
            }
            String strValueOf = String.valueOf(obj);
            throw new NullPointerException(AbstractC3879d.l(strValueOf.length() + 26, "null value in entry: ", strValueOf, "=null"));
        }
        String strValueOf2 = String.valueOf(obj2);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 24);
        sb2.append("null key in entry: null=");
        sb2.append(strValueOf2);
        throw new NullPointerException(sb2.toString());
    }

    public static void d(int i7, String str) {
        if (i7 >= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 40);
        sb2.append(str);
        sb2.append(" cannot be negative but was: ");
        sb2.append(i7);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static Object f(int i7) {
        if (i7 < 2 || i7 > 1073741824 || Integer.highestOneBit(i7) != i7) {
            throw new IllegalArgumentException(AbstractC4653o.a(52, i7, "must be power of 2 between 2^1 and 2^30: "));
        }
        return i7 <= 256 ? new byte[i7] : i7 <= 65536 ? new short[i7] : new int[i7];
    }

    public static Z6.a g(Class cls, String str) {
        try {
            return new Z6.a(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e2) {
            throw new AssertionError(e2);
        }
    }

    public static boolean h(Comparator comparator, Collection collection) {
        Object objComparator;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            objComparator = ((SortedSet) collection).comparator();
            if (objComparator == null) {
                objComparator = j0.f32722a;
            }
        } else {
            if (!(collection instanceof A0)) {
                return false;
            }
            objComparator = ((AbstractC3605b0) ((A0) collection)).f32695d;
        }
        return comparator.equals(objComparator);
    }

    public static int i(Set set) {
        Iterator it = set.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i7 = ~(~(i7 + (next != null ? next.hashCode() : 0)));
        }
        return i7;
    }

    public static w0 j(W w9, W w10) {
        U8.b.k(w9, "set1");
        U8.b.k(w10, "set2");
        return new w0(w9, w10, 1);
    }

    public static int k(int i7, int i9, int i10) {
        return (i7 & (~i10)) | (i9 & i10);
    }

    public static int l(int i7) {
        return (i7 + 1) * (i7 < 32 ? 4 : 2);
    }

    public static int m(Object obj, Object obj2, int i7, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i9;
        int i10;
        int iO = o(obj);
        int i11 = iO & i7;
        int iP = p(i11, obj3);
        if (iP == 0) {
            return -1;
        }
        int i12 = ~i7;
        int i13 = iO & i12;
        int i14 = -1;
        while (true) {
            i9 = iP - 1;
            i10 = iArr[i9];
            if ((i10 & i12) == i13 && T8.a.i(obj, objArr[i9]) && (objArr2 == null || T8.a.i(obj2, objArr2[i9]))) {
                break;
            }
            int i15 = i10 & i7;
            if (i15 == 0) {
                return -1;
            }
            i14 = i9;
            iP = i15;
        }
        int i16 = i10 & i7;
        if (i14 == -1) {
            q(i11, i16, obj3);
        } else {
            iArr[i14] = k(iArr[i14], i16, i7);
        }
        return i9;
    }

    public static int n(int i7) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i7) * (-862048943)), 15)) * 461845907);
    }

    public static int o(Object obj) {
        return n(obj == null ? 0 : obj.hashCode());
    }

    public static int p(int i7, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i7] & 255 : obj instanceof short[] ? ((short[]) obj)[i7] & 65535 : ((int[]) obj)[i7];
    }

    public static void q(int i7, int i9, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i7] = (byte) i9;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i7] = (short) i9;
        } else {
            ((int[]) obj)[i7] = i9;
        }
    }

    public static void r(T t10, ObjectOutputStream objectOutputStream) throws IOException {
        q0 q0Var = t10.f32684d;
        objectOutputStream.writeInt(q0Var.f32752f);
        B0 it = ((n0) q0Var.entrySet()).iterator();
        while (true) {
            I i7 = (I) it;
            if (!i7.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) i7.next();
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it2 = ((Collection) entry.getValue()).iterator();
            while (it2.hasNext()) {
                objectOutputStream.writeObject(it2.next());
            }
        }
    }

    public C3303a a() {
        d(2, "expectedValuesPerKey");
        return new C3303a(this, 6);
    }

    public abstract Map e();
}
