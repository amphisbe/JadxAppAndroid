package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgtx extends zzgzh implements zzhat {
    private static final zzgtx zza;
    private static volatile zzhba zzb;
    private int zzc;
    private int zzd;

    static {
        zzgtx zzgtxVar = new zzgtx();
        zza = zzgtxVar;
        zzgzh.zzbZ(zzgtx.class, zzgtxVar);
    }

    private zzgtx() {
    }

    public static zzgtv zzc() {
        return (zzgtv) zza.zzaZ();
    }

    public static zzgtx zzf() {
        return zza;
    }

    public final int zza() {
        return this.zzd;
    }

    public final zzgto zzb() {
        int i7 = this.zzc;
        zzgto zzgtoVar = i7 != 0 ? i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? i7 != 5 ? null : zzgto.SHA224 : zzgto.SHA512 : zzgto.SHA256 : zzgto.SHA384 : zzgto.SHA1 : zzgto.UNKNOWN_HASH;
        return zzgtoVar == null ? zzgto.UNRECOGNIZED : zzgtoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    public final Object zzdd(zzgzg zzgzgVar, Object obj, Object obj2) {
        int iOrdinal = zzgzgVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzgzh.zzbQ(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzgtx();
        }
        zzgtw zzgtwVar = null;
        if (iOrdinal == 4) {
            return new zzgtv(zzgtwVar);
        }
        if (iOrdinal == 5) {
            return zza;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhba zzgzcVar = zzb;
        if (zzgzcVar == null) {
            synchronized (zzgtx.class) {
                try {
                    zzgzcVar = zzb;
                    if (zzgzcVar == null) {
                        zzgzcVar = new zzgzc(zza);
                        zzb = zzgzcVar;
                    }
                } finally {
                }
            }
        }
        return zzgzcVar;
    }
}
