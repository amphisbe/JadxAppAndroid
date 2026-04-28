package com.google.android.gms.internal.ads;

import com.facebook.ads.AdError;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzsa extends IOException {
    public final int zza;

    public zzsa(Throwable th, int i7) {
        super(th);
        this.zza = AdError.MEDIAVIEW_MISSING_ERROR_CODE;
    }
}
