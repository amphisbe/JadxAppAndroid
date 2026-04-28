package c0;

import T.f;
import T.l;
import T.m;
import a0.ResultReceiverC0691d;
import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.ss.texturerender.TextureRenderKeys;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1023e extends Z.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f11928l = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f11929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f11930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Executor f11931i;
    public CancellationSignal j;
    public final ResultReceiverC0691d k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1023e(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11929g = context;
        this.k = new ResultReceiverC0691d(this, new Handler(Looper.getMainLooper()), 1);
    }

    public static GetSignInIntentRequest e(l request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.f7407a.size() != 1) {
            throw new U.c("GetSignInWithGoogleOption cannot be combined with other options.");
        }
        Object obj = request.f7407a.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption");
        GetSignInIntentRequest getSignInIntentRequestBuild = GetSignInIntentRequest.builder().setServerClientId(((B5.a) obj).f531d).filterByHostedDomain(null).setNonce(null).build();
        Intrinsics.checkNotNullExpressionValue(getSignInIntentRequestBuild, "builder()\n            .s…nce)\n            .build()");
        return getSignInIntentRequestBuild;
    }

    public final m f(SignInCredential response) throws U.a {
        Intrinsics.checkNotNullParameter(response, "response");
        B5.c cVar = null;
        if (response.getGoogleIdToken() != null) {
            Intrinsics.checkNotNullParameter(response, "response");
            String id = response.getId();
            Intrinsics.checkNotNullExpressionValue(id, "response.id");
            Intrinsics.checkNotNullParameter(id, "id");
            try {
                String idToken = response.getGoogleIdToken();
                Intrinsics.checkNotNull(idToken);
                Intrinsics.checkNotNullParameter(idToken, "idToken");
                String displayName = response.getDisplayName() != null ? response.getDisplayName() : null;
                String givenName = response.getGivenName() != null ? response.getGivenName() : null;
                cVar = new B5.c(id, idToken, displayName, response.getFamilyName() != null ? response.getFamilyName() : null, givenName, response.getProfilePictureUri() != null ? response.getProfilePictureUri() : null, response.getPhoneNumber() != null ? response.getPhoneNumber() : null);
            } catch (Exception unused) {
                throw new U.a("When attempting to convert get response, null Google ID Token found", 4);
            }
        } else {
            Log.w("GetSignInIntent", "Credential returned but no google Id found");
        }
        if (cVar != null) {
            return new m(cVar);
        }
        throw new U.a("When attempting to convert get response, null credential found", 4);
    }

    public final f g() {
        f fVar = this.f11930h;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException(TextureRenderKeys.KEY_IS_CALLBACK);
        return null;
    }

    public final Executor h() {
        Executor executor = this.f11931i;
        if (executor != null) {
            return executor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("executor");
        return null;
    }
}
