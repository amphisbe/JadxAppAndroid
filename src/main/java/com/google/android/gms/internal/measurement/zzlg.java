package com.google.android.gms.internal.measurement;

import Z1.a;
import com.applovin.impl.N;
import com.ss.ttm.player.C;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzlg<T> implements zzlu<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzml.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlc zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzlk zzn;
    private final zzkm zzo;
    private final zzmk<?, ?> zzp;
    private final zzji<?> zzq;
    private final zzkv zzr;

    private zzlg(int[] iArr, Object[] objArr, int i7, int i9, zzlc zzlcVar, boolean z3, int[] iArr2, int i10, int i11, zzlk zzlkVar, zzkm zzkmVar, zzmk<?, ?> zzmkVar, zzji<?> zzjiVar, zzkv zzkvVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i7;
        this.zzf = i9;
        this.zzi = zzlcVar instanceof zzjt;
        this.zzh = zzjiVar != null && zzjiVar.zza(zzlcVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i10;
        this.zzm = i11;
        this.zzn = zzlkVar;
        this.zzo = zzkmVar;
        this.zzp = zzmkVar;
        this.zzq = zzjiVar;
        this.zzg = zzlcVar;
        this.zzr = zzkvVar;
    }

    private static <T> double zza(T t10, long j) {
        return ((Double) zzml.zze(t10, j)).doubleValue();
    }

    private static <T> float zzb(T t10, long j) {
        return ((Float) zzml.zze(t10, j)).floatValue();
    }

    private static <T> int zzc(T t10, long j) {
        return ((Integer) zzml.zze(t10, j)).intValue();
    }

    private static <T> long zzd(T t10, long j) {
        return ((Long) zzml.zze(t10, j)).longValue();
    }

    private final zzlu zze(int i7) {
        int i9 = (i7 / 3) << 1;
        zzlu zzluVar = (zzlu) this.zzd[i9];
        if (zzluVar != null) {
            return zzluVar;
        }
        zzlu<T> zzluVarZza = zzlq.zza().zza((Class) this.zzd[i9 + 1]);
        this.zzd[i9] = zzluVarZza;
        return zzluVarZza;
    }

    private final Object zzf(int i7) {
        return this.zzd[(i7 / 3) << 1];
    }

    private static boolean zzg(int i7) {
        return (i7 & C.ENCODING_PCM_A_LAW) != 0;
    }

    private static int zza(byte[] bArr, int i7, int i9, zzms zzmsVar, Class<?> cls, zzij zzijVar) throws IOException {
        switch (zzlf.zza[zzmsVar.ordinal()]) {
            case 1:
                int iZzd = zzig.zzd(bArr, i7, zzijVar);
                zzijVar.zzc = Boolean.valueOf(zzijVar.zzb != 0);
                return iZzd;
            case 2:
                return zzig.zza(bArr, i7, zzijVar);
            case 3:
                zzijVar.zzc = Double.valueOf(zzig.zza(bArr, i7));
                return i7 + 8;
            case 4:
            case 5:
                zzijVar.zzc = Integer.valueOf(zzig.zzc(bArr, i7));
                return i7 + 4;
            case 6:
            case 7:
                zzijVar.zzc = Long.valueOf(zzig.zzd(bArr, i7));
                return i7 + 8;
            case 8:
                zzijVar.zzc = Float.valueOf(zzig.zzb(bArr, i7));
                return i7 + 4;
            case 9:
            case 10:
            case 11:
                int iZzc = zzig.zzc(bArr, i7, zzijVar);
                zzijVar.zzc = Integer.valueOf(zzijVar.zza);
                return iZzc;
            case 12:
            case 13:
                int iZzd2 = zzig.zzd(bArr, i7, zzijVar);
                zzijVar.zzc = Long.valueOf(zzijVar.zzb);
                return iZzd2;
            case 14:
                return zzig.zza(zzlq.zza().zza((Class) cls), bArr, i7, i9, zzijVar);
            case 15:
                int iZzc2 = zzig.zzc(bArr, i7, zzijVar);
                zzijVar.zzc = Integer.valueOf(zziw.zza(zzijVar.zza));
                return iZzc2;
            case 16:
                int iZzd3 = zzig.zzd(bArr, i7, zzijVar);
                zzijVar.zzc = Long.valueOf(zziw.zza(zzijVar.zzb));
                return iZzd3;
            case 17:
                return zzig.zzb(bArr, i7, zzijVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private final int zzc(int i7) {
        return this.zzc[i7 + 1];
    }

    private final zzjx zzd(int i7) {
        return (zzjx) this.zzd[((i7 / 3) << 1) + 1];
    }

    private static void zzf(Object obj) {
        if (!zzg(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzjt) {
            return ((zzjt) obj).zzco();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zzb(T t10) {
        int i7;
        int iZza;
        int i9;
        int iZzc;
        int length = this.zzc.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11 += 3) {
            int iZzc2 = zzc(i11);
            int i12 = this.zzc[i11];
            long j = 1048575 & iZzc2;
            int iHashCode = 37;
            switch ((iZzc2 & 267386880) >>> 20) {
                case 0:
                    i7 = i10 * 53;
                    iZza = zzjv.zza(Double.doubleToLongBits(zzml.zza(t10, j)));
                    i10 = iZza + i7;
                    break;
                case 1:
                    i7 = i10 * 53;
                    iZza = Float.floatToIntBits(zzml.zzb(t10, j));
                    i10 = iZza + i7;
                    break;
                case 2:
                    i7 = i10 * 53;
                    iZza = zzjv.zza(zzml.zzd(t10, j));
                    i10 = iZza + i7;
                    break;
                case 3:
                    i7 = i10 * 53;
                    iZza = zzjv.zza(zzml.zzd(t10, j));
                    i10 = iZza + i7;
                    break;
                case 4:
                    i9 = i10 * 53;
                    iZzc = zzml.zzc(t10, j);
                    i10 = i9 + iZzc;
                    break;
                case 5:
                    i7 = i10 * 53;
                    iZza = zzjv.zza(zzml.zzd(t10, j));
                    i10 = iZza + i7;
                    break;
                case 6:
                    i9 = i10 * 53;
                    iZzc = zzml.zzc(t10, j);
                    i10 = i9 + iZzc;
                    break;
                case 7:
                    i7 = i10 * 53;
                    iZza = zzjv.zza(zzml.zzh(t10, j));
                    i10 = iZza + i7;
                    break;
                case 8:
                    i7 = i10 * 53;
                    iZza = ((String) zzml.zze(t10, j)).hashCode();
                    i10 = iZza + i7;
                    break;
                case 9:
                    Object objZze = zzml.zze(t10, j);
                    if (objZze != null) {
                        iHashCode = objZze.hashCode();
                    }
                    i10 = (i10 * 53) + iHashCode;
                    break;
                case 10:
                    i7 = i10 * 53;
                    iZza = zzml.zze(t10, j).hashCode();
                    i10 = iZza + i7;
                    break;
                case 11:
                    i9 = i10 * 53;
                    iZzc = zzml.zzc(t10, j);
                    i10 = i9 + iZzc;
                    break;
                case 12:
                    i9 = i10 * 53;
                    iZzc = zzml.zzc(t10, j);
                    i10 = i9 + iZzc;
                    break;
                case 13:
                    i9 = i10 * 53;
                    iZzc = zzml.zzc(t10, j);
                    i10 = i9 + iZzc;
                    break;
                case 14:
                    i7 = i10 * 53;
                    iZza = zzjv.zza(zzml.zzd(t10, j));
                    i10 = iZza + i7;
                    break;
                case 15:
                    i9 = i10 * 53;
                    iZzc = zzml.zzc(t10, j);
                    i10 = i9 + iZzc;
                    break;
                case 16:
                    i7 = i10 * 53;
                    iZza = zzjv.zza(zzml.zzd(t10, j));
                    i10 = iZza + i7;
                    break;
                case 17:
                    Object objZze2 = zzml.zze(t10, j);
                    if (objZze2 != null) {
                        iHashCode = objZze2.hashCode();
                    }
                    i10 = (i10 * 53) + iHashCode;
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
                    i7 = i10 * 53;
                    iZza = zzml.zze(t10, j).hashCode();
                    i10 = iZza + i7;
                    break;
                case 50:
                    i7 = i10 * 53;
                    iZza = zzml.zze(t10, j).hashCode();
                    i10 = iZza + i7;
                    break;
                case 51:
                    if (zzc(t10, i12, i11)) {
                        i7 = i10 * 53;
                        iZza = zzjv.zza(Double.doubleToLongBits(zza(t10, j)));
                        i10 = iZza + i7;
                    }
                    break;
                case 52:
                    if (zzc(t10, i12, i11)) {
                        i7 = i10 * 53;
                        iZza = Float.floatToIntBits(zzb(t10, j));
                        i10 = iZza + i7;
                    }
                    break;
                case 53:
                    if (zzc(t10, i12, i11)) {
                        i7 = i10 * 53;
                        iZza = zzjv.zza(zzd(t10, j));
                        i10 = iZza + i7;
                    }
                    break;
                case 54:
                    if (zzc(t10, i12, i11)) {
                        i7 = i10 * 53;
                        iZza = zzjv.zza(zzd(t10, j));
                        i10 = iZza + i7;
                    }
                    break;
                case 55:
                    if (zzc(t10, i12, i11)) {
                        i9 = i10 * 53;
                        iZzc = zzc(t10, j);
                        i10 = i9 + iZzc;
                    }
                    break;
                case 56:
                    if (zzc(t10, i12, i11)) {
                        i7 = i10 * 53;
                        iZza = zzjv.zza(zzd(t10, j));
                        i10 = iZza + i7;
                    }
                    break;
                case 57:
                    if (zzc(t10, i12, i11)) {
                        i9 = i10 * 53;
                        iZzc = zzc(t10, j);
                        i10 = i9 + iZzc;
                    }
                    break;
                case 58:
                    if (zzc(t10, i12, i11)) {
                        i7 = i10 * 53;
                        iZza = zzjv.zza(zze(t10, j));
                        i10 = iZza + i7;
                    }
                    break;
                case 59:
                    if (zzc(t10, i12, i11)) {
                        i7 = i10 * 53;
                        iZza = ((String) zzml.zze(t10, j)).hashCode();
                        i10 = iZza + i7;
                    }
                    break;
                case 60:
                    if (zzc(t10, i12, i11)) {
                        i7 = i10 * 53;
                        iZza = zzml.zze(t10, j).hashCode();
                        i10 = iZza + i7;
                    }
                    break;
                case 61:
                    if (zzc(t10, i12, i11)) {
                        i7 = i10 * 53;
                        iZza = zzml.zze(t10, j).hashCode();
                        i10 = iZza + i7;
                    }
                    break;
                case 62:
                    if (zzc(t10, i12, i11)) {
                        i9 = i10 * 53;
                        iZzc = zzc(t10, j);
                        i10 = i9 + iZzc;
                    }
                    break;
                case 63:
                    if (zzc(t10, i12, i11)) {
                        i9 = i10 * 53;
                        iZzc = zzc(t10, j);
                        i10 = i9 + iZzc;
                    }
                    break;
                case 64:
                    if (zzc(t10, i12, i11)) {
                        i9 = i10 * 53;
                        iZzc = zzc(t10, j);
                        i10 = i9 + iZzc;
                    }
                    break;
                case 65:
                    if (zzc(t10, i12, i11)) {
                        i7 = i10 * 53;
                        iZza = zzjv.zza(zzd(t10, j));
                        i10 = iZza + i7;
                    }
                    break;
                case 66:
                    if (zzc(t10, i12, i11)) {
                        i9 = i10 * 53;
                        iZzc = zzc(t10, j);
                        i10 = i9 + iZzc;
                    }
                    break;
                case 67:
                    if (zzc(t10, i12, i11)) {
                        i7 = i10 * 53;
                        iZza = zzjv.zza(zzd(t10, j));
                        i10 = iZza + i7;
                    }
                    break;
                case 68:
                    if (zzc(t10, i12, i11)) {
                        i7 = i10 * 53;
                        iZza = zzml.zze(t10, j).hashCode();
                        i10 = iZza + i7;
                    }
                    break;
            }
        }
        int iHashCode2 = this.zzp.zzd(t10).hashCode() + (i10 * 53);
        return this.zzh ? (iHashCode2 * 53) + this.zzq.zza(t10).hashCode() : iHashCode2;
    }

    public static zzmj zzc(Object obj) {
        zzjt zzjtVar = (zzjt) obj;
        zzmj zzmjVar = zzjtVar.zzb;
        if (zzmjVar != zzmj.zzc()) {
            return zzmjVar;
        }
        zzmj zzmjVarZzd = zzmj.zzd();
        zzjtVar.zzb = zzmjVarZzd;
        return zzmjVarZzd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    @Override // com.google.android.gms.internal.measurement.zzlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzd(T r8) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlg.zzd(java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.measurement.zzlu] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.measurement.zzlu] */
    @Override // com.google.android.gms.internal.measurement.zzlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zze(T r18) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlg.zze(java.lang.Object):boolean");
    }

    private final boolean zzc(T t10, T t11, int i7) {
        return zzc((Object) t10, i7) == zzc((Object) t11, i7);
    }

    private final boolean zzc(T t10, int i7) {
        int iZzb = zzb(i7);
        long j = iZzb & 1048575;
        if (j != 1048575) {
            return (zzml.zzc(t10, j) & (1 << (iZzb >>> 20))) != 0;
        }
        int iZzc = zzc(i7);
        long j9 = iZzc & 1048575;
        switch ((iZzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzml.zza(t10, j9)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzml.zzb(t10, j9)) != 0;
            case 2:
                return zzml.zzd(t10, j9) != 0;
            case 3:
                return zzml.zzd(t10, j9) != 0;
            case 4:
                return zzml.zzc(t10, j9) != 0;
            case 5:
                return zzml.zzd(t10, j9) != 0;
            case 6:
                return zzml.zzc(t10, j9) != 0;
            case 7:
                return zzml.zzh(t10, j9);
            case 8:
                Object objZze = zzml.zze(t10, j9);
                if (objZze instanceof String) {
                    return !((String) objZze).isEmpty();
                }
                if (objZze instanceof zzik) {
                    return !zzik.zza.equals(objZze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzml.zze(t10, j9) != null;
            case 10:
                return !zzik.zza.equals(zzml.zze(t10, j9));
            case 11:
                return zzml.zzc(t10, j9) != 0;
            case 12:
                return zzml.zzc(t10, j9) != 0;
            case 13:
                return zzml.zzc(t10, j9) != 0;
            case 14:
                return zzml.zzd(t10, j9) != 0;
            case 15:
                return zzml.zzc(t10, j9) != 0;
            case 16:
                return zzml.zzd(t10, j9) != 0;
            case 17:
                return zzml.zze(t10, j9) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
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
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zza(T t10) {
        int i7;
        int i9;
        int i10;
        int iZza;
        int iZzb;
        int iZza2;
        int iZzh;
        boolean z3;
        int iZzc;
        int iZzd;
        int iZzi;
        int iZzj;
        Unsafe unsafe = zzb;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i14 < this.zzc.length) {
            int iZzc2 = zzc(i14);
            int i16 = (267386880 & iZzc2) >>> 20;
            int[] iArr = this.zzc;
            int i17 = iArr[i14];
            int i18 = iArr[i14 + 2];
            int i19 = i18 & i11;
            if (i16 <= 17) {
                if (i19 != i12) {
                    i13 = i19 == i11 ? 0 : unsafe.getInt(t10, i19);
                    i12 = i19;
                }
                i7 = i12;
                i9 = i13;
                i10 = 1 << (i18 >>> 20);
            } else {
                i7 = i12;
                i9 = i13;
                i10 = 0;
            }
            long j = iZzc2 & i11;
            if (i16 >= zzjn.zza.zza()) {
                zzjn.zzb.zza();
            }
            switch (i16) {
                case 0:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZza = zzjc.zza(i17, 0.0d);
                        i15 += iZza;
                    }
                    break;
                case 1:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZza = zzjc.zza(i17, 0.0f);
                        i15 += iZza;
                    }
                    break;
                case 2:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZza = zzjc.zzd(i17, unsafe.getLong(t10, j));
                        i15 += iZza;
                    }
                    break;
                case 3:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZza = zzjc.zzg(i17, unsafe.getLong(t10, j));
                        i15 += iZza;
                    }
                    break;
                case 4:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZza = zzjc.zzg(i17, unsafe.getInt(t10, j));
                        i15 += iZza;
                    }
                    break;
                case 5:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZza = zzjc.zzc(i17, 0L);
                        i15 += iZza;
                    }
                    break;
                case 6:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZza = zzjc.zzf(i17, 0);
                        i15 += iZza;
                    }
                    break;
                case 7:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZzb = zzjc.zzb(i17, true);
                        i15 += iZzb;
                    }
                    break;
                case 8:
                    if (zza(t10, i14, i7, i9, i10)) {
                        Object object = unsafe.getObject(t10, j);
                        if (object instanceof zzik) {
                            iZzb = zzjc.zzc(i17, (zzik) object);
                        } else {
                            iZzb = zzjc.zzb(i17, (String) object);
                        }
                        i15 += iZzb;
                    }
                    break;
                case 9:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZza2 = zzlw.zza(i17, unsafe.getObject(t10, j), (zzlu<?>) zze(i14));
                        i15 += iZza2;
                    }
                    break;
                case 10:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZzb = zzjc.zzc(i17, (zzik) unsafe.getObject(t10, j));
                        i15 += iZzb;
                    }
                    break;
                case 11:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZzb = zzjc.zzj(i17, unsafe.getInt(t10, j));
                        i15 += iZzb;
                    }
                    break;
                case 12:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZzb = zzjc.zze(i17, unsafe.getInt(t10, j));
                        i15 += iZzb;
                    }
                    break;
                case 13:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZzh = zzjc.zzh(i17, 0);
                        i15 += iZzh;
                    }
                    break;
                case 14:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZzb = zzjc.zze(i17, 0L);
                        i15 += iZzb;
                    }
                    break;
                case 15:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZzb = zzjc.zzi(i17, unsafe.getInt(t10, j));
                        i15 += iZzb;
                    }
                    break;
                case 16:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZzb = zzjc.zzf(i17, unsafe.getLong(t10, j));
                        i15 += iZzb;
                    }
                    break;
                case 17:
                    if (zza(t10, i14, i7, i9, i10)) {
                        iZzb = zzjc.zzb(i17, (zzlc) unsafe.getObject(t10, j), zze(i14));
                        i15 += iZzb;
                    }
                    break;
                case 18:
                    iZza2 = zzlw.zzd(i17, (List) unsafe.getObject(t10, j), false);
                    i15 += iZza2;
                    break;
                case 19:
                    z3 = false;
                    iZzc = zzlw.zzc(i17, (List) unsafe.getObject(t10, j), false);
                    i15 += iZzc;
                    break;
                case 20:
                    z3 = false;
                    iZzc = zzlw.zzf(i17, (List) unsafe.getObject(t10, j), false);
                    i15 += iZzc;
                    break;
                case 21:
                    z3 = false;
                    iZzc = zzlw.zzj(i17, (List) unsafe.getObject(t10, j), false);
                    i15 += iZzc;
                    break;
                case 22:
                    z3 = false;
                    iZzc = zzlw.zze(i17, (List) unsafe.getObject(t10, j), false);
                    i15 += iZzc;
                    break;
                case 23:
                    z3 = false;
                    iZzc = zzlw.zzd(i17, (List) unsafe.getObject(t10, j), false);
                    i15 += iZzc;
                    break;
                case 24:
                    z3 = false;
                    iZzc = zzlw.zzc(i17, (List) unsafe.getObject(t10, j), false);
                    i15 += iZzc;
                    break;
                case 25:
                    z3 = false;
                    iZzc = zzlw.zza(i17, (List<?>) unsafe.getObject(t10, j), false);
                    i15 += iZzc;
                    break;
                case 26:
                    iZza2 = zzlw.zzb(i17, (List) unsafe.getObject(t10, j));
                    i15 += iZza2;
                    break;
                case 27:
                    iZza2 = zzlw.zzb(i17, (List<?>) unsafe.getObject(t10, j), (zzlu<?>) zze(i14));
                    i15 += iZza2;
                    break;
                case 28:
                    iZza2 = zzlw.zza(i17, (List<zzik>) unsafe.getObject(t10, j));
                    i15 += iZza2;
                    break;
                case 29:
                    iZza2 = zzlw.zzi(i17, (List) unsafe.getObject(t10, j), false);
                    i15 += iZza2;
                    break;
                case 30:
                    z3 = false;
                    iZzc = zzlw.zzb(i17, (List<Integer>) unsafe.getObject(t10, j), false);
                    i15 += iZzc;
                    break;
                case 31:
                    z3 = false;
                    iZzc = zzlw.zzc(i17, (List) unsafe.getObject(t10, j), false);
                    i15 += iZzc;
                    break;
                case 32:
                    z3 = false;
                    iZzc = zzlw.zzd(i17, (List) unsafe.getObject(t10, j), false);
                    i15 += iZzc;
                    break;
                case 33:
                    z3 = false;
                    iZzc = zzlw.zzg(i17, (List) unsafe.getObject(t10, j), false);
                    i15 += iZzc;
                    break;
                case 34:
                    z3 = false;
                    iZzc = zzlw.zzh(i17, (List) unsafe.getObject(t10, j), false);
                    i15 += iZzc;
                    break;
                case 35:
                    iZzd = zzlw.zzd((List) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 36:
                    iZzd = zzlw.zzc((List) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 37:
                    iZzd = zzlw.zzf((List) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 38:
                    iZzd = zzlw.zzj((List) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 39:
                    iZzd = zzlw.zze((List) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 40:
                    iZzd = zzlw.zzd((List) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 41:
                    iZzd = zzlw.zzc((List) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 42:
                    iZzd = zzlw.zza((List<?>) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 43:
                    iZzd = zzlw.zzi((List) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 44:
                    iZzd = zzlw.zzb((List) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 45:
                    iZzd = zzlw.zzc((List) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 46:
                    iZzd = zzlw.zzd((List) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 47:
                    iZzd = zzlw.zzg((List) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 48:
                    iZzd = zzlw.zzh((List) unsafe.getObject(t10, j));
                    if (iZzd > 0) {
                        iZzi = zzjc.zzi(i17);
                        iZzj = zzjc.zzj(iZzd);
                        i15 += iZzj + iZzi + iZzd;
                    }
                    break;
                case 49:
                    iZza2 = zzlw.zza(i17, (List<zzlc>) unsafe.getObject(t10, j), (zzlu<?>) zze(i14));
                    i15 += iZza2;
                    break;
                case 50:
                    iZza2 = this.zzr.zza(i17, unsafe.getObject(t10, j), zzf(i14));
                    i15 += iZza2;
                    break;
                case 51:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zza(i17, 0.0d);
                        i15 += iZzb;
                    }
                    break;
                case 52:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zza(i17, 0.0f);
                        i15 += iZzb;
                    }
                    break;
                case 53:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zzd(i17, zzd(t10, j));
                        i15 += iZzb;
                    }
                    break;
                case 54:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zzg(i17, zzd(t10, j));
                        i15 += iZzb;
                    }
                    break;
                case 55:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zzg(i17, zzc(t10, j));
                        i15 += iZzb;
                    }
                    break;
                case 56:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zzc(i17, 0L);
                        i15 += iZzb;
                    }
                    break;
                case 57:
                    if (zzc(t10, i17, i14)) {
                        iZzh = zzjc.zzf(i17, 0);
                        i15 += iZzh;
                    }
                    break;
                case 58:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zzb(i17, true);
                        i15 += iZzb;
                    }
                    break;
                case 59:
                    if (zzc(t10, i17, i14)) {
                        Object object2 = unsafe.getObject(t10, j);
                        if (object2 instanceof zzik) {
                            iZzb = zzjc.zzc(i17, (zzik) object2);
                        } else {
                            iZzb = zzjc.zzb(i17, (String) object2);
                        }
                        i15 += iZzb;
                    }
                    break;
                case 60:
                    if (zzc(t10, i17, i14)) {
                        iZza2 = zzlw.zza(i17, unsafe.getObject(t10, j), (zzlu<?>) zze(i14));
                        i15 += iZza2;
                    }
                    break;
                case 61:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zzc(i17, (zzik) unsafe.getObject(t10, j));
                        i15 += iZzb;
                    }
                    break;
                case 62:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zzj(i17, zzc(t10, j));
                        i15 += iZzb;
                    }
                    break;
                case 63:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zze(i17, zzc(t10, j));
                        i15 += iZzb;
                    }
                    break;
                case 64:
                    if (zzc(t10, i17, i14)) {
                        iZzh = zzjc.zzh(i17, 0);
                        i15 += iZzh;
                    }
                    break;
                case 65:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zze(i17, 0L);
                        i15 += iZzb;
                    }
                    break;
                case 66:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zzi(i17, zzc(t10, j));
                        i15 += iZzb;
                    }
                    break;
                case 67:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zzf(i17, zzd(t10, j));
                        i15 += iZzb;
                    }
                    break;
                case 68:
                    if (zzc(t10, i17, i14)) {
                        iZzb = zzjc.zzb(i17, (zzlc) unsafe.getObject(t10, j), zze(i14));
                        i15 += iZzb;
                    }
                    break;
            }
            i14 += 3;
            i12 = i7;
            i13 = i9;
            i11 = 1048575;
        }
        int iZza3 = 0;
        zzmk<?, ?> zzmkVar = this.zzp;
        int iZza4 = i15 + zzmkVar.zza(zzmkVar.zzd(t10));
        if (!this.zzh) {
            return iZza4;
        }
        zzjm<T> zzjmVarZza = this.zzq.zza(t10);
        int iZza5 = zzjmVarZza.zza.zza();
        for (int i20 = 0; i20 < iZza5; i20++) {
            Map.Entry entryZza = zzjmVarZza.zza.zza(i20);
            iZza3 += zzjm.zza((zzjo<?>) entryZza.getKey(), entryZza.getValue());
        }
        for (Map.Entry entry : zzjmVarZza.zza.zzb()) {
            iZza3 += zzjm.zza((zzjo<?>) entry.getKey(), entry.getValue());
        }
        return iZza4 + iZza3;
    }

    private static <T> boolean zze(T t10, long j) {
        return ((Boolean) zzml.zze(t10, j)).booleanValue();
    }

    private final boolean zzc(T t10, int i7, int i9) {
        return zzml.zzc(t10, (long) (zzb(i9) & 1048575)) == i7;
    }

    private final int zzb(int i7) {
        return this.zzc[i7 + 2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t10, T t11, int i7) {
        int i9 = this.zzc[i7];
        if (zzc(t11, i9, i7)) {
            long jZzc = zzc(i7) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t11, jZzc);
            if (object != null) {
                zzlu zzluVarZze = zze(i7);
                if (!zzc(t10, i9, i7)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t10, jZzc, object);
                    } else {
                        Object objZza = zzluVarZze.zza();
                        zzluVarZze.zza(objZza, object);
                        unsafe.putObject(t10, jZzc, objZza);
                    }
                    zzb(t10, i9, i7);
                    return;
                }
                Object object2 = unsafe.getObject(t10, jZzc);
                if (!zzg(object2)) {
                    Object objZza2 = zzluVarZze.zza();
                    zzluVarZze.zza(objZza2, object2);
                    unsafe.putObject(t10, jZzc, objZza2);
                    object2 = objZza2;
                }
                zzluVarZze.zza(object2, object);
                return;
            }
            throw new IllegalStateException(N.j(this.zzc[i7], "Source subfield ", " is present but null: ", String.valueOf(t11)));
        }
    }

    private final void zzb(T t10, int i7) {
        int iZzb = zzb(i7);
        long j = 1048575 & iZzb;
        if (j == 1048575) {
            return;
        }
        zzml.zza((Object) t10, j, (1 << (iZzb >>> 20)) | zzml.zzc(t10, j));
    }

    private final void zzb(T t10, int i7, int i9) {
        zzml.zza((Object) t10, zzb(i9) & 1048575, i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.measurement.zzlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzb(T r10, T r11) {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlg.zzb(java.lang.Object, java.lang.Object):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:437:0x0a7c, code lost:
    
        throw com.google.android.gms.internal.measurement.zzkb.zzi();
     */
    /* JADX WARN: Removed duplicated region for block: B:592:0x094c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0d53 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0cd6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:645:0x093d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zza(T r33, byte[] r34, int r35, int r36, int r37, com.google.android.gms.internal.measurement.zzij r38) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3668
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlg.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzij):int");
    }

    private final int zza(int i7) {
        if (i7 < this.zze || i7 > this.zzf) {
            return -1;
        }
        return zza(i7, 0);
    }

    private final int zza(int i7, int i9) {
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

    /* JADX WARN: Removed duplicated region for block: B:125:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x038c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> com.google.android.gms.internal.measurement.zzlg<T> zza(java.lang.Class<T> r32, com.google.android.gms.internal.measurement.zzla r33, com.google.android.gms.internal.measurement.zzlk r34, com.google.android.gms.internal.measurement.zzkm r35, com.google.android.gms.internal.measurement.zzmk<?, ?> r36, com.google.android.gms.internal.measurement.zzji<?> r37, com.google.android.gms.internal.measurement.zzkv r38) {
        /*
            Method dump skipped, instruction units count: 1042
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlg.zza(java.lang.Class, com.google.android.gms.internal.measurement.zzla, com.google.android.gms.internal.measurement.zzlk, com.google.android.gms.internal.measurement.zzkm, com.google.android.gms.internal.measurement.zzmk, com.google.android.gms.internal.measurement.zzji, com.google.android.gms.internal.measurement.zzkv):com.google.android.gms.internal.measurement.zzlg");
    }

    private final <UT, UB> UB zza(Object obj, int i7, UB ub, zzmk<UT, UB> zzmkVar, Object obj2) {
        zzjx zzjxVarZzd;
        int i9 = this.zzc[i7];
        Object objZze = zzml.zze(obj, zzc(i7) & 1048575);
        return (objZze == null || (zzjxVarZzd = zzd(i7)) == null) ? ub : (UB) zza(i7, i9, this.zzr.zze(objZze), zzjxVarZzd, ub, zzmkVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i7, int i9, Map<K, V> map, zzjx zzjxVar, UB ub, zzmk<UT, UB> zzmkVar, Object obj) {
        zzkt<?, ?> zzktVarZza = this.zzr.zza(zzf(i7));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzjxVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzmkVar.zzc(obj);
                }
                zzit zzitVarZzc = zzik.zzc(zzku.zza(zzktVarZza, next.getKey(), next.getValue()));
                try {
                    zzku.zza(zzitVarZzc.zzb(), zzktVarZza, next.getKey(), next.getValue());
                    zzmkVar.zza(ub, i9, zzitVarZzc.zza());
                    it.remove();
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t10, int i7) {
        zzlu zzluVarZze = zze(i7);
        long jZzc = zzc(i7) & 1048575;
        if (!zzc((Object) t10, i7)) {
            return zzluVarZze.zza();
        }
        Object object = zzb.getObject(t10, jZzc);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzluVarZze.zza();
        if (object != null) {
            zzluVarZze.zza(objZza, object);
        }
        return objZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t10, int i7, int i9) {
        zzlu zzluVarZze = zze(i9);
        if (!zzc(t10, i7, i9)) {
            return zzluVarZze.zza();
        }
        Object object = zzb.getObject(t10, zzc(i9) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzluVarZze.zza();
        if (object != null) {
            zzluVarZze.zza(objZza, object);
        }
        return objZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final T zza() {
        return (T) this.zzn.zza(this.zzg);
    }

    private static Field zza(Class<?> cls, String str) {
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

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t10, T t11) {
        zzf(t10);
        t11.getClass();
        for (int i7 = 0; i7 < this.zzc.length; i7 += 3) {
            int iZzc = zzc(i7);
            long j = 1048575 & iZzc;
            int i9 = this.zzc[i7];
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza(t10, j, zzml.zza(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 1:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza((Object) t10, j, zzml.zzb(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 2:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza((Object) t10, j, zzml.zzd(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 3:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza((Object) t10, j, zzml.zzd(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 4:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza((Object) t10, j, zzml.zzc(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 5:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza((Object) t10, j, zzml.zzd(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 6:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza((Object) t10, j, zzml.zzc(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 7:
                    if (zzc((Object) t11, i7)) {
                        zzml.zzc(t10, j, zzml.zzh(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 8:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza(t10, j, zzml.zze(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 9:
                    zza(t10, t11, i7);
                    break;
                case 10:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza(t10, j, zzml.zze(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 11:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza((Object) t10, j, zzml.zzc(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 12:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza((Object) t10, j, zzml.zzc(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 13:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza((Object) t10, j, zzml.zzc(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 14:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza((Object) t10, j, zzml.zzd(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 15:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza((Object) t10, j, zzml.zzc(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 16:
                    if (zzc((Object) t11, i7)) {
                        zzml.zza((Object) t10, j, zzml.zzd(t11, j));
                        zzb((Object) t10, i7);
                    }
                    break;
                case 17:
                    zza(t10, t11, i7);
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
                    this.zzo.zza(t10, t11, j);
                    break;
                case 50:
                    zzlw.zza(this.zzr, t10, t11, j);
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
                    if (zzc(t11, i9, i7)) {
                        zzml.zza(t10, j, zzml.zze(t11, j));
                        zzb(t10, i9, i7);
                    }
                    break;
                case 60:
                    zzb(t10, t11, i7);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzc(t11, i9, i7)) {
                        zzml.zza(t10, j, zzml.zze(t11, j));
                        zzb(t10, i9, i7);
                    }
                    break;
                case 68:
                    zzb(t10, t11, i7);
                    break;
            }
        }
        zzlw.zza(this.zzp, t10, t11);
        if (this.zzh) {
            zzlw.zza(this.zzq, t10, t11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0630 A[Catch: all -> 0x00cb, TryCatch #7 {all -> 0x00cb, blocks: (B:49:0x00c5, B:54:0x00d3, B:166:0x062b, B:168:0x0630, B:169:0x0635, B:65:0x00ff, B:67:0x0114, B:68:0x0125, B:69:0x0136, B:70:0x0147, B:71:0x0158, B:73:0x0162, B:76:0x0169, B:77:0x016e, B:78:0x017b, B:79:0x018c, B:80:0x019a, B:81:0x01ac, B:82:0x01b4, B:83:0x01c6, B:84:0x01d8, B:85:0x01ea, B:86:0x01fc, B:87:0x020e, B:88:0x0220, B:89:0x0232, B:90:0x0244, B:92:0x0254, B:96:0x0275, B:93:0x025e, B:95:0x0266, B:97:0x0286, B:98:0x0298, B:99:0x02a6, B:100:0x02b4, B:101:0x02c2), top: B:194:0x00c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0665 A[LOOP:3: B:181:0x0661->B:183:0x0665, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x063b A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r18, com.google.android.gms.internal.measurement.zzlr r19, com.google.android.gms.internal.measurement.zzjg r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1804
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlg.zza(java.lang.Object, com.google.android.gms.internal.measurement.zzlr, com.google.android.gms.internal.measurement.zzjg):void");
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t10, byte[] bArr, int i7, int i9, zzij zzijVar) throws IOException {
        zza(t10, bArr, i7, i9, 0, zzijVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t10, T t11, int i7) {
        if (zzc((Object) t11, i7)) {
            long jZzc = zzc(i7) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t11, jZzc);
            if (object != null) {
                zzlu zzluVarZze = zze(i7);
                if (!zzc((Object) t10, i7)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t10, jZzc, object);
                    } else {
                        Object objZza = zzluVarZze.zza();
                        zzluVarZze.zza(objZza, object);
                        unsafe.putObject(t10, jZzc, objZza);
                    }
                    zzb((Object) t10, i7);
                    return;
                }
                Object object2 = unsafe.getObject(t10, jZzc);
                if (!zzg(object2)) {
                    Object objZza2 = zzluVarZze.zza();
                    zzluVarZze.zza(objZza2, object2);
                    unsafe.putObject(t10, jZzc, objZza2);
                    object2 = objZza2;
                }
                zzluVarZze.zza(object2, object);
                return;
            }
            throw new IllegalStateException(N.j(this.zzc[i7], "Source subfield ", " is present but null: ", String.valueOf(t11)));
        }
    }

    private final void zza(Object obj, int i7, zzlr zzlrVar) throws IOException {
        if (zzg(i7)) {
            zzml.zza(obj, i7 & 1048575, zzlrVar.zzr());
        } else if (this.zzi) {
            zzml.zza(obj, i7 & 1048575, zzlrVar.zzq());
        } else {
            zzml.zza(obj, i7 & 1048575, zzlrVar.zzp());
        }
    }

    private final void zza(T t10, int i7, Object obj) {
        zzb.putObject(t10, zzc(i7) & 1048575, obj);
        zzb((Object) t10, i7);
    }

    private final void zza(T t10, int i7, int i9, Object obj) {
        zzb.putObject(t10, zzc(i9) & 1048575, obj);
        zzb(t10, i7, i9);
    }

    private final <K, V> void zza(zznb zznbVar, int i7, Object obj, int i9) throws IOException {
        if (obj != null) {
            zznbVar.zza(i7, this.zzr.zza(zzf(i9)), this.zzr.zzd(obj));
        }
    }

    private static void zza(int i7, Object obj, zznb zznbVar) throws IOException {
        if (obj instanceof String) {
            zznbVar.zza(i7, (String) obj);
        } else {
            zznbVar.zza(i7, (zzik) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:176:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    @Override // com.google.android.gms.internal.measurement.zzlu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r24, com.google.android.gms.internal.measurement.zznb r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlg.zza(java.lang.Object, com.google.android.gms.internal.measurement.zznb):void");
    }

    private static <UT, UB> void zza(zzmk<UT, UB> zzmkVar, T t10, zznb zznbVar) throws IOException {
        zzmkVar.zzb(zzmkVar.zzd(t10), zznbVar);
    }

    private final boolean zza(T t10, int i7, int i9, int i10, int i11) {
        if (i9 == 1048575) {
            return zzc((Object) t10, i7);
        }
        return (i10 & i11) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i7, zzlu zzluVar) {
        return zzluVar.zze(zzml.zze(obj, i7 & 1048575));
    }
}
