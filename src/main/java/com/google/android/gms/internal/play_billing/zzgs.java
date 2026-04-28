package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzgs implements zzjw {
    private final zzgr zza;

    private zzgs(zzgr zzgrVar) {
        byte[] bArr = zzhp.zzb;
        this.zza = zzgrVar;
        zzgrVar.zza = this;
    }

    public static zzgs zza(zzgr zzgrVar) {
        zzgs zzgsVar = zzgrVar.zza;
        return zzgsVar != null ? zzgsVar : new zzgs(zzgrVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzA(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzib)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzh(i7, ((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Long) list.get(i11)).getClass();
                i10 += 8;
            }
            this.zza.zzt(i10);
            while (i9 < list.size()) {
                this.zza.zzi(((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        zzib zzibVar = (zzib) list;
        if (!z3) {
            while (i9 < zzibVar.size()) {
                this.zza.zzh(i7, zzibVar.zze(i9));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzibVar.size(); i13++) {
            zzibVar.zze(i13);
            i12 += 8;
        }
        this.zza.zzt(i12);
        while (i9 < zzibVar.size()) {
            this.zza.zzi(zzibVar.zze(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzB(int i7, int i9) throws IOException {
        this.zza.zzs(i7, (i9 >> 31) ^ (i9 + i9));
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzC(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhl)) {
            if (!z3) {
                while (i9 < list.size()) {
                    zzgr zzgrVar = this.zza;
                    int iIntValue = ((Integer) list.get(i9)).intValue();
                    zzgrVar.zzs(i7, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int iZzz = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                int iIntValue2 = ((Integer) list.get(i10)).intValue();
                iZzz += zzgr.zzz((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            this.zza.zzt(iZzz);
            while (i9 < list.size()) {
                zzgr zzgrVar2 = this.zza;
                int iIntValue3 = ((Integer) list.get(i9)).intValue();
                zzgrVar2.zzt((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i9++;
            }
            return;
        }
        zzhl zzhlVar = (zzhl) list;
        if (!z3) {
            while (i9 < zzhlVar.size()) {
                zzgr zzgrVar3 = this.zza;
                int iZze = zzhlVar.zze(i9);
                zzgrVar3.zzs(i7, (iZze >> 31) ^ (iZze + iZze));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int iZzz2 = 0;
        for (int i11 = 0; i11 < zzhlVar.size(); i11++) {
            int iZze2 = zzhlVar.zze(i11);
            iZzz2 += zzgr.zzz((iZze2 >> 31) ^ (iZze2 + iZze2));
        }
        this.zza.zzt(iZzz2);
        while (i9 < zzhlVar.size()) {
            zzgr zzgrVar4 = this.zza;
            int iZze3 = zzhlVar.zze(i9);
            zzgrVar4.zzt((iZze3 >> 31) ^ (iZze3 + iZze3));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzD(int i7, long j) throws IOException {
        this.zza.zzu(i7, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzE(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzib)) {
            if (!z3) {
                while (i9 < list.size()) {
                    zzgr zzgrVar = this.zza;
                    long jLongValue = ((Long) list.get(i9)).longValue();
                    zzgrVar.zzu(i7, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int iZzA = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                long jLongValue2 = ((Long) list.get(i10)).longValue();
                iZzA += zzgr.zzA((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            this.zza.zzt(iZzA);
            while (i9 < list.size()) {
                zzgr zzgrVar2 = this.zza;
                long jLongValue3 = ((Long) list.get(i9)).longValue();
                zzgrVar2.zzv((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i9++;
            }
            return;
        }
        zzib zzibVar = (zzib) list;
        if (!z3) {
            while (i9 < zzibVar.size()) {
                zzgr zzgrVar3 = this.zza;
                long jZze = zzibVar.zze(i9);
                zzgrVar3.zzu(i7, (jZze >> 63) ^ (jZze + jZze));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int iZzA2 = 0;
        for (int i11 = 0; i11 < zzibVar.size(); i11++) {
            long jZze2 = zzibVar.zze(i11);
            iZzA2 += zzgr.zzA((jZze2 >> 63) ^ (jZze2 + jZze2));
        }
        this.zza.zzt(iZzA2);
        while (i9 < zzibVar.size()) {
            zzgr zzgrVar4 = this.zza;
            long jZze3 = zzibVar.zze(i9);
            zzgrVar4.zzv((jZze3 >> 63) ^ (jZze3 + jZze3));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    @Deprecated
    public final void zzF(int i7) throws IOException {
        this.zza.zzr(i7, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzG(int i7, String str) throws IOException {
        this.zza.zzp(i7, str);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzH(int i7, List list) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhy)) {
            while (i9 < list.size()) {
                this.zza.zzp(i7, (String) list.get(i9));
                i9++;
            }
            return;
        }
        zzhy zzhyVar = (zzhy) list;
        while (i9 < list.size()) {
            Object objZzc = zzhyVar.zzc();
            if (objZzc instanceof String) {
                this.zza.zzp(i7, (String) objZzc);
            } else {
                this.zza.zze(i7, (zzgk) objZzc);
            }
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzI(int i7, int i9) throws IOException {
        this.zza.zzs(i7, i9);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzJ(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhl)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzs(i7, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int iZzz = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzz += zzgr.zzz(((Integer) list.get(i10)).intValue());
            }
            this.zza.zzt(iZzz);
            while (i9 < list.size()) {
                this.zza.zzt(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        zzhl zzhlVar = (zzhl) list;
        if (!z3) {
            while (i9 < zzhlVar.size()) {
                this.zza.zzs(i7, zzhlVar.zze(i9));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int iZzz2 = 0;
        for (int i11 = 0; i11 < zzhlVar.size(); i11++) {
            iZzz2 += zzgr.zzz(zzhlVar.zze(i11));
        }
        this.zza.zzt(iZzz2);
        while (i9 < zzhlVar.size()) {
            this.zza.zzt(zzhlVar.zze(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzK(int i7, long j) throws IOException {
        this.zza.zzu(i7, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzL(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzib)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzu(i7, ((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int iZzA = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzA += zzgr.zzA(((Long) list.get(i10)).longValue());
            }
            this.zza.zzt(iZzA);
            while (i9 < list.size()) {
                this.zza.zzv(((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        zzib zzibVar = (zzib) list;
        if (!z3) {
            while (i9 < zzibVar.size()) {
                this.zza.zzu(i7, zzibVar.zze(i9));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int iZzA2 = 0;
        for (int i11 = 0; i11 < zzibVar.size(); i11++) {
            iZzA2 += zzgr.zzA(zzibVar.zze(i11));
        }
        this.zza.zzt(iZzA2);
        while (i9 < zzibVar.size()) {
            this.zza.zzv(zzibVar.zze(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzb(int i7, boolean z3) throws IOException {
        this.zza.zzd(i7, z3);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzc(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzgb)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzd(i7, ((Boolean) list.get(i9)).booleanValue());
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Boolean) list.get(i11)).getClass();
                i10++;
            }
            this.zza.zzt(i10);
            while (i9 < list.size()) {
                this.zza.zzb(((Boolean) list.get(i9)).booleanValue() ? (byte) 1 : (byte) 0);
                i9++;
            }
            return;
        }
        zzgb zzgbVar = (zzgb) list;
        if (!z3) {
            while (i9 < zzgbVar.size()) {
                this.zza.zzd(i7, zzgbVar.zzf(i9));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzgbVar.size(); i13++) {
            zzgbVar.zzf(i13);
            i12++;
        }
        this.zza.zzt(i12);
        while (i9 < zzgbVar.size()) {
            this.zza.zzb(zzgbVar.zzf(i9) ? (byte) 1 : (byte) 0);
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzd(int i7, zzgk zzgkVar) throws IOException {
        this.zza.zze(i7, zzgkVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zze(int i7, List list) throws IOException {
        for (int i9 = 0; i9 < list.size(); i9++) {
            this.zza.zze(i7, (zzgk) list.get(i9));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzf(int i7, double d9) throws IOException {
        this.zza.zzh(i7, Double.doubleToRawLongBits(d9));
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzg(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzgt)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzh(i7, Double.doubleToRawLongBits(((Double) list.get(i9)).doubleValue()));
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Double) list.get(i11)).getClass();
                i10 += 8;
            }
            this.zza.zzt(i10);
            while (i9 < list.size()) {
                this.zza.zzi(Double.doubleToRawLongBits(((Double) list.get(i9)).doubleValue()));
                i9++;
            }
            return;
        }
        zzgt zzgtVar = (zzgt) list;
        if (!z3) {
            while (i9 < zzgtVar.size()) {
                this.zza.zzh(i7, Double.doubleToRawLongBits(zzgtVar.zze(i9)));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzgtVar.size(); i13++) {
            zzgtVar.zze(i13);
            i12 += 8;
        }
        this.zza.zzt(i12);
        while (i9 < zzgtVar.size()) {
            this.zza.zzi(Double.doubleToRawLongBits(zzgtVar.zze(i9)));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    @Deprecated
    public final void zzh(int i7) throws IOException {
        this.zza.zzr(i7, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzi(int i7, int i9) throws IOException {
        this.zza.zzj(i7, i9);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzj(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhl)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzj(i7, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int iZzA = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzA += zzgr.zzA(((Integer) list.get(i10)).intValue());
            }
            this.zza.zzt(iZzA);
            while (i9 < list.size()) {
                this.zza.zzk(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        zzhl zzhlVar = (zzhl) list;
        if (!z3) {
            while (i9 < zzhlVar.size()) {
                this.zza.zzj(i7, zzhlVar.zze(i9));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int iZzA2 = 0;
        for (int i11 = 0; i11 < zzhlVar.size(); i11++) {
            iZzA2 += zzgr.zzA(zzhlVar.zze(i11));
        }
        this.zza.zzt(iZzA2);
        while (i9 < zzhlVar.size()) {
            this.zza.zzk(zzhlVar.zze(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzk(int i7, int i9) throws IOException {
        this.zza.zzf(i7, i9);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzl(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhl)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzf(i7, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Integer) list.get(i11)).getClass();
                i10 += 4;
            }
            this.zza.zzt(i10);
            while (i9 < list.size()) {
                this.zza.zzg(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        zzhl zzhlVar = (zzhl) list;
        if (!z3) {
            while (i9 < zzhlVar.size()) {
                this.zza.zzf(i7, zzhlVar.zze(i9));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzhlVar.size(); i13++) {
            zzhlVar.zze(i13);
            i12 += 4;
        }
        this.zza.zzt(i12);
        while (i9 < zzhlVar.size()) {
            this.zza.zzg(zzhlVar.zze(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzm(int i7, long j) throws IOException {
        this.zza.zzh(i7, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzn(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzib)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzh(i7, ((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Long) list.get(i11)).getClass();
                i10 += 8;
            }
            this.zza.zzt(i10);
            while (i9 < list.size()) {
                this.zza.zzi(((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        zzib zzibVar = (zzib) list;
        if (!z3) {
            while (i9 < zzibVar.size()) {
                this.zza.zzh(i7, zzibVar.zze(i9));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzibVar.size(); i13++) {
            zzibVar.zze(i13);
            i12 += 8;
        }
        this.zza.zzt(i12);
        while (i9 < zzibVar.size()) {
            this.zza.zzi(zzibVar.zze(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzo(int i7, float f5) throws IOException {
        this.zza.zzf(i7, Float.floatToRawIntBits(f5));
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzp(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhd)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzf(i7, Float.floatToRawIntBits(((Float) list.get(i9)).floatValue()));
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Float) list.get(i11)).getClass();
                i10 += 4;
            }
            this.zza.zzt(i10);
            while (i9 < list.size()) {
                this.zza.zzg(Float.floatToRawIntBits(((Float) list.get(i9)).floatValue()));
                i9++;
            }
            return;
        }
        zzhd zzhdVar = (zzhd) list;
        if (!z3) {
            while (i9 < zzhdVar.size()) {
                this.zza.zzf(i7, Float.floatToRawIntBits(zzhdVar.zze(i9)));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzhdVar.size(); i13++) {
            zzhdVar.zze(i13);
            i12 += 4;
        }
        this.zza.zzt(i12);
        while (i9 < zzhdVar.size()) {
            this.zza.zzg(Float.floatToRawIntBits(zzhdVar.zze(i9)));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzq(int i7, Object obj, zzix zzixVar) throws IOException {
        zzgr zzgrVar = this.zza;
        zzgrVar.zzr(i7, 3);
        zzixVar.zzi((zzim) obj, zzgrVar.zza);
        zzgrVar.zzr(i7, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzr(int i7, int i9) throws IOException {
        this.zza.zzj(i7, i9);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzs(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhl)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzj(i7, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int iZzA = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzA += zzgr.zzA(((Integer) list.get(i10)).intValue());
            }
            this.zza.zzt(iZzA);
            while (i9 < list.size()) {
                this.zza.zzk(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        zzhl zzhlVar = (zzhl) list;
        if (!z3) {
            while (i9 < zzhlVar.size()) {
                this.zza.zzj(i7, zzhlVar.zze(i9));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int iZzA2 = 0;
        for (int i11 = 0; i11 < zzhlVar.size(); i11++) {
            iZzA2 += zzgr.zzA(zzhlVar.zze(i11));
        }
        this.zza.zzt(iZzA2);
        while (i9 < zzhlVar.size()) {
            this.zza.zzk(zzhlVar.zze(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzt(int i7, long j) throws IOException {
        this.zza.zzu(i7, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzu(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzib)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzu(i7, ((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int iZzA = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iZzA += zzgr.zzA(((Long) list.get(i10)).longValue());
            }
            this.zza.zzt(iZzA);
            while (i9 < list.size()) {
                this.zza.zzv(((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        zzib zzibVar = (zzib) list;
        if (!z3) {
            while (i9 < zzibVar.size()) {
                this.zza.zzu(i7, zzibVar.zze(i9));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int iZzA2 = 0;
        for (int i11 = 0; i11 < zzibVar.size(); i11++) {
            iZzA2 += zzgr.zzA(zzibVar.zze(i11));
        }
        this.zza.zzt(iZzA2);
        while (i9 < zzibVar.size()) {
            this.zza.zzv(zzibVar.zze(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzv(int i7, Object obj, zzix zzixVar) throws IOException {
        this.zza.zzm(i7, (zzim) obj, zzixVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzw(int i7, Object obj) throws IOException {
        if (obj instanceof zzgk) {
            this.zza.zzo(i7, (zzgk) obj);
        } else {
            this.zza.zzn(i7, (zzim) obj);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzx(int i7, int i9) throws IOException {
        this.zza.zzf(i7, i9);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzy(int i7, List list, boolean z3) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzhl)) {
            if (!z3) {
                while (i9 < list.size()) {
                    this.zza.zzf(i7, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            this.zza.zzr(i7, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Integer) list.get(i11)).getClass();
                i10 += 4;
            }
            this.zza.zzt(i10);
            while (i9 < list.size()) {
                this.zza.zzg(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        zzhl zzhlVar = (zzhl) list;
        if (!z3) {
            while (i9 < zzhlVar.size()) {
                this.zza.zzf(i7, zzhlVar.zze(i9));
                i9++;
            }
            return;
        }
        this.zza.zzr(i7, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < zzhlVar.size(); i13++) {
            zzhlVar.zze(i13);
            i12 += 4;
        }
        this.zza.zzt(i12);
        while (i9 < zzhlVar.size()) {
            this.zza.zzg(zzhlVar.zze(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzz(int i7, long j) throws IOException {
        this.zza.zzh(i7, j);
    }
}
