package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgym extends zzgxq {
    private static final Logger zza = Logger.getLogger(zzgym.class.getName());
    private static final boolean zzb = zzhce.zzA();
    public static final /* synthetic */ int zzf = 0;
    zzgyn zze;

    private zzgym() {
        throw null;
    }

    public static int zzA(zzhas zzhasVar, zzhbl zzhblVar) {
        int iZzaM = ((zzgxi) zzhasVar).zzaM(zzhblVar);
        return zzD(iZzaM) + iZzaM;
    }

    public static int zzB(int i7) {
        if (i7 > 4096) {
            return 4096;
        }
        return i7;
    }

    public static int zzC(String str) {
        int length;
        try {
            length = zzhcj.zze(str);
        } catch (zzhci unused) {
            length = str.getBytes(zzgzu.zza).length;
        }
        return zzD(length) + length;
    }

    public static int zzD(int i7) {
        return (352 - (Integer.numberOfLeadingZeros(i7) * 9)) >>> 6;
    }

    public static int zzE(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    @Deprecated
    public static int zzy(int i7, zzhas zzhasVar, zzhbl zzhblVar) {
        int iZzD = zzD(i7 << 3);
        return ((zzgxi) zzhasVar).zzaM(zzhblVar) + iZzD + iZzD;
    }

    public static int zzz(zzhas zzhasVar) {
        int iZzaY = zzhasVar.zzaY();
        return zzD(iZzaY) + iZzaY;
    }

    public final void zzF() {
        if (zzb() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zzG(String str, zzhci zzhciVar) throws IOException {
        zza.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzhciVar);
        byte[] bytes = str.getBytes(zzgzu.zza);
        try {
            int length = bytes.length;
            zzu(length);
            zza(bytes, 0, length);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgyj(e2);
        }
    }

    public abstract void zzK() throws IOException;

    public abstract void zzL(byte b8) throws IOException;

    public abstract void zzM(int i7, boolean z3) throws IOException;

    public abstract void zzN(int i7, zzgxz zzgxzVar) throws IOException;

    @Override // com.google.android.gms.internal.ads.zzgxq
    public abstract void zza(byte[] bArr, int i7, int i9) throws IOException;

    public abstract int zzb();

    public abstract void zzh(int i7, int i9) throws IOException;

    public abstract void zzi(int i7) throws IOException;

    public abstract void zzj(int i7, long j) throws IOException;

    public abstract void zzk(long j) throws IOException;

    public abstract void zzl(int i7, int i9) throws IOException;

    public abstract void zzm(int i7) throws IOException;

    public abstract void zzn(int i7, zzhas zzhasVar, zzhbl zzhblVar) throws IOException;

    public abstract void zzo(int i7, zzhas zzhasVar) throws IOException;

    public abstract void zzp(int i7, zzgxz zzgxzVar) throws IOException;

    public abstract void zzq(int i7, String str) throws IOException;

    public abstract void zzs(int i7, int i9) throws IOException;

    public abstract void zzt(int i7, int i9) throws IOException;

    public abstract void zzu(int i7) throws IOException;

    public abstract void zzv(int i7, long j) throws IOException;

    public abstract void zzw(long j) throws IOException;

    public /* synthetic */ zzgym(zzgyl zzgylVar) {
    }
}
