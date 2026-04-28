package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbah {
    private final int zza;
    private final zzbae zzb = new zzbaj();

    public zzbah(int i7) {
        this.zza = i7;
    }

    public final String zza(ArrayList arrayList) {
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            sb2.append(((String) arrayList.get(i7)).toLowerCase(Locale.US));
            sb2.append('\n');
        }
        String[] strArrSplit = sb2.toString().split("\n");
        if (strArrSplit.length == 0) {
            return "";
        }
        zzbag zzbagVar = new zzbag();
        int i9 = this.zza;
        PriorityQueue priorityQueue = new PriorityQueue(i9, new zzbaf(this));
        for (String str : strArrSplit) {
            String[] strArrZzb = zzbai.zzb(str, false);
            if (strArrZzb.length != 0) {
                zzbam.zzc(strArrZzb, i9, 6, priorityQueue);
            }
        }
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            try {
                zzbagVar.zzb.write(this.zzb.zzb(((zzbal) it.next()).zzb));
            } catch (IOException e2) {
                int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("Error while writing hash to byteStream", e2);
            }
        }
        return zzbagVar.toString();
    }
}
