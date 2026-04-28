package a0;

import Eb.C0453z;
import Gb.i;
import T.f;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.inputmethod.InputMethodManager;
import c0.C1019a;
import c0.C1021c;
import c0.C1023e;
import com.android.billingclient.api.InAppMessageResponseListener;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.internal.play_billing.zze;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: a0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ResultReceiverC0691d extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9049b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ResultReceiverC0691d(Z.c cVar, Handler handler, int i7) {
        super(handler);
        this.f9048a = i7;
        this.f9049b = cVar;
    }

    /* JADX WARN: Type inference failed for: r3v13, types: [T, U.a] */
    /* JADX WARN: Type inference failed for: r3v15, types: [T, U.a] */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, U.a] */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, U.a] */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, U.a] */
    /* JADX WARN: Type inference failed for: r4v8, types: [T, U.a] */
    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i7, Bundle resultData) {
        Context context;
        InputMethodManager inputMethodManager;
        int i9 = 3;
        int i10 = 4;
        switch (this.f9048a) {
            case 0:
                Intrinsics.checkNotNullParameter(resultData, "resultData");
                int i11 = Z.c.f8723f;
                i iVar = new i(1);
                C0692e c0692e = (C0692e) this.f9049b;
                Executor executorG = c0692e.g();
                f fVarF = c0692e.f();
                CancellationSignal cancellationSignal = c0692e.j;
                c0692e.getClass();
                if (!Z.c.c(resultData, iVar, executorG, fVarF, cancellationSignal)) {
                    int i12 = resultData.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent = (Intent) resultData.getParcelable("RESULT_DATA");
                    int i13 = Z.c.f8722e;
                    if (i12 != i13) {
                        Log.w("BeginSignIn", "Returned request code " + i13 + " which  does not match what was given " + i12);
                        break;
                    } else if (!Z.c.d(i7, C0688a.f9042e, new Ab.a(c0692e, 11), c0692e.j)) {
                        try {
                            SignInCredential signInCredentialFromIntent = Identity.getSignInClient(c0692e.f9051g).getSignInCredentialFromIntent(intent);
                            Intrinsics.checkNotNullExpressionValue(signInCredentialFromIntent, "getSignInClient(context)…redentialFromIntent(data)");
                            Z.c.a(c0692e.j, new C0453z(2, c0692e, c0692e.e(signInCredentialFromIntent)));
                        } catch (U.b e2) {
                            Z.c.a(c0692e.j, new C0453z(i9, c0692e, e2));
                            return;
                        } catch (ApiException e10) {
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            objectRef.element = new U.a(e10.getMessage(), 4);
                            if (e10.getStatusCode() == 16) {
                                objectRef.element = new U.a(e10.getMessage(), 0);
                            } else if (Z.c.f8721d.contains(Integer.valueOf(e10.getStatusCode()))) {
                                objectRef.element = new U.a(e10.getMessage(), 2);
                            }
                            Z.c.a(c0692e.j, new C0690c(c0692e, objectRef));
                            return;
                        } catch (Throwable th) {
                            Z.c.a(c0692e.j, new C0453z(i10, c0692e, new U.a(th.getMessage(), 4)));
                            return;
                        }
                        break;
                    }
                }
                break;
            case 1:
                Intrinsics.checkNotNullParameter(resultData, "resultData");
                int i14 = Z.c.f8723f;
                i iVar2 = new i(2);
                C1023e c1023e = (C1023e) this.f9049b;
                Executor executorH = c1023e.h();
                f fVarG = c1023e.g();
                CancellationSignal cancellationSignal2 = c1023e.j;
                c1023e.getClass();
                if (!Z.c.c(resultData, iVar2, executorH, fVarG, cancellationSignal2)) {
                    int i15 = resultData.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) resultData.getParcelable("RESULT_DATA");
                    int i16 = Z.c.f8722e;
                    if (i15 != i16) {
                        Log.w("GetSignInIntent", "Returned request code " + i16 + " which  does not match what was given " + i15);
                        break;
                    } else if (!Z.c.d(i7, C1019a.f11919e, new Ab.a(c1023e, 14), c1023e.j)) {
                        try {
                            SignInCredential signInCredentialFromIntent2 = Identity.getSignInClient(c1023e.f11929g).getSignInCredentialFromIntent(intent2);
                            Intrinsics.checkNotNullExpressionValue(signInCredentialFromIntent2, "getSignInClient(context)…redentialFromIntent(data)");
                            Z.c.a(c1023e.j, new C0453z(5, c1023e, c1023e.f(signInCredentialFromIntent2)));
                        } catch (U.b e11) {
                            Z.c.a(c1023e.j, new C0453z(6, c1023e, e11));
                            return;
                        } catch (ApiException e12) {
                            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                            objectRef2.element = new U.a(e12.getMessage(), 4);
                            if (e12.getStatusCode() == 16) {
                                objectRef2.element = new U.a(e12.getMessage(), 0);
                            } else if (Z.c.f8721d.contains(Integer.valueOf(e12.getStatusCode()))) {
                                objectRef2.element = new U.a(e12.getMessage(), 2);
                            }
                            Z.c.a(c1023e.j, new C1021c(c1023e, objectRef2));
                            return;
                        } catch (Throwable th2) {
                            Z.c.a(c1023e.j, new C0453z(7, c1023e, new U.a(th2.getMessage(), 4)));
                            return;
                        }
                        break;
                    }
                }
                break;
            case 2:
                ((InAppMessageResponseListener) this.f9049b).onInAppMessageResponse(zze.zzg(resultData, "BillingClient"));
                break;
            default:
                super.onReceiveResult(i7, resultData);
                if ((i7 == 1 || i7 == 3) && (context = (Context) this.f9049b) != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null) {
                    inputMethodManager.toggleSoftInput(0, 0);
                }
                this.f9049b = null;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ResultReceiverC0691d(Handler handler) {
        super(handler);
        this.f9048a = 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultReceiverC0691d(Handler handler, InAppMessageResponseListener inAppMessageResponseListener) {
        super(handler);
        this.f9048a = 2;
        this.f9049b = inAppMessageResponseListener;
    }
}
