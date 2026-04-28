package com.google.android.gms.internal.ads;

import com.applovin.impl.N;
import com.ss.ttm.player.C;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzhav<T> implements zzhbl<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhce.zzi();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzhas zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzhbx zzm;
    private final zzgys zzn;

    private zzhav(int[] iArr, Object[] objArr, int i7, int i9, zzhas zzhasVar, boolean z3, int[] iArr2, int i10, int i11, zzhay zzhayVar, zzhaf zzhafVar, zzhbx zzhbxVar, zzgys zzgysVar, zzhan zzhanVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i7;
        this.zzf = i9;
        this.zzi = zzhasVar instanceof zzgzh;
        boolean z7 = false;
        if (zzgysVar != null && (zzhasVar instanceof zzgzd)) {
            z7 = true;
        }
        this.zzh = z7;
        this.zzj = iArr2;
        this.zzk = i10;
        this.zzl = i11;
        this.zzm = zzhbxVar;
        this.zzn = zzgysVar;
        this.zzg = zzhasVar;
    }

    private final Object zzA(Object obj, int i7) {
        zzhbl zzhblVarZzx = zzx(i7);
        int iZzu = zzu(i7) & 1048575;
        if (!zzN(obj, i7)) {
            return zzhblVarZzx.zze();
        }
        Object object = zzb.getObject(obj, iZzu);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzhblVarZzx.zze();
        if (object != null) {
            zzhblVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzB(Object obj, int i7, int i9) {
        zzhbl zzhblVarZzx = zzx(i9);
        if (!zzR(obj, i7, i9)) {
            return zzhblVarZzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i9) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzhblVarZzx.zze();
        if (object != null) {
            zzhblVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e2) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbQ = Z1.a.q("Field ", str, " for ", name, " not found. Known fields are ");
            sbQ.append(string);
            throw new RuntimeException(sbQ.toString(), e2);
        }
    }

    private static void zzD(Object obj) {
        if (!zzQ(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzE(Object obj, Object obj2, int i7) {
        if (zzN(obj2, i7)) {
            int iZzu = zzu(i7) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException(N.j(this.zzc[i7], "Source subfield ", " is present but null: ", obj2.toString()));
            }
            zzhbl zzhblVarZzx = zzx(i7);
            if (!zzN(obj, i7)) {
                if (zzQ(object)) {
                    Object objZze = zzhblVarZzx.zze();
                    zzhblVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzH(obj, i7);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzhblVarZzx.zze();
                zzhblVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzhblVarZzx.zzg(object2, object);
        }
    }

    private final void zzF(Object obj, Object obj2, int i7) {
        int[] iArr = this.zzc;
        int i9 = iArr[i7];
        if (zzR(obj2, i9, i7)) {
            int iZzu = zzu(i7) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException(N.j(iArr[i7], "Source subfield ", " is present but null: ", obj2.toString()));
            }
            zzhbl zzhblVarZzx = zzx(i7);
            if (!zzR(obj, i9, i7)) {
                if (zzQ(object)) {
                    Object objZze = zzhblVarZzx.zze();
                    zzhblVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzI(obj, i9, i7);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzhblVarZzx.zze();
                zzhblVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzhblVarZzx.zzg(object2, object);
        }
    }

    private final void zzG(Object obj, int i7, zzhbf zzhbfVar) throws IOException {
        long j = i7 & 1048575;
        if (zzM(i7)) {
            zzhce.zzv(obj, j, zzhbfVar.zzs());
        } else if (this.zzi) {
            zzhce.zzv(obj, j, zzhbfVar.zzr());
        } else {
            zzhce.zzv(obj, j, zzhbfVar.zzp());
        }
    }

    private final void zzH(Object obj, int i7) {
        int iZzr = zzr(i7);
        long j = 1048575 & iZzr;
        if (j == 1048575) {
            return;
        }
        zzhce.zzt(obj, j, (1 << (iZzr >>> 20)) | zzhce.zzd(obj, j));
    }

    private final void zzI(Object obj, int i7, int i9) {
        zzhce.zzt(obj, zzr(i9) & 1048575, i7);
    }

    private final void zzJ(Object obj, int i7, Object obj2) {
        zzb.putObject(obj, zzu(i7) & 1048575, obj2);
        zzH(obj, i7);
    }

    private final void zzK(Object obj, int i7, int i9, Object obj2) {
        zzb.putObject(obj, zzu(i9) & 1048575, obj2);
        zzI(obj, i7, i9);
    }

    private final boolean zzL(Object obj, Object obj2, int i7) {
        return zzN(obj, i7) == zzN(obj2, i7);
    }

    private static boolean zzM(int i7) {
        return (i7 & C.ENCODING_PCM_A_LAW) != 0;
    }

    private final boolean zzN(Object obj, int i7) {
        int iZzr = zzr(i7);
        long j = iZzr & 1048575;
        if (j != 1048575) {
            return (zzhce.zzd(obj, j) & (1 << (iZzr >>> 20))) != 0;
        }
        int iZzu = zzu(i7);
        long j9 = iZzu & 1048575;
        switch (zzt(iZzu)) {
            case 0:
                return Double.doubleToRawLongBits(zzhce.zzb(obj, j9)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhce.zzc(obj, j9)) != 0;
            case 2:
                return zzhce.zzf(obj, j9) != 0;
            case 3:
                return zzhce.zzf(obj, j9) != 0;
            case 4:
                return zzhce.zzd(obj, j9) != 0;
            case 5:
                return zzhce.zzf(obj, j9) != 0;
            case 6:
                return zzhce.zzd(obj, j9) != 0;
            case 7:
                return zzhce.zzz(obj, j9);
            case 8:
                Object objZzh = zzhce.zzh(obj, j9);
                if (objZzh instanceof String) {
                    return !((String) objZzh).isEmpty();
                }
                if (objZzh instanceof zzgxz) {
                    return !zzgxz.zzb.equals(objZzh);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzhce.zzh(obj, j9) != null;
            case 10:
                return !zzgxz.zzb.equals(zzhce.zzh(obj, j9));
            case 11:
                return zzhce.zzd(obj, j9) != 0;
            case 12:
                return zzhce.zzd(obj, j9) != 0;
            case 13:
                return zzhce.zzd(obj, j9) != 0;
            case 14:
                return zzhce.zzf(obj, j9) != 0;
            case 15:
                return zzhce.zzd(obj, j9) != 0;
            case 16:
                return zzhce.zzf(obj, j9) != 0;
            case 17:
                return zzhce.zzh(obj, j9) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzO(Object obj, int i7, int i9, int i10, int i11) {
        return i9 == 1048575 ? zzN(obj, i7) : (i10 & i11) != 0;
    }

    private static boolean zzP(Object obj, int i7, zzhbl zzhblVar) {
        return zzhblVar.zzl(zzhce.zzh(obj, i7 & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzgzh) {
            return ((zzgzh) obj).zzcd();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i7, int i9) {
        return zzhce.zzd(obj, (long) (zzr(i9) & 1048575)) == i7;
    }

    private static boolean zzS(Object obj, long j) {
        return ((Boolean) zzhce.zzh(obj, j)).booleanValue();
    }

    private static final void zzT(int i7, Object obj, zzhcm zzhcmVar) throws IOException {
        if (obj instanceof String) {
            zzhcmVar.zzG(i7, (String) obj);
        } else {
            zzhcmVar.zzd(i7, (zzgxz) obj);
        }
    }

    public static zzhby zzd(Object obj) {
        zzgzh zzgzhVar = (zzgzh) obj;
        zzhby zzhbyVar = zzgzhVar.zzt;
        if (zzhbyVar != zzhby.zzc()) {
            return zzhbyVar;
        }
        zzhby zzhbyVarZzf = zzhby.zzf();
        zzgzhVar.zzt = zzhbyVarZzf;
        return zzhbyVarZzf;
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
    public static com.google.android.gms.internal.ads.zzhav zzm(java.lang.Class r32, com.google.android.gms.internal.ads.zzhap r33, com.google.android.gms.internal.ads.zzhay r34, com.google.android.gms.internal.ads.zzhaf r35, com.google.android.gms.internal.ads.zzhbx r36, com.google.android.gms.internal.ads.zzgys r37, com.google.android.gms.internal.ads.zzhan r38) {
        /*
            Method dump skipped, instruction units count: 1038
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhav.zzm(java.lang.Class, com.google.android.gms.internal.ads.zzhap, com.google.android.gms.internal.ads.zzhay, com.google.android.gms.internal.ads.zzhaf, com.google.android.gms.internal.ads.zzhbx, com.google.android.gms.internal.ads.zzgys, com.google.android.gms.internal.ads.zzhan):com.google.android.gms.internal.ads.zzhav");
    }

    private static double zzn(Object obj, long j) {
        return ((Double) zzhce.zzh(obj, j)).doubleValue();
    }

    private static float zzo(Object obj, long j) {
        return ((Float) zzhce.zzh(obj, j)).floatValue();
    }

    private static int zzp(Object obj, long j) {
        return ((Integer) zzhce.zzh(obj, j)).intValue();
    }

    private final int zzq(int i7) {
        if (i7 < this.zze || i7 > this.zzf) {
            return -1;
        }
        return zzs(i7, 0);
    }

    private final int zzr(int i7) {
        return this.zzc[i7 + 2];
    }

    private final int zzs(int i7, int i9) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i9 <= length) {
            int i10 = (length + i9) >>> 1;
            int i11 = i10 * 3;
            int i12 = iArr[i11];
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

    private static int zzt(int i7) {
        return (i7 >>> 20) & 255;
    }

    private final int zzu(int i7) {
        return this.zzc[i7 + 1];
    }

    private static long zzv(Object obj, long j) {
        return ((Long) zzhce.zzh(obj, j)).longValue();
    }

    private final zzgzn zzw(int i7) {
        int i9 = i7 / 3;
        return (zzgzn) this.zzd[i9 + i9 + 1];
    }

    private final zzhbl zzx(int i7) {
        Object[] objArr = this.zzd;
        int i9 = i7 / 3;
        int i10 = i9 + i9;
        zzhbl zzhblVar = (zzhbl) objArr[i10];
        if (zzhblVar != null) {
            return zzhblVar;
        }
        zzhbl zzhblVarZzb = zzhbc.zza().zzb((Class) objArr[i10 + 1]);
        objArr[i10] = zzhblVarZzb;
        return zzhblVarZzb;
    }

    private final Object zzy(Object obj, int i7, Object obj2, zzhbx zzhbxVar, Object obj3) {
        int i9 = this.zzc[i7];
        Object objZzh = zzhce.zzh(obj, zzu(i7) & 1048575);
        if (objZzh == null || zzw(i7) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i7) {
        int i9 = i7 / 3;
        return this.zzd[i9 + i9];
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // com.google.android.gms.internal.ads.zzhbl
    public final int zza(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 2184
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhav.zza(java.lang.Object):int");
    }

    @Override // com.google.android.gms.internal.ads.zzhbl
    public final int zzb(Object obj) {
        int i7;
        long jDoubleToLongBits;
        int i9;
        int iFloatToIntBits;
        int iZzd;
        int i10;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i11 >= iArr.length) {
                int iHashCode = ((zzgzh) obj).zzt.hashCode() + (i12 * 53);
                return this.zzh ? (iHashCode * 53) + ((zzgzd) obj).zza.zza.hashCode() : iHashCode;
            }
            int iZzu = zzu(i11);
            int i13 = 1048575 & iZzu;
            int iZzt = zzt(iZzu);
            int i14 = iArr[i11];
            long j = i13;
            int iHashCode2 = 37;
            switch (iZzt) {
                case 0:
                    i7 = i12 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzhce.zzb(obj, j));
                    byte[] bArr = zzgzu.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i7 + iZzd;
                    break;
                case 1:
                    i9 = i12 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzhce.zzc(obj, j));
                    i12 = iFloatToIntBits + i9;
                    break;
                case 2:
                    i7 = i12 * 53;
                    jDoubleToLongBits = zzhce.zzf(obj, j);
                    byte[] bArr2 = zzgzu.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i7 + iZzd;
                    break;
                case 3:
                    i7 = i12 * 53;
                    jDoubleToLongBits = zzhce.zzf(obj, j);
                    byte[] bArr3 = zzgzu.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i7 + iZzd;
                    break;
                case 4:
                    i7 = i12 * 53;
                    iZzd = zzhce.zzd(obj, j);
                    i12 = i7 + iZzd;
                    break;
                case 5:
                    i7 = i12 * 53;
                    jDoubleToLongBits = zzhce.zzf(obj, j);
                    byte[] bArr4 = zzgzu.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i7 + iZzd;
                    break;
                case 6:
                    i7 = i12 * 53;
                    iZzd = zzhce.zzd(obj, j);
                    i12 = i7 + iZzd;
                    break;
                case 7:
                    i9 = i12 * 53;
                    iFloatToIntBits = zzgzu.zza(zzhce.zzz(obj, j));
                    i12 = iFloatToIntBits + i9;
                    break;
                case 8:
                    i9 = i12 * 53;
                    iFloatToIntBits = ((String) zzhce.zzh(obj, j)).hashCode();
                    i12 = iFloatToIntBits + i9;
                    break;
                case 9:
                    i10 = i12 * 53;
                    Object objZzh = zzhce.zzh(obj, j);
                    if (objZzh != null) {
                        iHashCode2 = objZzh.hashCode();
                    }
                    i12 = i10 + iHashCode2;
                    break;
                case 10:
                    i9 = i12 * 53;
                    iFloatToIntBits = zzhce.zzh(obj, j).hashCode();
                    i12 = iFloatToIntBits + i9;
                    break;
                case 11:
                    i7 = i12 * 53;
                    iZzd = zzhce.zzd(obj, j);
                    i12 = i7 + iZzd;
                    break;
                case 12:
                    i7 = i12 * 53;
                    iZzd = zzhce.zzd(obj, j);
                    i12 = i7 + iZzd;
                    break;
                case 13:
                    i7 = i12 * 53;
                    iZzd = zzhce.zzd(obj, j);
                    i12 = i7 + iZzd;
                    break;
                case 14:
                    i7 = i12 * 53;
                    jDoubleToLongBits = zzhce.zzf(obj, j);
                    byte[] bArr5 = zzgzu.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i7 + iZzd;
                    break;
                case 15:
                    i7 = i12 * 53;
                    iZzd = zzhce.zzd(obj, j);
                    i12 = i7 + iZzd;
                    break;
                case 16:
                    i7 = i12 * 53;
                    jDoubleToLongBits = zzhce.zzf(obj, j);
                    byte[] bArr6 = zzgzu.zzb;
                    iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i7 + iZzd;
                    break;
                case 17:
                    i10 = i12 * 53;
                    Object objZzh2 = zzhce.zzh(obj, j);
                    if (objZzh2 != null) {
                        iHashCode2 = objZzh2.hashCode();
                    }
                    i12 = i10 + iHashCode2;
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
                    i9 = i12 * 53;
                    iFloatToIntBits = zzhce.zzh(obj, j).hashCode();
                    i12 = iFloatToIntBits + i9;
                    break;
                case 50:
                    i9 = i12 * 53;
                    iFloatToIntBits = zzhce.zzh(obj, j).hashCode();
                    i12 = iFloatToIntBits + i9;
                    break;
                case 51:
                    if (zzR(obj, i14, i11)) {
                        i7 = i12 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzn(obj, j));
                        byte[] bArr7 = zzgzu.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i7 + iZzd;
                    }
                    break;
                case 52:
                    if (zzR(obj, i14, i11)) {
                        i9 = i12 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzo(obj, j));
                        i12 = iFloatToIntBits + i9;
                    }
                    break;
                case 53:
                    if (zzR(obj, i14, i11)) {
                        i7 = i12 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr8 = zzgzu.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i7 + iZzd;
                    }
                    break;
                case 54:
                    if (zzR(obj, i14, i11)) {
                        i7 = i12 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr9 = zzgzu.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i7 + iZzd;
                    }
                    break;
                case 55:
                    if (zzR(obj, i14, i11)) {
                        i7 = i12 * 53;
                        iZzd = zzp(obj, j);
                        i12 = i7 + iZzd;
                    }
                    break;
                case 56:
                    if (zzR(obj, i14, i11)) {
                        i7 = i12 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr10 = zzgzu.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i7 + iZzd;
                    }
                    break;
                case 57:
                    if (zzR(obj, i14, i11)) {
                        i7 = i12 * 53;
                        iZzd = zzp(obj, j);
                        i12 = i7 + iZzd;
                    }
                    break;
                case 58:
                    if (zzR(obj, i14, i11)) {
                        i9 = i12 * 53;
                        iFloatToIntBits = zzgzu.zza(zzS(obj, j));
                        i12 = iFloatToIntBits + i9;
                    }
                    break;
                case 59:
                    if (zzR(obj, i14, i11)) {
                        i9 = i12 * 53;
                        iFloatToIntBits = ((String) zzhce.zzh(obj, j)).hashCode();
                        i12 = iFloatToIntBits + i9;
                    }
                    break;
                case 60:
                    if (zzR(obj, i14, i11)) {
                        i9 = i12 * 53;
                        iFloatToIntBits = zzhce.zzh(obj, j).hashCode();
                        i12 = iFloatToIntBits + i9;
                    }
                    break;
                case 61:
                    if (zzR(obj, i14, i11)) {
                        i9 = i12 * 53;
                        iFloatToIntBits = zzhce.zzh(obj, j).hashCode();
                        i12 = iFloatToIntBits + i9;
                    }
                    break;
                case 62:
                    if (zzR(obj, i14, i11)) {
                        i7 = i12 * 53;
                        iZzd = zzp(obj, j);
                        i12 = i7 + iZzd;
                    }
                    break;
                case 63:
                    if (zzR(obj, i14, i11)) {
                        i7 = i12 * 53;
                        iZzd = zzp(obj, j);
                        i12 = i7 + iZzd;
                    }
                    break;
                case 64:
                    if (zzR(obj, i14, i11)) {
                        i7 = i12 * 53;
                        iZzd = zzp(obj, j);
                        i12 = i7 + iZzd;
                    }
                    break;
                case 65:
                    if (zzR(obj, i14, i11)) {
                        i7 = i12 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr11 = zzgzu.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i7 + iZzd;
                    }
                    break;
                case 66:
                    if (zzR(obj, i14, i11)) {
                        i7 = i12 * 53;
                        iZzd = zzp(obj, j);
                        i12 = i7 + iZzd;
                    }
                    break;
                case 67:
                    if (zzR(obj, i14, i11)) {
                        i7 = i12 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr12 = zzgzu.zzb;
                        iZzd = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i7 + iZzd;
                    }
                    break;
                case 68:
                    if (zzR(obj, i14, i11)) {
                        i9 = i12 * 53;
                        iFloatToIntBits = zzhce.zzh(obj, j).hashCode();
                        i12 = iFloatToIntBits + i9;
                    }
                    break;
            }
            i11 += 3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:512:0x0d53, code lost:
    
        if (r11 == 1048575) goto L514;
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x0d55, code lost:
    
        r12.putInt(r13, r11, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x0d59, code lost:
    
        r10 = r7.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0d5e, code lost:
    
        if (r10 >= r7.zzl) goto L623;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x0d60, code lost:
    
        zzy(r32, r7.zzj[r10], null, r7.zzm, r32);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x0d75, code lost:
    
        if (r9 != 0) goto L525;
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x0d79, code lost:
    
        if (r8 != r35) goto L523;
     */
    /* JADX WARN: Code restructure failed: missing block: B:524:0x0d81, code lost:
    
        throw new com.google.android.gms.internal.ads.zzgzw("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:526:0x0d84, code lost:
    
        if (r8 > r35) goto L529;
     */
    /* JADX WARN: Code restructure failed: missing block: B:527:0x0d86, code lost:
    
        if (r6 != r9) goto L529;
     */
    /* JADX WARN: Code restructure failed: missing block: B:528:0x0d88, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x0d8e, code lost:
    
        throw new com.google.android.gms.internal.ads.zzgzw("Failed to parse the message.");
     */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0cce A[PHI: r3 r6 r8 r12 r13 r14 r22 r23
  0x0cce: PHI (r3v87 int) = 
  (r3v67 int)
  (r3v68 int)
  (r3v69 int)
  (r3v70 int)
  (r3v71 int)
  (r3v72 int)
  (r3v73 int)
  (r3v74 int)
  (r3v75 int)
  (r3v80 int)
  (r3v84 int)
  (r3v88 int)
 binds: [B:490:0x0cb7, B:487:0x0c90, B:484:0x0c6d, B:481:0x0c4a, B:478:0x0c27, B:475:0x0c03, B:468:0x0bd7, B:454:0x0b8f, B:452:0x0b75, B:430:0x0aae, B:422:0x0a67, B:418:0x0a20] A[DONT_GENERATE, DONT_INLINE]
  0x0cce: PHI (r6v75 com.google.android.gms.internal.ads.zzgxn) = 
  (r6v53 com.google.android.gms.internal.ads.zzgxn)
  (r6v54 com.google.android.gms.internal.ads.zzgxn)
  (r6v55 com.google.android.gms.internal.ads.zzgxn)
  (r6v56 com.google.android.gms.internal.ads.zzgxn)
  (r6v57 com.google.android.gms.internal.ads.zzgxn)
  (r6v58 com.google.android.gms.internal.ads.zzgxn)
  (r6v59 com.google.android.gms.internal.ads.zzgxn)
  (r6v60 com.google.android.gms.internal.ads.zzgxn)
  (r6v61 com.google.android.gms.internal.ads.zzgxn)
  (r6v66 com.google.android.gms.internal.ads.zzgxn)
  (r6v71 com.google.android.gms.internal.ads.zzgxn)
  (r6v76 com.google.android.gms.internal.ads.zzgxn)
 binds: [B:490:0x0cb7, B:487:0x0c90, B:484:0x0c6d, B:481:0x0c4a, B:478:0x0c27, B:475:0x0c03, B:468:0x0bd7, B:454:0x0b8f, B:452:0x0b75, B:430:0x0aae, B:422:0x0a67, B:418:0x0a20] A[DONT_GENERATE, DONT_INLINE]
  0x0cce: PHI (r8v137 int) = 
  (r8v112 int)
  (r8v113 int)
  (r8v114 int)
  (r8v115 int)
  (r8v116 int)
  (r8v117 int)
  (r8v118 int)
  (r8v119 int)
  (r8v120 int)
  (r8v125 int)
  (r8v131 int)
  (r8v138 int)
 binds: [B:490:0x0cb7, B:487:0x0c90, B:484:0x0c6d, B:481:0x0c4a, B:478:0x0c27, B:475:0x0c03, B:468:0x0bd7, B:454:0x0b8f, B:452:0x0b75, B:430:0x0aae, B:422:0x0a67, B:418:0x0a20] A[DONT_GENERATE, DONT_INLINE]
  0x0cce: PHI (r12v80 sun.misc.Unsafe) = 
  (r12v58 sun.misc.Unsafe)
  (r12v59 sun.misc.Unsafe)
  (r12v60 sun.misc.Unsafe)
  (r12v61 sun.misc.Unsafe)
  (r12v62 sun.misc.Unsafe)
  (r12v63 sun.misc.Unsafe)
  (r12v64 sun.misc.Unsafe)
  (r12v65 sun.misc.Unsafe)
  (r12v66 sun.misc.Unsafe)
  (r12v71 sun.misc.Unsafe)
  (r12v76 sun.misc.Unsafe)
  (r12v81 sun.misc.Unsafe)
 binds: [B:490:0x0cb7, B:487:0x0c90, B:484:0x0c6d, B:481:0x0c4a, B:478:0x0c27, B:475:0x0c03, B:468:0x0bd7, B:454:0x0b8f, B:452:0x0b75, B:430:0x0aae, B:422:0x0a67, B:418:0x0a20] A[DONT_GENERATE, DONT_INLINE]
  0x0cce: PHI (r13v85 java.lang.Object) = 
  (r13v57 java.lang.Object)
  (r13v58 java.lang.Object)
  (r13v59 java.lang.Object)
  (r13v60 java.lang.Object)
  (r13v61 java.lang.Object)
  (r13v62 java.lang.Object)
  (r13v63 java.lang.Object)
  (r13v64 java.lang.Object)
  (r13v65 java.lang.Object)
  (r13v75 java.lang.Object)
  (r13v80 java.lang.Object)
  (r13v86 java.lang.Object)
 binds: [B:490:0x0cb7, B:487:0x0c90, B:484:0x0c6d, B:481:0x0c4a, B:478:0x0c27, B:475:0x0c03, B:468:0x0bd7, B:454:0x0b8f, B:452:0x0b75, B:430:0x0aae, B:422:0x0a67, B:418:0x0a20] A[DONT_GENERATE, DONT_INLINE]
  0x0cce: PHI (r14v83 int) = 
  (r14v59 int)
  (r14v60 int)
  (r14v61 int)
  (r14v62 int)
  (r14v63 int)
  (r14v64 int)
  (r14v65 int)
  (r14v66 int)
  (r14v67 int)
  (r14v74 int)
  (r14v78 int)
  (r14v84 int)
 binds: [B:490:0x0cb7, B:487:0x0c90, B:484:0x0c6d, B:481:0x0c4a, B:478:0x0c27, B:475:0x0c03, B:468:0x0bd7, B:454:0x0b8f, B:452:0x0b75, B:430:0x0aae, B:422:0x0a67, B:418:0x0a20] A[DONT_GENERATE, DONT_INLINE]
  0x0cce: PHI (r22v37 int) = 
  (r22v15 int)
  (r22v16 int)
  (r22v17 int)
  (r22v18 int)
  (r22v19 int)
  (r22v20 int)
  (r22v21 int)
  (r22v22 int)
  (r22v23 int)
  (r22v27 int)
  (r22v33 int)
  (r22v38 int)
 binds: [B:490:0x0cb7, B:487:0x0c90, B:484:0x0c6d, B:481:0x0c4a, B:478:0x0c27, B:475:0x0c03, B:468:0x0bd7, B:454:0x0b8f, B:452:0x0b75, B:430:0x0aae, B:422:0x0a67, B:418:0x0a20] A[DONT_GENERATE, DONT_INLINE]
  0x0cce: PHI (r23v26 int) = 
  (r23v5 int)
  (r23v6 int)
  (r23v7 int)
  (r23v8 int)
  (r23v9 int)
  (r23v10 int)
  (r23v11 int)
  (r23v12 int)
  (r23v13 int)
  (r23v19 int)
  (r23v23 int)
  (r23v27 int)
 binds: [B:490:0x0cb7, B:487:0x0c90, B:484:0x0c6d, B:481:0x0c4a, B:478:0x0c27, B:475:0x0c03, B:468:0x0bd7, B:454:0x0b8f, B:452:0x0b75, B:430:0x0aae, B:422:0x0a67, B:418:0x0a20] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0d27  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0cd1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0ce8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzc(java.lang.Object r32, byte[] r33, int r34, int r35, int r36, com.google.android.gms.internal.ads.zzgxn r37) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3616
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhav.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.zzgxn):int");
    }

    @Override // com.google.android.gms.internal.ads.zzhbl
    public final Object zze() {
        return ((zzgzh) this.zzg).zzbj();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    @Override // com.google.android.gms.internal.ads.zzhbl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzf(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhav.zzf(java.lang.Object):void");
    }

    @Override // com.google.android.gms.internal.ads.zzhbl
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        int i7 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i7 >= iArr.length) {
                zzhbn.zzq(this.zzm, obj, obj2);
                if (this.zzh) {
                    zzhbn.zzp(this.zzn, obj, obj2);
                    return;
                }
                return;
            }
            int iZzu = zzu(i7);
            int i9 = 1048575 & iZzu;
            int iZzt = zzt(iZzu);
            int i10 = iArr[i7];
            long j = i9;
            switch (iZzt) {
                case 0:
                    if (zzN(obj2, i7)) {
                        zzhce.zzr(obj, j, zzhce.zzb(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 1:
                    if (zzN(obj2, i7)) {
                        zzhce.zzs(obj, j, zzhce.zzc(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 2:
                    if (zzN(obj2, i7)) {
                        zzhce.zzu(obj, j, zzhce.zzf(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 3:
                    if (zzN(obj2, i7)) {
                        zzhce.zzu(obj, j, zzhce.zzf(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 4:
                    if (zzN(obj2, i7)) {
                        zzhce.zzt(obj, j, zzhce.zzd(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 5:
                    if (zzN(obj2, i7)) {
                        zzhce.zzu(obj, j, zzhce.zzf(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 6:
                    if (zzN(obj2, i7)) {
                        zzhce.zzt(obj, j, zzhce.zzd(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 7:
                    if (zzN(obj2, i7)) {
                        zzhce.zzp(obj, j, zzhce.zzz(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 8:
                    if (zzN(obj2, i7)) {
                        zzhce.zzv(obj, j, zzhce.zzh(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 9:
                    zzE(obj, obj2, i7);
                    break;
                case 10:
                    if (zzN(obj2, i7)) {
                        zzhce.zzv(obj, j, zzhce.zzh(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 11:
                    if (zzN(obj2, i7)) {
                        zzhce.zzt(obj, j, zzhce.zzd(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 12:
                    if (zzN(obj2, i7)) {
                        zzhce.zzt(obj, j, zzhce.zzd(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 13:
                    if (zzN(obj2, i7)) {
                        zzhce.zzt(obj, j, zzhce.zzd(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 14:
                    if (zzN(obj2, i7)) {
                        zzhce.zzu(obj, j, zzhce.zzf(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 15:
                    if (zzN(obj2, i7)) {
                        zzhce.zzt(obj, j, zzhce.zzd(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 16:
                    if (zzN(obj2, i7)) {
                        zzhce.zzu(obj, j, zzhce.zzf(obj2, j));
                        zzH(obj, i7);
                    }
                    break;
                case 17:
                    zzE(obj, obj2, i7);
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
                    zzgzt zzgztVarZzf = (zzgzt) zzhce.zzh(obj, j);
                    zzgzt zzgztVar = (zzgzt) zzhce.zzh(obj2, j);
                    int size = zzgztVarZzf.size();
                    int size2 = zzgztVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzgztVarZzf.zzc()) {
                            zzgztVarZzf = zzgztVarZzf.zzf(size2 + size);
                        }
                        zzgztVarZzf.addAll(zzgztVar);
                    }
                    if (size > 0) {
                        zzgztVar = zzgztVarZzf;
                    }
                    zzhce.zzv(obj, j, zzgztVar);
                    break;
                case 50:
                    int i11 = zzhbn.zza;
                    zzhce.zzv(obj, j, zzhan.zzb(zzhce.zzh(obj, j), zzhce.zzh(obj2, j)));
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
                    if (zzR(obj2, i10, i7)) {
                        zzhce.zzv(obj, j, zzhce.zzh(obj2, j));
                        zzI(obj, i10, i7);
                    }
                    break;
                case 60:
                    zzF(obj, obj2, i7);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i10, i7)) {
                        zzhce.zzv(obj, j, zzhce.zzh(obj2, j));
                        zzI(obj, i10, i7);
                    }
                    break;
                case 68:
                    zzF(obj, obj2, i7);
                    break;
            }
            i7 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:320:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzhbl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzh(java.lang.Object r11, com.google.android.gms.internal.ads.zzhbf r12, com.google.android.gms.internal.ads.zzgyr r13) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhav.zzh(java.lang.Object, com.google.android.gms.internal.ads.zzhbf, com.google.android.gms.internal.ads.zzgyr):void");
    }

    @Override // com.google.android.gms.internal.ads.zzhbl
    public final void zzi(Object obj, byte[] bArr, int i7, int i9, zzgxn zzgxnVar) throws IOException {
        zzc(obj, bArr, i7, i9, 0, zzgxnVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0226  */
    @Override // com.google.android.gms.internal.ads.zzhbl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzj(java.lang.Object r24, com.google.android.gms.internal.ads.zzhcm r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1816
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhav.zzj(java.lang.Object, com.google.android.gms.internal.ads.zzhcm):void");
    }

    @Override // com.google.android.gms.internal.ads.zzhbl
    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzJ;
        for (int i7 = 0; i7 < this.zzc.length; i7 += 3) {
            int iZzu = zzu(i7);
            long j = iZzu & 1048575;
            switch (zzt(iZzu)) {
                case 0:
                    if (!zzL(obj, obj2, i7) || Double.doubleToLongBits(zzhce.zzb(obj, j)) != Double.doubleToLongBits(zzhce.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzL(obj, obj2, i7) || Float.floatToIntBits(zzhce.zzc(obj, j)) != Float.floatToIntBits(zzhce.zzc(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzL(obj, obj2, i7) || zzhce.zzf(obj, j) != zzhce.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzL(obj, obj2, i7) || zzhce.zzf(obj, j) != zzhce.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzL(obj, obj2, i7) || zzhce.zzd(obj, j) != zzhce.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzL(obj, obj2, i7) || zzhce.zzf(obj, j) != zzhce.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzL(obj, obj2, i7) || zzhce.zzd(obj, j) != zzhce.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzL(obj, obj2, i7) || zzhce.zzz(obj, j) != zzhce.zzz(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzL(obj, obj2, i7) || !zzhbn.zzJ(zzhce.zzh(obj, j), zzhce.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzL(obj, obj2, i7) || !zzhbn.zzJ(zzhce.zzh(obj, j), zzhce.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzL(obj, obj2, i7) || !zzhbn.zzJ(zzhce.zzh(obj, j), zzhce.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzL(obj, obj2, i7) || zzhce.zzd(obj, j) != zzhce.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzL(obj, obj2, i7) || zzhce.zzd(obj, j) != zzhce.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzL(obj, obj2, i7) || zzhce.zzd(obj, j) != zzhce.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzL(obj, obj2, i7) || zzhce.zzf(obj, j) != zzhce.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzL(obj, obj2, i7) || zzhce.zzd(obj, j) != zzhce.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzL(obj, obj2, i7) || zzhce.zzf(obj, j) != zzhce.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzL(obj, obj2, i7) || !zzhbn.zzJ(zzhce.zzh(obj, j), zzhce.zzh(obj2, j))) {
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
                    zZzJ = zzhbn.zzJ(zzhce.zzh(obj, j), zzhce.zzh(obj2, j));
                    break;
                case 50:
                    zZzJ = zzhbn.zzJ(zzhce.zzh(obj, j), zzhce.zzh(obj2, j));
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
                    long jZzr = zzr(i7) & 1048575;
                    if (zzhce.zzd(obj, jZzr) != zzhce.zzd(obj2, jZzr) || !zzhbn.zzJ(zzhce.zzh(obj, j), zzhce.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    break;
            }
            if (!zZzJ) {
                return false;
            }
        }
        if (!((zzgzh) obj).zzt.equals(((zzgzh) obj2).zzt)) {
            return false;
        }
        if (this.zzh) {
            return ((zzgzd) obj).zza.equals(((zzgzd) obj2).zza);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0099  */
    @Override // com.google.android.gms.internal.ads.zzhbl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzl(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhav.zzl(java.lang.Object):boolean");
    }
}
