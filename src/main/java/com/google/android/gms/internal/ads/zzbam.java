package com.google.android.gms.internal.ads;

import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbam {
    public static long zza(long j, int i7) {
        if (i7 == 1) {
            return j;
        }
        int i9 = i7 >> 1;
        long j9 = (j * j) % 1073807359;
        return (i7 & 1) == 0 ? zza(j9, i9) % 1073807359 : ((zza(j9, i9) % 1073807359) * j) % 1073807359;
    }

    public static String zzb(String[] strArr, int i7, int i9) {
        int i10 = i9 + i7;
        if (strArr.length < i10) {
            int i11 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to construct shingle");
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i12 = i10 - 1;
            if (i7 >= i12) {
                sb2.append(strArr[i12]);
                return sb2.toString();
            }
            sb2.append(strArr[i7]);
            sb2.append(' ');
            i7++;
        }
    }

    public static void zzc(String[] strArr, int i7, int i9, PriorityQueue priorityQueue) {
        int length = strArr.length;
        if (length < 6) {
            zzd(i7, zze(strArr, 0, length), zzb(strArr, 0, length), length, priorityQueue);
            return;
        }
        long jZze = zze(strArr, 0, 6);
        zzd(i7, jZze, zzb(strArr, 0, 6), 6, priorityQueue);
        int i10 = 1;
        while (true) {
            int length2 = strArr.length;
            if (i10 >= length2 - 5) {
                return;
            }
            long jZza = zzbai.zza(strArr[i10 - 1]);
            long jZza2 = zzbai.zza(strArr[i10 + 5]);
            String strZzb = zzb(strArr, i10, 6);
            jZze = (((jZza2 + 2147483647L) % 1073807359) + (((((jZze + 1073807359) - ((((jZza + 2147483647L) % 1073807359) * zza(16785407L, 5)) % 1073807359)) % 1073807359) * 16785407) % 1073807359)) % 1073807359;
            zzd(i7, jZze, strZzb, length2, priorityQueue);
            i10++;
        }
    }

    public static void zzd(int i7, long j, String str, int i9, PriorityQueue priorityQueue) {
        zzbal zzbalVar = new zzbal(j, str, i9);
        if ((priorityQueue.size() != i7 || (((zzbal) priorityQueue.peek()).zzc <= zzbalVar.zzc && ((zzbal) priorityQueue.peek()).zza <= zzbalVar.zza)) && !priorityQueue.contains(zzbalVar)) {
            priorityQueue.add(zzbalVar);
            if (priorityQueue.size() > i7) {
                priorityQueue.poll();
            }
        }
    }

    private static long zze(String[] strArr, int i7, int i9) {
        long jZza = (((long) zzbai.zza(strArr[0])) + 2147483647L) % 1073807359;
        for (int i10 = 1; i10 < i9; i10++) {
            jZza = (((((long) zzbai.zza(strArr[i10])) + 2147483647L) % 1073807359) + ((jZza * 16785407) % 1073807359)) % 1073807359;
        }
        return jZza;
    }
}
