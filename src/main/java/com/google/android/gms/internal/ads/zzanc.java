package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzanc {
    private static final byte[] zzd = {0, 0, 1};
    public int zza;
    public int zzb;
    public byte[] zzc = new byte[128];
    private boolean zze;
    private int zzf;

    public zzanc(int i7) {
    }

    public final void zza(byte[] bArr, int i7, int i9) {
        if (this.zze) {
            int i10 = i9 - i7;
            byte[] bArr2 = this.zzc;
            int length = bArr2.length;
            int i11 = this.zza + i10;
            if (length < i11) {
                this.zzc = Arrays.copyOf(bArr2, i11 + i11);
            }
            System.arraycopy(bArr, i7, this.zzc, this.zza, i10);
            this.zza += i10;
        }
    }

    public final void zzb() {
        this.zze = false;
        this.zza = 0;
        this.zzf = 0;
    }

    public final boolean zzc(int i7, int i9) {
        int i10 = this.zzf;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i7 == 179 || i7 == 181) {
                            this.zza -= i9;
                            this.zze = false;
                            return true;
                        }
                    } else if ((i7 & 240) != 32) {
                        zzea.zzf("H263Reader", "Unexpected start code value");
                        zzb();
                    } else {
                        this.zzb = this.zza;
                        this.zzf = 4;
                    }
                } else if (i7 > 31) {
                    zzea.zzf("H263Reader", "Unexpected start code value");
                    zzb();
                } else {
                    this.zzf = 3;
                }
            } else if (i7 != 181) {
                zzea.zzf("H263Reader", "Unexpected start code value");
                zzb();
            } else {
                this.zzf = 2;
            }
        } else if (i7 == 176) {
            this.zzf = 1;
            this.zze = true;
        }
        zza(zzd, 0, 3);
        return false;
    }
}
