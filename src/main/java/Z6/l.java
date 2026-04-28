package Z6;

import J9.A;
import K9.F;
import W9.p;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import n0.C4005b;
import ob.InterfaceC4131A;
import rb.InterfaceC4368e;
import rb.W;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f8898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f8900c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar, N9.d dVar) {
        super(2, dVar);
        this.f8900c = oVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new l(this.f8900c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        o oVar;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f8899b;
        if (i7 == 0) {
            I4.d.u(obj);
            o oVar2 = this.f8900c;
            InterfaceC4368e data = oVar2.f8913a.getData();
            this.f8898a = oVar2;
            this.f8899b = 1;
            Object objI = W.i(data, this);
            if (objI == aVar) {
                return aVar;
            }
            oVar = oVar2;
            obj = objI;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar = this.f8898a;
            I4.d.u(obj);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(((C4005b) obj).f34857a);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(preferencesMap)");
        o.a(oVar, new C4005b(F.K(mapUnmodifiableMap), true));
        return A.f4453a;
    }
}
