package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class zzry extends zzco {
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private byte[] zzh = zzex.zzb;
    private int zzi;
    private long zzj;

    @Override // com.google.android.gms.internal.ads.zzco, com.google.android.gms.internal.ads.zzcn
    public final ByteBuffer zzb() {
        int i7;
        if (super.zzh() && (i7 = this.zzi) > 0) {
            zzj(i7).put(this.zzh, 0, this.zzi).flip();
            this.zzi = 0;
        }
        return super.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcn
    public final void zze(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i7 = iLimit - iPosition;
        if (i7 == 0) {
            return;
        }
        int iMin = Math.min(i7, this.zzg);
        this.zzj += (long) (iMin / this.zzb.zze);
        this.zzg -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.zzg <= 0) {
            int i9 = i7 - iMin;
            int length = (this.zzi + i9) - this.zzh.length;
            ByteBuffer byteBufferZzj = zzj(length);
            int i10 = this.zzi;
            String str = zzex.zza;
            int iMax = Math.max(0, Math.min(length, i10));
            byteBufferZzj.put(this.zzh, 0, iMax);
            int iMax2 = Math.max(0, Math.min(length - iMax, i9));
            byteBuffer.limit(byteBuffer.position() + iMax2);
            byteBufferZzj.put(byteBuffer);
            byteBuffer.limit(iLimit);
            int i11 = i9 - iMax2;
            int i12 = this.zzi - iMax;
            this.zzi = i12;
            byte[] bArr = this.zzh;
            System.arraycopy(bArr, iMax, bArr, 0, i12);
            byteBuffer.get(this.zzh, this.zzi, i11);
            this.zzi += i11;
            byteBufferZzj.flip();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzco, com.google.android.gms.internal.ads.zzcn
    public final boolean zzh() {
        return super.zzh() && this.zzi == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final zzcl zzi(zzcl zzclVar) throws zzcm {
        if (!zzex.zzK(zzclVar.zzd)) {
            throw new zzcm("Unhandled input format:", zzclVar);
        }
        this.zzf = true;
        return (this.zzd == 0 && this.zze == 0) ? zzcl.zza : zzclVar;
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzk() {
        if (this.zzf) {
            this.zzf = false;
            int i7 = this.zze;
            int i9 = this.zzb.zze;
            this.zzh = new byte[i7 * i9];
            this.zzg = this.zzd * i9;
        }
        this.zzi = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzl() {
        if (this.zzf) {
            int i7 = this.zzi;
            if (i7 > 0) {
                this.zzj += (long) (i7 / this.zzb.zze);
            }
            this.zzi = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzm() {
        this.zzh = zzex.zzb;
    }

    public final long zzo() {
        return this.zzj;
    }

    public final void zzp() {
        this.zzj = 0L;
    }

    public final void zzq(int i7, int i9) {
        this.zzd = i7;
        this.zze = i9;
    }
}
