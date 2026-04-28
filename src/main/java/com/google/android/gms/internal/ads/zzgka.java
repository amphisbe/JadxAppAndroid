package com.google.android.gms.internal.ads;

import java.util.Objects;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgka extends zzgga {
    private final zzgjz zza;

    private zzgka(zzgjz zzgjzVar) {
        this.zza = zzgjzVar;
    }

    public static zzgka zzc(zzgjz zzgjzVar) {
        return new zzgka(zzgjzVar);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzgka) && ((zzgka) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzgka.class, this.zza);
    }

    public final String toString() {
        return AbstractC4549a.g("XChaCha20Poly1305 Parameters (variant: ", this.zza.toString(), ")");
    }

    @Override // com.google.android.gms.internal.ads.zzgfm
    public final boolean zza() {
        return this.zza != zzgjz.zzc;
    }

    public final zzgjz zzb() {
        return this.zza;
    }
}
