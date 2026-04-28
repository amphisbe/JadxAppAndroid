package J9;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements g, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public W9.a f4478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f4479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4480c;

    public n(W9.a initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f4478a = initializer;
        this.f4479b = w.f4493a;
        this.f4480c = this;
    }

    private final Object writeReplace() {
        return new d(getValue());
    }

    @Override // J9.g
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.f4479b;
        w wVar = w.f4493a;
        if (obj != wVar) {
            return obj;
        }
        synchronized (this.f4480c) {
            objInvoke = this.f4479b;
            if (objInvoke == wVar) {
                W9.a aVar = this.f4478a;
                Intrinsics.checkNotNull(aVar);
                objInvoke = aVar.invoke();
                this.f4479b = objInvoke;
                this.f4478a = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return this.f4479b != w.f4493a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
