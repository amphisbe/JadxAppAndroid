package J9;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class B implements g, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public W9.a f4454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4455b;

    private final Object writeReplace() {
        return new d(getValue());
    }

    @Override // J9.g
    public final Object getValue() {
        if (this.f4455b == w.f4493a) {
            W9.a aVar = this.f4454a;
            Intrinsics.checkNotNull(aVar);
            this.f4455b = aVar.invoke();
            this.f4454a = null;
        }
        return this.f4455b;
    }

    public final String toString() {
        return this.f4455b != w.f4493a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
