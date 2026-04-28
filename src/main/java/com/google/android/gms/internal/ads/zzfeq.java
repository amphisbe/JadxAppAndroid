package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "PoolConfigurationCreator")
public final class zzfeq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfeq> CREATOR = new zzfer();
    public final Context zza;
    public final zzfen zzb;

    @SafeParcelable.Field(id = 2)
    public final int zzc;

    @SafeParcelable.Field(id = 3)
    public final int zzd;

    @SafeParcelable.Field(id = 4)
    public final int zze;

    @SafeParcelable.Field(id = 5)
    public final String zzf;
    public final int zzg;
    private final zzfen[] zzh;

    @SafeParcelable.Field(getter = "getFormatInt", id = 1)
    private final int zzi;

    @SafeParcelable.Field(getter = "getPoolDiscardStrategyInt", id = 6)
    private final int zzj;

    @SafeParcelable.Field(getter = "getPrecacheStartTriggerInt", id = 7)
    private final int zzk;
    private final int[] zzl;
    private final int[] zzm;

    @SafeParcelable.Constructor
    public zzfeq(@SafeParcelable.Param(id = 1) int i7, @SafeParcelable.Param(id = 2) int i9, @SafeParcelable.Param(id = 3) int i10, @SafeParcelable.Param(id = 4) int i11, @SafeParcelable.Param(id = 5) String str, @SafeParcelable.Param(id = 6) int i12, @SafeParcelable.Param(id = 7) int i13) {
        zzfen[] zzfenVarArrValues = zzfen.values();
        this.zzh = zzfenVarArrValues;
        int[] iArrZza = zzfeo.zza();
        this.zzl = iArrZza;
        int[] iArrZza2 = zzfep.zza();
        this.zzm = iArrZza2;
        this.zza = null;
        this.zzi = i7;
        this.zzb = zzfenVarArrValues[i7];
        this.zzc = i9;
        this.zzd = i10;
        this.zze = i11;
        this.zzf = str;
        this.zzj = i12;
        this.zzg = iArrZza[i12];
        this.zzk = i13;
        int i14 = iArrZza2[i13];
    }

    public static zzfeq zza(zzfen zzfenVar, Context context) {
        if (zzfenVar == zzfen.Rewarded) {
            return new zzfeq(context, zzfenVar, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgC)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgI)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgK)).intValue(), (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgM), (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgE), (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgG));
        }
        if (zzfenVar == zzfen.Interstitial) {
            return new zzfeq(context, zzfenVar, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgD)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgJ)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgL)).intValue(), (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgN), (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgF), (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgH));
        }
        if (zzfenVar != zzfen.AppOpen) {
            return null;
        }
        return new zzfeq(context, zzfenVar, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgQ)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgS)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgT)).intValue(), (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgO), (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgP), (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgR));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int i9 = this.zzi;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i9);
        SafeParcelWriter.writeInt(parcel, 2, this.zzc);
        SafeParcelWriter.writeInt(parcel, 3, this.zzd);
        SafeParcelWriter.writeInt(parcel, 4, this.zze);
        SafeParcelWriter.writeString(parcel, 5, this.zzf, false);
        SafeParcelWriter.writeInt(parcel, 6, this.zzj);
        SafeParcelWriter.writeInt(parcel, 7, this.zzk);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    private zzfeq(Context context, zzfen zzfenVar, int i7, int i9, int i10, String str, String str2, String str3) {
        int i11;
        this.zzh = zzfen.values();
        this.zzl = zzfeo.zza();
        this.zzm = zzfep.zza();
        this.zza = context;
        this.zzi = zzfenVar.ordinal();
        this.zzb = zzfenVar;
        this.zzc = i7;
        this.zzd = i9;
        this.zze = i10;
        this.zzf = str;
        if ("oldest".equals(str2)) {
            i11 = 1;
        } else {
            i11 = (!"lru".equals(str2) && "lfu".equals(str2)) ? 3 : 2;
        }
        this.zzg = i11;
        this.zzj = i11 - 1;
        "onAdClosed".equals(str3);
        this.zzk = 0;
    }
}
