package ec;

import dc.A;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Lambda implements W9.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f31654e = new g(1);

    @Override // W9.l
    public final Object invoke(Object obj) {
        i entry = (i) obj;
        Intrinsics.checkNotNullParameter(entry, "entry");
        A a3 = h.f31655e;
        return Boolean.valueOf(Rb.c.p(entry.f31659a));
    }
}
