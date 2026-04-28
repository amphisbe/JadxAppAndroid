package T;

import android.content.Context;
import android.credentials.CredentialManager;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialRequest;
import android.credentials.GetCredentialResponse;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.OutcomeReceiver;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CredentialManager f7406a;

    public j(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7406a = A1.d.k(context.getSystemService("credential"));
    }

    @Override // T.g
    public final boolean isAvailableOnDevice() {
        return Build.VERSION.SDK_INT >= 34 && this.f7406a != null;
    }

    @Override // T.g
    public final void onGetCredential(Context context, l request, CancellationSignal cancellationSignal, Executor executor, f callback) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        d dVar = (d) callback;
        Ab.f fVar = new Ab.f(dVar, 6);
        CredentialManager credentialManager = this.f7406a;
        if (credentialManager == null) {
            fVar.invoke();
            return;
        }
        i iVar = new i(dVar, this);
        Intrinsics.checkNotNull(credentialManager);
        A1.d.y();
        Intrinsics.checkNotNullParameter(request, "request");
        Bundle bundle = new Bundle();
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builderP = A1.d.p(bundle);
        for (B5.a aVar : request.f7407a) {
            A1.d.D();
            aVar.getClass();
            builderP.addCredentialOption(A1.d.n(aVar.f528a, aVar.f529b).setIsSystemProviderRequired(true).setAllowedProviders(aVar.f530c).build());
        }
        GetCredentialRequest getCredentialRequestBuild = builderP.build();
        Intrinsics.checkNotNullExpressionValue(getCredentialRequestBuild, "builder.build()");
        credentialManager.getCredential(context, getCredentialRequestBuild, cancellationSignal, (c) executor, (OutcomeReceiver<GetCredentialResponse, GetCredentialException>) iVar);
    }
}
