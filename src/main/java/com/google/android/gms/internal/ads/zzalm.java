package com.google.android.gms.internal.ads;

import android.graphics.Color;
import androidx.annotation.Nullable;
import com.applovin.impl.N;

/* JADX INFO: loaded from: classes2.dex */
final class zzalm {
    public final String zza;
    public final int zzb;

    @Nullable
    public final Integer zzc;

    @Nullable
    public final Integer zzd;
    public final float zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    public final boolean zzi;
    public final int zzj;

    private zzalm(String str, int i7, @Nullable Integer num, @Nullable Integer num2, float f5, boolean z3, boolean z7, boolean z10, boolean z11, int i9) {
        this.zza = str;
        this.zzb = i7;
        this.zzc = num;
        this.zzd = num2;
        this.zze = f5;
        this.zzf = z3;
        this.zzg = z7;
        this.zzh = z10;
        this.zzi = z11;
        this.zzj = i9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0110, code lost:
    
        if (r4 != 3) goto L60;
     */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzalm zzb(java.lang.String r20, com.google.android.gms.internal.ads.zzalk r21) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalm.zzb(java.lang.String, com.google.android.gms.internal.ads.zzalk):com.google.android.gms.internal.ads.zzalm");
    }

    @Nullable
    public static Integer zzc(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            zzdd.zzd(j <= 4294967295L);
            return Integer.valueOf(Color.argb(zzgbt.zzb(((j >> 24) & 255) ^ 255), zzgbt.zzb(j & 255), zzgbt.zzb((j >> 8) & 255), zzgbt.zzb((j >> 16) & 255)));
        } catch (IllegalArgumentException e2) {
            zzea.zzg("SsaStyle", "Failed to parse color expression: '" + str + "'", e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzd(String str) {
        int i7;
        try {
            i7 = Integer.parseInt(str.trim());
        } catch (NumberFormatException unused) {
        }
        switch (i7) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return i7;
            default:
                N.v(str, "Ignoring unknown alignment: ", "SsaStyle");
                return -1;
        }
    }

    private static boolean zze(String str) {
        try {
            int i7 = Integer.parseInt(str);
            return i7 == 1 || i7 == -1;
        } catch (NumberFormatException e2) {
            zzea.zzg("SsaStyle", "Failed to parse boolean value: '" + str + "'", e2);
            return false;
        }
    }
}
