package ob;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ob.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4166v implements N9.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W9.l f35661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N9.h f35662b;

    public C4166v(N9.h baseKey, W9.l safeCast) {
        Intrinsics.checkNotNullParameter(baseKey, "baseKey");
        Intrinsics.checkNotNullParameter(safeCast, "safeCast");
        this.f35661a = safeCast;
        this.f35662b = baseKey instanceof C4166v ? ((C4166v) baseKey).f35662b : baseKey;
    }
}
