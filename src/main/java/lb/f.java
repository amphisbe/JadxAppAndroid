package lb;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f34237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W9.l f34239c;

    public f(i sequence, boolean z3, W9.l predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f34237a = sequence;
        this.f34238b = z3;
        this.f34239c = predicate;
    }

    @Override // lb.i
    public final Iterator iterator() {
        return new e(this);
    }
}
