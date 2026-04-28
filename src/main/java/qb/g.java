package qb;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g extends FunctionReferenceImpl implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f36471a = new g(3, j.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        j jVar = (j) obj;
        AtomicLongFieldUpdater atomicLongFieldUpdater = j.f36478d;
        jVar.getClass();
        if (obj3 == l.f36498l) {
            obj3 = new o(jVar.q());
        }
        return new q(obj3);
    }
}
