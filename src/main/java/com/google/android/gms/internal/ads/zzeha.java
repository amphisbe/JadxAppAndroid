package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
final class zzeha {
    final String zza;
    final String zzb;
    int zzc;
    long zzd;

    @Nullable
    final Integer zze;

    public zzeha(String str, String str2, int i7, long j, @Nullable Integer num) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i7;
        this.zzd = j;
        this.zze = num;
    }

    public final String toString() {
        Integer num;
        int i7 = this.zzc;
        long j = this.zzd;
        StringBuilder sb2 = new StringBuilder();
        AbstractC3879d.u(i7, this.zza, ".", ".", sb2);
        sb2.append(j);
        String string = sb2.toString();
        String str = this.zzb;
        if (!TextUtils.isEmpty(str)) {
            string = AbstractC3879d.n(string, ".", str);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzbO)).booleanValue() || (num = this.zze) == null || TextUtils.isEmpty(str)) {
            return string;
        }
        return string + "." + num;
    }
}
