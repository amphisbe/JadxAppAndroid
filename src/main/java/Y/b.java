package Y;

import android.app.Activity;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.applovin.impl.AbstractActivityC1103k;
import com.applovin.impl.AbstractC1089d;
import com.applovin.impl.C1096g0;
import com.applovin.impl.C1107m;
import com.applovin.impl.C1109n;
import com.applovin.impl.C1120t;
import com.applovin.impl.d2;
import com.applovin.impl.j2;
import com.applovin.impl.k2;
import com.applovin.impl.privacy.cmp.a;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.c;
import com.applovin.impl.sdk.d;
import com.applovin.impl.sdk.k;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements OnFailureListener, AbstractC1089d.b, k2.a, UserMessagingPlatform.OnConsentFormLoadSuccessListener, d.a, c.InterfaceC0031c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8582d;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f8579a = obj;
        this.f8580b = obj2;
        this.f8581c = obj3;
        this.f8582d = obj4;
    }

    @Override // com.applovin.impl.AbstractC1089d.b
    public void a(Activity activity) {
        AbstractActivityC1103k.a((j2) this.f8579a, (C1107m) this.f8580b, (C1109n) this.f8581c, (k) this.f8582d, (MaxDebuggerAdUnitDetailActivity) activity);
    }

    @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadSuccessListener
    public void onConsentFormLoadSuccess(ConsentForm consentForm) {
        ((com.applovin.impl.privacy.cmp.a) this.f8579a).a((a.InterfaceC0028a) this.f8580b, (FormError) this.f8581c, (C1096g0) this.f8582d, consentForm);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        CredentialProviderPlayServicesImpl.onClearCredential$lambda$2((CredentialProviderPlayServicesImpl) this.f8579a, (CancellationSignal) this.f8580b, (Executor) this.f8581c, (T.f) this.f8582d, exc);
    }

    @Override // com.applovin.impl.k2.a
    public void a(d2 d2Var, j2 j2Var) {
        ((AbstractActivityC1103k) this.f8579a).a((k) this.f8580b, (C1107m) this.f8581c, (C1109n) this.f8582d, d2Var, j2Var);
    }

    @Override // com.applovin.impl.sdk.d.a
    public void a(com.applovin.impl.sdk.ad.b bVar) {
        ((AppLovinAdServiceImpl) this.f8579a).a((AppLovinAdLoadListener) this.f8580b, (JSONObject) this.f8581c, (C1120t) this.f8582d, bVar);
    }

    @Override // com.applovin.impl.sdk.c.InterfaceC0031c
    public void a(com.applovin.impl.sdk.ad.b bVar, String str) {
        ((com.applovin.impl.sdk.d) this.f8579a).a((d.a) this.f8580b, (c.a) this.f8581c, (C1120t) this.f8582d, bVar, str);
    }
}
