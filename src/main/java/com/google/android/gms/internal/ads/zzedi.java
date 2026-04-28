package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.annotation.Nullable;
import java.util.Objects;
import x1.g;
import x1.h;

/* JADX INFO: loaded from: classes2.dex */
public final class zzedi {

    @Nullable
    private h zza;
    private final Context zzb;

    public zzedi(Context context) {
        this.zzb = context;
    }

    public final j6.c zza() {
        try {
            g gVarA = h.a(this.zzb);
            this.zza = gVarA;
            return gVarA == null ? zzgdn.zzg(new IllegalStateException("MeasurementManagerFutures is null")) : gVarA.b();
        } catch (Exception e2) {
            return zzgdn.zzg(e2);
        }
    }

    public final j6.c zzb(Uri uri, InputEvent inputEvent) {
        try {
            h hVar = this.zza;
            Objects.requireNonNull(hVar);
            return hVar.c(uri, inputEvent);
        } catch (Exception e2) {
            return zzgdn.zzg(e2);
        }
    }
}
