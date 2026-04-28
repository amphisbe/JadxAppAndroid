package com.google.android.gms.location;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class LocationStatusCodes {
    public static final int ERROR = 1;
    public static final int GEOFENCE_NOT_AVAILABLE = 1000;
    public static final int GEOFENCE_TOO_MANY_GEOFENCES = 1001;
    public static final int GEOFENCE_TOO_MANY_PENDING_INTENTS = 1002;
    public static final int SUCCESS = 0;

    private LocationStatusCodes() {
    }

    public static int zza(int i7) {
        if ((i7 < 0 || i7 > 1) && (i7 < 1000 || i7 >= 1006)) {
            return 1;
        }
        return i7;
    }

    @NonNull
    public static Status zzb(int i7) {
        if (i7 == 1) {
            i7 = 13;
        }
        return new Status(i7);
    }
}
