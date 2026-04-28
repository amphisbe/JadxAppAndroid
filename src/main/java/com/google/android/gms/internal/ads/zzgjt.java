package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Objects;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgjt extends zzgga {
    private final zzgjs zza;
    private final int zzb;

    private zzgjt(zzgjs zzgjsVar, int i7) {
        this.zza = zzgjsVar;
        this.zzb = i7;
    }

    public static zzgjt zzd(zzgjs zzgjsVar, int i7) throws GeneralSecurityException {
        if (i7 < 8 || i7 > 12) {
            throw new GeneralSecurityException("Salt size must be between 8 and 12 bytes");
        }
        return new zzgjt(zzgjsVar, i7);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgjt)) {
            return false;
        }
        zzgjt zzgjtVar = (zzgjt) obj;
        return zzgjtVar.zza == this.zza && zzgjtVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(zzgjt.class, this.zza, Integer.valueOf(this.zzb));
    }

    public final String toString() {
        return AbstractC3879d.p(com.mbridge.msdk.video.bt.component.e.k("X-AES-GCM Parameters (variant: ", this.zza.toString(), "salt_size_bytes: "), this.zzb, ")");
    }

    @Override // com.google.android.gms.internal.ads.zzgfm
    public final boolean zza() {
        return this.zza != zzgjs.zzb;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final zzgjs zzc() {
        return this.zza;
    }
}
