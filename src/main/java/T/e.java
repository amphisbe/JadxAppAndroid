package T;

import E4.C0414l;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.CancellationSignal;
import kotlin.jvm.internal.Intrinsics;
import ob.C4155k;

/* JADX INFO: loaded from: classes.dex */
public interface e {
    static Object a(Context context, l request, C0414l frame) throws PackageManager.NameNotFoundException {
        g gVarB;
        g gVar;
        C4155k c4155k = new C4155k(1, fc.a.t(frame));
        c4155k.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        c4155k.u(new Ab.a(cancellationSignal, 10));
        d callback = new d(c4155k);
        c executor = new c(0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        H2.k kVar = new H2.k(context);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 34) {
            j jVar = new j(context);
            jVar = jVar.isAvailableOnDevice() ? jVar : null;
            if (jVar == null) {
                gVarB = kVar.b();
                gVar = gVarB;
            }
            gVar = jVar;
        } else {
            if (i7 <= 33) {
                gVarB = kVar.b();
                gVar = gVarB;
            }
            gVar = jVar;
        }
        if (gVar == null) {
            callback.a(new U.a("androidx.credentials.TYPE_GET_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", (CharSequence) "getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            gVar.onGetCredential(context, request, cancellationSignal, executor, callback);
        }
        Object objR = c4155k.r();
        if (objR == O9.a.f6161a) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }
}
