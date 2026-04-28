package tb;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: tb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4464b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37647a = AtomicReferenceFieldUpdater.newUpdater(AbstractC4464b.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37648b = AtomicReferenceFieldUpdater.newUpdater(AbstractC4464b.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC4464b(y yVar) {
        this._prev$volatile = yVar;
    }

    public final void b() {
        f37648b.set(this, null);
    }

    public final AbstractC4464b c() {
        Object obj = f37647a.get(this);
        if (obj == AbstractC4463a.f37646a) {
            return null;
        }
        return (AbstractC4464b) obj;
    }

    public abstract boolean d();

    public final void e() {
        AbstractC4464b abstractC4464bC;
        if (c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f37648b;
            AbstractC4464b abstractC4464b = (AbstractC4464b) atomicReferenceFieldUpdater.get(this);
            while (abstractC4464b != null && abstractC4464b.d()) {
                abstractC4464b = (AbstractC4464b) atomicReferenceFieldUpdater.get(abstractC4464b);
            }
            AbstractC4464b abstractC4464bC2 = c();
            Intrinsics.checkNotNull(abstractC4464bC2);
            while (abstractC4464bC2.d() && (abstractC4464bC = abstractC4464bC2.c()) != null) {
                abstractC4464bC2 = abstractC4464bC;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(abstractC4464bC2);
                AbstractC4464b abstractC4464b2 = ((AbstractC4464b) obj) == null ? null : abstractC4464b;
                while (!atomicReferenceFieldUpdater.compareAndSet(abstractC4464bC2, obj, abstractC4464b2)) {
                    if (atomicReferenceFieldUpdater.get(abstractC4464bC2) != obj) {
                        break;
                    }
                }
            }
            if (abstractC4464b != null) {
                f37647a.set(abstractC4464b, abstractC4464bC2);
            }
            if (!abstractC4464bC2.d() || abstractC4464bC2.c() == null) {
                if (abstractC4464b == null || !abstractC4464b.d()) {
                    return;
                }
            }
        }
    }
}
