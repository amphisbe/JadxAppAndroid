package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzjf implements zznb {
    private final zzjc zza;

    private zzjf(zzjc zzjcVar) {
        zzjc zzjcVar2 = (zzjc) zzjv.zza(zzjcVar, "output");
        this.zza = zzjcVar2;
        zzjcVar2.zza = this;
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final int zza() {
        return 1;
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzb(int i7, List<Double> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzje)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzb(i7, list.get(i9).doubleValue());
                    i9++;
                }
                return;
            }
            this.zza.zzc(i7, 2);
            int iZza = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZza += zzjc.zza(list.get(i10).doubleValue());
            }
            this.zza.zzc(iZza);
            while (i9 < list.size()) {
                this.zza.zzb(list.get(i9).doubleValue());
                i9++;
            }
            return;
        }
        zzje zzjeVar = (zzje) list;
        if (!z3) {
            while (i9 < zzjeVar.size()) {
                this.zza.zzb(i7, zzjeVar.zzb(i9));
                i9++;
            }
            return;
        }
        this.zza.zzc(i7, 2);
        int iZza2 = 0;
        for (int i11 = 0; i11 < zzjeVar.size(); i11++) {
            iZza2 += zzjc.zza(zzjeVar.zzb(i11));
        }
        this.zza.zzc(iZza2);
        while (i9 < zzjeVar.size()) {
            this.zza.zzb(zzjeVar.zzb(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzc(int i7, List<Integer> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzjw)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzb(i7, list.get(i9).intValue());
                    i9++;
                }
                return;
            }
            this.zza.zzc(i7, 2);
            int iZzd = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzd += zzjc.zzd(list.get(i10).intValue());
            }
            this.zza.zzc(iZzd);
            while (i9 < list.size()) {
                this.zza.zzb(list.get(i9).intValue());
                i9++;
            }
            return;
        }
        zzjw zzjwVar = (zzjw) list;
        if (!z3) {
            while (i9 < zzjwVar.size()) {
                this.zza.zzb(i7, zzjwVar.zzb(i9));
                i9++;
            }
            return;
        }
        this.zza.zzc(i7, 2);
        int iZzd2 = 0;
        for (int i11 = 0; i11 < zzjwVar.size(); i11++) {
            iZzd2 += zzjc.zzd(zzjwVar.zzb(i11));
        }
        this.zza.zzc(iZzd2);
        while (i9 < zzjwVar.size()) {
            this.zza.zzb(zzjwVar.zzb(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzd(int i7, List<Integer> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzjw)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zza(i7, list.get(i9).intValue());
                    i9++;
                }
                return;
            }
            this.zza.zzc(i7, 2);
            int iZze = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZze += zzjc.zze(list.get(i10).intValue());
            }
            this.zza.zzc(iZze);
            while (i9 < list.size()) {
                this.zza.zza(list.get(i9).intValue());
                i9++;
            }
            return;
        }
        zzjw zzjwVar = (zzjw) list;
        if (!z3) {
            while (i9 < zzjwVar.size()) {
                this.zza.zza(i7, zzjwVar.zzb(i9));
                i9++;
            }
            return;
        }
        this.zza.zzc(i7, 2);
        int iZze2 = 0;
        for (int i11 = 0; i11 < zzjwVar.size(); i11++) {
            iZze2 += zzjc.zze(zzjwVar.zzb(i11));
        }
        this.zza.zzc(iZze2);
        while (i9 < zzjwVar.size()) {
            this.zza.zza(zzjwVar.zzb(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zze(int i7, List<Long> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzkn)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zza(i7, list.get(i9).longValue());
                    i9++;
                }
                return;
            }
            this.zza.zzc(i7, 2);
            int iZzc = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzc += zzjc.zzc(list.get(i10).longValue());
            }
            this.zza.zzc(iZzc);
            while (i9 < list.size()) {
                this.zza.zza(list.get(i9).longValue());
                i9++;
            }
            return;
        }
        zzkn zzknVar = (zzkn) list;
        if (!z3) {
            while (i9 < zzknVar.size()) {
                this.zza.zza(i7, zzknVar.zzb(i9));
                i9++;
            }
            return;
        }
        this.zza.zzc(i7, 2);
        int iZzc2 = 0;
        for (int i11 = 0; i11 < zzknVar.size(); i11++) {
            iZzc2 += zzjc.zzc(zzknVar.zzb(i11));
        }
        this.zza.zzc(iZzc2);
        while (i9 < zzknVar.size()) {
            this.zza.zza(zzknVar.zzb(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzf(int i7, List<Float> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzjs)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzb(i7, list.get(i9).floatValue());
                    i9++;
                }
                return;
            }
            this.zza.zzc(i7, 2);
            int iZza = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZza += zzjc.zza(list.get(i10).floatValue());
            }
            this.zza.zzc(iZza);
            while (i9 < list.size()) {
                this.zza.zzb(list.get(i9).floatValue());
                i9++;
            }
            return;
        }
        zzjs zzjsVar = (zzjs) list;
        if (!z3) {
            while (i9 < zzjsVar.size()) {
                this.zza.zzb(i7, zzjsVar.zzb(i9));
                i9++;
            }
            return;
        }
        this.zza.zzc(i7, 2);
        int iZza2 = 0;
        for (int i11 = 0; i11 < zzjsVar.size(); i11++) {
            iZza2 += zzjc.zza(zzjsVar.zzb(i11));
        }
        this.zza.zzc(iZza2);
        while (i9 < zzjsVar.size()) {
            this.zza.zzb(zzjsVar.zzb(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzg(int i7, List<Integer> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzjw)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzb(i7, list.get(i9).intValue());
                    i9++;
                }
                return;
            }
            this.zza.zzc(i7, 2);
            int iZzf = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzf += zzjc.zzf(list.get(i10).intValue());
            }
            this.zza.zzc(iZzf);
            while (i9 < list.size()) {
                this.zza.zzb(list.get(i9).intValue());
                i9++;
            }
            return;
        }
        zzjw zzjwVar = (zzjw) list;
        if (!z3) {
            while (i9 < zzjwVar.size()) {
                this.zza.zzb(i7, zzjwVar.zzb(i9));
                i9++;
            }
            return;
        }
        this.zza.zzc(i7, 2);
        int iZzf2 = 0;
        for (int i11 = 0; i11 < zzjwVar.size(); i11++) {
            iZzf2 += zzjc.zzf(zzjwVar.zzb(i11));
        }
        this.zza.zzc(iZzf2);
        while (i9 < zzjwVar.size()) {
            this.zza.zzb(zzjwVar.zzb(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzh(int i7, List<Long> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzkn)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzb(i7, list.get(i9).longValue());
                    i9++;
                }
                return;
            }
            this.zza.zzc(i7, 2);
            int iZzd = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzd += zzjc.zzd(list.get(i10).longValue());
            }
            this.zza.zzc(iZzd);
            while (i9 < list.size()) {
                this.zza.zzb(list.get(i9).longValue());
                i9++;
            }
            return;
        }
        zzkn zzknVar = (zzkn) list;
        if (!z3) {
            while (i9 < zzknVar.size()) {
                this.zza.zzb(i7, zzknVar.zzb(i9));
                i9++;
            }
            return;
        }
        this.zza.zzc(i7, 2);
        int iZzd2 = 0;
        for (int i11 = 0; i11 < zzknVar.size(); i11++) {
            iZzd2 += zzjc.zzd(zzknVar.zzb(i11));
        }
        this.zza.zzc(iZzd2);
        while (i9 < zzknVar.size()) {
            this.zza.zzb(zzknVar.zzb(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzi(int i7, List<Integer> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzjw)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zza(i7, list.get(i9).intValue());
                    i9++;
                }
                return;
            }
            this.zza.zzc(i7, 2);
            int iZzg = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzg += zzjc.zzg(list.get(i10).intValue());
            }
            this.zza.zzc(iZzg);
            while (i9 < list.size()) {
                this.zza.zza(list.get(i9).intValue());
                i9++;
            }
            return;
        }
        zzjw zzjwVar = (zzjw) list;
        if (!z3) {
            while (i9 < zzjwVar.size()) {
                this.zza.zza(i7, zzjwVar.zzb(i9));
                i9++;
            }
            return;
        }
        this.zza.zzc(i7, 2);
        int iZzg2 = 0;
        for (int i11 = 0; i11 < zzjwVar.size(); i11++) {
            iZzg2 += zzjc.zzg(zzjwVar.zzb(i11));
        }
        this.zza.zzc(iZzg2);
        while (i9 < zzjwVar.size()) {
            this.zza.zza(zzjwVar.zzb(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzj(int i7, List<Long> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzkn)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zza(i7, list.get(i9).longValue());
                    i9++;
                }
                return;
            }
            this.zza.zzc(i7, 2);
            int iZze = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZze += zzjc.zze(list.get(i10).longValue());
            }
            this.zza.zzc(iZze);
            while (i9 < list.size()) {
                this.zza.zza(list.get(i9).longValue());
                i9++;
            }
            return;
        }
        zzkn zzknVar = (zzkn) list;
        if (!z3) {
            while (i9 < zzknVar.size()) {
                this.zza.zza(i7, zzknVar.zzb(i9));
                i9++;
            }
            return;
        }
        this.zza.zzc(i7, 2);
        int iZze2 = 0;
        for (int i11 = 0; i11 < zzknVar.size(); i11++) {
            iZze2 += zzjc.zze(zzknVar.zzb(i11));
        }
        this.zza.zzc(iZze2);
        while (i9 < zzknVar.size()) {
            this.zza.zza(zzknVar.zzb(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzk(int i7, List<Integer> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzjw)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzk(i7, list.get(i9).intValue());
                    i9++;
                }
                return;
            }
            this.zza.zzc(i7, 2);
            int iZzh = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzh += zzjc.zzh(list.get(i10).intValue());
            }
            this.zza.zzc(iZzh);
            while (i9 < list.size()) {
                this.zza.zzk(list.get(i9).intValue());
                i9++;
            }
            return;
        }
        zzjw zzjwVar = (zzjw) list;
        if (!z3) {
            while (i9 < zzjwVar.size()) {
                this.zza.zzk(i7, zzjwVar.zzb(i9));
                i9++;
            }
            return;
        }
        this.zza.zzc(i7, 2);
        int iZzh2 = 0;
        for (int i11 = 0; i11 < zzjwVar.size(); i11++) {
            iZzh2 += zzjc.zzh(zzjwVar.zzb(i11));
        }
        this.zza.zzc(iZzh2);
        while (i9 < zzjwVar.size()) {
            this.zza.zzk(zzjwVar.zzb(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzl(int i7, List<Long> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzkn)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzh(i7, list.get(i9).longValue());
                    i9++;
                }
                return;
            }
            this.zza.zzc(i7, 2);
            int iZzf = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzf += zzjc.zzf(list.get(i10).longValue());
            }
            this.zza.zzc(iZzf);
            while (i9 < list.size()) {
                this.zza.zzh(list.get(i9).longValue());
                i9++;
            }
            return;
        }
        zzkn zzknVar = (zzkn) list;
        if (!z3) {
            while (i9 < zzknVar.size()) {
                this.zza.zzh(i7, zzknVar.zzb(i9));
                i9++;
            }
            return;
        }
        this.zza.zzc(i7, 2);
        int iZzf2 = 0;
        for (int i11 = 0; i11 < zzknVar.size(); i11++) {
            iZzf2 += zzjc.zzf(zzknVar.zzb(i11));
        }
        this.zza.zzc(iZzf2);
        while (i9 < zzknVar.size()) {
            this.zza.zzh(zzknVar.zzb(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzm(int i7, List<Integer> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzjw)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzd(i7, list.get(i9).intValue());
                    i9++;
                }
                return;
            }
            this.zza.zzc(i7, 2);
            int iZzj = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzj += zzjc.zzj(list.get(i10).intValue());
            }
            this.zza.zzc(iZzj);
            while (i9 < list.size()) {
                this.zza.zzc(list.get(i9).intValue());
                i9++;
            }
            return;
        }
        zzjw zzjwVar = (zzjw) list;
        if (!z3) {
            while (i9 < zzjwVar.size()) {
                this.zza.zzd(i7, zzjwVar.zzb(i9));
                i9++;
            }
            return;
        }
        this.zza.zzc(i7, 2);
        int iZzj2 = 0;
        for (int i11 = 0; i11 < zzjwVar.size(); i11++) {
            iZzj2 += zzjc.zzj(zzjwVar.zzb(i11));
        }
        this.zza.zzc(iZzj2);
        while (i9 < zzjwVar.size()) {
            this.zza.zzc(zzjwVar.zzb(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzn(int i7, List<Long> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzkn)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzb(i7, list.get(i9).longValue());
                    i9++;
                }
                return;
            }
            this.zza.zzc(i7, 2);
            int iZzg = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzg += zzjc.zzg(list.get(i10).longValue());
            }
            this.zza.zzc(iZzg);
            while (i9 < list.size()) {
                this.zza.zzb(list.get(i9).longValue());
                i9++;
            }
            return;
        }
        zzkn zzknVar = (zzkn) list;
        if (!z3) {
            while (i9 < zzknVar.size()) {
                this.zza.zzb(i7, zzknVar.zzb(i9));
                i9++;
            }
            return;
        }
        this.zza.zzc(i7, 2);
        int iZzg2 = 0;
        for (int i11 = 0; i11 < zzknVar.size(); i11++) {
            iZzg2 += zzjc.zzg(zzknVar.zzb(i11));
        }
        this.zza.zzc(iZzg2);
        while (i9 < zzknVar.size()) {
            this.zza.zzb(zzknVar.zzb(i9));
            i9++;
        }
    }

    public static zzjf zza(zzjc zzjcVar) {
        zzjf zzjfVar = zzjcVar.zza;
        return zzjfVar != null ? zzjfVar : new zzjf(zzjcVar);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zza(int i7, boolean z3) throws IOException {
        this.zza.zza(i7, z3);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zza(int i7, List<Boolean> list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzii)) {
            if (z3) {
                this.zza.zzc(i7, 2);
                int iZza = 0;
                for (int i10 = 0; i10 < list.size(); i10++) {
                    iZza += zzjc.zza(list.get(i10).booleanValue());
                }
                this.zza.zzc(iZza);
                while (i9 < list.size()) {
                    this.zza.zzb(list.get(i9).booleanValue());
                    i9++;
                }
                return;
            }
            while (i9 < list.size()) {
                this.zza.zza(i7, list.get(i9).booleanValue());
                i9++;
            }
            return;
        }
        zzii zziiVar = (zzii) list;
        if (z3) {
            this.zza.zzc(i7, 2);
            int iZza2 = 0;
            for (int i11 = 0; i11 < zziiVar.size(); i11++) {
                iZza2 += zzjc.zza(zziiVar.zzb(i11));
            }
            this.zza.zzc(iZza2);
            while (i9 < zziiVar.size()) {
                this.zza.zzb(zziiVar.zzb(i9));
                i9++;
            }
            return;
        }
        while (i9 < zziiVar.size()) {
            this.zza.zza(i7, zziiVar.zzb(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzb(int i7, int i9) throws IOException {
        this.zza.zza(i7, i9);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzd(int i7, int i9) throws IOException {
        this.zza.zza(i7, i9);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zze(int i7, int i9) throws IOException {
        this.zza.zzk(i7, i9);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzf(int i7, int i9) throws IOException {
        this.zza.zzd(i7, i9);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzb(int i7, long j) throws IOException {
        this.zza.zzb(i7, j);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zze(int i7, long j) throws IOException {
        this.zza.zzb(i7, j);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzd(int i7, long j) throws IOException {
        this.zza.zzh(i7, j);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzb(int i7, Object obj, zzlu zzluVar) throws IOException {
        this.zza.zza(i7, (zzlc) obj, zzluVar);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zza(int i7, zzik zzikVar) throws IOException {
        this.zza.zza(i7, zzikVar);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzb(int i7, List<?> list, zzlu zzluVar) throws IOException {
        for (int i9 = 0; i9 < list.size(); i9++) {
            zzb(i7, list.get(i9), zzluVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzc(int i7, int i9) throws IOException {
        this.zza.zzb(i7, i9);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zza(int i7, List<zzik> list) throws IOException {
        for (int i9 = 0; i9 < list.size(); i9++) {
            this.zza.zza(i7, list.get(i9));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzc(int i7, long j) throws IOException {
        this.zza.zza(i7, j);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    @Deprecated
    public final void zzb(int i7) throws IOException {
        this.zza.zzc(i7, 3);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zza(int i7, double d9) throws IOException {
        this.zza.zzb(i7, d9);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zzb(int i7, List<String> list) throws IOException {
        int i9 = 0;
        if (list instanceof zzkj) {
            zzkj zzkjVar = (zzkj) list;
            while (i9 < list.size()) {
                Object objZza = zzkjVar.zza(i9);
                if (objZza instanceof String) {
                    this.zza.zza(i7, (String) objZza);
                } else {
                    this.zza.zza(i7, (zzik) objZza);
                }
                i9++;
            }
            return;
        }
        while (i9 < list.size()) {
            this.zza.zza(i7, list.get(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    @Deprecated
    public final void zza(int i7) throws IOException {
        this.zza.zzc(i7, 4);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zza(int i7, int i9) throws IOException {
        this.zza.zzb(i7, i9);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zza(int i7, long j) throws IOException {
        this.zza.zza(i7, j);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zza(int i7, float f5) throws IOException {
        this.zza.zzb(i7, f5);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zza(int i7, Object obj, zzlu zzluVar) throws IOException {
        zzjc zzjcVar = this.zza;
        zzjcVar.zzc(i7, 3);
        zzluVar.zza((zzlc) obj, zzjcVar.zza);
        zzjcVar.zzc(i7, 4);
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zza(int i7, List<?> list, zzlu zzluVar) throws IOException {
        for (int i9 = 0; i9 < list.size(); i9++) {
            zza(i7, list.get(i9), zzluVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final <K, V> void zza(int i7, zzkt<K, V> zzktVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.zza.zzc(i7, 2);
            this.zza.zzc(zzku.zza(zzktVar, entry.getKey(), entry.getValue()));
            zzku.zza(this.zza, zzktVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zza(int i7, Object obj) throws IOException {
        if (obj instanceof zzik) {
            this.zza.zzb(i7, (zzik) obj);
        } else {
            this.zza.zza(i7, (zzlc) obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznb
    public final void zza(int i7, String str) throws IOException {
        this.zza.zza(i7, str);
    }
}
