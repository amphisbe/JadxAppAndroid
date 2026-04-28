package Va;

import Da.Q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class B implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f7969a = new B();

    @Override // W9.l
    public final Object invoke(Object obj) {
        Q it = (Q) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.f1678d.size());
    }
}
