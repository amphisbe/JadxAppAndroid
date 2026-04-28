package k0;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ob.C4162q;
import ob.C4164t;

/* JADX INFO: loaded from: classes.dex */
public final class t extends Lambda implements W9.p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f33644e = new t(2);

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        r msg = (r) obj;
        Throwable cancellationException = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg instanceof q) {
            C4162q c4162q = ((q) msg).f33640b;
            if (cancellationException == null) {
                cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            c4162q.M(new C4164t(false, cancellationException));
        }
        return J9.A.f4453a;
    }
}
