package C1;

import a5.AbstractC0702b;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f777d;

    public n(m observer, int[] tableIds, String[] tableNames) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.f774a = observer;
        this.f775b = tableIds;
        this.f776c = tableNames;
        this.f777d = tableNames.length == 0 ? K9.y.f4884a : AbstractC0702b.A(tableNames[0]);
        if (tableIds.length != tableNames.length) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final void a(Set invalidatedTablesIds) {
        Intrinsics.checkNotNullParameter(invalidatedTablesIds, "invalidatedTablesIds");
        int[] iArr = this.f775b;
        int length = iArr.length;
        Set setF = K9.y.f4884a;
        if (length != 0) {
            int i7 = 0;
            if (length != 1) {
                L9.l lVar = new L9.l();
                int length2 = iArr.length;
                int i9 = 0;
                while (i7 < length2) {
                    int i10 = i9 + 1;
                    if (invalidatedTablesIds.contains(Integer.valueOf(iArr[i7]))) {
                        lVar.add(this.f776c[i9]);
                    }
                    i7++;
                    i9 = i10;
                }
                setF = AbstractC0702b.f(lVar);
            } else if (invalidatedTablesIds.contains(Integer.valueOf(iArr[0]))) {
                setF = this.f777d;
            }
        }
        if (setF.isEmpty()) {
            return;
        }
        this.f774a.a(setF);
    }
}
