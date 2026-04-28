package Cb;

import Eb.InterfaceC0439k;
import Eb.X;
import K9.A;
import K9.B;
import K9.F;
import K9.q;
import K9.t;
import com.applovin.impl.N;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements g, InterfaceC0439k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U8.b f1078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f1080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f1081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f1082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g[] f1083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List[] f1084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean[] f1085i;
    public final Map j;
    public final g[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final J9.n f1086l;

    public h(String serialName, U8.b kind, int i7, List typeParameters, a builder) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f1077a = serialName;
        this.f1078b = kind;
        this.f1079c = i7;
        this.f1080d = builder.f1059a;
        ArrayList arrayList = builder.f1060b;
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        HashSet hashSet = new HashSet(F.A(q.k0(arrayList, 12)));
        t.a1(arrayList, hashSet);
        this.f1081e = hashSet;
        int i9 = 0;
        Object[] array = arrayList.toArray(new String[0]);
        Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        this.f1082f = (String[]) array;
        this.f1083g = X.c(builder.f1062d);
        Object[] array2 = builder.f1063e.toArray(new List[0]);
        Intrinsics.checkNotNull(array2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        this.f1084h = (List[]) array2;
        ArrayList arrayList2 = builder.f1064f;
        Intrinsics.checkNotNullParameter(arrayList2, "<this>");
        boolean[] zArr = new boolean[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            zArr[i9] = ((Boolean) it.next()).booleanValue();
            i9++;
        }
        this.f1085i = zArr;
        String[] strArr = this.f1082f;
        Intrinsics.checkNotNullParameter(strArr, "<this>");
        j jVar = new j(new C4.i(strArr, 2));
        ArrayList arrayList3 = new ArrayList(q.k0(jVar, 10));
        Iterator it2 = jVar.iterator();
        while (true) {
            B b8 = (B) it2;
            if (!b8.f4857b.hasNext()) {
                this.j = F.H(arrayList3);
                this.k = X.c(typeParameters);
                this.f1086l = C8.a.l(new Ab.f(this, 2));
                return;
            }
            A a3 = (A) b8.next();
            arrayList3.add(new J9.j(a3.f4855b, Integer.valueOf(a3.f4854a)));
        }
    }

    @Override // Eb.InterfaceC0439k
    public final Set a() {
        return this.f1081e;
    }

    @Override // Cb.g
    public final boolean b() {
        return false;
    }

    @Override // Cb.g
    public final int c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num = (Integer) this.j.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // Cb.g
    public final int d() {
        return this.f1079c;
    }

    @Override // Cb.g
    public final String e(int i7) {
        return this.f1082f[i7];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            g gVar = (g) obj;
            if (Intrinsics.areEqual(this.f1077a, gVar.h()) && Arrays.equals(this.k, ((h) obj).k)) {
                int iD = gVar.d();
                int i7 = this.f1079c;
                if (i7 == iD) {
                    for (int i9 = 0; i9 < i7; i9++) {
                        g[] gVarArr = this.f1083g;
                        if (Intrinsics.areEqual(gVarArr[i9].h(), gVar.g(i9).h()) && Intrinsics.areEqual(gVarArr[i9].getKind(), gVar.g(i9).getKind())) {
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
        return this.f1084h[i7];
    }

    @Override // Cb.g
    public final g g(int i7) {
        return this.f1083g[i7];
    }

    @Override // Cb.g
    public final List getAnnotations() {
        return this.f1080d;
    }

    @Override // Cb.g
    public final U8.b getKind() {
        return this.f1078b;
    }

    @Override // Cb.g
    public final String h() {
        return this.f1077a;
    }

    public final int hashCode() {
        return ((Number) this.f1086l.getValue()).intValue();
    }

    @Override // Cb.g
    public final boolean i(int i7) {
        return this.f1085i[i7];
    }

    @Override // Cb.g
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return t.J0(S3.b.O(0, this.f1079c), ", ", N.n(new StringBuilder(), this.f1077a, '('), ")", new Ab.a(this, 2), 24);
    }
}
