package lb;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: lb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3868a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f34227a;

    public C3868a(i sequence) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f34227a = new AtomicReference(sequence);
    }

    @Override // lb.i
    public final Iterator iterator() {
        i iVar = (i) this.f34227a.getAndSet(null);
        if (iVar != null) {
            return iVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
