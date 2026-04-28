package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.fragment.app.C0756d0;
import d.AbstractActivityC3295p;
import f.AbstractC3412c;
import f.C3410a;
import f.InterfaceC3411b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class ProxyBillingActivityV2 extends AbstractActivityC3295p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC3412c f12681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC3412c f12682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ResultReceiver f12683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ResultReceiver f12684d;

    @Override // d.AbstractActivityC3295p, B.AbstractActivityC0336m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f12681a = registerForActivityResult(new C0756d0(4), new InterfaceC3411b() { // from class: com.android.billingclient.api.zzct
            @Override // f.InterfaceC3411b
            public final void onActivityResult(Object obj) {
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.zza;
                C3410a c3410a = (C3410a) obj;
                proxyBillingActivityV2.getClass();
                Intent intent = c3410a.f31677b;
                int responseCode = com.google.android.gms.internal.play_billing.zze.zzf(intent, "ProxyBillingActivityV2").getResponseCode();
                ResultReceiver resultReceiver = proxyBillingActivityV2.f12683c;
                if (resultReceiver != null) {
                    resultReceiver.send(responseCode, intent == null ? null : intent.getExtras());
                }
                int i7 = c3410a.f31676a;
                if (i7 != -1 || responseCode != 0) {
                    com.google.android.gms.internal.play_billing.zze.zzl("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i7 + " and billing's responseCode: " + responseCode);
                }
                proxyBillingActivityV2.finish();
            }
        });
        this.f12682b = registerForActivityResult(new C0756d0(4), new InterfaceC3411b() { // from class: com.android.billingclient.api.zzcu
            @Override // f.InterfaceC3411b
            public final void onActivityResult(Object obj) {
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.zza;
                C3410a c3410a = (C3410a) obj;
                proxyBillingActivityV2.getClass();
                Intent intent = c3410a.f31677b;
                int responseCode = com.google.android.gms.internal.play_billing.zze.zzf(intent, "ProxyBillingActivityV2").getResponseCode();
                ResultReceiver resultReceiver = proxyBillingActivityV2.f12684d;
                if (resultReceiver != null) {
                    resultReceiver.send(responseCode, intent == null ? null : intent.getExtras());
                }
                int i7 = c3410a.f31676a;
                if (i7 != -1 || responseCode != 0) {
                    com.google.android.gms.internal.play_billing.zze.zzl("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i7 + " and billing's responseCode: " + responseCode);
                }
                proxyBillingActivityV2.finish();
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f12683c = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
                return;
            } else {
                if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                    this.f12684d = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
                    return;
                }
                return;
            }
        }
        com.google.android.gms.internal.play_billing.zze.zzk("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.f12683c = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            AbstractC3412c abstractC3412c = this.f12681a;
            Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
            IntentSender intentSender = pendingIntent.getIntentSender();
            Intrinsics.checkNotNullExpressionValue(intentSender, "pendingIntent.intentSender");
            Intrinsics.checkNotNullParameter(intentSender, "intentSender");
            abstractC3412c.a(new f.k(intentSender, null, 0, 0));
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.f12684d = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            AbstractC3412c abstractC3412c2 = this.f12682b;
            Intrinsics.checkNotNullParameter(pendingIntent2, "pendingIntent");
            IntentSender intentSender2 = pendingIntent2.getIntentSender();
            Intrinsics.checkNotNullExpressionValue(intentSender2, "pendingIntent.intentSender");
            Intrinsics.checkNotNullParameter(intentSender2, "intentSender");
            abstractC3412c2.a(new f.k(intentSender2, null, 0, 0));
        }
    }

    @Override // d.AbstractActivityC3295p, B.AbstractActivityC0336m, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f12683c;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f12684d;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
    }
}
