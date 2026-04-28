package N9;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements d, P9.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f5972b = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "result");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5973a;
    private volatile Object result;

    public k(d delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        O9.a aVar = O9.a.f6162b;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f5973a = delegate;
        this.result = aVar;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        O9.a aVar = O9.a.f6162b;
        if (obj == aVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5972b;
            O9.a aVar2 = O9.a.f6161a;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, aVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    obj = this.result;
                }
            }
            return O9.a.f6161a;
        }
        if (obj == O9.a.f6163c) {
            return O9.a.f6161a;
        }
        if (obj instanceof J9.k) {
            throw ((J9.k) obj).f4473a;
        }
        return obj;
    }

    @Override // P9.d
    public final P9.d getCallerFrame() {
        d dVar = this.f5973a;
        if (dVar instanceof P9.d) {
            return (P9.d) dVar;
        }
        return null;
    }

    @Override // N9.d
    public final i getContext() {
        return this.f5973a.getContext();
    }

    @Override // N9.d
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            O9.a aVar = O9.a.f6162b;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5972b;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != aVar) {
                        break;
                    }
                }
                return;
            }
            O9.a aVar2 = O9.a.f6161a;
            if (obj2 != aVar2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f5972b;
            O9.a aVar3 = O9.a.f6163c;
            while (!atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                if (atomicReferenceFieldUpdater2.get(this) != aVar2) {
                    break;
                }
            }
            this.f5973a.resumeWith(obj);
            return;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f5973a;
    }
}
