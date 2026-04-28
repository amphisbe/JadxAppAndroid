package E1;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f2076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f2077e;

    public c(String referenceTable, String onDelete, String onUpdate, List columnNames, List referenceColumnNames) {
        Intrinsics.checkNotNullParameter(referenceTable, "referenceTable");
        Intrinsics.checkNotNullParameter(onDelete, "onDelete");
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        Intrinsics.checkNotNullParameter(columnNames, "columnNames");
        Intrinsics.checkNotNullParameter(referenceColumnNames, "referenceColumnNames");
        this.f2073a = referenceTable;
        this.f2074b = onDelete;
        this.f2075c = onUpdate;
        this.f2076d = columnNames;
        this.f2077e = referenceColumnNames;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.areEqual(this.f2073a, cVar.f2073a) && Intrinsics.areEqual(this.f2074b, cVar.f2074b) && Intrinsics.areEqual(this.f2075c, cVar.f2075c) && Intrinsics.areEqual(this.f2076d, cVar.f2076d)) {
            return Intrinsics.areEqual(this.f2077e, cVar.f2077e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2077e.hashCode() + AbstractC4549a.d(this.f2076d, AbstractC3879d.f(AbstractC3879d.f(this.f2073a.hashCode() * 31, 31, this.f2074b), 31, this.f2075c), 31);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.f2073a + "', onDelete='" + this.f2074b + " +', onUpdate='" + this.f2075c + "', columnNames=" + this.f2076d + ", referenceColumnNames=" + this.f2077e + '}';
    }
}
