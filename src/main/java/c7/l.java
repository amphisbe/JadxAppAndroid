package c7;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final R5.l f12203i = new R5.l(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator f12204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f12206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f12209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f12210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f12211h;

    public l(boolean z3) {
        R5.l lVar = f12203i;
        this.f12207d = 0;
        this.f12208e = 0;
        this.f12204a = lVar;
        this.f12205b = z3;
        this.f12209f = new k(z3);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    public final k a(Object obj, boolean z3) {
        int iCompareTo;
        k kVar;
        k kVar2 = this.f12206c;
        R5.l lVar = f12203i;
        Comparator comparator = this.f12204a;
        if (kVar2 != null) {
            Comparable comparable = comparator == lVar ? (Comparable) obj : null;
            while (true) {
                Object obj2 = kVar2.f12199f;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return kVar2;
                }
                k kVar3 = iCompareTo < 0 ? kVar2.f12195b : kVar2.f12196c;
                if (kVar3 == null) {
                    break;
                }
                kVar2 = kVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z3) {
            return null;
        }
        k kVar4 = this.f12209f;
        if (kVar2 != null) {
            kVar = new k(this.f12205b, kVar2, obj, kVar4, kVar4.f12198e);
            if (iCompareTo < 0) {
                kVar2.f12195b = kVar;
            } else {
                kVar2.f12196c = kVar;
            }
            b(kVar2, true);
        } else {
            if (comparator == lVar && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            kVar = new k(this.f12205b, kVar2, obj, kVar4, kVar4.f12198e);
            this.f12206c = kVar;
        }
        this.f12207d++;
        this.f12208e++;
        return kVar;
    }

    public final void b(k kVar, boolean z3) {
        while (kVar != null) {
            k kVar2 = kVar.f12195b;
            k kVar3 = kVar.f12196c;
            int i7 = kVar2 != null ? kVar2.f12202i : 0;
            int i9 = kVar3 != null ? kVar3.f12202i : 0;
            int i10 = i7 - i9;
            if (i10 == -2) {
                k kVar4 = kVar3.f12195b;
                k kVar5 = kVar3.f12196c;
                int i11 = (kVar4 != null ? kVar4.f12202i : 0) - (kVar5 != null ? kVar5.f12202i : 0);
                if (i11 == -1 || (i11 == 0 && !z3)) {
                    f(kVar);
                } else {
                    g(kVar3);
                    f(kVar);
                }
                if (z3) {
                    return;
                }
            } else if (i10 == 2) {
                k kVar6 = kVar2.f12195b;
                k kVar7 = kVar2.f12196c;
                int i12 = (kVar6 != null ? kVar6.f12202i : 0) - (kVar7 != null ? kVar7.f12202i : 0);
                if (i12 == 1 || (i12 == 0 && !z3)) {
                    g(kVar);
                } else {
                    f(kVar2);
                    g(kVar);
                }
                if (z3) {
                    return;
                }
            } else if (i10 == 0) {
                kVar.f12202i = i7 + 1;
                if (z3) {
                    return;
                }
            } else {
                kVar.f12202i = Math.max(i7, i9) + 1;
                if (!z3) {
                    return;
                }
            }
            kVar = kVar.f12194a;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f12206c = null;
        this.f12207d = 0;
        this.f12208e++;
        k kVar = this.f12209f;
        kVar.f12198e = kVar;
        kVar.f12197d = kVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        k kVarA = null;
        if (obj != null) {
            try {
                kVarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return kVarA != null;
    }

    public final void d(k kVar, boolean z3) {
        k kVar2;
        k kVar3;
        int i7;
        if (z3) {
            k kVar4 = kVar.f12198e;
            kVar4.f12197d = kVar.f12197d;
            kVar.f12197d.f12198e = kVar4;
        }
        k kVar5 = kVar.f12195b;
        k kVar6 = kVar.f12196c;
        k kVar7 = kVar.f12194a;
        int i9 = 0;
        if (kVar5 == null || kVar6 == null) {
            if (kVar5 != null) {
                e(kVar, kVar5);
                kVar.f12195b = null;
            } else if (kVar6 != null) {
                e(kVar, kVar6);
                kVar.f12196c = null;
            } else {
                e(kVar, null);
            }
            b(kVar7, false);
            this.f12207d--;
            this.f12208e++;
            return;
        }
        if (kVar5.f12202i > kVar6.f12202i) {
            k kVar8 = kVar5.f12196c;
            while (true) {
                k kVar9 = kVar8;
                kVar3 = kVar5;
                kVar5 = kVar9;
                if (kVar5 == null) {
                    break;
                } else {
                    kVar8 = kVar5.f12196c;
                }
            }
        } else {
            k kVar10 = kVar6.f12195b;
            while (true) {
                kVar2 = kVar6;
                kVar6 = kVar10;
                if (kVar6 == null) {
                    break;
                } else {
                    kVar10 = kVar6.f12195b;
                }
            }
            kVar3 = kVar2;
        }
        d(kVar3, false);
        k kVar11 = kVar.f12195b;
        if (kVar11 != null) {
            i7 = kVar11.f12202i;
            kVar3.f12195b = kVar11;
            kVar11.f12194a = kVar3;
            kVar.f12195b = null;
        } else {
            i7 = 0;
        }
        k kVar12 = kVar.f12196c;
        if (kVar12 != null) {
            i9 = kVar12.f12202i;
            kVar3.f12196c = kVar12;
            kVar12.f12194a = kVar3;
            kVar.f12196c = null;
        }
        kVar3.f12202i = Math.max(i7, i9) + 1;
        e(kVar, kVar3);
    }

    public final void e(k kVar, k kVar2) {
        k kVar3 = kVar.f12194a;
        kVar.f12194a = null;
        if (kVar2 != null) {
            kVar2.f12194a = kVar3;
        }
        if (kVar3 == null) {
            this.f12206c = kVar2;
        } else if (kVar3.f12195b == kVar) {
            kVar3.f12195b = kVar2;
        } else {
            kVar3.f12196c = kVar2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        j jVar = this.f12210g;
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(this, 0);
        this.f12210g = jVar2;
        return jVar2;
    }

    public final void f(k kVar) {
        k kVar2 = kVar.f12195b;
        k kVar3 = kVar.f12196c;
        k kVar4 = kVar3.f12195b;
        k kVar5 = kVar3.f12196c;
        kVar.f12196c = kVar4;
        if (kVar4 != null) {
            kVar4.f12194a = kVar;
        }
        e(kVar, kVar3);
        kVar3.f12195b = kVar;
        kVar.f12194a = kVar3;
        int iMax = Math.max(kVar2 != null ? kVar2.f12202i : 0, kVar4 != null ? kVar4.f12202i : 0) + 1;
        kVar.f12202i = iMax;
        kVar3.f12202i = Math.max(iMax, kVar5 != null ? kVar5.f12202i : 0) + 1;
    }

    public final void g(k kVar) {
        k kVar2 = kVar.f12195b;
        k kVar3 = kVar.f12196c;
        k kVar4 = kVar2.f12195b;
        k kVar5 = kVar2.f12196c;
        kVar.f12195b = kVar5;
        if (kVar5 != null) {
            kVar5.f12194a = kVar;
        }
        e(kVar, kVar2);
        kVar2.f12196c = kVar;
        kVar.f12194a = kVar2;
        int iMax = Math.max(kVar3 != null ? kVar3.f12202i : 0, kVar5 != null ? kVar5.f12202i : 0) + 1;
        kVar.f12202i = iMax;
        kVar2.f12202i = Math.max(iMax, kVar4 != null ? kVar4.f12202i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        k kVarA;
        if (obj != null) {
            try {
                kVarA = a(obj, false);
            } catch (ClassCastException unused) {
                kVarA = null;
            }
        } else {
            kVarA = null;
        }
        if (kVarA != null) {
            return kVarA.f12201h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        j jVar = this.f12211h;
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(this, 1);
        this.f12211h = jVar2;
        return jVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.f12205b) {
            throw new NullPointerException("value == null");
        }
        k kVarA = a(obj, true);
        Object obj3 = kVarA.f12201h;
        kVarA.f12201h = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        k kVarA;
        if (obj != null) {
            try {
                kVarA = a(obj, false);
            } catch (ClassCastException unused) {
                kVarA = null;
            }
        } else {
            kVarA = null;
        }
        if (kVarA != null) {
            d(kVarA, true);
        }
        if (kVarA != null) {
            return kVarA.f12201h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f12207d;
    }
}
