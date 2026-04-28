package E3;

import K9.F;
import K9.x;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f2131a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map f2132b;

    static {
        F.x();
        f2132b = x.f4883a;
    }

    public static List a(String position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return (List) f2132b.get(position);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(P9.c r10) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E3.g.b(P9.c):java.lang.Object");
    }
}
