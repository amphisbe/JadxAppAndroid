package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public final class zzart extends zzhga {
    private Date zzg;
    private Date zzh;
    private long zzi;
    private long zzj;
    private double zzk;
    private float zzl;
    private zzhgk zzm;
    private long zzn;

    public zzart() {
        super("mvhd");
        this.zzk = 1.0d;
        this.zzl = 1.0f;
        this.zzm = zzhgk.zza;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MovieHeaderBox[creationTime=");
        sb2.append(this.zzg);
        sb2.append(";modificationTime=");
        sb2.append(this.zzh);
        sb2.append(";timescale=");
        sb2.append(this.zzi);
        sb2.append(";duration=");
        sb2.append(this.zzj);
        sb2.append(";rate=");
        sb2.append(this.zzk);
        sb2.append(";volume=");
        sb2.append(this.zzl);
        sb2.append(";matrix=");
        sb2.append(this.zzm);
        sb2.append(";nextTrackId=");
        return Z1.a.g(this.zzn, "]", sb2);
    }

    public final long zzc() {
        return this.zzj;
    }

    public final long zzd() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzhfy
    public final void zze(ByteBuffer byteBuffer) {
        zzh(byteBuffer);
        if (zzg() == 1) {
            this.zzg = zzhgf.zza(zzarp.zzf(byteBuffer));
            this.zzh = zzhgf.zza(zzarp.zzf(byteBuffer));
            this.zzi = zzarp.zze(byteBuffer);
            this.zzj = zzarp.zzf(byteBuffer);
        } else {
            this.zzg = zzhgf.zza(zzarp.zze(byteBuffer));
            this.zzh = zzhgf.zza(zzarp.zze(byteBuffer));
            this.zzi = zzarp.zze(byteBuffer);
            this.zzj = zzarp.zze(byteBuffer);
        }
        this.zzk = zzarp.zzb(byteBuffer);
        byteBuffer.get(new byte[2]);
        this.zzl = ((short) ((r1[1] & 255) | ((short) (65280 & (r1[0] << 8))))) / 256.0f;
        zzarp.zzd(byteBuffer);
        zzarp.zze(byteBuffer);
        zzarp.zze(byteBuffer);
        this.zzm = new zzhgk(zzarp.zzb(byteBuffer), zzarp.zzb(byteBuffer), zzarp.zzb(byteBuffer), zzarp.zzb(byteBuffer), zzarp.zza(byteBuffer), zzarp.zza(byteBuffer), zzarp.zza(byteBuffer), zzarp.zzb(byteBuffer), zzarp.zzb(byteBuffer));
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        this.zzn = zzarp.zze(byteBuffer);
    }
}
