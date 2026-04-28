package com.google.android.gms.internal.ads;

import com.applovin.impl.N;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzhbn {
    public static final /* synthetic */ int zza = 0;
    private static final zzhbx zzb;

    static {
        int i7 = zzhbc.zza;
        zzb = new zzhbz();
    }

    public static void zzA(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzu(i7, list, z3);
    }

    public static void zzB(int i7, List list, zzhcm zzhcmVar, zzhbl zzhblVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            ((zzgyn) zzhcmVar).zzv(i7, list.get(i9), zzhblVar);
        }
    }

    public static void zzC(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzy(i7, list, z3);
    }

    public static void zzD(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzA(i7, list, z3);
    }

    public static void zzE(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzC(i7, list, z3);
    }

    public static void zzF(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzE(i7, list, z3);
    }

    public static void zzG(int i7, List list, zzhcm zzhcmVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzH(i7, list);
    }

    public static void zzH(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzJ(i7, list, z3);
    }

    public static void zzI(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzL(i7, list, z3);
    }

    public static boolean zzJ(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int zza(List list) {
        int iZzE;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgzi) {
            zzgzi zzgziVar = (zzgzi) list;
            iZzE = 0;
            while (i7 < size) {
                iZzE += zzgym.zzE(zzgziVar.zzd(i7));
                i7++;
            }
        } else {
            iZzE = 0;
            while (i7 < size) {
                iZzE += zzgym.zzE(((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
        return iZzE;
    }

    public static int zzb(int i7, List list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgym.zzD(i7 << 3) + 4) * size;
    }

    public static int zzc(List list) {
        return list.size() * 4;
    }

    public static int zzd(int i7, List list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgym.zzD(i7 << 3) + 8) * size;
    }

    public static int zze(List list) {
        return list.size() * 8;
    }

    public static int zzf(List list) {
        int iZzE;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgzi) {
            zzgzi zzgziVar = (zzgzi) list;
            iZzE = 0;
            while (i7 < size) {
                iZzE += zzgym.zzE(zzgziVar.zzd(i7));
                i7++;
            }
        } else {
            iZzE = 0;
            while (i7 < size) {
                iZzE += zzgym.zzE(((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
        return iZzE;
    }

    public static int zzg(List list) {
        int iZzE;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhah) {
            zzhah zzhahVar = (zzhah) list;
            iZzE = 0;
            while (i7 < size) {
                iZzE += zzgym.zzE(zzhahVar.zza(i7));
                i7++;
            }
        } else {
            iZzE = 0;
            while (i7 < size) {
                iZzE += zzgym.zzE(((Long) list.get(i7)).longValue());
                i7++;
            }
        }
        return iZzE;
    }

    public static int zzh(int i7, Object obj, zzhbl zzhblVar) {
        int i9 = i7 << 3;
        if (!(obj instanceof zzhad)) {
            return zzgym.zzA((zzhas) obj, zzhblVar) + zzgym.zzD(i9);
        }
        int iZzD = zzgym.zzD(i9);
        int iZza = ((zzhad) obj).zza();
        return N.b(iZza, iZza, iZzD);
    }

    public static int zzi(List list) {
        int iZzD;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgzi) {
            zzgzi zzgziVar = (zzgzi) list;
            iZzD = 0;
            while (i7 < size) {
                int iZzd = zzgziVar.zzd(i7);
                iZzD += zzgym.zzD((iZzd >> 31) ^ (iZzd + iZzd));
                i7++;
            }
        } else {
            iZzD = 0;
            while (i7 < size) {
                int iIntValue = ((Integer) list.get(i7)).intValue();
                iZzD += zzgym.zzD((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i7++;
            }
        }
        return iZzD;
    }

    public static int zzj(List list) {
        int iZzE;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhah) {
            zzhah zzhahVar = (zzhah) list;
            iZzE = 0;
            while (i7 < size) {
                long jZza = zzhahVar.zza(i7);
                iZzE += zzgym.zzE((jZza >> 63) ^ (jZza + jZza));
                i7++;
            }
        } else {
            iZzE = 0;
            while (i7 < size) {
                long jLongValue = ((Long) list.get(i7)).longValue();
                iZzE += zzgym.zzE((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i7++;
            }
        }
        return iZzE;
    }

    public static int zzk(List list) {
        int iZzD;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgzi) {
            zzgzi zzgziVar = (zzgzi) list;
            iZzD = 0;
            while (i7 < size) {
                iZzD += zzgym.zzD(zzgziVar.zzd(i7));
                i7++;
            }
        } else {
            iZzD = 0;
            while (i7 < size) {
                iZzD += zzgym.zzD(((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
        return iZzD;
    }

    public static int zzl(List list) {
        int iZzE;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhah) {
            zzhah zzhahVar = (zzhah) list;
            iZzE = 0;
            while (i7 < size) {
                iZzE += zzgym.zzE(zzhahVar.zza(i7));
                i7++;
            }
        } else {
            iZzE = 0;
            while (i7 < size) {
                iZzE += zzgym.zzE(((Long) list.get(i7)).longValue());
                i7++;
            }
        }
        return iZzE;
    }

    public static zzhbx zzm() {
        return zzb;
    }

    public static Object zzn(Object obj, int i7, List list, zzgzn zzgznVar, Object obj2, zzhbx zzhbxVar) {
        if (zzgznVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i9 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                Integer num = (Integer) list.get(i10);
                int iIntValue = num.intValue();
                if (zzgznVar.zza(iIntValue)) {
                    if (i10 != i9) {
                        list.set(i9, num);
                    }
                    i9++;
                } else {
                    obj2 = zzo(obj, i7, iIntValue, obj2, zzhbxVar);
                }
            }
            if (i9 != size) {
                list.subList(i9, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!zzgznVar.zza(iIntValue2)) {
                    obj2 = zzo(obj, i7, iIntValue2, obj2, zzhbxVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    public static Object zzo(Object obj, int i7, int i9, Object obj2, zzhbx zzhbxVar) {
        if (obj2 == null) {
            obj2 = zzhbxVar.zza(obj);
        }
        zzhbxVar.zzh(obj2, i7, i9);
        return obj2;
    }

    public static void zzp(zzgys zzgysVar, Object obj, Object obj2) {
        if (((zzgzd) obj2).zza.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzq(zzhbx zzhbxVar, Object obj, Object obj2) {
        zzgzh zzgzhVar = (zzgzh) obj;
        zzhby zzhbyVarZze = zzgzhVar.zzt;
        zzhby zzhbyVar = ((zzgzh) obj2).zzt;
        if (!zzhby.zzc().equals(zzhbyVar)) {
            if (zzhby.zzc().equals(zzhbyVarZze)) {
                zzhbyVarZze = zzhby.zze(zzhbyVarZze, zzhbyVar);
            } else {
                zzhbyVarZze.zzd(zzhbyVar);
            }
        }
        zzgzhVar.zzt = zzhbyVarZze;
    }

    public static void zzr(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzc(i7, list, z3);
    }

    public static void zzs(int i7, List list, zzhcm zzhcmVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zze(i7, list);
    }

    public static void zzt(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzg(i7, list, z3);
    }

    public static void zzu(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzj(i7, list, z3);
    }

    public static void zzv(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzl(i7, list, z3);
    }

    public static void zzw(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzn(i7, list, z3);
    }

    public static void zzx(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzp(i7, list, z3);
    }

    public static void zzy(int i7, List list, zzhcm zzhcmVar, zzhbl zzhblVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            ((zzgyn) zzhcmVar).zzq(i7, list.get(i9), zzhblVar);
        }
    }

    public static void zzz(int i7, List list, zzhcm zzhcmVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhcmVar.zzs(i7, list, z3);
    }
}
