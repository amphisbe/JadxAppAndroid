package W3;

import W9.l;
import com.example.shortsky.common.net.entity.AppParseException;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static l f8091a = new a(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static l f8092b = new a(1);

    public static final int a(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof rc.a) {
            return ((rc.a) th).f37163b;
        }
        if (th instanceof AppParseException) {
            String errorCode = ((AppParseException) th).getErrorCode();
            Intrinsics.checkNotNullExpressionValue(errorCode, "getErrorCode(...)");
            Integer numQ0 = u.q0(errorCode);
            if (numQ0 != null) {
                return numQ0.intValue();
            }
        } else if (th instanceof CancellationException) {
            return -2;
        }
        return -1;
    }

    public static final String b(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return (String) f8092b.invoke(th);
    }
}
