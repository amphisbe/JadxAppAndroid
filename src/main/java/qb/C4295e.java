package qb;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import tb.AbstractC4469g;

/* JADX INFO: renamed from: qb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4295e extends FunctionReferenceImpl implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36469a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4295e(j jVar, int i7) {
        super(3, jVar, j.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        this.f36469a = i7;
        switch (i7) {
            case 1:
                super(3, jVar, j.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
                break;
            default:
                break;
        }
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f36469a) {
            case 0:
                W9.l lVar = ((j) this.receiver).f36486b;
                Intrinsics.checkNotNull(lVar);
                AbstractC4469g.a(lVar, obj2, (N9.i) obj3);
                break;
            default:
                Object obj4 = ((q) obj2).f36511a;
                N9.i iVar = (N9.i) obj3;
                W9.l lVar2 = ((j) this.receiver).f36486b;
                Intrinsics.checkNotNull(lVar2);
                if (obj4 instanceof p) {
                    obj4 = null;
                }
                Intrinsics.checkNotNull(obj4);
                AbstractC4469g.a(lVar2, obj4, iVar);
                break;
        }
        return J9.A.f4453a;
    }
}
