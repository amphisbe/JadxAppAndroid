package Y;

import Eb.C0453z;
import J9.A;
import W9.l;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Lambda implements l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f8583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Executor f8584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ T.f f8585g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(CancellationSignal cancellationSignal, Executor executor, T.f fVar) {
        super(1);
        this.f8583e = cancellationSignal;
        this.f8584f = executor;
        this.f8585g = fVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        c cVar = CredentialProviderPlayServicesImpl.Companion;
        C0453z callback = new C0453z(1, this.f8584f, this.f8585g);
        cVar.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!c.a(this.f8583e)) {
            callback.invoke();
        }
        return A.f4453a;
    }
}
