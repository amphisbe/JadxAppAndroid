package N9;

import W9.p;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements g {
    private final h key;

    public a(h key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
    }

    @Override // N9.i
    public <R> R fold(R r7, p operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return (R) operation.invoke(r7, this);
    }

    @Override // N9.i
    public <E extends g> E get(h hVar) {
        return (E) com.facebook.appevents.i.i(this, hVar);
    }

    @Override // N9.g
    public h getKey() {
        return this.key;
    }

    @Override // N9.i
    public i minusKey(h hVar) {
        return com.facebook.appevents.i.n(this, hVar);
    }

    @Override // N9.i
    public i plus(i iVar) {
        return com.facebook.appevents.i.s(this, iVar);
    }
}
