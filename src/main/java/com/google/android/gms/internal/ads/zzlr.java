package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzlr {
    private final zzph zza;
    private final zzlq zze;
    private final zzmo zzh;
    private final zzdt zzi;
    private boolean zzj;

    @Nullable
    private zzhj zzk;
    private zzxc zzl = new zzxc(0);
    private final IdentityHashMap zzc = new IdentityHashMap();
    private final Map zzd = new HashMap();
    private final List zzb = new ArrayList();
    private final HashMap zzf = new HashMap();
    private final Set zzg = new HashSet();

    public zzlr(zzlq zzlqVar, zzmo zzmoVar, zzdt zzdtVar, zzph zzphVar) {
        this.zza = zzphVar;
        this.zze = zzlqVar;
        this.zzh = zzmoVar;
        this.zzi = zzdtVar;
    }

    private final void zzr(int i7, int i9) {
        while (true) {
            List list = this.zzb;
            if (i7 >= list.size()) {
                return;
            }
            ((zzlp) list.get(i7)).zzd += i9;
            i7++;
        }
    }

    private final void zzs(zzlp zzlpVar) {
        zzlo zzloVar = (zzlo) this.zzf.get(zzlpVar);
        if (zzloVar != null) {
            zzloVar.zza.zzi(zzloVar.zzb);
        }
    }

    private final void zzt() {
        Iterator it = this.zzg.iterator();
        while (it.hasNext()) {
            zzlp zzlpVar = (zzlp) it.next();
            if (zzlpVar.zzc.isEmpty()) {
                zzs(zzlpVar);
                it.remove();
            }
        }
    }

    private final void zzu(zzlp zzlpVar) {
        if (zzlpVar.zze && zzlpVar.zzc.isEmpty()) {
            zzlo zzloVar = (zzlo) this.zzf.remove(zzlpVar);
            zzloVar.getClass();
            zzvj zzvjVar = zzloVar.zza;
            zzvjVar.zzp(zzloVar.zzb);
            zzln zzlnVar = zzloVar.zzc;
            zzvjVar.zzs(zzlnVar);
            zzvjVar.zzr(zzlnVar);
            this.zzg.remove(zzlpVar);
        }
    }

    private final void zzv(zzlp zzlpVar) {
        zzvc zzvcVar = zzlpVar.zza;
        zzvi zzviVar = new zzvi() { // from class: com.google.android.gms.internal.ads.zzlh
            @Override // com.google.android.gms.internal.ads.zzvi
            public final void zza(zzvj zzvjVar, zzbl zzblVar) {
                this.zza.zze.zzk();
            }
        };
        zzln zzlnVar = new zzln(this, zzlpVar);
        this.zzf.put(zzlpVar, new zzlo(zzvcVar, zzviVar, zzlnVar));
        zzvcVar.zzh(new Handler(zzex.zzz(), null), zzlnVar);
        zzvcVar.zzg(new Handler(zzex.zzz(), null), zzlnVar);
        zzvcVar.zzm(zzviVar, this.zzk, this.zza);
    }

    private final void zzw(int i7, int i9) {
        while (true) {
            i9--;
            if (i9 < i7) {
                return;
            }
            zzlp zzlpVar = (zzlp) this.zzb.remove(i9);
            this.zzd.remove(zzlpVar.zzb);
            zzr(i9, -zzlpVar.zza.zzC().zzc());
            zzlpVar.zze = true;
            if (this.zzj) {
                zzu(zzlpVar);
            }
        }
    }

    public final int zza() {
        return this.zzb.size();
    }

    public final zzbl zzb() {
        List list = this.zzb;
        if (list.isEmpty()) {
            return zzbl.zza;
        }
        int iZzc = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            zzlp zzlpVar = (zzlp) list.get(i7);
            zzlpVar.zzd = iZzc;
            iZzc += zzlpVar.zza.zzC().zzc();
        }
        return new zzly(list, this.zzl);
    }

    public final zzbl zzc(int i7, int i9, List list) {
        zzdd.zzd(i7 >= 0 && i7 <= i9 && i9 <= zza());
        zzdd.zzd(list.size() == i9 - i7);
        for (int i10 = i7; i10 < i9; i10++) {
            ((zzlp) this.zzb.get(i10)).zza.zzt((zzap) list.get(i10 - i7));
        }
        return zzb();
    }

    public final void zzg(@Nullable zzhj zzhjVar) {
        zzdd.zzf(!this.zzj);
        this.zzk = zzhjVar;
        int i7 = 0;
        while (true) {
            List list = this.zzb;
            if (i7 >= list.size()) {
                this.zzj = true;
                return;
            }
            zzlp zzlpVar = (zzlp) list.get(i7);
            zzv(zzlpVar);
            this.zzg.add(zzlpVar);
            i7++;
        }
    }

    public final void zzh() {
        for (zzlo zzloVar : this.zzf.values()) {
            try {
                zzloVar.zza.zzp(zzloVar.zzb);
            } catch (RuntimeException e2) {
                zzea.zzd("MediaSourceList", "Failed to release child source.", e2);
            }
            zzvj zzvjVar = zzloVar.zza;
            zzln zzlnVar = zzloVar.zzc;
            zzvjVar.zzs(zzlnVar);
            zzvjVar.zzr(zzlnVar);
        }
        this.zzf.clear();
        this.zzg.clear();
        this.zzj = false;
    }

    public final void zzi(zzvf zzvfVar) {
        IdentityHashMap identityHashMap = this.zzc;
        zzlp zzlpVar = (zzlp) identityHashMap.remove(zzvfVar);
        zzlpVar.getClass();
        zzlpVar.zza.zzG(zzvfVar);
        zzlpVar.zzc.remove(((zzuz) zzvfVar).zza);
        if (!identityHashMap.isEmpty()) {
            zzt();
        }
        zzu(zzlpVar);
    }

    public final boolean zzj() {
        return this.zzj;
    }

    public final zzbl zzk(int i7, List list, zzxc zzxcVar) {
        if (!list.isEmpty()) {
            this.zzl = zzxcVar;
            for (int i9 = i7; i9 < list.size() + i7; i9++) {
                zzlp zzlpVar = (zzlp) list.get(i9 - i7);
                if (i9 > 0) {
                    zzlp zzlpVar2 = (zzlp) this.zzb.get(i9 - 1);
                    zzlpVar.zzc(zzlpVar2.zza.zzC().zzc() + zzlpVar2.zzd);
                } else {
                    zzlpVar.zzc(0);
                }
                zzr(i9, zzlpVar.zza.zzC().zzc());
                this.zzb.add(i9, zzlpVar);
                this.zzd.put(zzlpVar.zzb, zzlpVar);
                if (this.zzj) {
                    zzv(zzlpVar);
                    if (this.zzc.isEmpty()) {
                        this.zzg.add(zzlpVar);
                    } else {
                        zzs(zzlpVar);
                    }
                }
            }
        }
        return zzb();
    }

    public final zzbl zzl(int i7, int i9, int i10, zzxc zzxcVar) {
        zzdd.zzd(zza() >= 0);
        this.zzl = null;
        return zzb();
    }

    public final zzbl zzm(int i7, int i9, zzxc zzxcVar) {
        boolean z3 = false;
        if (i7 >= 0 && i7 <= i9 && i9 <= zza()) {
            z3 = true;
        }
        zzdd.zzd(z3);
        this.zzl = zzxcVar;
        zzw(i7, i9);
        return zzb();
    }

    public final zzbl zzn(List list, zzxc zzxcVar) {
        List list2 = this.zzb;
        zzw(0, list2.size());
        return zzk(list2.size(), list, zzxcVar);
    }

    public final zzbl zzo(zzxc zzxcVar) {
        int iZza = zza();
        if (zzxcVar.zzc() != iZza) {
            zzxcVar = zzxcVar.zzf().zzg(0, iZza);
        }
        this.zzl = zzxcVar;
        return zzb();
    }

    public final zzvf zzp(zzvh zzvhVar, zzzm zzzmVar, long j) {
        int i7 = zzly.zzb;
        Pair pair = (Pair) zzvhVar.zza;
        Object obj = pair.first;
        zzvh zzvhVarZza = zzvhVar.zza(pair.second);
        zzlp zzlpVar = (zzlp) this.zzd.get(obj);
        zzlpVar.getClass();
        this.zzg.add(zzlpVar);
        zzlo zzloVar = (zzlo) this.zzf.get(zzlpVar);
        if (zzloVar != null) {
            zzloVar.zza.zzk(zzloVar.zzb);
        }
        zzlpVar.zzc.add(zzvhVarZza);
        zzuz zzuzVarZzI = zzlpVar.zza.zzI(zzvhVarZza, zzzmVar, j);
        this.zzc.put(zzuzVarZzI, zzlpVar);
        zzt();
        return zzuzVarZzI;
    }

    public final zzxc zzq() {
        return this.zzl;
    }
}
