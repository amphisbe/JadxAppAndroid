package E1;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f2084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f2085d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    public e(String name, List columns, List orders, boolean z3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(orders, "orders");
        this.f2082a = name;
        this.f2083b = z3;
        this.f2084c = columns;
        this.f2085d = orders;
        List arrayList = orders;
        if (arrayList.isEmpty()) {
            int size = columns.size();
            arrayList = new ArrayList(size);
            for (int i7 = 0; i7 < size; i7++) {
                arrayList.add("ASC");
            }
        }
        this.f2085d = (List) arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f2083b != eVar.f2083b || !Intrinsics.areEqual(this.f2084c, eVar.f2084c) || !Intrinsics.areEqual(this.f2085d, eVar.f2085d)) {
            return false;
        }
        String str = this.f2082a;
        boolean zG0 = u.g0(str, "index_", false);
        String str2 = eVar.f2082a;
        return zG0 ? u.g0(str2, "index_", false) : Intrinsics.areEqual(str, str2);
    }

    public final int hashCode() {
        String str = this.f2082a;
        return this.f2085d.hashCode() + AbstractC4549a.d(this.f2084c, (((u.g0(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f2083b ? 1 : 0)) * 31, 31);
    }

    public final String toString() {
        return "Index{name='" + this.f2082a + "', unique=" + this.f2083b + ", columns=" + this.f2084c + ", orders=" + this.f2085d + "'}";
    }

    public e(String name, List columns) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columns, "columns");
        int size = columns.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.add("ASC");
        }
        this(name, columns, arrayList, false);
    }
}
