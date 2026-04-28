package ob;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class I0 implements N9.g, N9.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I0 f35581a = new I0();

    @Override // N9.i
    public final Object fold(Object obj, W9.p operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // N9.i
    public final N9.g get(N9.h hVar) {
        return com.facebook.appevents.i.i(this, hVar);
    }

    @Override // N9.g
    public final N9.h getKey() {
        return this;
    }

    @Override // N9.i
    public final N9.i minusKey(N9.h hVar) {
        return com.facebook.appevents.i.n(this, hVar);
    }

    @Override // N9.i
    public final N9.i plus(N9.i iVar) {
        return com.facebook.appevents.i.s(this, iVar);
    }
}
