package xa;

import K9.F;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pa.C4226b;
import wa.C4568a;

/* JADX INFO: renamed from: xa.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4625o implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4626p f38847b;

    public /* synthetic */ C4625o(C4626p c4626p, int i7) {
        this.f38846a = i7;
        this.f38847b = c4626p;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f38846a) {
            case 0:
                C4626p this$0 = this.f38847b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                C4568a c4568a = (C4568a) this$0.f38850h.f190b;
                String packageFqName = this$0.f35045e.b();
                Intrinsics.checkNotNullExpressionValue(packageFqName, "asString(...)");
                c4568a.f38609l.getClass();
                Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
                return F.H(new ArrayList());
            case 1:
                C4626p this$02 = this.f38847b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.f38849g.getClass();
                return new ArrayList(K9.q.k0(K9.w.f4882a, 10));
            default:
                C4626p this$03 = this.f38847b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                HashMap map = new HashMap();
                for (Map.Entry entry : ((Map) U8.b.v(this$03.f38851i, C4626p.f38848m[0])).entrySet()) {
                    String str = (String) entry.getKey();
                    C4226b c4226b = (C4226b) entry.getValue();
                    Qa.b bVarC = Qa.b.c(str);
                    Intrinsics.checkNotNullExpressionValue(bVarC, "byInternalName(...)");
                    Ca.b bVar = c4226b.f36092b;
                    Ca.a aVar = (Ca.a) bVar.f1041d;
                    int iOrdinal = aVar.ordinal();
                    if (iOrdinal == 2) {
                        map.put(bVarC, bVarC);
                    } else if (iOrdinal == 5) {
                        String str2 = aVar == Ca.a.f1036i ? (String) bVar.f1039b : null;
                        if (str2 != null) {
                            map.put(bVarC, Qa.b.c(str2));
                        }
                    }
                }
                return map;
        }
    }
}
