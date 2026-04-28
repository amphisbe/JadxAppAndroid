package androidx.credentials.playservices;

import F0.r;
import Y.f;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.fido.Fido;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/credentials/playservices/HiddenActivity;", "Landroid/app/Activity;", "<init>", "()V", "credentials-play-services-auth_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class HiddenActivity extends Activity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f9721c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ResultReceiver f9722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9723b;

    public final void a(ResultReceiver resultReceiver, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", true);
        bundle.putString("EXCEPTION_TYPE", str);
        bundle.putString("EXCEPTION_MESSAGE", str2);
        resultReceiver.send(Integer.MAX_VALUE, bundle);
        finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i7, int i9, Intent intent) {
        super.onActivityResult(i7, i9, intent);
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", false);
        bundle.putInt("ACTIVITY_REQUEST_CODE", i7);
        bundle.putParcelable("RESULT_DATA", intent);
        ResultReceiver resultReceiver = this.f9722a;
        if (resultReceiver != null) {
            resultReceiver.send(i9, bundle);
        }
        this.f9723b = false;
        finish();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        String stringExtra = getIntent().getStringExtra("TYPE");
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("RESULT_RECEIVER");
        this.f9722a = resultReceiver;
        if (resultReceiver == null) {
            finish();
        }
        if (bundle != null) {
            this.f9723b = bundle.getBoolean("androidx.credentials.playservices.AWAITING_RESULT", false);
        }
        if (this.f9723b) {
            return;
        }
        if (stringExtra != null) {
            Task<BeginSignInResult> taskAddOnFailureListener = null;
            switch (stringExtra.hashCode()) {
                case -441061071:
                    if (stringExtra.equals("BEGIN_SIGN_IN")) {
                        BeginSignInRequest beginSignInRequest = (BeginSignInRequest) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (beginSignInRequest != null) {
                            final int i7 = 3;
                            taskAddOnFailureListener = Identity.getSignInClient((Activity) this).beginSignIn(beginSignInRequest).addOnSuccessListener(new r(new f(this, intExtra, 0), 17)).addOnFailureListener(new OnFailureListener(this) { // from class: Y.e

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final /* synthetic */ HiddenActivity f8587b;

                                {
                                    this.f8587b = this;
                                }

                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception e2) {
                                    String str = "CREATE_UNKNOWN";
                                    String str2 = "GET_NO_CREDENTIALS";
                                    HiddenActivity this$0 = this.f8587b;
                                    switch (i7) {
                                        case 0:
                                            int i9 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver2 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver2);
                                            this$0.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + e2.getMessage());
                                            break;
                                        case 1:
                                            int i10 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver3 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver3);
                                            this$0.a(resultReceiver3, str, "During save password, found password failure response from one tap " + e2.getMessage());
                                            break;
                                        case 2:
                                            int i11 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver4 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver4);
                                            this$0.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + e2.getMessage());
                                            break;
                                        default:
                                            int i12 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver5 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver5);
                                            this$0.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + e2.getMessage());
                                            break;
                                    }
                                }
                            });
                        }
                        if (taskAddOnFailureListener == null) {
                            Log.i("HiddenActivity", "During begin sign in, params is null, nothing to launch for begin sign in");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 15545322:
                    if (stringExtra.equals("CREATE_PUBLIC_KEY_CREDENTIAL")) {
                        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra2 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (publicKeyCredentialCreationOptions != null) {
                            final int i9 = 0;
                            taskAddOnFailureListener = Fido.getFido2ApiClient((Activity) this).getRegisterPendingIntent(publicKeyCredentialCreationOptions).addOnSuccessListener(new r(new f(this, intExtra2, 2), 14)).addOnFailureListener(new OnFailureListener(this) { // from class: Y.e

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final /* synthetic */ HiddenActivity f8587b;

                                {
                                    this.f8587b = this;
                                }

                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception e2) {
                                    String str = "CREATE_UNKNOWN";
                                    String str2 = "GET_NO_CREDENTIALS";
                                    HiddenActivity this$0 = this.f8587b;
                                    switch (i9) {
                                        case 0:
                                            int i92 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver2 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver2);
                                            this$0.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + e2.getMessage());
                                            break;
                                        case 1:
                                            int i10 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver3 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver3);
                                            this$0.a(resultReceiver3, str, "During save password, found password failure response from one tap " + e2.getMessage());
                                            break;
                                        case 2:
                                            int i11 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver4 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver4);
                                            this$0.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + e2.getMessage());
                                            break;
                                        default:
                                            int i12 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver5 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver5);
                                            this$0.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + e2.getMessage());
                                            break;
                                    }
                                }
                            });
                        }
                        if (taskAddOnFailureListener == null) {
                            Log.w("HiddenActivity", "During create public key credential, request is null, so nothing to launch for public key credentials");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1246634622:
                    if (stringExtra.equals("CREATE_PASSWORD")) {
                        SavePasswordRequest savePasswordRequest = (SavePasswordRequest) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra3 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (savePasswordRequest != null) {
                            final int i10 = 1;
                            taskAddOnFailureListener = Identity.getCredentialSavingClient((Activity) this).savePassword(savePasswordRequest).addOnSuccessListener(new r(new f(this, intExtra3, 1), 15)).addOnFailureListener(new OnFailureListener(this) { // from class: Y.e

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final /* synthetic */ HiddenActivity f8587b;

                                {
                                    this.f8587b = this;
                                }

                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception e2) {
                                    String str = "CREATE_UNKNOWN";
                                    String str2 = "GET_NO_CREDENTIALS";
                                    HiddenActivity this$0 = this.f8587b;
                                    switch (i10) {
                                        case 0:
                                            int i92 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver2 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver2);
                                            this$0.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + e2.getMessage());
                                            break;
                                        case 1:
                                            int i102 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver3 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver3);
                                            this$0.a(resultReceiver3, str, "During save password, found password failure response from one tap " + e2.getMessage());
                                            break;
                                        case 2:
                                            int i11 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver4 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver4);
                                            this$0.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + e2.getMessage());
                                            break;
                                        default:
                                            int i12 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver5 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver5);
                                            this$0.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + e2.getMessage());
                                            break;
                                    }
                                }
                            });
                        }
                        if (taskAddOnFailureListener == null) {
                            Log.i("HiddenActivity", "During save password, params is null, nothing to launch for create password");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1980564212:
                    if (stringExtra.equals("SIGN_IN_INTENT")) {
                        GetSignInIntentRequest getSignInIntentRequest = (GetSignInIntentRequest) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra4 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (getSignInIntentRequest != null) {
                            final int i11 = 2;
                            taskAddOnFailureListener = Identity.getSignInClient((Activity) this).getSignInIntent(getSignInIntentRequest).addOnSuccessListener(new r(new f(this, intExtra4, 3), 16)).addOnFailureListener(new OnFailureListener(this) { // from class: Y.e

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final /* synthetic */ HiddenActivity f8587b;

                                {
                                    this.f8587b = this;
                                }

                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception e2) {
                                    String str = "CREATE_UNKNOWN";
                                    String str2 = "GET_NO_CREDENTIALS";
                                    HiddenActivity this$0 = this.f8587b;
                                    switch (i11) {
                                        case 0:
                                            int i92 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver2 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver2);
                                            this$0.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + e2.getMessage());
                                            break;
                                        case 1:
                                            int i102 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver3 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver3);
                                            this$0.a(resultReceiver3, str, "During save password, found password failure response from one tap " + e2.getMessage());
                                            break;
                                        case 2:
                                            int i112 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver4 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver4);
                                            this$0.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + e2.getMessage());
                                            break;
                                        default:
                                            int i12 = HiddenActivity.f9721c;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(e2, "e");
                                            if ((e2 instanceof ApiException) && Z.c.f8721d.contains(Integer.valueOf(((ApiException) e2).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver5 = this$0.f9722a;
                                            Intrinsics.checkNotNull(resultReceiver5);
                                            this$0.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + e2.getMessage());
                                            break;
                                    }
                                }
                            });
                        }
                        if (taskAddOnFailureListener == null) {
                            Log.i("HiddenActivity", "During get sign-in intent, params is null, nothing to launch for get sign-in intent");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
            }
        }
        Log.w("HiddenActivity", "Activity handed an unsupported type");
        finish();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean("androidx.credentials.playservices.AWAITING_RESULT", this.f9723b);
        super.onSaveInstanceState(outState);
    }
}
