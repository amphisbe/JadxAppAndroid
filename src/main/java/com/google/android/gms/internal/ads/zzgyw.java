package com.google.android.gms.internal.ads;

import com.applovin.impl.N;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzgyw {
    private static final zzgyw zzb = new zzgyw(true);
    final zzhbt zza = new zzhbo();
    private boolean zzc;
    private boolean zzd;

    private zzgyw() {
    }

    public static int zza(zzhck zzhckVar, int i7, Object obj) {
        int iZzD = zzgym.zzD(i7 << 3);
        if (zzhckVar == zzhck.zzj) {
            byte[] bArr = zzgzu.zzb;
            if (((zzhas) obj) instanceof zzgxj) {
                throw null;
            }
            iZzD += iZzD;
        }
        return iZzD + zzb(zzhckVar, obj);
    }

    public static int zzb(zzhck zzhckVar, Object obj) {
        int iZzd;
        int iZzD;
        zzhck zzhckVar2 = zzhck.zza;
        zzhcl zzhclVar = zzhcl.INT;
        switch (zzhckVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                int i7 = zzgym.zzf;
                return 8;
            case 1:
                ((Float) obj).getClass();
                int i9 = zzgym.zzf;
                return 4;
            case 2:
                return zzgym.zzE(((Long) obj).longValue());
            case 3:
                return zzgym.zzE(((Long) obj).longValue());
            case 4:
                return zzgym.zzE(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                int i10 = zzgym.zzf;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                int i11 = zzgym.zzf;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                int i12 = zzgym.zzf;
                return 1;
            case 8:
                if (!(obj instanceof zzgxz)) {
                    return zzgym.zzC((String) obj);
                }
                int i13 = zzgym.zzf;
                iZzd = ((zzgxz) obj).zzd();
                iZzD = zzgym.zzD(iZzd);
                break;
                break;
            case 9:
                return ((zzhas) obj).zzaY();
            case 10:
                if (!(obj instanceof zzhac)) {
                    return zzgym.zzz((zzhas) obj);
                }
                int i14 = zzgym.zzf;
                iZzd = ((zzhac) obj).zza();
                iZzD = zzgym.zzD(iZzd);
                break;
                break;
            case 11:
                if (!(obj instanceof zzgxz)) {
                    int i15 = zzgym.zzf;
                    iZzd = ((byte[]) obj).length;
                    iZzD = zzgym.zzD(iZzd);
                } else {
                    int i16 = zzgym.zzf;
                    iZzd = ((zzgxz) obj).zzd();
                    iZzD = zzgym.zzD(iZzd);
                }
                break;
            case 12:
                return zzgym.zzD(((Integer) obj).intValue());
            case 13:
                return obj instanceof zzgzl ? zzgym.zzE(((zzgzl) obj).zza()) : zzgym.zzE(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                int i17 = zzgym.zzf;
                return 4;
            case 15:
                ((Long) obj).getClass();
                int i18 = zzgym.zzf;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return zzgym.zzD((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return zzgym.zzE((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iZzD + iZzd;
    }

    public static int zzc(zzgyv zzgyvVar, Object obj) {
        zzhck zzhckVarZzb = zzgyvVar.zzb();
        int iZza = zzgyvVar.zza();
        if (!zzgyvVar.zze()) {
            return zza(zzhckVarZzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i7 = 0;
        if (!zzgyvVar.zzd()) {
            int iZza2 = 0;
            while (i7 < size) {
                iZza2 += zza(zzhckVarZzb, iZza, list.get(i7));
                i7++;
            }
            return iZza2;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iZzb = 0;
        while (i7 < size) {
            iZzb += zzb(zzhckVarZzb, list.get(i7));
            i7++;
        }
        return zzgym.zzD(iZzb) + zzgym.zzD(iZza << 3) + iZzb;
    }

    public static zzgyw zze() {
        return zzb;
    }

    private static boolean zzj(Map.Entry entry) {
        zzgyv zzgyvVar = (zzgyv) entry.getKey();
        if (zzgyvVar.zzc() != zzhcl.MESSAGE) {
            return true;
        }
        if (!zzgyvVar.zze()) {
            return zzk(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!zzk(list.get(i7))) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzk(Object obj) {
        if (obj instanceof zzhat) {
            return ((zzhat) obj).zzbw();
        }
        if (obj instanceof zzhac) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzl(Map.Entry entry) {
        int i7;
        int iZzD;
        int iZzz;
        zzgyv zzgyvVar = (zzgyv) entry.getKey();
        Object value = entry.getValue();
        if (zzgyvVar.zzc() != zzhcl.MESSAGE || zzgyvVar.zze() || zzgyvVar.zzd()) {
            return zzc(zzgyvVar, value);
        }
        if (value instanceof zzhac) {
            int iZza = ((zzgyv) entry.getKey()).zza();
            int iZzD2 = zzgym.zzD(8);
            i7 = iZzD2 + iZzD2;
            iZzD = zzgym.zzD(iZza) + zzgym.zzD(16);
            int iZzD3 = zzgym.zzD(24);
            int iZza2 = ((zzhac) value).zza();
            iZzz = N.b(iZza2, iZza2, iZzD3);
        } else {
            int iZza3 = ((zzgyv) entry.getKey()).zza();
            int iZzD4 = zzgym.zzD(8);
            i7 = iZzD4 + iZzD4;
            iZzD = zzgym.zzD(iZza3) + zzgym.zzD(16);
            iZzz = zzgym.zzz((zzhas) value) + zzgym.zzD(24);
        }
        return i7 + iZzD + iZzz;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void zzm(com.google.android.gms.internal.ads.zzgyv r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.ads.zzhck r0 = r2.zzb()
            byte[] r1 = com.google.android.gms.internal.ads.zzgzu.zzb
            r3.getClass()
            com.google.android.gms.internal.ads.zzhck r1 = com.google.android.gms.internal.ads.zzhck.zza
            com.google.android.gms.internal.ads.zzhcl r1 = com.google.android.gms.internal.ads.zzhcl.INT
            com.google.android.gms.internal.ads.zzhcl r0 = r0.zza()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L43;
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L3a;
                case 4: goto L37;
                case 5: goto L34;
                case 6: goto L2b;
                case 7: goto L22;
                case 8: goto L19;
                default: goto L18;
            }
        L18:
            goto L48
        L19:
            boolean r0 = r3 instanceof com.google.android.gms.internal.ads.zzhas
            if (r0 != 0) goto L47
            boolean r0 = r3 instanceof com.google.android.gms.internal.ads.zzhac
            if (r0 == 0) goto L48
            goto L47
        L22:
            boolean r0 = r3 instanceof java.lang.Integer
            if (r0 != 0) goto L47
            boolean r0 = r3 instanceof com.google.android.gms.internal.ads.zzgzl
            if (r0 == 0) goto L48
            goto L47
        L2b:
            boolean r0 = r3 instanceof com.google.android.gms.internal.ads.zzgxz
            if (r0 != 0) goto L47
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto L48
            goto L47
        L34:
            boolean r0 = r3 instanceof java.lang.String
            goto L45
        L37:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L45
        L3a:
            boolean r0 = r3 instanceof java.lang.Double
            goto L45
        L3d:
            boolean r0 = r3 instanceof java.lang.Float
            goto L45
        L40:
            boolean r0 = r3 instanceof java.lang.Long
            goto L45
        L43:
            boolean r0 = r3 instanceof java.lang.Integer
        L45:
            if (r0 == 0) goto L48
        L47:
            return
        L48:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r2.zza()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.ads.zzhck r2 = r2.zzb()
            com.google.android.gms.internal.ads.zzhcl r2 = r2.zza()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r3 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgyw.zzm(com.google.android.gms.internal.ads.zzgyv, java.lang.Object):void");
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzgyw zzgywVar = new zzgyw();
        zzhbt zzhbtVar = this.zza;
        int iZzc = zzhbtVar.zzc();
        for (int i7 = 0; i7 < iZzc; i7++) {
            Map.Entry entryZzg = zzhbtVar.zzg(i7);
            zzgywVar.zzh((zzgyv) ((zzhbp) entryZzg).zza(), entryZzg.getValue());
        }
        for (Map.Entry entry : zzhbtVar.zzd()) {
            zzgywVar.zzh((zzgyv) entry.getKey(), entry.getValue());
        }
        zzgywVar.zzd = this.zzd;
        return zzgywVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzgyw) {
            return this.zza.equals(((zzgyw) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzd() {
        zzhbt zzhbtVar = this.zza;
        int iZzc = zzhbtVar.zzc();
        int iZzl = 0;
        for (int i7 = 0; i7 < iZzc; i7++) {
            iZzl += zzl(zzhbtVar.zzg(i7));
        }
        Iterator it = zzhbtVar.zzd().iterator();
        while (it.hasNext()) {
            iZzl += zzl((Map.Entry) it.next());
        }
        return iZzl;
    }

    public final Iterator zzf() {
        zzhbt zzhbtVar = this.zza;
        return zzhbtVar.isEmpty() ? Collections.emptyIterator() : this.zzd ? new zzhaa(zzhbtVar.entrySet().iterator()) : zzhbtVar.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzc) {
            return;
        }
        zzhbt zzhbtVar = this.zza;
        int iZzc = zzhbtVar.zzc();
        for (int i7 = 0; i7 < iZzc; i7++) {
            Object value = zzhbtVar.zzg(i7).getValue();
            if (value instanceof zzgzh) {
                ((zzgzh) value).zzbU();
            }
        }
        Iterator it = zzhbtVar.zzd().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzgzh) {
                ((zzgzh) value2).zzbU();
            }
        }
        zzhbtVar.zza();
        this.zzc = true;
    }

    public final void zzh(zzgyv zzgyvVar, Object obj) {
        if (!zzgyvVar.zze()) {
            zzm(zzgyvVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i7 = 0; i7 < size; i7++) {
                Object obj2 = list.get(i7);
                zzm(zzgyvVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzhac) {
            this.zzd = true;
        }
        this.zza.put(zzgyvVar, obj);
    }

    public final boolean zzi() {
        zzhbt zzhbtVar = this.zza;
        int iZzc = zzhbtVar.zzc();
        for (int i7 = 0; i7 < iZzc; i7++) {
            if (!zzj(zzhbtVar.zzg(i7))) {
                return false;
            }
        }
        Iterator it = zzhbtVar.zzd().iterator();
        while (it.hasNext()) {
            if (!zzj((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzgyw(boolean z3) {
        zzg();
        zzg();
    }
}
