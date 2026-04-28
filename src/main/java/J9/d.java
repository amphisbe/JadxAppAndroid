package J9;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements g, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4461a;

    public d(Object obj) {
        this.f4461a = obj;
    }

    @Override // J9.g
    public final Object getValue() {
        return this.f4461a;
    }

    public final String toString() {
        return String.valueOf(this.f4461a);
    }
}
