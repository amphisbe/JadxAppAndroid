package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.kuaishou.weapon.p0.t;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzakw implements zzafb {
    private final zzafb zza;
    private final zzakr zzb;

    @Nullable
    private zzakt zzg;
    private zzz zzh;
    private boolean zzi;
    private int zzd = 0;
    private int zze = 0;
    private byte[] zzf = zzex.zzb;
    private final zzen zzc = new zzen();

    public zzakw(zzafb zzafbVar, zzakr zzakrVar) {
        this.zza = zzafbVar;
        this.zzb = zzakrVar;
    }

    public static /* synthetic */ void zza(zzakw zzakwVar, long j, int i7, zzakl zzaklVar) {
        zzdd.zzb(zzakwVar.zzh);
        zzfyq zzfyqVar = zzaklVar.zza;
        long j9 = zzaklVar.zzc;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(zzfyqVar.size());
        Iterator<E> it = zzfyqVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzcu) it.next()).zza());
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(t.j, arrayList);
        bundle.putLong("d", j9);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        zzen zzenVar = zzakwVar.zzc;
        int length = bArrMarshall.length;
        zzenVar.zzJ(bArrMarshall, length);
        zzafb zzafbVar = zzakwVar.zza;
        zzafbVar.zzr(zzenVar, length);
        long j10 = zzaklVar.zzb;
        if (j10 == -9223372036854775807L) {
            zzdd.zzf(zzakwVar.zzh.zzt == Long.MAX_VALUE);
        } else {
            long j11 = zzakwVar.zzh.zzt;
            j = j11 == Long.MAX_VALUE ? j + j10 : j10 + j11;
        }
        zzafbVar.zzt(j, i7 | 1, length, 0, null);
    }

    private final void zzc(int i7) {
        int length = this.zzf.length;
        int i9 = this.zze;
        if (length - i9 >= i7) {
            return;
        }
        int i10 = i9 - this.zzd;
        int iMax = Math.max(i10 + i10, i7 + i10);
        byte[] bArr = this.zzf;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.zzd, bArr2, 0, i10);
        this.zzd = 0;
        this.zze = i10;
        this.zzf = bArr2;
    }

    public final void zzb(boolean z3) {
        this.zzi = true;
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final /* synthetic */ int zzf(zzl zzlVar, int i7, boolean z3) {
        return zzaez.zza(this, zzlVar, i7, z3);
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final int zzg(zzl zzlVar, int i7, boolean z3, int i9) throws IOException {
        if (this.zzg == null) {
            return this.zza.zzg(zzlVar, i7, z3, 0);
        }
        zzc(i7);
        int iZza = zzlVar.zza(this.zzf, this.zze, i7);
        if (iZza != -1) {
            this.zze += iZza;
            return iZza;
        }
        if (z3) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final /* synthetic */ void zzl(long j) {
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final void zzm(zzz zzzVar) {
        String str = zzzVar.zzo;
        str.getClass();
        zzdd.zzd(zzay.zzb(str) == 3);
        if (!zzzVar.equals(this.zzh)) {
            this.zzh = zzzVar;
            zzakr zzakrVar = this.zzb;
            this.zzg = zzakrVar.zzc(zzzVar) ? zzakrVar.zzb(zzzVar) : null;
        }
        if (this.zzg == null) {
            this.zza.zzm(zzzVar);
            return;
        }
        zzafb zzafbVar = this.zza;
        zzx zzxVarZzb = zzzVar.zzb();
        zzxVarZzb.zzah("application/x-media3-cues");
        zzxVarZzb.zzE(str);
        zzxVarZzb.zzal(Long.MAX_VALUE);
        zzxVarZzb.zzI(this.zzb.zza(zzzVar));
        zzafbVar.zzm(zzxVarZzb.zzan());
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final /* synthetic */ void zzr(zzen zzenVar, int i7) {
        zzaez.zzb(this, zzenVar, i7);
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final void zzs(zzen zzenVar, int i7, int i9) {
        if (this.zzg == null) {
            this.zza.zzs(zzenVar, i7, i9);
            return;
        }
        zzc(i7);
        zzenVar.zzH(this.zzf, this.zze, i7);
        this.zze += i7;
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final void zzt(final long j, final int i7, int i9, int i10, @Nullable zzafa zzafaVar) {
        if (this.zzg == null) {
            this.zza.zzt(j, i7, i9, i10, zzafaVar);
            return;
        }
        zzdd.zze(zzafaVar == null, "DRM on subtitles is not supported");
        int i11 = (this.zze - i10) - i9;
        try {
            this.zzg.zza(this.zzf, i11, i9, zzaks.zza(), new zzdn() { // from class: com.google.android.gms.internal.ads.zzakv
                @Override // com.google.android.gms.internal.ads.zzdn
                public final void zza(Object obj) {
                    zzakw.zza(this.zza, j, i7, (zzakl) obj);
                }
            });
        } catch (RuntimeException e2) {
            if (!this.zzi) {
                throw e2;
            }
            zzea.zzg("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e2);
        }
        int i12 = i11 + i9;
        this.zzd = i12;
        if (i12 == this.zze) {
            this.zzd = 0;
            this.zze = 0;
        }
    }
}
