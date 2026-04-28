package F4;

import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import kotlin.jvm.internal.Intrinsics;
import ob.C4155k;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements InstallReferrerStateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f2943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4155k f2944b;

    public i(j jVar, C4155k c4155k) {
        this.f2943a = jVar;
        this.f2944b = c4155k;
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public final void onInstallReferrerServiceDisconnected() {
        y2.g.a("onInstallReferrerServiceDisconnected: ");
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public final void onInstallReferrerSetupFinished(int i7) {
        String installReferrer;
        j jVar = this.f2943a;
        C4155k c4155k = this.f2944b;
        String str = null;
        try {
            try {
                if (i7 == 0) {
                    InstallReferrerClient installReferrerClient = jVar.f2945a;
                    if (installReferrerClient != null) {
                        ReferrerDetails installReferrer2 = installReferrerClient.getInstallReferrer();
                        if (installReferrer2 == null || (installReferrer = installReferrer2.getInstallReferrer()) == null) {
                            installReferrer = "";
                        }
                        str = installReferrer;
                        y2.g.a("onInstallReferrerSetupFinished: referrerUrl = " + ((Object) str));
                        String msg = "GoogleJob = " + ((Object) str);
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
                    }
                    InstallReferrerClient installReferrerClient2 = jVar.f2945a;
                    if (installReferrerClient2 != null && installReferrerClient2.isReady()) {
                        installReferrerClient2.endConnection();
                    }
                } else {
                    y2.g.a("onInstallReferrerSetupFinished: " + i7);
                }
                if (!c4155k.isActive()) {
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                if (!c4155k.isActive()) {
                    return;
                }
            }
            c4155k.resumeWith(str);
        } catch (Throwable th) {
            if (c4155k.isActive()) {
                c4155k.resumeWith(null);
            }
            throw th;
        }
    }
}
