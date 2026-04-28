package com.google.android.gms.internal.play_billing;

import Z1.a;
import com.applovin.impl.N;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzip<T> implements zzix<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzjq.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzim zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzjj zzl;
    private final zzgx zzm;

    private zzip(int[] iArr, Object[] objArr, int i7, int i9, zzim zzimVar, boolean z3, int[] iArr2, int i10, int i11, zzir zzirVar, zzhz zzhzVar, zzjj zzjjVar, zzgx zzgxVar, zzih zzihVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i7;
        this.zzf = i9;
        boolean z7 = false;
        if (zzgxVar != null && (zzimVar instanceof zzhh)) {
            z7 = true;
        }
        this.zzh = z7;
        this.zzi = iArr2;
        this.zzj = i10;
        this.zzk = i11;
        this.zzl = zzjjVar;
        this.zzm = zzgxVar;
        this.zzg = zzimVar;
    }

    private static void zzA(Object obj) {
        if (!zzL(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzB(Object obj, Object obj2, int i7) {
        if (zzI(obj2, i7)) {
            int iZzs = zzs(i7) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException(N.j(this.zzc[i7], "Source subfield ", " is present but null: ", obj2.toString()));
            }
            zzix zzixVarZzv = zzv(i7);
            if (!zzI(obj, i7)) {
                if (zzL(object)) {
                    Object objZze = zzixVarZzv.zze();
                    zzixVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzD(obj, i7);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object objZze2 = zzixVarZzv.zze();
                zzixVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzixVarZzv.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, Object obj2, int i7) {
        int i9 = this.zzc[i7];
        if (zzM(obj2, i9, i7)) {
            int iZzs = zzs(i7) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException(N.j(this.zzc[i7], "Source subfield ", " is present but null: ", obj2.toString()));
            }
            zzix zzixVarZzv = zzv(i7);
            if (!zzM(obj, i9, i7)) {
                if (zzL(object)) {
                    Object objZze = zzixVarZzv.zze();
                    zzixVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzE(obj, i9, i7);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object objZze2 = zzixVarZzv.zze();
                zzixVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzixVarZzv.zzg(object2, object);
        }
    }

    private final void zzD(Object obj, int i7) {
        int iZzp = zzp(i7);
        long j = 1048575 & iZzp;
        if (j == 1048575) {
            return;
        }
        zzjq.zzq(obj, j, (1 << (iZzp >>> 20)) | zzjq.zzc(obj, j));
    }

    private final void zzE(Object obj, int i7, int i9) {
        zzjq.zzq(obj, zzp(i9) & 1048575, i7);
    }

    private final void zzF(Object obj, int i7, Object obj2) {
        zzb.putObject(obj, zzs(i7) & 1048575, obj2);
        zzD(obj, i7);
    }

    private final void zzG(Object obj, int i7, int i9, Object obj2) {
        zzb.putObject(obj, zzs(i9) & 1048575, obj2);
        zzE(obj, i7, i9);
    }

    private final boolean zzH(Object obj, Object obj2, int i7) {
        return zzI(obj, i7) == zzI(obj2, i7);
    }

    private final boolean zzI(Object obj, int i7) {
        int iZzp = zzp(i7);
        long j = iZzp & 1048575;
        if (j != 1048575) {
            return (zzjq.zzc(obj, j) & (1 << (iZzp >>> 20))) != 0;
        }
        int iZzs = zzs(i7);
        long j9 = iZzs & 1048575;
        switch (zzr(iZzs)) {
            case 0:
                return Double.doubleToRawLongBits(zzjq.zza(obj, j9)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzjq.zzb(obj, j9)) != 0;
            case 2:
                return zzjq.zzd(obj, j9) != 0;
            case 3:
                return zzjq.zzd(obj, j9) != 0;
            case 4:
                return zzjq.zzc(obj, j9) != 0;
            case 5:
                return zzjq.zzd(obj, j9) != 0;
            case 6:
                return zzjq.zzc(obj, j9) != 0;
            case 7:
                return zzjq.zzw(obj, j9);
            case 8:
                Object objZzf = zzjq.zzf(obj, j9);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzgk) {
                    return !zzgk.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzjq.zzf(obj, j9) != null;
            case 10:
                return !zzgk.zzb.equals(zzjq.zzf(obj, j9));
            case 11:
                return zzjq.zzc(obj, j9) != 0;
            case 12:
                return zzjq.zzc(obj, j9) != 0;
            case 13:
                return zzjq.zzc(obj, j9) != 0;
            case 14:
                return zzjq.zzd(obj, j9) != 0;
            case 15:
                return zzjq.zzc(obj, j9) != 0;
            case 16:
                return zzjq.zzd(obj, j9) != 0;
            case 17:
                return zzjq.zzf(obj, j9) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzJ(Object obj, int i7, int i9, int i10, int i11) {
        return i9 == 1048575 ? zzI(obj, i7) : (i10 & i11) != 0;
    }

    private static boolean zzK(Object obj, int i7, zzix zzixVar) {
        return zzixVar.zzk(zzjq.zzf(obj, i7 & 1048575));
    }

    private static boolean zzL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzhk) {
            return ((zzhk) obj).zzA();
        }
        return true;
    }

    private final boolean zzM(Object obj, int i7, int i9) {
        return zzjq.zzc(obj, (long) (zzp(i9) & 1048575)) == i7;
    }

    private static boolean zzN(Object obj, long j) {
        return ((Boolean) zzjq.zzf(obj, j)).booleanValue();
    }

    private static final void zzO(int i7, Object obj, zzjw zzjwVar) throws IOException {
        if (obj instanceof String) {
            zzjwVar.zzG(i7, (String) obj);
        } else {
            zzjwVar.zzd(i7, (zzgk) obj);
        }
    }

    public static zzjk zzd(Object obj) {
        zzhk zzhkVar = (zzhk) obj;
        zzjk zzjkVar = zzhkVar.zzc;
        if (zzjkVar != zzjk.zzc()) {
            return zzjkVar;
        }
        zzjk zzjkVarZzf = zzjk.zzf();
        zzhkVar.zzc = zzjkVarZzf;
        return zzjkVarZzf;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0395  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.play_billing.zzip zzl(java.lang.Class r32, com.google.android.gms.internal.play_billing.zzij r33, com.google.android.gms.internal.play_billing.zzir r34, com.google.android.gms.internal.play_billing.zzhz r35, com.google.android.gms.internal.play_billing.zzjj r36, com.google.android.gms.internal.play_billing.zzgx r37, com.google.android.gms.internal.play_billing.zzih r38) {
        /*
            Method dump skipped, instruction units count: 1038
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzip.zzl(java.lang.Class, com.google.android.gms.internal.play_billing.zzij, com.google.android.gms.internal.play_billing.zzir, com.google.android.gms.internal.play_billing.zzhz, com.google.android.gms.internal.play_billing.zzjj, com.google.android.gms.internal.play_billing.zzgx, com.google.android.gms.internal.play_billing.zzih):com.google.android.gms.internal.play_billing.zzip");
    }

    private static double zzm(Object obj, long j) {
        return ((Double) zzjq.zzf(obj, j)).doubleValue();
    }

    private static float zzn(Object obj, long j) {
        return ((Float) zzjq.zzf(obj, j)).floatValue();
    }

    private static int zzo(Object obj, long j) {
        return ((Integer) zzjq.zzf(obj, j)).intValue();
    }

    private final int zzp(int i7) {
        return this.zzc[i7 + 2];
    }

    private final int zzq(int i7, int i9) {
        int length = (this.zzc.length / 3) - 1;
        while (i9 <= length) {
            int i10 = (length + i9) >>> 1;
            int i11 = i10 * 3;
            int i12 = this.zzc[i11];
            if (i7 == i12) {
                return i11;
            }
            if (i7 < i12) {
                length = i10 - 1;
            } else {
                i9 = i10 + 1;
            }
        }
        return -1;
    }

    private static int zzr(int i7) {
        return (i7 >>> 20) & 255;
    }

    private final int zzs(int i7) {
        return this.zzc[i7 + 1];
    }

    private static long zzt(Object obj, long j) {
        return ((Long) zzjq.zzf(obj, j)).longValue();
    }

    private final zzhm zzu(int i7) {
        int i9 = i7 / 3;
        return (zzhm) this.zzd[i9 + i9 + 1];
    }

    private final zzix zzv(int i7) {
        Object[] objArr = this.zzd;
        int i9 = i7 / 3;
        int i10 = i9 + i9;
        zzix zzixVar = (zzix) objArr[i10];
        if (zzixVar != null) {
            return zzixVar;
        }
        zzix zzixVarZzb = zziu.zza().zzb((Class) objArr[i10 + 1]);
        this.zzd[i10] = zzixVarZzb;
        return zzixVarZzb;
    }

    private final Object zzw(int i7) {
        int i9 = i7 / 3;
        return this.zzd[i9 + i9];
    }

    private final Object zzx(Object obj, int i7) {
        zzix zzixVarZzv = zzv(i7);
        int iZzs = zzs(i7) & 1048575;
        if (!zzI(obj, i7)) {
            return zzixVarZzv.zze();
        }
        Object object = zzb.getObject(obj, iZzs);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzixVarZzv.zze();
        if (object != null) {
            zzixVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzy(Object obj, int i7, int i9) {
        zzix zzixVarZzv = zzv(i9);
        if (!zzM(obj, i7, i9)) {
            return zzixVarZzv.zze();
        }
        Object object = zzb.getObject(obj, zzs(i9) & 1048575);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzixVarZzv.zze();
        if (object != null) {
            zzixVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzz(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbQ = a.q("Field ", str, " for ", name, " not found. Known fields are ");
            sbQ.append(string);
            throw new RuntimeException(sbQ.toString());
        }
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // com.google.android.gms.internal.play_billing.zzix
    public final int zza(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 2190
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzip.zza(java.lang.Object):int");
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final int zzb(Object obj) {
        int i7;
        long jDoubleToLongBits;
        int i9;
        int iFloatToIntBits;
        int iZzc;
        int i10;
        int i11 = 0;
        for (int i12 = 0; i12 < this.zzc.length; i12 += 3) {
            int iZzs = zzs(i12);
            int[] iArr = this.zzc;
            int i13 = 1048575 & iZzs;
            int iZzr = zzr(iZzs);
            int i14 = iArr[i12];
            long j = i13;
            int iHashCode = 37;
            switch (iZzr) {
                case 0:
                    i7 = i11 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzjq.zza(obj, j));
                    byte[] bArr = zzhp.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i11 = i7 + iZzc;
                    break;
                case 1:
                    i9 = i11 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzjq.zzb(obj, j));
                    i11 = iFloatToIntBits + i9;
                    break;
                case 2:
                    i7 = i11 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j);
                    byte[] bArr2 = zzhp.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i11 = i7 + iZzc;
                    break;
                case 3:
                    i7 = i11 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j);
                    byte[] bArr3 = zzhp.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i11 = i7 + iZzc;
                    break;
                case 4:
                    i7 = i11 * 53;
                    iZzc = zzjq.zzc(obj, j);
                    i11 = i7 + iZzc;
                    break;
                case 5:
                    i7 = i11 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j);
                    byte[] bArr4 = zzhp.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i11 = i7 + iZzc;
                    break;
                case 6:
                    i7 = i11 * 53;
                    iZzc = zzjq.zzc(obj, j);
                    i11 = i7 + iZzc;
                    break;
                case 7:
                    i9 = i11 * 53;
                    iFloatToIntBits = zzhp.zza(zzjq.zzw(obj, j));
                    i11 = iFloatToIntBits + i9;
                    break;
                case 8:
                    i9 = i11 * 53;
                    iFloatToIntBits = ((String) zzjq.zzf(obj, j)).hashCode();
                    i11 = iFloatToIntBits + i9;
                    break;
                case 9:
                    i10 = i11 * 53;
                    Object objZzf = zzjq.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i11 = i10 + iHashCode;
                    break;
                case 10:
                    i9 = i11 * 53;
                    iFloatToIntBits = zzjq.zzf(obj, j).hashCode();
                    i11 = iFloatToIntBits + i9;
                    break;
                case 11:
                    i7 = i11 * 53;
                    iZzc = zzjq.zzc(obj, j);
                    i11 = i7 + iZzc;
                    break;
                case 12:
                    i7 = i11 * 53;
                    iZzc = zzjq.zzc(obj, j);
                    i11 = i7 + iZzc;
                    break;
                case 13:
                    i7 = i11 * 53;
                    iZzc = zzjq.zzc(obj, j);
                    i11 = i7 + iZzc;
                    break;
                case 14:
                    i7 = i11 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j);
                    byte[] bArr5 = zzhp.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i11 = i7 + iZzc;
                    break;
                case 15:
                    i7 = i11 * 53;
                    iZzc = zzjq.zzc(obj, j);
                    i11 = i7 + iZzc;
                    break;
                case 16:
                    i7 = i11 * 53;
                    jDoubleToLongBits = zzjq.zzd(obj, j);
                    byte[] bArr6 = zzhp.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i11 = i7 + iZzc;
                    break;
                case 17:
                    i10 = i11 * 53;
                    Object objZzf2 = zzjq.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i11 = i10 + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i9 = i11 * 53;
                    iFloatToIntBits = zzjq.zzf(obj, j).hashCode();
                    i11 = iFloatToIntBits + i9;
                    break;
                case 50:
                    i9 = i11 * 53;
                    iFloatToIntBits = zzjq.zzf(obj, j).hashCode();
                    i11 = iFloatToIntBits + i9;
                    break;
                case 51:
                    if (zzM(obj, i14, i12)) {
                        i7 = i11 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzm(obj, j));
                        byte[] bArr7 = zzhp.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i11 = i7 + iZzc;
                    }
                    break;
                case 52:
                    if (zzM(obj, i14, i12)) {
                        i9 = i11 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzn(obj, j));
                        i11 = iFloatToIntBits + i9;
                    }
                    break;
                case 53:
                    if (zzM(obj, i14, i12)) {
                        i7 = i11 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr8 = zzhp.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i11 = i7 + iZzc;
                    }
                    break;
                case 54:
                    if (zzM(obj, i14, i12)) {
                        i7 = i11 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr9 = zzhp.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i11 = i7 + iZzc;
                    }
                    break;
                case 55:
                    if (zzM(obj, i14, i12)) {
                        i7 = i11 * 53;
                        iZzc = zzo(obj, j);
                        i11 = i7 + iZzc;
                    }
                    break;
                case 56:
                    if (zzM(obj, i14, i12)) {
                        i7 = i11 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr10 = zzhp.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i11 = i7 + iZzc;
                    }
                    break;
                case 57:
                    if (zzM(obj, i14, i12)) {
                        i7 = i11 * 53;
                        iZzc = zzo(obj, j);
                        i11 = i7 + iZzc;
                    }
                    break;
                case 58:
                    if (zzM(obj, i14, i12)) {
                        i9 = i11 * 53;
                        iFloatToIntBits = zzhp.zza(zzN(obj, j));
                        i11 = iFloatToIntBits + i9;
                    }
                    break;
                case 59:
                    if (zzM(obj, i14, i12)) {
                        i9 = i11 * 53;
                        iFloatToIntBits = ((String) zzjq.zzf(obj, j)).hashCode();
                        i11 = iFloatToIntBits + i9;
                    }
                    break;
                case 60:
                    if (zzM(obj, i14, i12)) {
                        i9 = i11 * 53;
                        iFloatToIntBits = zzjq.zzf(obj, j).hashCode();
                        i11 = iFloatToIntBits + i9;
                    }
                    break;
                case 61:
                    if (zzM(obj, i14, i12)) {
                        i9 = i11 * 53;
                        iFloatToIntBits = zzjq.zzf(obj, j).hashCode();
                        i11 = iFloatToIntBits + i9;
                    }
                    break;
                case 62:
                    if (zzM(obj, i14, i12)) {
                        i7 = i11 * 53;
                        iZzc = zzo(obj, j);
                        i11 = i7 + iZzc;
                    }
                    break;
                case 63:
                    if (zzM(obj, i14, i12)) {
                        i7 = i11 * 53;
                        iZzc = zzo(obj, j);
                        i11 = i7 + iZzc;
                    }
                    break;
                case 64:
                    if (zzM(obj, i14, i12)) {
                        i7 = i11 * 53;
                        iZzc = zzo(obj, j);
                        i11 = i7 + iZzc;
                    }
                    break;
                case 65:
                    if (zzM(obj, i14, i12)) {
                        i7 = i11 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr11 = zzhp.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i11 = i7 + iZzc;
                    }
                    break;
                case 66:
                    if (zzM(obj, i14, i12)) {
                        i7 = i11 * 53;
                        iZzc = zzo(obj, j);
                        i11 = i7 + iZzc;
                    }
                    break;
                case 67:
                    if (zzM(obj, i14, i12)) {
                        i7 = i11 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr12 = zzhp.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i11 = i7 + iZzc;
                    }
                    break;
                case 68:
                    if (zzM(obj, i14, i12)) {
                        i9 = i11 * 53;
                        iFloatToIntBits = zzjq.zzf(obj, j).hashCode();
                        i11 = iFloatToIntBits + i9;
                    }
                    break;
            }
        }
        int iHashCode2 = ((zzhk) obj).zzc.hashCode() + (i11 * 53);
        return this.zzh ? (iHashCode2 * 53) + ((zzhh) obj).zzb.zza.hashCode() : iHashCode2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:594:0x0f14, code lost:
    
        if (r1 == r13) goto L596;
     */
    /* JADX WARN: Code restructure failed: missing block: B:595:0x0f16, code lost:
    
        r41.putInt(r46, r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x0f1c, code lost:
    
        r1 = r14.zzj;
     */
    /* JADX WARN: Code restructure failed: missing block: B:598:0x0f20, code lost:
    
        if (r1 >= r14.zzk) goto L712;
     */
    /* JADX WARN: Code restructure failed: missing block: B:599:0x0f22, code lost:
    
        r2 = r14.zzi;
        r3 = r14.zzc;
        r2 = r2[r1];
        r3 = r3[r2];
        r3 = com.google.android.gms.internal.play_billing.zzjq.zzf(r46, r14.zzs(r2) & r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:600:0x0f34, code lost:
    
        if (r3 != null) goto L602;
     */
    /* JADX WARN: Code restructure failed: missing block: B:603:0x0f3c, code lost:
    
        if (r14.zzu(r2) != null) goto L713;
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x0f3f, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x0f41, code lost:
    
        r3 = (com.google.android.gms.internal.play_billing.zzig) r3;
        r0 = (com.google.android.gms.internal.play_billing.zzif) r14.zzw(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:607:0x0f49, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:609:0x0f4c, code lost:
    
        if (r0 != 0) goto L614;
     */
    /* JADX WARN: Code restructure failed: missing block: B:610:0x0f4e, code lost:
    
        if (r8 != r12) goto L612;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x0f56, code lost:
    
        throw new com.google.android.gms.internal.play_billing.zzhr("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x0f57, code lost:
    
        if (r8 > r12) goto L617;
     */
    /* JADX WARN: Code restructure failed: missing block: B:615:0x0f59, code lost:
    
        if (r9 != r0) goto L617;
     */
    /* JADX WARN: Code restructure failed: missing block: B:616:0x0f5b, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:618:0x0f61, code lost:
    
        throw new com.google.android.gms.internal.play_billing.zzhr("Failed to parse the message.");
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0e72 A[PHI: r10 r11 r12 r14 r20 r42
  0x0e72: PHI (r10v61 com.google.android.gms.internal.play_billing.zzfz) = 
  (r10v40 com.google.android.gms.internal.play_billing.zzfz)
  (r10v41 com.google.android.gms.internal.play_billing.zzfz)
  (r10v42 com.google.android.gms.internal.play_billing.zzfz)
  (r10v43 com.google.android.gms.internal.play_billing.zzfz)
  (r10v44 com.google.android.gms.internal.play_billing.zzfz)
  (r10v45 com.google.android.gms.internal.play_billing.zzfz)
  (r10v46 com.google.android.gms.internal.play_billing.zzfz)
  (r10v47 com.google.android.gms.internal.play_billing.zzfz)
  (r10v49 com.google.android.gms.internal.play_billing.zzfz)
  (r10v54 com.google.android.gms.internal.play_billing.zzfz)
  (r10v62 com.google.android.gms.internal.play_billing.zzfz)
 binds: [B:573:0x0e5b, B:570:0x0e36, B:567:0x0e15, B:564:0x0df4, B:561:0x0dd3, B:558:0x0db1, B:551:0x0d87, B:537:0x0d41, B:531:0x0cf4, B:514:0x0c70, B:505:0x0c03] A[DONT_GENERATE, DONT_INLINE]
  0x0e72: PHI (r11v75 int) = 
  (r11v52 int)
  (r11v53 int)
  (r11v54 int)
  (r11v55 int)
  (r11v56 int)
  (r11v57 int)
  (r11v58 int)
  (r11v59 int)
  (r11v61 int)
  (r11v67 int)
  (r11v76 int)
 binds: [B:573:0x0e5b, B:570:0x0e36, B:567:0x0e15, B:564:0x0df4, B:561:0x0dd3, B:558:0x0db1, B:551:0x0d87, B:537:0x0d41, B:531:0x0cf4, B:514:0x0c70, B:505:0x0c03] A[DONT_GENERATE, DONT_INLINE]
  0x0e72: PHI (r12v63 int) = 
  (r12v34 int)
  (r12v35 int)
  (r12v36 int)
  (r12v37 int)
  (r12v38 int)
  (r12v39 int)
  (r12v40 int)
  (r12v41 int)
  (r12v44 int)
  (r12v52 int)
  (r12v64 int)
 binds: [B:573:0x0e5b, B:570:0x0e36, B:567:0x0e15, B:564:0x0df4, B:561:0x0dd3, B:558:0x0db1, B:551:0x0d87, B:537:0x0d41, B:531:0x0cf4, B:514:0x0c70, B:505:0x0c03] A[DONT_GENERATE, DONT_INLINE]
  0x0e72: PHI (r14v64 com.google.android.gms.internal.play_billing.zzip<T>) = 
  (r14v39 com.google.android.gms.internal.play_billing.zzip<T>)
  (r14v40 com.google.android.gms.internal.play_billing.zzip<T>)
  (r14v41 com.google.android.gms.internal.play_billing.zzip<T>)
  (r14v42 com.google.android.gms.internal.play_billing.zzip<T>)
  (r14v43 com.google.android.gms.internal.play_billing.zzip<T>)
  (r14v44 com.google.android.gms.internal.play_billing.zzip<T>)
  (r14v45 com.google.android.gms.internal.play_billing.zzip<T>)
  (r14v46 com.google.android.gms.internal.play_billing.zzip<T>)
  (r14v50 com.google.android.gms.internal.play_billing.zzip<T>)
  (r14v58 com.google.android.gms.internal.play_billing.zzip<T>)
  (r14v65 com.google.android.gms.internal.play_billing.zzip<T>)
 binds: [B:573:0x0e5b, B:570:0x0e36, B:567:0x0e15, B:564:0x0df4, B:561:0x0dd3, B:558:0x0db1, B:551:0x0d87, B:537:0x0d41, B:531:0x0cf4, B:514:0x0c70, B:505:0x0c03] A[DONT_GENERATE, DONT_INLINE]
  0x0e72: PHI (r20v20 int) = 
  (r20v4 int)
  (r20v5 int)
  (r20v6 int)
  (r20v7 int)
  (r20v8 int)
  (r20v9 int)
  (r20v10 int)
  (r20v11 int)
  (r20v13 int)
  (r20v15 int)
  (r20v21 int)
 binds: [B:573:0x0e5b, B:570:0x0e36, B:567:0x0e15, B:564:0x0df4, B:561:0x0dd3, B:558:0x0db1, B:551:0x0d87, B:537:0x0d41, B:531:0x0cf4, B:514:0x0c70, B:505:0x0c03] A[DONT_GENERATE, DONT_INLINE]
  0x0e72: PHI (r42v16 int) = 
  (r42v0 int)
  (r42v1 int)
  (r42v2 int)
  (r42v3 int)
  (r42v4 int)
  (r42v5 int)
  (r42v6 int)
  (r42v7 int)
  (r42v9 int)
  (r42v11 int)
  (r42v17 int)
 binds: [B:573:0x0e5b, B:570:0x0e36, B:567:0x0e15, B:564:0x0df4, B:561:0x0dd3, B:558:0x0db1, B:551:0x0d87, B:537:0x0d41, B:531:0x0cf4, B:514:0x0c70, B:505:0x0c03] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0eab  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0ed8  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x0b82 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:661:0x0e75 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:664:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:701:0x0e8b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:703:0x0b96 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x024f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzc(java.lang.Object r46, byte[] r47, int r48, int r49, int r50, com.google.android.gms.internal.play_billing.zzfz r51) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 4082
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzip.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.zzfz):int");
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final Object zze() {
        return ((zzhk) this.zzg).zzp();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    @Override // com.google.android.gms.internal.play_billing.zzix
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzf(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzip.zzf(java.lang.Object):void");
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final void zzg(Object obj, Object obj2) {
        zzA(obj);
        obj2.getClass();
        for (int i7 = 0; i7 < this.zzc.length; i7 += 3) {
            int iZzs = zzs(i7);
            int i9 = 1048575 & iZzs;
            int[] iArr = this.zzc;
            int iZzr = zzr(iZzs);
            int i10 = iArr[i7];
            long j = i9;
            switch (iZzr) {
                case 0:
                    if (zzI(obj2, i7)) {
                        zzjq.zzo(obj, j, zzjq.zza(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 1:
                    if (zzI(obj2, i7)) {
                        zzjq.zzp(obj, j, zzjq.zzb(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 2:
                    if (zzI(obj2, i7)) {
                        zzjq.zzr(obj, j, zzjq.zzd(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 3:
                    if (zzI(obj2, i7)) {
                        zzjq.zzr(obj, j, zzjq.zzd(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 4:
                    if (zzI(obj2, i7)) {
                        zzjq.zzq(obj, j, zzjq.zzc(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 5:
                    if (zzI(obj2, i7)) {
                        zzjq.zzr(obj, j, zzjq.zzd(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 6:
                    if (zzI(obj2, i7)) {
                        zzjq.zzq(obj, j, zzjq.zzc(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 7:
                    if (zzI(obj2, i7)) {
                        zzjq.zzm(obj, j, zzjq.zzw(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 8:
                    if (zzI(obj2, i7)) {
                        zzjq.zzs(obj, j, zzjq.zzf(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 9:
                    zzB(obj, obj2, i7);
                    break;
                case 10:
                    if (zzI(obj2, i7)) {
                        zzjq.zzs(obj, j, zzjq.zzf(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 11:
                    if (zzI(obj2, i7)) {
                        zzjq.zzq(obj, j, zzjq.zzc(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 12:
                    if (zzI(obj2, i7)) {
                        zzjq.zzq(obj, j, zzjq.zzc(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 13:
                    if (zzI(obj2, i7)) {
                        zzjq.zzq(obj, j, zzjq.zzc(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 14:
                    if (zzI(obj2, i7)) {
                        zzjq.zzr(obj, j, zzjq.zzd(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 15:
                    if (zzI(obj2, i7)) {
                        zzjq.zzq(obj, j, zzjq.zzc(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 16:
                    if (zzI(obj2, i7)) {
                        zzjq.zzr(obj, j, zzjq.zzd(obj2, j));
                        zzD(obj, i7);
                    }
                    break;
                case 17:
                    zzB(obj, obj2, i7);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzho zzhoVarZzd = (zzho) zzjq.zzf(obj, j);
                    zzho zzhoVar = (zzho) zzjq.zzf(obj2, j);
                    int size = zzhoVarZzd.size();
                    int size2 = zzhoVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzhoVarZzd.zzc()) {
                            zzhoVarZzd = zzhoVarZzd.zzd(size2 + size);
                        }
                        zzhoVarZzd.addAll(zzhoVar);
                    }
                    if (size > 0) {
                        zzhoVar = zzhoVarZzd;
                    }
                    zzjq.zzs(obj, j, zzhoVar);
                    break;
                case 50:
                    int i11 = zziz.zza;
                    zzjq.zzs(obj, j, zzih.zza(zzjq.zzf(obj, j), zzjq.zzf(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzM(obj2, i10, i7)) {
                        zzjq.zzs(obj, j, zzjq.zzf(obj2, j));
                        zzE(obj, i10, i7);
                    }
                    break;
                case 60:
                    zzC(obj, obj2, i7);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzM(obj2, i10, i7)) {
                        zzjq.zzs(obj, j, zzjq.zzf(obj2, j));
                        zzE(obj, i10, i7);
                    }
                    break;
                case 68:
                    zzC(obj, obj2, i7);
                    break;
            }
        }
        zziz.zzp(this.zzl, obj, obj2);
        if (this.zzh) {
            zziz.zzo(this.zzm, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final void zzh(Object obj, byte[] bArr, int i7, int i9, zzfz zzfzVar) throws IOException {
        zzc(obj, bArr, i7, i9, 0, zzfzVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v23 */
    @Override // com.google.android.gms.internal.play_billing.zzix
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzi(java.lang.Object r21, com.google.android.gms.internal.play_billing.zzjw r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1740
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzip.zzi(java.lang.Object, com.google.android.gms.internal.play_billing.zzjw):void");
    }

    @Override // com.google.android.gms.internal.play_billing.zzix
    public final boolean zzj(Object obj, Object obj2) {
        boolean zZzE;
        for (int i7 = 0; i7 < this.zzc.length; i7 += 3) {
            int iZzs = zzs(i7);
            long j = iZzs & 1048575;
            switch (zzr(iZzs)) {
                case 0:
                    if (!zzH(obj, obj2, i7) || Double.doubleToLongBits(zzjq.zza(obj, j)) != Double.doubleToLongBits(zzjq.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzH(obj, obj2, i7) || Float.floatToIntBits(zzjq.zzb(obj, j)) != Float.floatToIntBits(zzjq.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzH(obj, obj2, i7) || zzjq.zzd(obj, j) != zzjq.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzH(obj, obj2, i7) || zzjq.zzd(obj, j) != zzjq.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzH(obj, obj2, i7) || zzjq.zzc(obj, j) != zzjq.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzH(obj, obj2, i7) || zzjq.zzd(obj, j) != zzjq.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzH(obj, obj2, i7) || zzjq.zzc(obj, j) != zzjq.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzH(obj, obj2, i7) || zzjq.zzw(obj, j) != zzjq.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzH(obj, obj2, i7) || !zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzH(obj, obj2, i7) || !zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzH(obj, obj2, i7) || !zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzH(obj, obj2, i7) || zzjq.zzc(obj, j) != zzjq.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzH(obj, obj2, i7) || zzjq.zzc(obj, j) != zzjq.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzH(obj, obj2, i7) || zzjq.zzc(obj, j) != zzjq.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzH(obj, obj2, i7) || zzjq.zzd(obj, j) != zzjq.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzH(obj, obj2, i7) || zzjq.zzc(obj, j) != zzjq.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzH(obj, obj2, i7) || zzjq.zzd(obj, j) != zzjq.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzH(obj, obj2, i7) || !zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzE = zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j));
                    break;
                case 50:
                    zZzE = zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzp = zzp(i7) & 1048575;
                    if (zzjq.zzc(obj, jZzp) != zzjq.zzc(obj2, jZzp) || !zziz.zzE(zzjq.zzf(obj, j), zzjq.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    break;
            }
            if (!zZzE) {
                return false;
            }
        }
        if (!((zzhk) obj).zzc.equals(((zzhk) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzhh) obj).zzb.equals(((zzhh) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009b  */
    @Override // com.google.android.gms.internal.play_billing.zzix
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzk(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzip.zzk(java.lang.Object):boolean");
    }
}
