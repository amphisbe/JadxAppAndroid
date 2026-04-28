package Eb;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class Z implements Cb.g, InterfaceC0439k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f2476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f2479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List[] f2480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f2481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f2483i;
    public final Object j;
    public final Object k;

    public Z(String serialName, E e2, int i7) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f2475a = serialName;
        this.f2476b = e2;
        this.f2477c = i7;
        this.f2478d = -1;
        String[] strArr = new String[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            strArr[i9] = "[UNINITIALIZED]";
        }
        this.f2479e = strArr;
        int i10 = this.f2477c;
        this.f2480f = new List[i10];
        this.f2481g = new boolean[i10];
        K9.F.x();
        this.f2482h = K9.x.f4883a;
        J9.h hVar = J9.h.f4468b;
        this.f2483i = C8.a.k(hVar, new Y(this, 1));
        this.j = C8.a.k(hVar, new Y(this, 2));
        this.k = C8.a.k(hVar, new Y(this, 0));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @Override // Eb.InterfaceC0439k
    public final Set a() {
        return this.f2482h.keySet();
    }

    @Override // Cb.g
    public final boolean b() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // Cb.g
    public final int c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num = (Integer) this.f2482h.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // Cb.g
    public final int d() {
        return this.f2477c;
    }

    @Override // Cb.g
    public final String e(int i7) {
        return this.f2479e[i7];
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [J9.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [J9.g, java.lang.Object] */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Z) {
            Cb.g gVar = (Cb.g) obj;
            if (Intrinsics.areEqual(this.f2475a, gVar.h()) && Arrays.equals((Cb.g[]) this.j.getValue(), (Cb.g[]) ((Z) obj).j.getValue())) {
                int iD = gVar.d();
                int i7 = this.f2477c;
                if (i7 == iD) {
                    for (int i9 = 0; i9 < i7; i9++) {
                        if (Intrinsics.areEqual(g(i9).h(), gVar.g(i9).h()) && Intrinsics.areEqual(g(i9).getKind(), gVar.g(i9).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // Cb.g
    public final List f(int i7) {
        List list = this.f2480f[i7];
        return list == null ? K9.w.f4882a : list;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // Cb.g
    public Cb.g g(int i7) {
        return ((Ab.c[]) this.f2483i.getValue())[i7].getDescriptor();
    }

    @Override // Cb.g
    public final List getAnnotations() {
        return K9.w.f4882a;
    }

    @Override // Cb.g
    public U8.b getKind() {
        return Cb.m.f1095c;
    }

    @Override // Cb.g
    public final String h() {
        return this.f2475a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // Cb.g
    public final boolean i(int i7) {
        return this.f2481g[i7];
    }

    @Override // Cb.g
    public boolean isInline() {
        return false;
    }

    public final void j(String name, boolean z3) {
        Intrinsics.checkNotNullParameter(name, "name");
        int i7 = this.f2478d + 1;
        this.f2478d = i7;
        String[] strArr = this.f2479e;
        strArr[i7] = name;
        this.f2481g[i7] = z3;
        this.f2480f[i7] = null;
        if (i7 == this.f2477c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i9 = 0; i9 < length; i9++) {
                map.put(strArr[i9], Integer.valueOf(i9));
            }
            this.f2482h = map;
        }
    }

    public String toString() {
        return K9.t.J0(S3.b.O(0, this.f2477c), ", ", com.applovin.impl.N.n(new StringBuilder(), this.f2475a, '('), ")", new Ab.a(this, 5), 24);
    }
}
