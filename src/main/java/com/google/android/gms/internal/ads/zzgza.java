package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgza implements zzhaq {
    private static final zzgza zza = new zzgza();

    private zzgza() {
    }

    public static zzgza zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final zzhap zzb(Class cls) {
        if (!zzgzh.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (zzhap) zzgzh.zzbh(cls.asSubclass(zzgzh.class)).zzbO();
        } catch (Exception e2) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhaq
    public final boolean zzc(Class cls) {
        return zzgzh.class.isAssignableFrom(cls);
    }
}
