package L9;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import k6.AbstractC3777b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements Map, Serializable, KMutableMap {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final g f5384n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f5385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f5386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f5387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f5388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5393i;
    public h j;
    public i k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h f5394l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5395m;

    static {
        g gVar = new g(0);
        gVar.f5395m = true;
        f5384n = gVar;
    }

    public g() {
        this(8);
    }

    private final Object writeReplace() throws NotSerializableException {
        if (!this.f5395m) {
            throw new NotSerializableException("The map cannot be serialized while it is being built.");
        }
        Intrinsics.checkNotNullParameter(this, "map");
        k kVar = new k();
        kVar.f5401a = this;
        return kVar;
    }

    public final int a(Object obj) {
        e();
        while (true) {
            int iM = m(obj);
            int i7 = this.f5389e * 2;
            int length = this.f5388d.length / 2;
            if (i7 > length) {
                i7 = length;
            }
            int i9 = 0;
            while (true) {
                int[] iArr = this.f5388d;
                int i10 = iArr[iM];
                if (i10 <= 0) {
                    int i11 = this.f5390f;
                    Object[] objArr = this.f5385a;
                    if (i11 < objArr.length) {
                        int i12 = i11 + 1;
                        this.f5390f = i12;
                        objArr[i11] = obj;
                        this.f5387c[i11] = iM;
                        iArr[iM] = i12;
                        this.f5393i++;
                        this.f5392h++;
                        if (i9 > this.f5389e) {
                            this.f5389e = i9;
                        }
                        return i11;
                    }
                    j(1);
                } else {
                    if (Intrinsics.areEqual(this.f5385a[i10 - 1], obj)) {
                        return -i10;
                    }
                    i9++;
                    if (i9 > i7) {
                        n(this.f5388d.length * 2);
                        break;
                    }
                    iM = iM == 0 ? this.f5388d.length - 1 : iM - 1;
                }
            }
        }
    }

    public final g b() {
        e();
        this.f5395m = true;
        if (this.f5393i > 0) {
            return this;
        }
        g gVar = f5384n;
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return gVar;
    }

    @Override // java.util.Map
    public final void clear() {
        e();
        int i7 = this.f5390f - 1;
        if (i7 >= 0) {
            int i9 = 0;
            while (true) {
                int[] iArr = this.f5387c;
                int i10 = iArr[i9];
                if (i10 >= 0) {
                    this.f5388d[i10] = 0;
                    iArr[i9] = -1;
                }
                if (i9 == i7) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        AbstractC3777b.u(this.f5385a, 0, this.f5390f);
        Object[] objArr = this.f5386b;
        if (objArr != null) {
            AbstractC3777b.u(objArr, 0, this.f5390f);
        }
        this.f5393i = 0;
        this.f5390f = 0;
        this.f5392h++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return k(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return l(obj) >= 0;
    }

    public final void e() {
        if (this.f5395m) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        h hVar = this.f5394l;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this, 0);
        this.f5394l = hVar2;
        return hVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.f5393i != map.size() || !h(map.entrySet())) {
                }
            }
            return false;
        }
        return true;
    }

    public final void g(boolean z3) {
        int i7;
        Object[] objArr = this.f5386b;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i7 = this.f5390f;
            if (i9 >= i7) {
                break;
            }
            int[] iArr = this.f5387c;
            int i11 = iArr[i9];
            if (i11 >= 0) {
                Object[] objArr2 = this.f5385a;
                objArr2[i10] = objArr2[i9];
                if (objArr != null) {
                    objArr[i10] = objArr[i9];
                }
                if (z3) {
                    iArr[i10] = i11;
                    this.f5388d[i11] = i10 + 1;
                }
                i10++;
            }
            i9++;
        }
        AbstractC3777b.u(this.f5385a, i10, i7);
        if (objArr != null) {
            AbstractC3777b.u(objArr, i10, this.f5390f);
        }
        this.f5390f = i10;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iK = k(obj);
        if (iK < 0) {
            return null;
        }
        Object[] objArr = this.f5386b;
        Intrinsics.checkNotNull(objArr);
        return objArr[iK];
    }

    public final boolean h(Collection m3) {
        Intrinsics.checkNotNullParameter(m3, "m");
        for (Object obj : m3) {
            if (obj != null) {
                try {
                    if (!i((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final int hashCode() {
        Intrinsics.checkNotNullParameter(this, "map");
        d dVar = new d(this, 0);
        int i7 = 0;
        while (dVar.hasNext()) {
            int i9 = dVar.f5380a;
            g gVar = (g) dVar.f5383d;
            if (i9 >= gVar.f5390f) {
                throw new NoSuchElementException();
            }
            dVar.f5380a = i9 + 1;
            dVar.f5381b = i9;
            Object obj = gVar.f5385a[i9];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = gVar.f5386b;
            Intrinsics.checkNotNull(objArr);
            Object obj2 = objArr[dVar.f5381b];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            dVar.h();
            i7 += iHashCode ^ iHashCode2;
        }
        return i7;
    }

    public final boolean i(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        int iK = k(entry.getKey());
        if (iK < 0) {
            return false;
        }
        Object[] objArr = this.f5386b;
        Intrinsics.checkNotNull(objArr);
        return Intrinsics.areEqual(objArr[iK], entry.getValue());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f5393i == 0;
    }

    public final void j(int i7) {
        Object[] objArrCopyOf;
        Object[] objArr = this.f5385a;
        int length = objArr.length;
        int i9 = this.f5390f;
        int i10 = length - i9;
        int i11 = i9 - this.f5393i;
        if (i10 < i7 && i10 + i11 >= i7 && i11 >= objArr.length / 4) {
            g(true);
            return;
        }
        int i12 = i9 + i7;
        if (i12 < 0) {
            throw new OutOfMemoryError();
        }
        if (i12 > objArr.length) {
            int length2 = objArr.length;
            int i13 = length2 + (length2 >> 1);
            if (i13 - i12 < 0) {
                i13 = i12;
            }
            if (i13 - 2147483639 > 0) {
                i13 = i12 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i13);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(...)");
            this.f5385a = objArrCopyOf2;
            Object[] objArr2 = this.f5386b;
            if (objArr2 != null) {
                Intrinsics.checkNotNullParameter(objArr2, "<this>");
                objArrCopyOf = Arrays.copyOf(objArr2, i13);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            } else {
                objArrCopyOf = null;
            }
            this.f5386b = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.f5387c, i13);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f5387c = iArrCopyOf;
            int iHighestOneBit = Integer.highestOneBit((i13 >= 1 ? i13 : 1) * 3);
            if (iHighestOneBit > this.f5388d.length) {
                n(iHighestOneBit);
            }
        }
    }

    public final int k(Object obj) {
        int iM = m(obj);
        int i7 = this.f5389e;
        while (true) {
            int i9 = this.f5388d[iM];
            if (i9 == 0) {
                return -1;
            }
            if (i9 > 0) {
                int i10 = i9 - 1;
                if (Intrinsics.areEqual(this.f5385a[i10], obj)) {
                    return i10;
                }
            }
            i7--;
            if (i7 < 0) {
                return -1;
            }
            iM = iM == 0 ? this.f5388d.length - 1 : iM - 1;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        h hVar = this.j;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this, 1);
        this.j = hVar2;
        return hVar2;
    }

    public final int l(Object obj) {
        int i7 = this.f5390f;
        while (true) {
            i7--;
            if (i7 < 0) {
                return -1;
            }
            if (this.f5387c[i7] >= 0) {
                Object[] objArr = this.f5386b;
                Intrinsics.checkNotNull(objArr);
                if (Intrinsics.areEqual(objArr[i7], obj)) {
                    return i7;
                }
            }
        }
    }

    public final int m(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f5391g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        r3[r0] = r6;
        r5.f5387c[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(int r6) {
        /*
            r5 = this;
            int r0 = r5.f5392h
            int r0 = r0 + 1
            r5.f5392h = r0
            int r0 = r5.f5390f
            int r1 = r5.f5393i
            r2 = 0
            if (r0 <= r1) goto L10
            r5.g(r2)
        L10:
            int[] r0 = new int[r6]
            r5.f5388d = r0
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.f5391g = r6
        L1c:
            int r6 = r5.f5390f
            if (r2 >= r6) goto L50
            int r6 = r2 + 1
            java.lang.Object[] r0 = r5.f5385a
            r0 = r0[r2]
            int r0 = r5.m(r0)
            int r1 = r5.f5389e
        L2c:
            int[] r3 = r5.f5388d
            r4 = r3[r0]
            if (r4 != 0) goto L3a
            r3[r0] = r6
            int[] r1 = r5.f5387c
            r1[r2] = r0
            r2 = r6
            goto L1c
        L3a:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L48
            int r4 = r0 + (-1)
            if (r0 != 0) goto L46
            int r0 = r3.length
            int r0 = r0 + (-1)
            goto L2c
        L46:
            r0 = r4
            goto L2c
        L48:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            r6.<init>(r0)
            throw r6
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: L9.g.n(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[LOOP:0: B:9:0x0027->B:33:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.f5385a
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r2 = 0
            r0[r12] = r2
            java.lang.Object[] r0 = r11.f5386b
            if (r0 == 0) goto L13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r0[r12] = r2
        L13:
            int[] r0 = r11.f5387c
            r0 = r0[r12]
            int r1 = r11.f5389e
            int r1 = r1 * 2
            int[] r2 = r11.f5388d
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L23
            r1 = r2
        L23:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L27:
            int r5 = r0 + (-1)
            if (r0 != 0) goto L31
            int[] r0 = r11.f5388d
            int r0 = r0.length
            int r0 = r0 + (-1)
            goto L32
        L31:
            r0 = r5
        L32:
            int r4 = r4 + 1
            int r5 = r11.f5389e
            r6 = -1
            if (r4 <= r5) goto L3e
            int[] r0 = r11.f5388d
            r0[r1] = r2
            goto L6f
        L3e:
            int[] r5 = r11.f5388d
            r7 = r5[r0]
            if (r7 != 0) goto L47
            r5[r1] = r2
            goto L6f
        L47:
            if (r7 >= 0) goto L4e
            r5[r1] = r6
        L4b:
            r1 = r0
            r4 = r2
            goto L68
        L4e:
            java.lang.Object[] r5 = r11.f5385a
            int r8 = r7 + (-1)
            r5 = r5[r8]
            int r5 = r11.m(r5)
            int r5 = r5 - r0
            int[] r9 = r11.f5388d
            int r10 = r9.length
            int r10 = r10 + (-1)
            r5 = r5 & r10
            if (r5 < r4) goto L68
            r9[r1] = r7
            int[] r4 = r11.f5387c
            r4[r8] = r1
            goto L4b
        L68:
            int r3 = r3 + r6
            if (r3 >= 0) goto L27
            int[] r0 = r11.f5388d
            r0[r1] = r6
        L6f:
            int[] r0 = r11.f5387c
            r0[r12] = r6
            int r12 = r11.f5393i
            int r12 = r12 + r6
            r11.f5393i = r12
            int r12 = r11.f5392h
            int r12 = r12 + 1
            r11.f5392h = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: L9.g.o(int):void");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        e();
        int iA = a(obj);
        Object[] objArr = this.f5386b;
        if (objArr == null) {
            int length = this.f5385a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.f5386b = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i7 = (-iA) - 1;
        Object obj3 = objArr[i7];
        objArr[i7] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map from) {
        Intrinsics.checkNotNullParameter(from, "from");
        e();
        Set<Map.Entry> setEntrySet = from.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        j(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.f5386b;
            if (objArr == null) {
                int length = this.f5385a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                this.f5386b = objArr;
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i7 = (-iA) - 1;
                if (!Intrinsics.areEqual(entry.getValue(), objArr[i7])) {
                    objArr[i7] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        e();
        int iK = k(obj);
        if (iK < 0) {
            return null;
        }
        Object[] objArr = this.f5386b;
        Intrinsics.checkNotNull(objArr);
        Object obj2 = objArr[iK];
        o(iK);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f5393i;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder((this.f5393i * 3) + 2);
        sb2.append("{");
        Intrinsics.checkNotNullParameter(this, "map");
        d dVar = new d(this, 0);
        int i7 = 0;
        while (dVar.hasNext()) {
            if (i7 > 0) {
                sb2.append(", ");
            }
            Intrinsics.checkNotNullParameter(sb2, "sb");
            int i9 = dVar.f5380a;
            g gVar = (g) dVar.f5383d;
            if (i9 >= gVar.f5390f) {
                throw new NoSuchElementException();
            }
            dVar.f5380a = i9 + 1;
            dVar.f5381b = i9;
            Object obj = gVar.f5385a[i9];
            if (obj == gVar) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj);
            }
            sb2.append('=');
            Object[] objArr = gVar.f5386b;
            Intrinsics.checkNotNull(objArr);
            Object obj2 = objArr[dVar.f5381b];
            if (obj2 == gVar) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj2);
            }
            dVar.h();
            i7++;
        }
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        i iVar = this.k;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this);
        this.k = iVar2;
        return iVar2;
    }

    public g(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i7];
        int[] iArr = new int[i7];
        int iHighestOneBit = Integer.highestOneBit((i7 < 1 ? 1 : i7) * 3);
        this.f5385a = objArr;
        this.f5386b = null;
        this.f5387c = iArr;
        this.f5388d = new int[iHighestOneBit];
        this.f5389e = 2;
        this.f5390f = 0;
        this.f5391g = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
