package n6;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzji;
import h6.W;

/* JADX INFO: renamed from: n6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4035c implements AppMeasurementSdk.OnEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4036d f35012a;

    public C4035c(C4036d c4036d) {
        this.f35012a = c4036d;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzjl
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        C4036d c4036d = this.f35012a;
        if (c4036d.f35013a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            W w9 = AbstractC4033a.f35007a;
            String strZza = zzji.zza(str2);
            if (strZza != null) {
                str2 = strZza;
            }
            bundle2.putString("events", str2);
            c4036d.f35014b.n(2, bundle2);
        }
    }
}
