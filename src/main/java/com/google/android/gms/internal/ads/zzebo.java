package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzebo extends zzebs {

    @Nullable
    private final String zza;
    private final String zzb;

    @Nullable
    private final Drawable zzc;

    public zzebo(@Nullable String str, String str2, @Nullable Drawable drawable) {
        this.zza = str;
        if (str2 == null) {
            throw new NullPointerException("Null imageUrl");
        }
        this.zzb = str2;
        this.zzc = drawable;
    }

    public final boolean equals(Object obj) {
        Drawable drawable;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzebs) {
            zzebs zzebsVar = (zzebs) obj;
            String str = this.zza;
            if (str != null ? str.equals(zzebsVar.zzb()) : zzebsVar.zzb() == null) {
                if (this.zzb.equals(zzebsVar.zzc()) && ((drawable = this.zzc) != null ? drawable.equals(zzebsVar.zza()) : zzebsVar.zza() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        Drawable drawable = this.zzc;
        return (iHashCode * 1000003) ^ (drawable != null ? drawable.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzc);
        StringBuilder sb2 = new StringBuilder("OfflineAdAssets{advertiserName=");
        sb2.append(this.zza);
        sb2.append(", imageUrl=");
        return com.mbridge.msdk.video.bt.component.e.j(sb2, this.zzb, ", icon=", strValueOf, "}");
    }

    @Override // com.google.android.gms.internal.ads.zzebs
    @Nullable
    public final Drawable zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzebs
    @Nullable
    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzebs
    public final String zzc() {
        return this.zzb;
    }
}
