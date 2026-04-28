package k0;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import tb.C4465c;

/* JADX INFO: renamed from: k0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3744j {
    public static K a(InterfaceC3747m serializer, List migrations, C4465c scope, W9.a produceFile, int i7) {
        if ((i7 & 4) != 0) {
            migrations = K9.w.f4882a;
        }
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        Rb.c cVar = new Rb.c(28);
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        return new K(produceFile, serializer, Yb.l.X(new C3739e(migrations, null)), cVar, scope);
    }
}
