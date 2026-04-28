package W3;

import J9.A;
import W9.l;
import com.hjq.toast.Toaster;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f8090a = new c();

    @Override // W9.l
    public final Object invoke(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Toaster.show((CharSequence) d.b(it));
        return A.f4453a;
    }
}
