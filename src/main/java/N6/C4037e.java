package n6;

import android.os.Bundle;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: renamed from: n6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4037e implements AppMeasurementSdk.OnEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4038f f35015a;

    public C4037e(C4038f c4038f) {
        this.f35015a = c4038f;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzjl
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        if (str == null || AbstractC4033a.f35007a.contains(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j);
        bundle2.putBundle(MetricsSQLiteCacheKt.METRICS_PARAMS, bundle);
        this.f35015a.f35016a.n(3, bundle2);
    }
}
