package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaxo extends zzayk {
    private final long zzh;

    public zzaxo(zzawx zzawxVar, String str, String str2, zzast zzastVar, long j, int i7, int i9) {
        super(zzawxVar, "bz3lIaHWpCquphICM8d57wBZcB7vA3QBLpLSSF22FzCVTv7HI8nqsTojeybBUatg", "nJy2u10FH1OsIt1ONuXNmQ7d3Q3+he826LogUVDBAds=", zzastVar, i7, 25);
        this.zzh = j;
    }

    @Override // com.google.android.gms.internal.ads.zzayk
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        long jLongValue = ((Long) this.zze.invoke(null, null)).longValue();
        zzast zzastVar = this.zzd;
        synchronized (zzastVar) {
            try {
                zzastVar.zzr(jLongValue);
                long j = this.zzh;
                if (j != 0) {
                    zzastVar.zzR(jLongValue - j);
                    zzastVar.zzS(j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
