package T;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ MeasurementManager b(Object obj) {
        return (MeasurementManager) obj;
    }

    public static /* bridge */ /* synthetic */ GetCredentialException f(Throwable th) {
        return (GetCredentialException) th;
    }

    public static /* bridge */ /* synthetic */ GetCredentialResponse g(Object obj) {
        return (GetCredentialResponse) obj;
    }

    public static /* bridge */ /* synthetic */ Class h() {
        return MeasurementManager.class;
    }

    public static /* synthetic */ void i() {
        new DeletionRequest.Builder();
    }

    public static /* synthetic */ void t() {
    }

    public static /* synthetic */ void v() {
    }
}
