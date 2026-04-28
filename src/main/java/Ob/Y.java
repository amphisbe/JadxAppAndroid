package ob;

import java.io.Closeable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Y extends AbstractC4167w implements Closeable, AutoCloseable {
    static {
        C4166v baseKey = AbstractC4167w.Key;
        X safeCast = new X(0);
        Intrinsics.checkNotNullParameter(baseKey, "baseKey");
        Intrinsics.checkNotNullParameter(safeCast, "safeCast");
        if (baseKey != null) {
            N9.h hVar = baseKey.f35662b;
        }
    }

    public abstract Executor l();
}
