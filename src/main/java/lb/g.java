package lb;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f34240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W9.l f34241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W9.l f34242c;

    public g(i sequence, W9.l transformer, W9.l iterator) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.f34240a = sequence;
        this.f34241b = transformer;
        this.f34242c = iterator;
    }

    @Override // lb.i
    public final Iterator iterator() {
        return new e(this);
    }
}
