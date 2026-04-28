package ja;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ja.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3729q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ia.f f33498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ia.f f33499b;

    static {
        Ia.f fVarE = Ia.f.e("getFirst");
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        f33498a = fVarE;
        Ia.f fVarE2 = Ia.f.e("getLast");
        Intrinsics.checkNotNullExpressionValue(fVarE2, "identifier(...)");
        f33499b = fVarE2;
    }
}
