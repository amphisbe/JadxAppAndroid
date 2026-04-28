package lb;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f34264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W9.l f34265b;

    public q(i sequence, W9.l transformer) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.f34264a = sequence;
        this.f34265b = transformer;
    }

    @Override // lb.i
    public final Iterator iterator() {
        return new p(this);
    }
}
