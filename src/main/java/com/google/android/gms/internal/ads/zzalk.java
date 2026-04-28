package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzalk {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;
    public final int zzk;

    private zzalk(int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.zza = i7;
        this.zzb = i9;
        this.zzc = i10;
        this.zzd = i11;
        this.zze = i12;
        this.zzf = i13;
        this.zzg = i14;
        this.zzh = i15;
        this.zzi = i16;
        this.zzj = i17;
        this.zzk = i18;
    }

    @Nullable
    public static zzalk zza(String str) {
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i7 = 0;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = -1;
        int i16 = -1;
        int i17 = -1;
        int i18 = -1;
        while (true) {
            int length = strArrSplit.length;
            if (i7 >= length) {
                if (i9 != -1) {
                    return new zzalk(i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, length);
                }
                return null;
            }
            switch (zzfuv.zza(strArrSplit[i7].trim())) {
                case "name":
                    i9 = i7;
                    break;
                case "alignment":
                    i10 = i7;
                    break;
                case "primarycolour":
                    i11 = i7;
                    break;
                case "outlinecolour":
                    i12 = i7;
                    break;
                case "fontsize":
                    i13 = i7;
                    break;
                case "bold":
                    i14 = i7;
                    break;
                case "italic":
                    i15 = i7;
                    break;
                case "underline":
                    i16 = i7;
                    break;
                case "strikeout":
                    i17 = i7;
                    break;
                case "borderstyle":
                    i18 = i7;
                    break;
            }
            i7++;
        }
    }
}
