package Fa;

import Da.P;
import Da.Q;
import Da.X;
import K9.p;
import K9.q;
import K9.w;
import K9.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements i1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3075b;

    public /* synthetic */ g(int i7, List list, boolean z3) {
        this.f3074a = i7;
        this.f3075b = list;
    }

    public Q a(int i7) {
        return (Q) this.f3075b.get(i7);
    }

    @Override // i1.b
    public List getCues(long j) {
        switch (this.f3074a) {
        }
        return this.f3075b;
    }

    @Override // i1.b
    public long getEventTime(int i7) {
        switch (this.f3074a) {
        }
        return 0L;
    }

    @Override // i1.b
    public int getEventTimeCount() {
        switch (this.f3074a) {
        }
        return 1;
    }

    @Override // i1.b
    public int getNextEventTimeIndex(long j) {
        switch (this.f3074a) {
        }
        return -1;
    }

    public g(List allDependencies, int i7) {
        this.f3074a = i7;
        switch (i7) {
            case 4:
                y allExpectedByDependencies = y.f4884a;
                w directExpectedByDependencies = w.f4882a;
                Intrinsics.checkNotNullParameter(allDependencies, "allDependencies");
                Intrinsics.checkNotNullParameter(allExpectedByDependencies, "modulesWhoseInternalsAreVisible");
                Intrinsics.checkNotNullParameter(directExpectedByDependencies, "directExpectedByDependencies");
                Intrinsics.checkNotNullParameter(allExpectedByDependencies, "allExpectedByDependencies");
                this.f3075b = allDependencies;
                break;
            default:
                Intrinsics.checkNotNullParameter(allDependencies, "translators");
                this.f3075b = allDependencies;
                break;
        }
    }

    public g(X typeTable) {
        this.f3074a = 0;
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List list = typeTable.f1739c;
        if ((typeTable.f1738b & 1) == 1) {
            int i7 = typeTable.f1740d;
            Intrinsics.checkNotNullExpressionValue(list, "getTypeList(...)");
            List list2 = list;
            ArrayList arrayList = new ArrayList(q.k0(list2, 10));
            int i9 = 0;
            for (Object obj : list2) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    p.j0();
                    throw null;
                }
                Q qE = (Q) obj;
                if (i9 >= i7) {
                    qE.getClass();
                    P p7 = Q.p(qE);
                    p7.f1661d |= 2;
                    p7.f1663f = true;
                    qE = p7.e();
                    if (!qE.isInitialized()) {
                        throw new A0.f();
                    }
                }
                arrayList.add(qE);
                i9 = i10;
            }
            list = arrayList;
        }
        Intrinsics.checkNotNullExpressionValue(list, "run(...)");
        this.f3075b = list;
    }
}
