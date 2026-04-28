package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzfsy extends zzfua {
    private final int zza;

    @Nullable
    private final String zzb;

    public /* synthetic */ zzfsy(int i7, String str, zzfsx zzfsxVar) {
        this.zza = i7;
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfua) {
            zzfua zzfuaVar = (zzfua) obj;
            if (this.zza == zzfuaVar.zza() && ((str = this.zzb) != null ? str.equals(zzfuaVar.zzb()) : zzfuaVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zzb;
        return (str == null ? 0 : str.hashCode()) ^ ((this.zza ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OverlayDisplayState{statusCode=");
        sb2.append(this.zza);
        sb2.append(", sessionToken=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.zzb, "}");
    }

    @Override // com.google.android.gms.internal.ads.zzfua
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfua
    @Nullable
    public final String zzb() {
        return this.zzb;
    }
}
