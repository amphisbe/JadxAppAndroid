package a0;

import T.f;
import T.m;
import T.n;
import android.content.Context;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import b0.AbstractC0825a;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import com.ss.texturerender.TextureRenderKeys;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import org.json.JSONObject;

/* JADX INFO: renamed from: a0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0692e extends Z.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f9050l = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f9051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f9052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Executor f9053i;
    public CancellationSignal j;
    public final ResultReceiverC0691d k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0692e(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9051g = context;
        this.k = new ResultReceiverC0691d(this, new Handler(Looper.getMainLooper()), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final m e(SignInCredential cred) throws U.a {
        I2.b nVar;
        String authenticationResponseJson;
        Intrinsics.checkNotNullParameter(cred, "response");
        if (cred.getPassword() != null) {
            String id = cred.getId();
            Intrinsics.checkNotNullExpressionValue(id, "response.id");
            String password = cred.getPassword();
            Intrinsics.checkNotNull(password);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(password, "password");
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", id);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", password);
            nVar = new n(password, bundle, 0);
        } else {
            if (cred.getGoogleIdToken() != null) {
                String id2 = cred.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "response.id");
                Intrinsics.checkNotNullParameter(id2, "id");
                String idToken = cred.getGoogleIdToken();
                Intrinsics.checkNotNull(idToken);
                Intrinsics.checkNotNullParameter(idToken, "idToken");
                nVar = new B5.c(id2, idToken, cred.getDisplayName() != null ? cred.getDisplayName() : null, cred.getFamilyName() != null ? cred.getFamilyName() : null, cred.getGivenName() != null ? cred.getGivenName() : null, cred.getProfilePictureUri() != null ? cred.getProfilePictureUri() : null, cred.getPhoneNumber() != null ? cred.getPhoneNumber() : null);
            } else if (cred.getPublicKeyCredential() != null) {
                LinkedHashMap linkedHashMap = AbstractC0825a.f10443a;
                Intrinsics.checkNotNullParameter(cred, "cred");
                JSONObject jSONObject = new JSONObject();
                PublicKeyCredential publicKeyCredential = cred.getPublicKeyCredential();
                Object response = publicKeyCredential != null ? publicKeyCredential.getResponse() : null;
                Intrinsics.checkNotNull(response);
                if (response instanceof AuthenticatorErrorResponse) {
                    AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) response;
                    ErrorCode code = authenticatorErrorResponse.getErrorCode();
                    Intrinsics.checkNotNullExpressionValue(code, "authenticatorResponse.errorCode");
                    String errorMessage = authenticatorErrorResponse.getErrorMessage();
                    Intrinsics.checkNotNullParameter(code, "code");
                    V.a aVar = (V.a) AbstractC0825a.f10443a.get(code);
                    if (aVar == null) {
                        throw new U.a(new V.a(26), Z1.a.l("unknown fido gms exception - ", errorMessage));
                    }
                    if (code == ErrorCode.NOT_ALLOWED_ERR && errorMessage != null && u.F(errorMessage, "Unable to get sync account", false)) {
                        throw new U.a("Passkey retrieval was cancelled by the user.", 0);
                    }
                    throw new U.a(aVar, errorMessage);
                }
                if (response instanceof AuthenticatorAssertionResponse) {
                    try {
                        authenticationResponseJson = publicKeyCredential.toJson();
                        Intrinsics.checkNotNullExpressionValue(authenticationResponseJson, "publicKeyCred.toJson()");
                    } catch (Throwable th) {
                        throw new U.a(Z1.a.n(new StringBuilder("The PublicKeyCredential response json had an unexpected exception when parsing: "), th), 4);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(response.getClass().getName()));
                    authenticationResponseJson = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(authenticationResponseJson, "json.toString()");
                }
                Intrinsics.checkNotNullParameter(authenticationResponseJson, "authenticationResponseJson");
                Intrinsics.checkNotNullParameter(authenticationResponseJson, "authenticationResponseJson");
                Bundle bundle2 = new Bundle();
                bundle2.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", authenticationResponseJson);
                nVar = new n(authenticationResponseJson, bundle2, 1);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                nVar = null;
            }
        }
        if (nVar != null) {
            return new m(nVar);
        }
        throw new U.a("When attempting to convert get response, null credential found", 4);
    }

    public final f f() {
        f fVar = this.f9052h;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException(TextureRenderKeys.KEY_IS_CALLBACK);
        return null;
    }

    public final Executor g() {
        Executor executor = this.f9053i;
        if (executor != null) {
            return executor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("executor");
        return null;
    }
}
