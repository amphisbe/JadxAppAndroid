package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzftb extends zzfud {

    @Nullable
    private final String zza;

    @Nullable
    private final String zzb;

    public /* synthetic */ zzftb(String str, String str2, zzfta zzftaVar) {
        this.zza = str;
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfud) {
            zzfud zzfudVar = (zzfud) obj;
            String str = this.zza;
            if (str != null ? str.equals(zzfudVar.zzb()) : zzfudVar.zzb() == null) {
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(zzfudVar.zza()) : zzfudVar.zza() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        return ((iHashCode ^ 1000003) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OverlayDisplayUpdateRequest{sessionToken=");
        sb2.append(this.zza);
        sb2.append(", appId=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.zzb, "}");
    }

    @Override // com.google.android.gms.internal.ads.zzfud
    @Nullable
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfud
    @Nullable
    public final String zzb() {
        return this.zza;
    }
}
