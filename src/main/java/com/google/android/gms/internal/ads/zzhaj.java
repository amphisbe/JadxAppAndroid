package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzhaj implements zzhaq {
    private final zzhaq[] zza;

    public zzhaj(zzhaq... zzhaqVarArr) {
        this.zza = zzhaqVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final zzhap zzb(Class cls) {
        for (int i7 = 0; i7 < 2; i7++) {
            zzhaq zzhaqVar = this.zza[i7];
            if (zzhaqVar.zzc(cls)) {
                return zzhaqVar.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final boolean zzc(Class cls) {
        for (int i7 = 0; i7 < 2; i7++) {
            if (this.zza[i7].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
