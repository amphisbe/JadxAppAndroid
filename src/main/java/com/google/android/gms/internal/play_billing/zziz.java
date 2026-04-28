package com.google.android.gms.internal.play_billing;

import com.applovin.impl.N;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zziz {
    public static final /* synthetic */ int zza = 0;
    private static final zzjj zzb;

    static {
        int i7 = zziu.zza;
        zzb = new zzjl();
    }

    public static void zzA(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzC(i7, list, z3);
    }

    public static void zzB(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzE(i7, list, z3);
    }

    public static void zzC(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzJ(i7, list, z3);
    }

    public static void zzD(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzL(i7, list, z3);
    }

    public static boolean zzE(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int zza(List list) {
        int iZzA;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhl) {
            zzhl zzhlVar = (zzhl) list;
            iZzA = 0;
            while (i7 < size) {
                iZzA += zzgr.zzA(zzhlVar.zze(i7));
                i7++;
            }
        } else {
            iZzA = 0;
            while (i7 < size) {
                iZzA += zzgr.zzA(((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
        return iZzA;
    }

    public static int zzb(int i7, List list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgr.zzz(i7 << 3) + 4) * size;
    }

    public static int zzc(List list) {
        return list.size() * 4;
    }

    public static int zzd(int i7, List list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgr.zzz(i7 << 3) + 8) * size;
    }

    public static int zze(List list) {
        return list.size() * 8;
    }

    public static int zzf(List list) {
        int iZzA;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhl) {
            zzhl zzhlVar = (zzhl) list;
            iZzA = 0;
            while (i7 < size) {
                iZzA += zzgr.zzA(zzhlVar.zze(i7));
                i7++;
            }
        } else {
            iZzA = 0;
            while (i7 < size) {
                iZzA += zzgr.zzA(((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
        return iZzA;
    }

    public static int zzg(List list) {
        int iZzA;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzib) {
            zzib zzibVar = (zzib) list;
            iZzA = 0;
            while (i7 < size) {
                iZzA += zzgr.zzA(zzibVar.zze(i7));
                i7++;
            }
        } else {
            iZzA = 0;
            while (i7 < size) {
                iZzA += zzgr.zzA(((Long) list.get(i7)).longValue());
                i7++;
            }
        }
        return iZzA;
    }

    public static int zzh(int i7, Object obj, zzix zzixVar) {
        int i9 = i7 << 3;
        if (!(obj instanceof zzhx)) {
            return zzgr.zzx((zzim) obj, zzixVar) + zzgr.zzz(i9);
        }
        int iZzz = zzgr.zzz(i9);
        int iZza = ((zzhx) obj).zza();
        return N.A(iZza, iZza, iZzz);
    }

    public static int zzi(List list) {
        int iZzz;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhl) {
            zzhl zzhlVar = (zzhl) list;
            iZzz = 0;
            while (i7 < size) {
                int iZze = zzhlVar.zze(i7);
                iZzz += zzgr.zzz((iZze >> 31) ^ (iZze + iZze));
                i7++;
            }
        } else {
            iZzz = 0;
            while (i7 < size) {
                int iIntValue = ((Integer) list.get(i7)).intValue();
                iZzz += zzgr.zzz((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i7++;
            }
        }
        return iZzz;
    }

    public static int zzj(List list) {
        int iZzA;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzib) {
            zzib zzibVar = (zzib) list;
            iZzA = 0;
            while (i7 < size) {
                long jZze = zzibVar.zze(i7);
                iZzA += zzgr.zzA((jZze >> 63) ^ (jZze + jZze));
                i7++;
            }
        } else {
            iZzA = 0;
            while (i7 < size) {
                long jLongValue = ((Long) list.get(i7)).longValue();
                iZzA += zzgr.zzA((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i7++;
            }
        }
        return iZzA;
    }

    public static int zzk(List list) {
        int iZzz;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhl) {
            zzhl zzhlVar = (zzhl) list;
            iZzz = 0;
            while (i7 < size) {
                iZzz += zzgr.zzz(zzhlVar.zze(i7));
                i7++;
            }
        } else {
            iZzz = 0;
            while (i7 < size) {
                iZzz += zzgr.zzz(((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
        return iZzz;
    }

    public static int zzl(List list) {
        int iZzA;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzib) {
            zzib zzibVar = (zzib) list;
            iZzA = 0;
            while (i7 < size) {
                iZzA += zzgr.zzA(zzibVar.zze(i7));
                i7++;
            }
        } else {
            iZzA = 0;
            while (i7 < size) {
                iZzA += zzgr.zzA(((Long) list.get(i7)).longValue());
                i7++;
            }
        }
        return iZzA;
    }

    public static zzjj zzm() {
        return zzb;
    }

    public static Object zzn(Object obj, int i7, int i9, Object obj2, zzjj zzjjVar) {
        Object obj3 = obj2;
        if (obj2 == null) {
            zzhk zzhkVar = (zzhk) obj;
            zzjk zzjkVar = zzhkVar.zzc;
            obj3 = zzjkVar;
            if (zzjkVar == zzjk.zzc()) {
                zzjk zzjkVarZzf = zzjk.zzf();
                zzhkVar.zzc = zzjkVarZzf;
                obj3 = zzjkVarZzf;
            }
        }
        ((zzjk) obj3).zzj(i7 << 3, Long.valueOf(i9));
        return obj3;
    }

    public static void zzo(zzgx zzgxVar, Object obj, Object obj2) {
        if (((zzhh) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzp(zzjj zzjjVar, Object obj, Object obj2) {
        zzhk zzhkVar = (zzhk) obj;
        zzjk zzjkVarZze = zzhkVar.zzc;
        zzjk zzjkVar = ((zzhk) obj2).zzc;
        if (!zzjk.zzc().equals(zzjkVar)) {
            if (zzjk.zzc().equals(zzjkVarZze)) {
                zzjkVarZze = zzjk.zze(zzjkVarZze, zzjkVar);
            } else {
                zzjkVarZze.zzd(zzjkVar);
            }
        }
        zzhkVar.zzc = zzjkVarZze;
    }

    public static void zzq(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzc(i7, list, z3);
    }

    public static void zzr(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzg(i7, list, z3);
    }

    public static void zzs(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzj(i7, list, z3);
    }

    public static void zzt(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzl(i7, list, z3);
    }

    public static void zzu(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzn(i7, list, z3);
    }

    public static void zzv(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzp(i7, list, z3);
    }

    public static void zzw(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzs(i7, list, z3);
    }

    public static void zzx(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzu(i7, list, z3);
    }

    public static void zzy(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzy(i7, list, z3);
    }

    public static void zzz(int i7, List list, zzjw zzjwVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjwVar.zzA(i7, list, z3);
    }
}
