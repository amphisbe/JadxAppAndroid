package com.google.android.gms.internal.ads;

import android.media.AudioTrack;

/* JADX INFO: loaded from: classes2.dex */
final class zzqq {
    private final zzqp zza;
    private final int zzb;
    private final zzqr zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;

    public zzqq(AudioTrack audioTrack, zzqr zzqrVar) {
        this.zza = new zzqp(audioTrack);
        this.zzb = audioTrack.getSampleRate();
        this.zzc = zzqrVar;
        zzh(0);
    }

    private final long zzf(long j, float f5) {
        zzqp zzqpVar = this.zza;
        return zzg(zzqpVar.zza(), zzqpVar.zzb(), j, f5);
    }

    private final long zzg(long j, long j9, long j10, float f5) {
        long j11 = j10 - j9;
        return zzex.zzq(j11, f5) + zzex.zzt(j, this.zzb);
    }

    private final void zzh(int i7) {
        this.zzd = i7;
        long j = 10000;
        if (i7 == 0) {
            this.zzg = 0L;
            this.zzh = -1L;
            this.zzi = -9223372036854775807L;
            this.zze = System.nanoTime() / 1000;
        } else {
            if (i7 == 1) {
                this.zzf = 10000L;
                return;
            }
            j = (i7 == 2 || i7 == 3) ? 10000000L : 500000L;
        }
        this.zzf = j;
    }

    public final long zza(long j, float f5) {
        return zzf(j, f5);
    }

    public final void zzb(long j, float f5, long j9) {
        zzqp zzqpVar;
        if (j - this.zzg < this.zzf) {
            return;
        }
        this.zzg = j;
        zzqp zzqpVar2 = this.zza;
        boolean zZzc = zzqpVar2.zzc();
        if (zZzc) {
            long jZzb = zzqpVar2.zzb();
            long jZzf = zzf(j, f5);
            if (Math.abs(jZzb - j) > 5000000) {
                this.zzc.zzd(zzqpVar2.zza(), jZzb, j, j9);
                zzh(4);
            } else if (Math.abs(jZzf - j9) > 5000000) {
                this.zzc.zzc(zzqpVar2.zza(), jZzb, j, j9);
                zzh(4);
            } else if (this.zzd == 4) {
                zzh(0);
            }
        }
        int i7 = this.zzd;
        if (i7 == 0) {
            if (!zZzc) {
                if (j - this.zze > 500000) {
                    zzh(3);
                    return;
                }
                return;
            } else {
                if (zzqpVar2.zzb() >= this.zze) {
                    this.zzh = zzqpVar2.zza();
                    this.zzi = zzqpVar2.zzb();
                    zzh(1);
                    return;
                }
                return;
            }
        }
        if (i7 != 1) {
            if (i7 == 2) {
                if (zZzc) {
                    return;
                }
                zzh(0);
                return;
            } else {
                if (i7 == 3 && zZzc) {
                    zzh(0);
                    return;
                }
                return;
            }
        }
        if (!zZzc) {
            zzh(0);
            return;
        }
        long jZza = zzqpVar2.zza();
        long j10 = this.zzh;
        if (jZza <= j10) {
            zzqpVar = zzqpVar2;
        } else {
            zzqpVar = zzqpVar2;
            if (Math.abs(zzf(j, f5) - zzg(j10, this.zzi, j, f5)) < 1000) {
                zzh(2);
                return;
            }
        }
        if (j - this.zze > 2000000) {
            zzh(3);
        } else {
            this.zzh = zzqpVar.zza();
            this.zzi = zzqpVar.zzb();
        }
    }

    public final void zzc() {
        zzh(0);
    }

    public final boolean zzd() {
        return this.zzd == 2;
    }

    public final boolean zze() {
        int i7 = this.zzd;
        return i7 == 0 || i7 == 1;
    }
}
