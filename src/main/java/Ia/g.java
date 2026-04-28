package Ia;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mb.j f4117a = new mb.j("[^\\p{L}\\p{Digit}]");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f4118b = "$context_receiver";

    public static final f a(int i7) {
        f fVarE = f.e(f4118b + '_' + i7);
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        return fVarE;
    }
}
