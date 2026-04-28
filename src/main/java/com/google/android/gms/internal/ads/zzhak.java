package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzhak implements zzhbm {
    private static final zzhaq zza = new zzhai();
    private final zzhaq zzb;

    public zzhak() {
        zzgza zzgzaVarZza = zzgza.zza();
        int i7 = zzhbc.zza;
        zzhaj zzhajVar = new zzhaj(zzgzaVarZza, zza);
        byte[] bArr = zzgzu.zzb;
        this.zzb = zzhajVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbm
    public final zzhbl zza(Class cls) {
        int i7 = zzhbn.zza;
        if (!zzgzh.class.isAssignableFrom(cls)) {
            int i9 = zzhbc.zza;
        }
        zzhap zzhapVarZzb = this.zzb.zzb(cls);
        if (zzhapVarZzb.zzb()) {
            int i10 = zzhbc.zza;
            return zzhaw.zzc(zzhbn.zzm(), zzgyu.zza(), zzhapVarZzb.zza());
        }
        int i11 = zzhbc.zza;
        return zzhav.zzm(cls, zzhapVarZzb, zzhaz.zza(), zzhag.zza(), zzhbn.zzm(), zzhapVarZzb.zzc() + (-1) != 1 ? zzgyu.zza() : null, zzhao.zza());
    }
}
