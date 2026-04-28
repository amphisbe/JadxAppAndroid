package h6;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import y0.AbstractC4653o;

/* JADX INFO: renamed from: h6.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3626x extends AbstractMap implements Serializable {
    public static final Object j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object f32783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f32784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Object[] f32785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Object[] f32786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f32787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f32788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient C3624v f32789g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient C3624v f32790h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient C3620q f32791i;

    public static C3626x a() {
        C3626x c3626x = new C3626x();
        c3626x.g(3);
        return c3626x;
    }

    public static C3626x b() {
        C3626x c3626x = new C3626x();
        c3626x.g(8);
        return c3626x;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i7 = objectInputStream.readInt();
        if (i7 < 0) {
            throw new InvalidObjectException(AbstractC4653o.a(25, i7, "Invalid size: "));
        }
        g(i7);
        for (int i9 = 0; i9 < i7; i9++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Map mapD = d();
        Iterator it = mapD != null ? mapD.entrySet().iterator() : new C3623u(this, 1);
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (i()) {
            return;
        }
        this.f32787e += 32;
        Map mapD = d();
        if (mapD != null) {
            this.f32787e = com.facebook.appevents.n.j(size(), 3);
            mapD.clear();
            this.f32783a = null;
            this.f32788f = 0;
            return;
        }
        Arrays.fill(l(), 0, this.f32788f, (Object) null);
        Arrays.fill(m(), 0, this.f32788f, (Object) null);
        Object obj = this.f32783a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(k(), 0, this.f32788f, 0);
        this.f32788f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapD = d();
        return mapD != null ? mapD.containsKey(obj) : f(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.containsValue(obj);
        }
        for (int i7 = 0; i7 < this.f32788f; i7++) {
            if (T8.a.i(obj, m()[i7])) {
                return true;
            }
        }
        return false;
    }

    public final Map d() {
        Object obj = this.f32783a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final int e() {
        return (1 << (this.f32787e & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C3624v c3624v = this.f32790h;
        if (c3624v != null) {
            return c3624v;
        }
        C3624v c3624v2 = new C3624v(this, 0);
        this.f32790h = c3624v2;
        return c3624v2;
    }

    public final int f(Object obj) {
        if (i()) {
            return -1;
        }
        int iO = AbstractC3622t.o(obj);
        int iE = e();
        Object obj2 = this.f32783a;
        Objects.requireNonNull(obj2);
        int iP = AbstractC3622t.p(iO & iE, obj2);
        if (iP == 0) {
            return -1;
        }
        int i7 = ~iE;
        int i9 = iO & i7;
        do {
            int i10 = iP - 1;
            int i11 = k()[i10];
            if ((i11 & i7) == i9 && T8.a.i(obj, l()[i10])) {
                return i10;
            }
            iP = i11 & iE;
        } while (iP != 0);
        return -1;
    }

    public final void g(int i7) {
        if (!(i7 >= 0)) {
            throw new IllegalArgumentException("Expected size must be >= 0");
        }
        this.f32787e = com.facebook.appevents.n.j(i7, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.get(obj);
        }
        int iF = f(obj);
        if (iF == -1) {
            return null;
        }
        return m()[iF];
    }

    public final void h(int i7, int i9) {
        Object obj = this.f32783a;
        Objects.requireNonNull(obj);
        int[] iArrK = k();
        Object[] objArrL = l();
        Object[] objArrM = m();
        int size = size();
        int i10 = size - 1;
        if (i7 >= i10) {
            objArrL[i7] = null;
            objArrM[i7] = null;
            iArrK[i7] = 0;
            return;
        }
        Object obj2 = objArrL[i10];
        objArrL[i7] = obj2;
        objArrM[i7] = objArrM[i10];
        objArrL[i10] = null;
        objArrM[i10] = null;
        iArrK[i7] = iArrK[i10];
        iArrK[i10] = 0;
        int iO = AbstractC3622t.o(obj2) & i9;
        int iP = AbstractC3622t.p(iO, obj);
        if (iP == size) {
            AbstractC3622t.q(iO, i7 + 1, obj);
            return;
        }
        while (true) {
            int i11 = iP - 1;
            int i12 = iArrK[i11];
            int i13 = i12 & i9;
            if (i13 == size) {
                iArrK[i11] = AbstractC3622t.k(i12, i7 + 1, i9);
                return;
            }
            iP = i13;
        }
    }

    public final boolean i() {
        return this.f32783a == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object j(Object obj) {
        boolean zI = i();
        Object obj2 = j;
        if (zI) {
            return obj2;
        }
        int iE = e();
        Object obj3 = this.f32783a;
        Objects.requireNonNull(obj3);
        int iM = AbstractC3622t.m(obj, null, iE, obj3, k(), l(), null);
        if (iM == -1) {
            return obj2;
        }
        Object obj4 = m()[iM];
        h(iM, iE);
        this.f32788f--;
        this.f32787e += 32;
        return obj4;
    }

    public final int[] k() {
        int[] iArr = this.f32784b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C3624v c3624v = this.f32789g;
        if (c3624v != null) {
            return c3624v;
        }
        C3624v c3624v2 = new C3624v(this, 1);
        this.f32789g = c3624v2;
        return c3624v2;
    }

    public final Object[] l() {
        Object[] objArr = this.f32785c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] m() {
        Object[] objArr = this.f32786d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int n(int i7, int i9, int i10, int i11) {
        Object objF = AbstractC3622t.f(i9);
        int i12 = i9 - 1;
        if (i11 != 0) {
            AbstractC3622t.q(i10 & i12, i11 + 1, objF);
        }
        Object obj = this.f32783a;
        Objects.requireNonNull(obj);
        int[] iArrK = k();
        for (int i13 = 0; i13 <= i7; i13++) {
            int iP = AbstractC3622t.p(i13, obj);
            while (iP != 0) {
                int i14 = iP - 1;
                int i15 = iArrK[i14];
                int i16 = ((~i7) & i15) | i13;
                int i17 = i16 & i12;
                int iP2 = AbstractC3622t.p(i17, objF);
                AbstractC3622t.q(i17, iP, objF);
                iArrK[i14] = AbstractC3622t.k(i16, iP2, i12);
                iP = i15 & i7;
            }
        }
        this.f32783a = objF;
        this.f32787e = AbstractC3622t.k(this.f32787e, 32 - Integer.numberOfLeadingZeros(i12), 31);
        return i12;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00de  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00f1 -> B:33:0x00d9). Please report as a decompilation issue!!! */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object put(java.lang.Object r19, java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h6.C3626x.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.remove(obj);
        }
        Object objJ = j(obj);
        if (objJ == j) {
            return null;
        }
        return objJ;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapD = d();
        return mapD != null ? mapD.size() : this.f32788f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C3620q c3620q = this.f32791i;
        if (c3620q != null) {
            return c3620q;
        }
        C3620q c3620q2 = new C3620q(1, this);
        this.f32791i = c3620q2;
        return c3620q2;
    }
}
