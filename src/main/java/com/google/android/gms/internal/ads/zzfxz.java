package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzfxz extends AbstractMap implements Serializable {
    private static final Object zzd = new Object();
    transient int[] zza;
    transient Object[] zzb;
    transient Object[] zzc;
    private transient Object zze;
    private transient int zzf;
    private transient int zzg;
    private transient Set zzh;
    private transient Set zzi;
    private transient Collection zzj;

    public zzfxz() {
        zzp(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] zzA() {
        int[] iArr = this.zza;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] zzB() {
        Object[] objArr = this.zzb;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] zzC() {
        Object[] objArr = this.zzc;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public static /* synthetic */ Object zzg(zzfxz zzfxzVar, int i7) {
        return zzfxzVar.zzB()[i7];
    }

    public static /* synthetic */ Object zzi(zzfxz zzfxzVar) {
        Object obj = zzfxzVar.zze;
        Objects.requireNonNull(obj);
        return obj;
    }

    public static /* synthetic */ Object zzj(zzfxz zzfxzVar, int i7) {
        return zzfxzVar.zzC()[i7];
    }

    public static /* synthetic */ void zzn(zzfxz zzfxzVar, int i7, Object obj) {
        zzfxzVar.zzC()[i7] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzv() {
        return (1 << (this.zzf & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzw(Object obj) {
        if (zzr()) {
            return -1;
        }
        int iZzb = zzfyi.zzb(obj);
        int iZzv = zzv();
        Object obj2 = this.zze;
        Objects.requireNonNull(obj2);
        int iZzc = zzfya.zzc(obj2, iZzb & iZzv);
        if (iZzc != 0) {
            int i7 = ~iZzv;
            int i9 = iZzb & i7;
            do {
                int i10 = iZzc - 1;
                int i11 = zzA()[i10];
                if ((i11 & i7) == i9 && zzfvm.zza(obj, zzB()[i10])) {
                    return i10;
                }
                iZzc = i11 & iZzv;
            } while (iZzc != 0);
        }
        return -1;
    }

    private final int zzx(int i7, int i9, int i10, int i11) {
        int i12 = i9 - 1;
        Object objZzd = zzfya.zzd(i9);
        if (i11 != 0) {
            zzfya.zze(objZzd, i10 & i12, i11 + 1);
        }
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        int[] iArrZzA = zzA();
        for (int i13 = 0; i13 <= i7; i13++) {
            int iZzc = zzfya.zzc(obj, i13);
            while (iZzc != 0) {
                int i14 = iZzc - 1;
                int i15 = iArrZzA[i14];
                int i16 = ((~i7) & i15) | i13;
                int i17 = i16 & i12;
                int iZzc2 = zzfya.zzc(objZzd, i17);
                zzfya.zze(objZzd, i17, iZzc);
                iArrZzA[i14] = ((~i12) & i16) | (iZzc2 & i12);
                iZzc = i15 & i7;
            }
        }
        this.zze = objZzd;
        zzz(i12);
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzy(Object obj) {
        if (!zzr()) {
            int iZzv = zzv();
            Object obj2 = this.zze;
            Objects.requireNonNull(obj2);
            int iZzb = zzfya.zzb(obj, null, iZzv, obj2, zzA(), zzB(), null);
            if (iZzb != -1) {
                Object obj3 = zzC()[iZzb];
                zzq(iZzb, iZzv);
                this.zzg--;
                zzo();
                return obj3;
            }
        }
        return zzd;
    }

    private final void zzz(int i7) {
        this.zzf = ((32 - Integer.numberOfLeadingZeros(i7)) & 31) | (this.zzf & (-32));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (zzr()) {
            return;
        }
        zzo();
        Map mapZzl = zzl();
        if (mapZzl != null) {
            this.zzf = zzgbt.zzc(size(), 3, 1073741823);
            mapZzl.clear();
            this.zze = null;
            this.zzg = 0;
            return;
        }
        Arrays.fill(zzB(), 0, this.zzg, (Object) null);
        Arrays.fill(zzC(), 0, this.zzg, (Object) null);
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(zzA(), 0, this.zzg, 0);
        this.zzg = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapZzl = zzl();
        return mapZzl != null ? mapZzl.containsKey(obj) : zzw(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.containsValue(obj);
        }
        for (int i7 = 0; i7 < this.zzg; i7++) {
            if (zzfvm.zza(obj, zzC()[i7])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.zzi;
        if (set != null) {
            return set;
        }
        zzfxt zzfxtVar = new zzfxt(this);
        this.zzi = zzfxtVar;
        return zzfxtVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.get(obj);
        }
        int iZzw = zzw(obj);
        if (iZzw == -1) {
            return null;
        }
        return zzC()[iZzw];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.zzh;
        if (set != null) {
            return set;
        }
        zzfxv zzfxvVar = new zzfxv(this);
        this.zzh = zzfxvVar;
        return zzfxvVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iMin;
        if (zzr()) {
            zzfvp.zzm(zzr(), "Arrays already allocated");
            int i7 = this.zzf;
            int iMax = Math.max(i7 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.zze = zzfya.zzd(iMax2);
            zzz(iMax2 - 1);
            this.zza = new int[i7];
            this.zzb = new Object[i7];
            this.zzc = new Object[i7];
        }
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.put(obj, obj2);
        }
        int[] iArrZzA = zzA();
        Object[] objArrZzB = zzB();
        Object[] objArrZzC = zzC();
        int i9 = this.zzg;
        int i10 = i9 + 1;
        int iZzb = zzfyi.zzb(obj);
        int iZzv = zzv();
        int i11 = iZzb & iZzv;
        Object obj3 = this.zze;
        Objects.requireNonNull(obj3);
        int iZzc = zzfya.zzc(obj3, i11);
        if (iZzc != 0) {
            int i12 = ~iZzv;
            int i13 = iZzb & i12;
            int i14 = 0;
            while (true) {
                int i15 = iZzc - 1;
                int i16 = iArrZzA[i15];
                int i17 = i16 & i12;
                if (i17 == i13 && zzfvm.zza(obj, objArrZzB[i15])) {
                    Object obj4 = objArrZzC[i15];
                    objArrZzC[i15] = obj2;
                    return obj4;
                }
                int i18 = i16 & iZzv;
                i14++;
                if (i18 != 0) {
                    iZzc = i18;
                } else {
                    if (i14 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(zzv() + 1, 1.0f);
                        int iZze = zze();
                        while (iZze >= 0) {
                            linkedHashMap.put(zzB()[iZze], zzC()[iZze]);
                            iZze = zzf(iZze);
                        }
                        this.zze = linkedHashMap;
                        this.zza = null;
                        this.zzb = null;
                        this.zzc = null;
                        zzo();
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i10 > iZzv) {
                        iZzv = zzx(iZzv, zzfya.zza(iZzv), iZzb, i9);
                    } else {
                        iArrZzA[i15] = (i10 & iZzv) | i17;
                    }
                }
            }
        } else if (i10 > iZzv) {
            iZzv = zzx(iZzv, zzfya.zza(iZzv), iZzb, i9);
        } else {
            Object obj5 = this.zze;
            Objects.requireNonNull(obj5);
            zzfya.zze(obj5, i11, i10);
        }
        int length = zzA().length;
        if (i10 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.zza = Arrays.copyOf(zzA(), iMin);
            this.zzb = Arrays.copyOf(zzB(), iMin);
            this.zzc = Arrays.copyOf(zzC(), iMin);
        }
        zzA()[i9] = (~iZzv) & iZzb;
        zzB()[i9] = obj;
        zzC()[i9] = obj2;
        this.zzg = i10;
        zzo();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.remove(obj);
        }
        Object objZzy = zzy(obj);
        if (objZzy == zzd) {
            return null;
        }
        return objZzy;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapZzl = zzl();
        return mapZzl != null ? mapZzl.size() : this.zzg;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.zzj;
        if (collection != null) {
            return collection;
        }
        zzfxx zzfxxVar = new zzfxx(this);
        this.zzj = zzfxxVar;
        return zzfxxVar;
    }

    public final int zze() {
        return isEmpty() ? -1 : 0;
    }

    public final int zzf(int i7) {
        int i9 = i7 + 1;
        if (i9 < this.zzg) {
            return i9;
        }
        return -1;
    }

    public final Map zzl() {
        Object obj = this.zze;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void zzo() {
        this.zzf += 32;
    }

    public final void zzp(int i7) {
        this.zzf = zzgbt.zzc(i7, 1, 1073741823);
    }

    public final void zzq(int i7, int i9) {
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        int[] iArrZzA = zzA();
        Object[] objArrZzB = zzB();
        Object[] objArrZzC = zzC();
        int size = size();
        int i10 = size - 1;
        if (i7 >= i10) {
            objArrZzB[i7] = null;
            objArrZzC[i7] = null;
            iArrZzA[i7] = 0;
            return;
        }
        int i11 = i7 + 1;
        Object obj2 = objArrZzB[i10];
        objArrZzB[i7] = obj2;
        objArrZzC[i7] = objArrZzC[i10];
        objArrZzB[i10] = null;
        objArrZzC[i10] = null;
        iArrZzA[i7] = iArrZzA[i10];
        iArrZzA[i10] = 0;
        int iZzb = zzfyi.zzb(obj2) & i9;
        int iZzc = zzfya.zzc(obj, iZzb);
        if (iZzc == size) {
            zzfya.zze(obj, iZzb, i11);
            return;
        }
        while (true) {
            int i12 = iZzc - 1;
            int i13 = iArrZzA[i12];
            int i14 = i13 & i9;
            if (i14 == size) {
                iArrZzA[i12] = (i13 & (~i9)) | (i9 & i11);
                return;
            }
            iZzc = i14;
        }
    }

    public final boolean zzr() {
        return this.zze == null;
    }

    public zzfxz(int i7) {
        zzp(8);
    }
}
