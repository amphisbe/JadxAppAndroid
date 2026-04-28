package ta;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f37583a = new n();

    public static final C4450D a(String str, String str2, String str3, String str4) {
        ArrayList arrayList = H.f37535a;
        Ia.f fVarE = Ia.f.e(str2);
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        return new C4450D(str, fVarE, str3, str4);
    }
}
