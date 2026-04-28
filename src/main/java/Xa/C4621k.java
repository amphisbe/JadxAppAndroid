package xa;

import K9.AbstractC0528l;
import K9.F;
import K9.K;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import qa.C4284b;

/* JADX INFO: renamed from: xa.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4621k implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4624n f38828b;

    public /* synthetic */ C4621k(C4624n c4624n, int i7) {
        this.f38827a = i7;
        this.f38828b = c4624n;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f38827a) {
            case 0:
                C4624n this$0 = this.f38828b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Class<?>[] declaredClasses = this$0.f38839o.f36427a.getDeclaredClasses();
                Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
                return K9.t.g1(lb.k.Z(lb.k.W(lb.k.O(AbstractC0528l.n0(declaredClasses), C4284b.f36408d), C4284b.f36409e)));
            case 1:
                C4624n this$02 = this.f38828b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Collection collectionB = this$02.f38839o.b();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionB) {
                    if (((qa.t) obj).f36433a.isEnumConstant()) {
                        arrayList.add(obj);
                    }
                }
                int iA = F.A(K9.q.k0(arrayList, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (Object obj2 : arrayList) {
                    linkedHashMap.put(((qa.t) obj2).c(), obj2);
                }
                return linkedHashMap;
            default:
                C4624n this$03 = this.f38828b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                return K.E(this$03.a(), this$03.f());
        }
    }
}
