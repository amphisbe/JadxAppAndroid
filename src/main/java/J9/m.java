package J9;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements g, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4475c = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "b");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile W9.a f4476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f4477b;

    private final Object writeReplace() {
        return new d(getValue());
    }

    @Override // J9.g
    public final Object getValue() {
        Object obj = this.f4477b;
        w wVar = w.f4493a;
        if (obj != wVar) {
            return obj;
        }
        W9.a aVar = this.f4476a;
        if (aVar != null) {
            Object objInvoke = aVar.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4475c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, wVar, objInvoke)) {
                if (atomicReferenceFieldUpdater.get(this) != wVar) {
                }
            }
            this.f4476a = null;
            return objInvoke;
        }
        return this.f4477b;
    }

    public final String toString() {
        return this.f4477b != w.f4493a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
