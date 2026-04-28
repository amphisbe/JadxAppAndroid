package Y;

import J9.A;
import W9.l;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.auth.api.identity.SavePasswordResult;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import r3.g;
import t3.EnumC4439a;

/* JADX INFO: loaded from: classes.dex */
public final class f extends Lambda implements l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f8589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f8590g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i7, EnumC4439a enumC4439a) {
        super(1);
        this.f8588e = 4;
        this.f8590g = i7;
        this.f8589f = enumC4439a;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f8588e) {
            case 0:
                HiddenActivity hiddenActivity = (HiddenActivity) this.f8589f;
                BeginSignInResult beginSignInResult = (BeginSignInResult) obj;
                try {
                    hiddenActivity.f9723b = true;
                    hiddenActivity.startIntentSenderForResult(beginSignInResult.getPendingIntent().getIntentSender(), this.f8590g, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e2) {
                    ResultReceiver resultReceiver = hiddenActivity.f9722a;
                    Intrinsics.checkNotNull(resultReceiver);
                    hiddenActivity.a(resultReceiver, "GET_UNKNOWN", "During begin sign in, one tap ui intent sender failure: " + e2.getMessage());
                }
                break;
            case 1:
                HiddenActivity hiddenActivity2 = (HiddenActivity) this.f8589f;
                SavePasswordResult savePasswordResult = (SavePasswordResult) obj;
                try {
                    hiddenActivity2.f9723b = true;
                    hiddenActivity2.startIntentSenderForResult(savePasswordResult.getPendingIntent().getIntentSender(), this.f8590g, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e10) {
                    ResultReceiver resultReceiver2 = hiddenActivity2.f9722a;
                    Intrinsics.checkNotNull(resultReceiver2);
                    hiddenActivity2.a(resultReceiver2, "CREATE_UNKNOWN", "During save password, found UI intent sender failure: " + e10.getMessage());
                }
                break;
            case 2:
                HiddenActivity hiddenActivity3 = (HiddenActivity) this.f8589f;
                PendingIntent result = (PendingIntent) obj;
                Intrinsics.checkNotNullParameter(result, "result");
                try {
                    hiddenActivity3.f9723b = true;
                    hiddenActivity3.startIntentSenderForResult(result.getIntentSender(), this.f8590g, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e11) {
                    ResultReceiver resultReceiver3 = hiddenActivity3.f9722a;
                    Intrinsics.checkNotNull(resultReceiver3);
                    hiddenActivity3.a(resultReceiver3, "CREATE_UNKNOWN", "During public key credential, found IntentSender failure on public key creation: " + e11.getMessage());
                }
                break;
            case 3:
                HiddenActivity hiddenActivity4 = (HiddenActivity) this.f8589f;
                PendingIntent pendingIntent = (PendingIntent) obj;
                try {
                    hiddenActivity4.f9723b = true;
                    hiddenActivity4.startIntentSenderForResult(pendingIntent.getIntentSender(), this.f8590g, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e12) {
                    ResultReceiver resultReceiver4 = hiddenActivity4.f9722a;
                    Intrinsics.checkNotNull(resultReceiver4);
                    hiddenActivity4.a(resultReceiver4, "GET_UNKNOWN", "During get sign-in intent, one tap ui intent sender failure: " + e12.getMessage());
                }
                break;
            default:
                g divider = (g) obj;
                Intrinsics.checkNotNullParameter(divider, "$this$divider");
                divider.f36914d = this.f8590g;
                EnumC4439a enumC4439a = (EnumC4439a) this.f8589f;
                Intrinsics.checkNotNullParameter(enumC4439a, "<set-?>");
                divider.f36912b = enumC4439a;
                break;
        }
        return A.f4453a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(HiddenActivity hiddenActivity, int i7, int i9) {
        super(1);
        this.f8588e = i9;
        this.f8589f = hiddenActivity;
        this.f8590g = i7;
    }
}
