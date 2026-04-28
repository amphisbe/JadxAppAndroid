package com.google.android.gms.internal.ads;

import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.model.VideoRef;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzhbk extends zzgxz {
    static final int[] zza = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, VideoRef.VALUE_VIDEO_REF_FIRST_SUB_VID, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int zzc;
    private final zzgxz zzd;
    private final zzgxz zze;
    private final int zzf;
    private final int zzg;

    public static zzgxz zzC(zzgxz zzgxzVar, zzgxz zzgxzVar2) {
        if (zzgxzVar2.zzd() == 0) {
            return zzgxzVar;
        }
        if (zzgxzVar.zzd() == 0) {
            return zzgxzVar2;
        }
        int iZzd = zzgxzVar2.zzd() + zzgxzVar.zzd();
        if (iZzd < 128) {
            return zzD(zzgxzVar, zzgxzVar2);
        }
        if (zzgxzVar instanceof zzhbk) {
            zzhbk zzhbkVar = (zzhbk) zzgxzVar;
            zzgxz zzgxzVar3 = zzhbkVar.zze;
            if (zzgxzVar2.zzd() + zzgxzVar3.zzd() < 128) {
                return new zzhbk(zzhbkVar.zzd, zzD(zzgxzVar3, zzgxzVar2));
            }
            zzgxz zzgxzVar4 = zzhbkVar.zzd;
            if (zzgxzVar4.zzf() > zzgxzVar3.zzf() && zzhbkVar.zzg > zzgxzVar2.zzf()) {
                return new zzhbk(zzgxzVar4, new zzhbk(zzgxzVar3, zzgxzVar2));
            }
        }
        return iZzd >= zzc(Math.max(zzgxzVar.zzf(), zzgxzVar2.zzf()) + 1) ? new zzhbk(zzgxzVar, zzgxzVar2) : zzhbh.zza(new zzhbh(null), zzgxzVar, zzgxzVar2);
    }

    private static zzgxz zzD(zzgxz zzgxzVar, zzgxz zzgxzVar2) {
        int iZzd = zzgxzVar.zzd();
        int iZzd2 = zzgxzVar2.zzd();
        byte[] bArr = new byte[iZzd + iZzd2];
        zzgxzVar.zzz(bArr, 0, 0, iZzd);
        zzgxzVar2.zzz(bArr, 0, iZzd, iZzd2);
        return new zzgxw(bArr);
    }

    public static int zzc(int i7) {
        int[] iArr = zza;
        int length = iArr.length;
        if (i7 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i7];
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgxz)) {
            return false;
        }
        zzgxz zzgxzVar = (zzgxz) obj;
        int i7 = this.zzc;
        if (i7 != zzgxzVar.zzd()) {
            return false;
        }
        if (i7 == 0) {
            return true;
        }
        int iZzr = zzr();
        int iZzr2 = zzgxzVar.zzr();
        if (iZzr != 0 && iZzr2 != 0 && iZzr != iZzr2) {
            return false;
        }
        zzhbj zzhbjVar = null;
        zzhbi zzhbiVar = new zzhbi(this, zzhbjVar);
        zzgxv zzgxvVarZza = zzhbiVar.next();
        zzhbi zzhbiVar2 = new zzhbi(zzgxzVar, zzhbjVar);
        zzgxv zzgxvVarZza2 = zzhbiVar2.next();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int iZzd = zzgxvVarZza.zzd() - i9;
            int iZzd2 = zzgxvVarZza2.zzd() - i10;
            int iMin = Math.min(iZzd, iZzd2);
            if (!(i9 == 0 ? zzgxvVarZza.zzg(zzgxvVarZza2, i10, iMin) : zzgxvVarZza2.zzg(zzgxvVarZza, i9, iMin))) {
                return false;
            }
            i11 += iMin;
            if (i11 >= i7) {
                if (i11 == i7) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iZzd) {
                zzgxvVarZza = zzhbiVar.next();
                i9 = 0;
            } else {
                i9 += iMin;
                zzgxvVarZza = zzgxvVarZza;
            }
            if (iMin == iZzd2) {
                zzgxvVarZza2 = zzhbiVar2.next();
                i10 = 0;
            } else {
                i10 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxz, java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new zzhbg(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final byte zza(int i7) {
        zzgxz.zzy(i7, this.zzc);
        return zzb(i7);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final byte zzb(int i7) {
        int i9 = this.zzf;
        return i7 < i9 ? this.zzd.zzb(i7) : this.zze.zzb(i7 - i9);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final void zze(byte[] bArr, int i7, int i9, int i10) {
        int i11 = i7 + i10;
        int i12 = this.zzf;
        if (i11 <= i12) {
            this.zzd.zze(bArr, i7, i9, i10);
        } else {
            if (i7 >= i12) {
                this.zze.zze(bArr, i7 - i12, i9, i10);
                return;
            }
            int i13 = i12 - i7;
            this.zzd.zze(bArr, i7, i9, i13);
            this.zze.zze(bArr, 0, i9 + i13, i10 - i13);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final int zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final boolean zzh() {
        return this.zzc >= zzc(this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final int zzi(int i7, int i9, int i10) {
        int i11 = i9 + i10;
        int i12 = this.zzf;
        if (i11 <= i12) {
            return this.zzd.zzi(i7, i9, i10);
        }
        if (i9 >= i12) {
            return this.zze.zzi(i7, i9 - i12, i10);
        }
        int i13 = i12 - i9;
        return this.zze.zzi(this.zzd.zzi(i7, i9, i13), 0, i10 - i13);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final int zzj(int i7, int i9, int i10) {
        int i11 = i9 + i10;
        int i12 = this.zzf;
        if (i11 <= i12) {
            return this.zzd.zzj(i7, i9, i10);
        }
        if (i9 >= i12) {
            return this.zze.zzj(i7, i9 - i12, i10);
        }
        int i13 = i12 - i9;
        return this.zze.zzj(this.zzd.zzj(i7, i9, i13), 0, i10 - i13);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final zzgxz zzk(int i7, int i9) {
        int i10 = this.zzc;
        int iZzq = zzgxz.zzq(i7, i9, i10);
        if (iZzq == 0) {
            return zzgxz.zzb;
        }
        if (iZzq == i10) {
            return this;
        }
        int i11 = this.zzf;
        if (i9 <= i11) {
            return this.zzd.zzk(i7, i9);
        }
        int i12 = i9 - i11;
        if (i7 >= i11) {
            return this.zze.zzk(i7 - i11, i12);
        }
        zzgxz zzgxzVar = this.zzd;
        return new zzhbk(zzgxzVar.zzk(i7, zzgxzVar.zzd()), this.zze.zzk(0, i12));
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final zzgyf zzl() {
        ArrayList<ByteBuffer> arrayList = new ArrayList();
        byte b8 = 0;
        zzhbi zzhbiVar = new zzhbi(this, null);
        while (zzhbiVar.hasNext()) {
            arrayList.add(zzhbiVar.next().zzn());
        }
        int i7 = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : arrayList) {
            iRemaining += byteBuffer.remaining();
            i7 = byteBuffer.hasArray() ? i7 | 1 : byteBuffer.isDirect() ? i7 | 2 : i7 | 4;
        }
        return i7 == 2 ? new zzgyb(arrayList, iRemaining, true, b8 == true ? 1 : 0) : zzgyf.zzG(new zzgzx(arrayList), 4096);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final String zzm(Charset charset) {
        return new String(zzA(), charset);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final ByteBuffer zzn() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final void zzo(zzgxq zzgxqVar) throws IOException {
        this.zzd.zzo(zzgxqVar);
        this.zze.zzo(zzgxqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final boolean zzp() {
        zzgxz zzgxzVar = this.zzd;
        zzgxz zzgxzVar2 = this.zze;
        return zzgxzVar2.zzj(zzgxzVar.zzj(0, 0, this.zzf), 0, zzgxzVar2.zzd()) == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    /* JADX INFO: renamed from: zzs */
    public final zzgxu iterator() {
        return new zzhbg(this);
    }

    private zzhbk(zzgxz zzgxzVar, zzgxz zzgxzVar2) {
        this.zzd = zzgxzVar;
        this.zze = zzgxzVar2;
        int iZzd = zzgxzVar.zzd();
        this.zzf = iZzd;
        this.zzc = zzgxzVar2.zzd() + iZzd;
        this.zzg = Math.max(zzgxzVar.zzf(), zzgxzVar2.zzf()) + 1;
    }
}
