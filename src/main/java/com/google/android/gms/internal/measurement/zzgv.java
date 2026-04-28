package com.google.android.gms.internal.measurement;

import android.content.Context;
import g6.i;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
final class zzgv extends zzhu {
    private final Context zza;
    private final i zzb;

    public zzgv(Context context, i iVar) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.zza = context;
        this.zzb = iVar;
    }

    public final boolean equals(Object obj) {
        i iVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzhu) {
            zzhu zzhuVar = (zzhu) obj;
            if (this.zza.equals(zzhuVar.zza()) && ((iVar = this.zzb) != null ? iVar.equals(zzhuVar.zzb()) : zzhuVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        i iVar = this.zzb;
        return iHashCode ^ (iVar == null ? 0 : iVar.hashCode());
    }

    public final String toString() {
        return AbstractC4549a.i("FlagsContext{context=", String.valueOf(this.zza), ", hermeticFileOverrides=", String.valueOf(this.zzb), "}");
    }

    @Override // com.google.android.gms.internal.measurement.zzhu
    public final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzhu
    public final i zzb() {
        return this.zzb;
    }
}
