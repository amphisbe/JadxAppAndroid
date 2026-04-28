package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzin extends zzba {
    public final int zzc;

    @Nullable
    public final String zzd;
    public final int zze;

    @Nullable
    public final zzz zzf;
    public final int zzg;

    @Nullable
    public final zzvh zzh;
    final boolean zzi;

    private zzin(int i7, Throwable th, int i9) {
        this(i7, th, null, i9, null, -1, null, 4, null, false);
    }

    public static zzin zzb(Throwable th, String str, int i7, @Nullable zzz zzzVar, int i9, @Nullable zzvh zzvhVar, boolean z3, int i10) {
        return new zzin(1, th, null, i10, str, i7, zzzVar, zzzVar == null ? 4 : i9, zzvhVar, z3);
    }

    public static zzin zzc(IOException iOException, int i7) {
        return new zzin(0, iOException, i7);
    }

    public static zzin zzd(RuntimeException runtimeException, int i7) {
        return new zzin(2, runtimeException, i7);
    }

    @CheckResult
    public final zzin zza(@Nullable zzvh zzvhVar) {
        String message = getMessage();
        String str = zzex.zza;
        return new zzin(message, getCause(), this.zza, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, zzvhVar, this.zzb, this.zzi);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private zzin(int i7, @Nullable Throwable th, @Nullable String str, int i9, @Nullable String str2, int i10, @Nullable zzz zzzVar, int i11, @Nullable zzvh zzvhVar, boolean z3) {
        String strI;
        String str3;
        if (i7 == 0) {
            strI = "Source error";
        } else if (i7 != 1) {
            strI = "Unexpected runtime error";
        } else {
            String strValueOf = String.valueOf(zzzVar);
            String str4 = zzex.zza;
            if (i11 == 0) {
                str3 = "NO";
            } else if (i11 == 1) {
                str3 = "NO_UNSUPPORTED_TYPE";
            } else if (i11 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i11 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException();
                }
                str3 = "YES";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(" error, index=");
            sb2.append(i10);
            sb2.append(", format=");
            sb2.append(strValueOf);
            strI = com.mbridge.msdk.video.bt.component.e.i(sb2, ", format_supported=", str3);
        }
        this(TextUtils.isEmpty(null) ? strI : strI.concat(": null"), th, i9, i7, str2, i10, zzzVar, i11, zzvhVar, SystemClock.elapsedRealtime(), z3);
    }

    private zzin(String str, @Nullable Throwable th, int i7, int i9, @Nullable String str2, int i10, @Nullable zzz zzzVar, int i11, @Nullable zzvh zzvhVar, long j, boolean z3) {
        int i12;
        boolean z7;
        super(str, th, i7, Bundle.EMPTY, j);
        if (z3) {
            i12 = i9;
            if (i12 == 1) {
                i12 = 1;
                z7 = true;
            } else {
                z7 = false;
            }
        } else {
            i12 = i9;
            z7 = true;
        }
        zzdd.zzd(z7);
        zzdd.zzd(th != null);
        this.zzc = i12;
        this.zzd = str2;
        this.zze = i10;
        this.zzf = zzzVar;
        this.zzg = i11;
        this.zzh = zzvhVar;
        this.zzi = z3;
    }
}
