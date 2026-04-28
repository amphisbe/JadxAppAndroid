package qb;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k extends FunctionReferenceImpl implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f36488a = new k(2, l.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        r rVar = (r) obj2;
        r rVar2 = l.f36489a;
        j jVar = rVar.f36512e;
        Intrinsics.checkNotNull(jVar);
        return new r(jLongValue, rVar, jVar, 0);
    }
}
