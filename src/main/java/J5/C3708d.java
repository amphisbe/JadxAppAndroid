package j5;

import android.util.Log;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;

/* JADX INFO: renamed from: j5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3708d implements InterfaceC3706b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InitializationCompleteCallback f33422a;

    public C3708d(InitializationCompleteCallback initializationCompleteCallback) {
        this.f33422a = initializationCompleteCallback;
    }

    @Override // j5.InterfaceC3706b
    public final void a(AdError adError) {
        Log.w(PangleMediationAdapter.TAG, adError.toString());
        this.f33422a.onInitializationFailed(adError.getMessage());
    }

    @Override // j5.InterfaceC3706b
    public final void b() {
        this.f33422a.onInitializationSucceeded();
    }
}
