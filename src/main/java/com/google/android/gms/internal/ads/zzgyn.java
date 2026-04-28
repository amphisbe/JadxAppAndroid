package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzgyn implements zzhcm {
    private final zzgym zza;

    private zzgyn(zzgym zzgymVar) {
        zzgzu.zzc(zzgymVar, "output");
        this.zza = zzgymVar;
        zzgymVar.zze = this;
    }

    public static zzgyn zza(zzgym zzgymVar) {
        zzgyn zzgynVar = zzgymVar.zze;
        return zzgynVar != null ? zzgynVar : new zzgyn(zzgymVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzA(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhah)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzj(i7, ((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            zzgym zzgymVar = this.zza;
            zzgymVar.zzs(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Long) list.get(i11)).getClass();
                i10 += 8;
            }
            zzgymVar.zzu(i10);
            while (i9 < list.size()) {
                zzgymVar.zzk(((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        zzhah zzhahVar = (zzhah) list;
        if (!z3) {
            while (i9 < zzhahVar.size()) {
                this.zza.zzj(i7, zzhahVar.zza(i9));
                i9++;
            }
            return;
        }
        zzgym zzgymVar2 = this.zza;
        zzgymVar2.zzs(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzhahVar.size(); i13++) {
            zzhahVar.zza(i13);
            i12 += 8;
        }
        zzgymVar2.zzu(i12);
        while (i9 < zzhahVar.size()) {
            zzgymVar2.zzk(zzhahVar.zza(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzB(int i7, int i9) throws IOException {
        this.zza.zzt(i7, (i9 >> 31) ^ (i9 + i9));
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzC(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzgzi)) {
            if (!z3) {
                while (i9 < list.size()) {
                    zzgym zzgymVar = this.zza;
                    int iIntValue = ((Integer) list.get(i9)).intValue();
                    zzgymVar.zzt(i7, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i9++;
                }
                return;
            }
            zzgym zzgymVar2 = this.zza;
            zzgymVar2.zzs(i7, 2);
            int iZzD = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                int iIntValue2 = ((Integer) list.get(i10)).intValue();
                iZzD += zzgym.zzD((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzgymVar2.zzu(iZzD);
            while (i9 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i9)).intValue();
                zzgymVar2.zzu((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i9++;
            }
            return;
        }
        zzgzi zzgziVar = (zzgzi) list;
        if (!z3) {
            while (i9 < zzgziVar.size()) {
                zzgym zzgymVar3 = this.zza;
                int iZzd = zzgziVar.zzd(i9);
                zzgymVar3.zzt(i7, (iZzd >> 31) ^ (iZzd + iZzd));
                i9++;
            }
            return;
        }
        zzgym zzgymVar4 = this.zza;
        zzgymVar4.zzs(i7, 2);
        int iZzD2 = 0;
        for (int i11 = 0; i11 < zzgziVar.size(); i11++) {
            int iZzd2 = zzgziVar.zzd(i11);
            iZzD2 += zzgym.zzD((iZzd2 >> 31) ^ (iZzd2 + iZzd2));
        }
        zzgymVar4.zzu(iZzD2);
        while (i9 < zzgziVar.size()) {
            int iZzd3 = zzgziVar.zzd(i9);
            zzgymVar4.zzu((iZzd3 >> 31) ^ (iZzd3 + iZzd3));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzD(int i7, long j) throws IOException {
        this.zza.zzv(i7, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzE(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhah)) {
            if (!z3) {
                while (i9 < list.size()) {
                    zzgym zzgymVar = this.zza;
                    long jLongValue = ((Long) list.get(i9)).longValue();
                    zzgymVar.zzv(i7, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i9++;
                }
                return;
            }
            zzgym zzgymVar2 = this.zza;
            zzgymVar2.zzs(i7, 2);
            int iZzE = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                long jLongValue2 = ((Long) list.get(i10)).longValue();
                iZzE += zzgym.zzE((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzgymVar2.zzu(iZzE);
            while (i9 < list.size()) {
                long jLongValue3 = ((Long) list.get(i9)).longValue();
                zzgymVar2.zzw((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i9++;
            }
            return;
        }
        zzhah zzhahVar = (zzhah) list;
        if (!z3) {
            while (i9 < zzhahVar.size()) {
                zzgym zzgymVar3 = this.zza;
                long jZza = zzhahVar.zza(i9);
                zzgymVar3.zzv(i7, (jZza >> 63) ^ (jZza + jZza));
                i9++;
            }
            return;
        }
        zzgym zzgymVar4 = this.zza;
        zzgymVar4.zzs(i7, 2);
        int iZzE2 = 0;
        for (int i11 = 0; i11 < zzhahVar.size(); i11++) {
            long jZza2 = zzhahVar.zza(i11);
            iZzE2 += zzgym.zzE((jZza2 >> 63) ^ (jZza2 + jZza2));
        }
        zzgymVar4.zzu(iZzE2);
        while (i9 < zzhahVar.size()) {
            long jZza3 = zzhahVar.zza(i9);
            zzgymVar4.zzw((jZza3 >> 63) ^ (jZza3 + jZza3));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    @Deprecated
    public final void zzF(int i7) throws IOException {
        this.zza.zzs(i7, 3);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzG(int i7, String str) throws IOException {
        this.zza.zzq(i7, str);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzH(int i7, List list) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhae)) {
            while (i9 < list.size()) {
                this.zza.zzq(i7, (String) list.get(i9));
                i9++;
            }
            return;
        }
        zzhae zzhaeVar = (zzhae) list;
        while (i9 < list.size()) {
            Object objZzc = zzhaeVar.zzc();
            if (objZzc instanceof String) {
                this.zza.zzq(i7, (String) objZzc);
            } else {
                this.zza.zzN(i7, (zzgxz) objZzc);
            }
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzI(int i7, int i9) throws IOException {
        this.zza.zzt(i7, i9);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzJ(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzgzi)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzt(i7, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            zzgym zzgymVar = this.zza;
            zzgymVar.zzs(i7, 2);
            int iZzD = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzD += zzgym.zzD(((Integer) list.get(i10)).intValue());
            }
            zzgymVar.zzu(iZzD);
            while (i9 < list.size()) {
                zzgymVar.zzu(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        zzgzi zzgziVar = (zzgzi) list;
        if (!z3) {
            while (i9 < zzgziVar.size()) {
                this.zza.zzt(i7, zzgziVar.zzd(i9));
                i9++;
            }
            return;
        }
        zzgym zzgymVar2 = this.zza;
        zzgymVar2.zzs(i7, 2);
        int iZzD2 = 0;
        for (int i11 = 0; i11 < zzgziVar.size(); i11++) {
            iZzD2 += zzgym.zzD(zzgziVar.zzd(i11));
        }
        zzgymVar2.zzu(iZzD2);
        while (i9 < zzgziVar.size()) {
            zzgymVar2.zzu(zzgziVar.zzd(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzK(int i7, long j) throws IOException {
        this.zza.zzv(i7, j);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzL(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhah)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzv(i7, ((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            zzgym zzgymVar = this.zza;
            zzgymVar.zzs(i7, 2);
            int iZzE = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzE += zzgym.zzE(((Long) list.get(i10)).longValue());
            }
            zzgymVar.zzu(iZzE);
            while (i9 < list.size()) {
                zzgymVar.zzw(((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        zzhah zzhahVar = (zzhah) list;
        if (!z3) {
            while (i9 < zzhahVar.size()) {
                this.zza.zzv(i7, zzhahVar.zza(i9));
                i9++;
            }
            return;
        }
        zzgym zzgymVar2 = this.zza;
        zzgymVar2.zzs(i7, 2);
        int iZzE2 = 0;
        for (int i11 = 0; i11 < zzhahVar.size(); i11++) {
            iZzE2 += zzgym.zzE(zzhahVar.zza(i11));
        }
        zzgymVar2.zzu(iZzE2);
        while (i9 < zzhahVar.size()) {
            zzgymVar2.zzw(zzhahVar.zza(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzb(int i7, boolean z3) throws IOException {
        this.zza.zzM(i7, z3);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzc(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzgxp)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzM(i7, ((Boolean) list.get(i9)).booleanValue());
                    i9++;
                }
                return;
            }
            zzgym zzgymVar = this.zza;
            zzgymVar.zzs(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Boolean) list.get(i11)).getClass();
                i10++;
            }
            zzgymVar.zzu(i10);
            while (i9 < list.size()) {
                zzgymVar.zzL(((Boolean) list.get(i9)).booleanValue() ? (byte) 1 : (byte) 0);
                i9++;
            }
            return;
        }
        zzgxp zzgxpVar = (zzgxp) list;
        if (!z3) {
            while (i9 < zzgxpVar.size()) {
                this.zza.zzM(i7, zzgxpVar.zzh(i9));
                i9++;
            }
            return;
        }
        zzgym zzgymVar2 = this.zza;
        zzgymVar2.zzs(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzgxpVar.size(); i13++) {
            zzgxpVar.zzh(i13);
            i12++;
        }
        zzgymVar2.zzu(i12);
        while (i9 < zzgxpVar.size()) {
            zzgymVar2.zzL(zzgxpVar.zzh(i9) ? (byte) 1 : (byte) 0);
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzd(int i7, zzgxz zzgxzVar) throws IOException {
        this.zza.zzN(i7, zzgxzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zze(int i7, List list) throws IOException {
        for (int i9 = 0; i9 < list.size(); i9++) {
            this.zza.zzN(i7, (zzgxz) list.get(i9));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzf(int i7, double d9) throws IOException {
        this.zza.zzj(i7, Double.doubleToRawLongBits(d9));
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzg(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzgyo)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzj(i7, Double.doubleToRawLongBits(((Double) list.get(i9)).doubleValue()));
                    i9++;
                }
                return;
            }
            zzgym zzgymVar = this.zza;
            zzgymVar.zzs(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Double) list.get(i11)).getClass();
                i10 += 8;
            }
            zzgymVar.zzu(i10);
            while (i9 < list.size()) {
                zzgymVar.zzk(Double.doubleToRawLongBits(((Double) list.get(i9)).doubleValue()));
                i9++;
            }
            return;
        }
        zzgyo zzgyoVar = (zzgyo) list;
        if (!z3) {
            while (i9 < zzgyoVar.size()) {
                this.zza.zzj(i7, Double.doubleToRawLongBits(zzgyoVar.zzd(i9)));
                i9++;
            }
            return;
        }
        zzgym zzgymVar2 = this.zza;
        zzgymVar2.zzs(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzgyoVar.size(); i13++) {
            zzgyoVar.zzd(i13);
            i12 += 8;
        }
        zzgymVar2.zzu(i12);
        while (i9 < zzgyoVar.size()) {
            zzgymVar2.zzk(Double.doubleToRawLongBits(zzgyoVar.zzd(i9)));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    @Deprecated
    public final void zzh(int i7) throws IOException {
        this.zza.zzs(i7, 4);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzi(int i7, int i9) throws IOException {
        this.zza.zzl(i7, i9);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzj(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzgzi)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzl(i7, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            zzgym zzgymVar = this.zza;
            zzgymVar.zzs(i7, 2);
            int iZzE = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzE += zzgym.zzE(((Integer) list.get(i10)).intValue());
            }
            zzgymVar.zzu(iZzE);
            while (i9 < list.size()) {
                zzgymVar.zzm(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        zzgzi zzgziVar = (zzgzi) list;
        if (!z3) {
            while (i9 < zzgziVar.size()) {
                this.zza.zzl(i7, zzgziVar.zzd(i9));
                i9++;
            }
            return;
        }
        zzgym zzgymVar2 = this.zza;
        zzgymVar2.zzs(i7, 2);
        int iZzE2 = 0;
        for (int i11 = 0; i11 < zzgziVar.size(); i11++) {
            iZzE2 += zzgym.zzE(zzgziVar.zzd(i11));
        }
        zzgymVar2.zzu(iZzE2);
        while (i9 < zzgziVar.size()) {
            zzgymVar2.zzm(zzgziVar.zzd(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzk(int i7, int i9) throws IOException {
        this.zza.zzh(i7, i9);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzl(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzgzi)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzh(i7, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            zzgym zzgymVar = this.zza;
            zzgymVar.zzs(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Integer) list.get(i11)).getClass();
                i10 += 4;
            }
            zzgymVar.zzu(i10);
            while (i9 < list.size()) {
                zzgymVar.zzi(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        zzgzi zzgziVar = (zzgzi) list;
        if (!z3) {
            while (i9 < zzgziVar.size()) {
                this.zza.zzh(i7, zzgziVar.zzd(i9));
                i9++;
            }
            return;
        }
        zzgym zzgymVar2 = this.zza;
        zzgymVar2.zzs(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzgziVar.size(); i13++) {
            zzgziVar.zzd(i13);
            i12 += 4;
        }
        zzgymVar2.zzu(i12);
        while (i9 < zzgziVar.size()) {
            zzgymVar2.zzi(zzgziVar.zzd(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzm(int i7, long j) throws IOException {
        this.zza.zzj(i7, j);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzn(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhah)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzj(i7, ((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            zzgym zzgymVar = this.zza;
            zzgymVar.zzs(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Long) list.get(i11)).getClass();
                i10 += 8;
            }
            zzgymVar.zzu(i10);
            while (i9 < list.size()) {
                zzgymVar.zzk(((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        zzhah zzhahVar = (zzhah) list;
        if (!z3) {
            while (i9 < zzhahVar.size()) {
                this.zza.zzj(i7, zzhahVar.zza(i9));
                i9++;
            }
            return;
        }
        zzgym zzgymVar2 = this.zza;
        zzgymVar2.zzs(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzhahVar.size(); i13++) {
            zzhahVar.zza(i13);
            i12 += 8;
        }
        zzgymVar2.zzu(i12);
        while (i9 < zzhahVar.size()) {
            zzgymVar2.zzk(zzhahVar.zza(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzo(int i7, float f5) throws IOException {
        this.zza.zzh(i7, Float.floatToRawIntBits(f5));
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzp(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzgyy)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzh(i7, Float.floatToRawIntBits(((Float) list.get(i9)).floatValue()));
                    i9++;
                }
                return;
            }
            zzgym zzgymVar = this.zza;
            zzgymVar.zzs(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Float) list.get(i11)).getClass();
                i10 += 4;
            }
            zzgymVar.zzu(i10);
            while (i9 < list.size()) {
                zzgymVar.zzi(Float.floatToRawIntBits(((Float) list.get(i9)).floatValue()));
                i9++;
            }
            return;
        }
        zzgyy zzgyyVar = (zzgyy) list;
        if (!z3) {
            while (i9 < zzgyyVar.size()) {
                this.zza.zzh(i7, Float.floatToRawIntBits(zzgyyVar.zzd(i9)));
                i9++;
            }
            return;
        }
        zzgym zzgymVar2 = this.zza;
        zzgymVar2.zzs(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzgyyVar.size(); i13++) {
            zzgyyVar.zzd(i13);
            i12 += 4;
        }
        zzgymVar2.zzu(i12);
        while (i9 < zzgyyVar.size()) {
            zzgymVar2.zzi(Float.floatToRawIntBits(zzgyyVar.zzd(i9)));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzq(int i7, Object obj, zzhbl zzhblVar) throws IOException {
        zzgym zzgymVar = this.zza;
        zzgymVar.zzs(i7, 3);
        zzhblVar.zzj((zzhas) obj, zzgymVar.zze);
        zzgymVar.zzs(i7, 4);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzr(int i7, int i9) throws IOException {
        this.zza.zzl(i7, i9);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzs(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzgzi)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzl(i7, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            zzgym zzgymVar = this.zza;
            zzgymVar.zzs(i7, 2);
            int iZzE = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzE += zzgym.zzE(((Integer) list.get(i10)).intValue());
            }
            zzgymVar.zzu(iZzE);
            while (i9 < list.size()) {
                zzgymVar.zzm(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        zzgzi zzgziVar = (zzgzi) list;
        if (!z3) {
            while (i9 < zzgziVar.size()) {
                this.zza.zzl(i7, zzgziVar.zzd(i9));
                i9++;
            }
            return;
        }
        zzgym zzgymVar2 = this.zza;
        zzgymVar2.zzs(i7, 2);
        int iZzE2 = 0;
        for (int i11 = 0; i11 < zzgziVar.size(); i11++) {
            iZzE2 += zzgym.zzE(zzgziVar.zzd(i11));
        }
        zzgymVar2.zzu(iZzE2);
        while (i9 < zzgziVar.size()) {
            zzgymVar2.zzm(zzgziVar.zzd(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzt(int i7, long j) throws IOException {
        this.zza.zzv(i7, j);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzu(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhah)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzv(i7, ((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            zzgym zzgymVar = this.zza;
            zzgymVar.zzs(i7, 2);
            int iZzE = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzE += zzgym.zzE(((Long) list.get(i10)).longValue());
            }
            zzgymVar.zzu(iZzE);
            while (i9 < list.size()) {
                zzgymVar.zzw(((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        zzhah zzhahVar = (zzhah) list;
        if (!z3) {
            while (i9 < zzhahVar.size()) {
                this.zza.zzv(i7, zzhahVar.zza(i9));
                i9++;
            }
            return;
        }
        zzgym zzgymVar2 = this.zza;
        zzgymVar2.zzs(i7, 2);
        int iZzE2 = 0;
        for (int i11 = 0; i11 < zzhahVar.size(); i11++) {
            iZzE2 += zzgym.zzE(zzhahVar.zza(i11));
        }
        zzgymVar2.zzu(iZzE2);
        while (i9 < zzhahVar.size()) {
            zzgymVar2.zzw(zzhahVar.zza(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzv(int i7, Object obj, zzhbl zzhblVar) throws IOException {
        this.zza.zzn(i7, (zzhas) obj, zzhblVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzw(int i7, Object obj) throws IOException {
        if (obj instanceof zzgxz) {
            this.zza.zzp(i7, (zzgxz) obj);
        } else {
            this.zza.zzo(i7, (zzhas) obj);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzx(int i7, int i9) throws IOException {
        this.zza.zzh(i7, i9);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzy(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzgzi)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzh(i7, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            zzgym zzgymVar = this.zza;
            zzgymVar.zzs(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Integer) list.get(i11)).getClass();
                i10 += 4;
            }
            zzgymVar.zzu(i10);
            while (i9 < list.size()) {
                zzgymVar.zzi(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        zzgzi zzgziVar = (zzgzi) list;
        if (!z3) {
            while (i9 < zzgziVar.size()) {
                this.zza.zzh(i7, zzgziVar.zzd(i9));
                i9++;
            }
            return;
        }
        zzgym zzgymVar2 = this.zza;
        zzgymVar2.zzs(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzgziVar.size(); i13++) {
            zzgziVar.zzd(i13);
            i12 += 4;
        }
        zzgymVar2.zzu(i12);
        while (i9 < zzgziVar.size()) {
            zzgymVar2.zzi(zzgziVar.zzd(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzz(int i7, long j) throws IOException {
        this.zza.zzj(i7, j);
    }
}
