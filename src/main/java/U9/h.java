package U9;

import K9.C0527k;
import K9.q;
import W9.l;
import com.unity3d.services.core.network.domain.CleanupDirectory$invoke$$inlined$sortedBy$1;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements lb.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7863a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7865c;

    public h(File start, i direction) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.f7864b = start;
        this.f7865c = direction;
    }

    @Override // lb.i
    public final Iterator iterator() {
        switch (this.f7863a) {
            case 0:
                return new f(this);
            case 1:
                return new lb.h(this);
            case 2:
                C0527k c0527k = (C0527k) this.f7864b;
                Intrinsics.checkNotNullParameter(c0527k, "<this>");
                ArrayList destination = new ArrayList();
                Intrinsics.checkNotNullParameter(c0527k, "<this>");
                Intrinsics.checkNotNullParameter(destination, "destination");
                Iterator it = c0527k.iterator();
                while (it.hasNext()) {
                    destination.add(it.next());
                }
                q.n0(destination, (CleanupDirectory$invoke$$inlined$sortedBy$1) this.f7865c);
                return destination.iterator();
            default:
                return new lb.e(this);
        }
    }

    public h(lb.i sequence, l predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f7864b = sequence;
        this.f7865c = predicate;
    }

    public h(W9.a getInitialValue, l getNextValue) {
        Intrinsics.checkNotNullParameter(getInitialValue, "getInitialValue");
        Intrinsics.checkNotNullParameter(getNextValue, "getNextValue");
        this.f7864b = getInitialValue;
        this.f7865c = getNextValue;
    }

    public h(C0527k c0527k, CleanupDirectory$invoke$$inlined$sortedBy$1 cleanupDirectory$invoke$$inlined$sortedBy$1) {
        this.f7864b = c0527k;
        this.f7865c = cleanupDirectory$invoke$$inlined$sortedBy$1;
    }
}
