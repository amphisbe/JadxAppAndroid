package E3;

import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements InitializationListener {
    @Override // com.vungle.ads.InitializationListener
    public final void onError(VungleError vungleError) {
        Intrinsics.checkNotNullParameter(vungleError, "vungleError");
        y2.g.a(Z1.a.l("onError: ", vungleError.getLocalizedMessage()));
    }

    @Override // com.vungle.ads.InitializationListener
    public final void onSuccess() {
        y2.g.a("Vungle SDK init onSuccess()");
    }
}
