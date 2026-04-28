package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzlw {
    private static final zzmk<?, ?> zza = new zzmm();

    public static int zza(int i7, List<?> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzjc.zzb(i7, true) * size;
    }

    public static int zzb(int i7, List<Integer> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjc.zzi(i7) * size) + zzb(list);
    }

    public static int zzc(int i7, List<?> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzjc.zzf(i7, 0) * size;
    }

    public static int zzd(int i7, List<?> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzjc.zzc(i7, 0L) * size;
    }

    public static int zze(int i7, List<Integer> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjc.zzi(i7) * size) + zze(list);
    }

    public static int zzf(int i7, List<Long> list, boolean z3) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzjc.zzi(i7) * list.size()) + zzf(list);
    }

    public static int zzg(int i7, List<Integer> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjc.zzi(i7) * size) + zzg(list);
    }

    public static int zzh(int i7, List<Long> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjc.zzi(i7) * size) + zzh(list);
    }

    public static int zzi(int i7, List<Integer> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjc.zzi(i7) * size) + zzi(list);
    }

    public static int zzj(int i7, List<Long> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjc.zzi(i7) * size) + zzj(list);
    }

    public static void zzk(int i7, List<Integer> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzk(i7, list, z3);
    }

    public static void zzl(int i7, List<Long> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzl(i7, list, z3);
    }

    public static void zzm(int i7, List<Integer> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzm(i7, list, z3);
    }

    public static void zzn(int i7, List<Long> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzn(i7, list, z3);
    }

    public static int zza(List<?> list) {
        return list.size();
    }

    public static int zzc(List<?> list) {
        return list.size() << 2;
    }

    public static int zzd(List<?> list) {
        return list.size() << 3;
    }

    public static int zza(int i7, List<zzik> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzi = zzjc.zzi(i7) * size;
        for (int i9 = 0; i9 < list.size(); i9++) {
            iZzi += zzjc.zzb(list.get(i9));
        }
        return iZzi;
    }

    public static int zzb(List<Integer> list) {
        int iZzd;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjw) {
            zzjw zzjwVar = (zzjw) list;
            iZzd = 0;
            while (i7 < size) {
                iZzd += zzjc.zzd(zzjwVar.zzb(i7));
                i7++;
            }
        } else {
            iZzd = 0;
            while (i7 < size) {
                iZzd += zzjc.zzd(list.get(i7).intValue());
                i7++;
            }
        }
        return iZzd;
    }

    public static void zzc(int i7, List<Integer> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzc(i7, list, z3);
    }

    public static void zzd(int i7, List<Integer> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzd(i7, list, z3);
    }

    public static int zze(List<Integer> list) {
        int iZzf;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjw) {
            zzjw zzjwVar = (zzjw) list;
            iZzf = 0;
            while (i7 < size) {
                iZzf += zzjc.zzf(zzjwVar.zzb(i7));
                i7++;
            }
        } else {
            iZzf = 0;
            while (i7 < size) {
                iZzf += zzjc.zzf(list.get(i7).intValue());
                i7++;
            }
        }
        return iZzf;
    }

    public static int zzf(List<Long> list) {
        int iZzd;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkn) {
            zzkn zzknVar = (zzkn) list;
            iZzd = 0;
            while (i7 < size) {
                iZzd += zzjc.zzd(zzknVar.zzb(i7));
                i7++;
            }
        } else {
            iZzd = 0;
            while (i7 < size) {
                iZzd += zzjc.zzd(list.get(i7).longValue());
                i7++;
            }
        }
        return iZzd;
    }

    public static int zzg(List<Integer> list) {
        int iZzh;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjw) {
            zzjw zzjwVar = (zzjw) list;
            iZzh = 0;
            while (i7 < size) {
                iZzh += zzjc.zzh(zzjwVar.zzb(i7));
                i7++;
            }
        } else {
            iZzh = 0;
            while (i7 < size) {
                iZzh += zzjc.zzh(list.get(i7).intValue());
                i7++;
            }
        }
        return iZzh;
    }

    public static int zzh(List<Long> list) {
        int iZzf;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkn) {
            zzkn zzknVar = (zzkn) list;
            iZzf = 0;
            while (i7 < size) {
                iZzf += zzjc.zzf(zzknVar.zzb(i7));
                i7++;
            }
        } else {
            iZzf = 0;
            while (i7 < size) {
                iZzf += zzjc.zzf(list.get(i7).longValue());
                i7++;
            }
        }
        return iZzf;
    }

    public static int zzi(List<Integer> list) {
        int iZzj;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjw) {
            zzjw zzjwVar = (zzjw) list;
            iZzj = 0;
            while (i7 < size) {
                iZzj += zzjc.zzj(zzjwVar.zzb(i7));
                i7++;
            }
        } else {
            iZzj = 0;
            while (i7 < size) {
                iZzj += zzjc.zzj(list.get(i7).intValue());
                i7++;
            }
        }
        return iZzj;
    }

    public static int zzj(List<Long> list) {
        int iZzg;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkn) {
            zzkn zzknVar = (zzkn) list;
            iZzg = 0;
            while (i7 < size) {
                iZzg += zzjc.zzg(zzknVar.zzb(i7));
                i7++;
            }
        } else {
            iZzg = 0;
            while (i7 < size) {
                iZzg += zzjc.zzg(list.get(i7).longValue());
                i7++;
            }
        }
        return iZzg;
    }

    public static int zza(int i7, List<zzlc> list, zzlu<?> zzluVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzb = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iZzb += zzjc.zzb(i7, list.get(i9), zzluVar);
        }
        return iZzb;
    }

    public static int zzb(int i7, List<?> list, zzlu<?> zzluVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzi = zzjc.zzi(i7) * size;
        for (int i9 = 0; i9 < size; i9++) {
            Object obj = list.get(i9);
            if (obj instanceof zzkk) {
                iZza = zzjc.zza((zzkk) obj);
            } else {
                iZza = zzjc.zza((zzlc) obj, zzluVar);
            }
            iZzi = iZza + iZzi;
        }
        return iZzi;
    }

    public static void zze(int i7, List<Long> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zze(i7, list, z3);
    }

    public static void zzf(int i7, List<Float> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzf(i7, list, z3);
    }

    public static void zzg(int i7, List<Integer> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzg(i7, list, z3);
    }

    public static void zzh(int i7, List<Long> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzh(i7, list, z3);
    }

    public static void zzi(int i7, List<Integer> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzi(i7, list, z3);
    }

    public static void zzj(int i7, List<Long> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzj(i7, list, z3);
    }

    public static int zza(int i7, Object obj, zzlu<?> zzluVar) {
        if (obj instanceof zzkk) {
            return zzjc.zzb(i7, (zzkk) obj);
        }
        return zzjc.zzc(i7, (zzlc) obj, zzluVar);
    }

    public static zzmk<?, ?> zza() {
        return zza;
    }

    public static <UT, UB> UB zza(Object obj, int i7, List<Integer> list, zzjx zzjxVar, UB ub, zzmk<UT, UB> zzmkVar) {
        if (zzjxVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i9 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                Integer num = list.get(i10);
                int iIntValue = num.intValue();
                if (zzjxVar.zza(iIntValue)) {
                    if (i10 != i9) {
                        list.set(i9, num);
                    }
                    i9++;
                } else {
                    ub = (UB) zza(obj, i7, iIntValue, ub, zzmkVar);
                }
            }
            if (i9 != size) {
                list.subList(i9, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!zzjxVar.zza(iIntValue2)) {
                    ub = (UB) zza(obj, i7, iIntValue2, ub, zzmkVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    public static int zzb(int i7, List<?> list) {
        int iZzb;
        int iZzb2;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzi = zzjc.zzi(i7) * size;
        if (list instanceof zzkj) {
            zzkj zzkjVar = (zzkj) list;
            while (i9 < size) {
                Object objZza = zzkjVar.zza(i9);
                if (objZza instanceof zzik) {
                    iZzb2 = zzjc.zzb((zzik) objZza);
                } else {
                    iZzb2 = zzjc.zzb((String) objZza);
                }
                iZzi = iZzb2 + iZzi;
                i9++;
            }
        } else {
            while (i9 < size) {
                Object obj = list.get(i9);
                if (obj instanceof zzik) {
                    iZzb = zzjc.zzb((zzik) obj);
                } else {
                    iZzb = zzjc.zzb((String) obj);
                }
                iZzi = iZzb + iZzi;
                i9++;
            }
        }
        return iZzi;
    }

    public static <UT, UB> UB zza(Object obj, int i7, int i9, UB ub, zzmk<UT, UB> zzmkVar) {
        if (ub == null) {
            ub = zzmkVar.zzc(obj);
        }
        zzmkVar.zzb(ub, i7, i9);
        return ub;
    }

    public static void zzb(int i7, List<Double> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzb(i7, list, z3);
    }

    public static <T, FT extends zzjo<FT>> void zza(zzji<FT> zzjiVar, T t10, T t11) {
        zzjm<T> zzjmVarZza = zzjiVar.zza(t11);
        if (zzjmVarZza.zza.isEmpty()) {
            return;
        }
        zzjiVar.zzb(t10).zza((zzjm) zzjmVarZza);
    }

    public static void zzb(int i7, List<?> list, zznb zznbVar, zzlu<?> zzluVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzb(i7, list, (zzlu) zzluVar);
    }

    public static void zzb(int i7, List<String> list, zznb zznbVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zzb(i7, list);
    }

    public static <T> void zza(zzkv zzkvVar, T t10, T t11, long j) {
        zzml.zza(t10, j, zzkvVar.zza(zzml.zze(t10, j), zzml.zze(t11, j)));
    }

    public static <T, UT, UB> void zza(zzmk<UT, UB> zzmkVar, T t10, T t11) {
        zzmkVar.zzc(t10, zzmkVar.zza(zzmkVar.zzd(t10), zzmkVar.zzd(t11)));
    }

    public static void zza(Class<?> cls) {
        zzjt.class.isAssignableFrom(cls);
    }

    public static void zza(int i7, List<Boolean> list, zznb zznbVar, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zza(i7, list, z3);
    }

    public static void zza(int i7, List<zzik> list, zznb zznbVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zza(i7, list);
    }

    public static void zza(int i7, List<?> list, zznb zznbVar, zzlu<?> zzluVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznbVar.zza(i7, list, (zzlu) zzluVar);
    }

    public static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
