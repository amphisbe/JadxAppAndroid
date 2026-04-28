package tb;

import java.util.Arrays;
import java.util.Collection;
import java.util.ServiceConfigurationError;
import kotlinx.coroutines.android.AndroidExceptionPreHandler;
import zb.C4755b;

/* JADX INFO: renamed from: tb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4466d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Collection f37650a;

    static {
        try {
            f37650a = lb.k.Z(lb.k.J(Arrays.asList(new AndroidExceptionPreHandler(), new C4755b()).iterator()));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
