package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzgxp extends zzgxl implements RandomAccess, zzgzj, zzhbb {
    private static final boolean[] zza;
    private static final zzgxp zzb;
    private boolean[] zzc;
    private int zzd;

    static {
        boolean[] zArr = new boolean[0];
        zza = zArr;
        zzb = new zzgxp(zArr, 0, false);
    }

    public zzgxp() {
        this(zza, 0, true);
    }

    public static zzgxp zzd() {
        return zzb;
    }

    private static int zzi(int i7) {
        return Math.max(((i7 * 3) / 2) + 1, 10);
    }

    private final String zzj(int i7) {
        return Z1.a.e(i7, this.zzd, "Index:", ", Size:");
    }

    private final void zzk(int i7) {
        if (i7 < 0 || i7 >= this.zzd) {
            throw new IndexOutOfBoundsException(zzj(i7));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i7, Object obj) {
        int i9;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zzdJ();
        if (i7 < 0 || i7 > (i9 = this.zzd)) {
            throw new IndexOutOfBoundsException(zzj(i7));
        }
        int i10 = i7 + 1;
        boolean[] zArr = this.zzc;
        int length = zArr.length;
        if (i9 < length) {
            System.arraycopy(zArr, i7, zArr, i10, i9 - i7);
        } else {
            boolean[] zArr2 = new boolean[zzi(length)];
            System.arraycopy(this.zzc, 0, zArr2, 0, i7);
            System.arraycopy(this.zzc, i7, zArr2, i10, this.zzd - i7);
            this.zzc = zArr2;
        }
        this.zzc[i7] = zBooleanValue;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zzdJ();
        byte[] bArr = zzgzu.zzb;
        collection.getClass();
        if (!(collection instanceof zzgxp)) {
            return super.addAll(collection);
        }
        zzgxp zzgxpVar = (zzgxp) collection;
        int i7 = zzgxpVar.zzd;
        if (i7 == 0) {
            return false;
        }
        int i9 = this.zzd;
        if (Integer.MAX_VALUE - i9 < i7) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i7;
        boolean[] zArr = this.zzc;
        if (i10 > zArr.length) {
            this.zzc = Arrays.copyOf(zArr, i10);
        }
        System.arraycopy(zzgxpVar.zzc, 0, this.zzc, this.zzd, zzgxpVar.zzd);
        this.zzd = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgxp)) {
            return super.equals(obj);
        }
        zzgxp zzgxpVar = (zzgxp) obj;
        if (this.zzd != zzgxpVar.zzd) {
            return false;
        }
        boolean[] zArr = zzgxpVar.zzc;
        for (int i7 = 0; i7 < this.zzd; i7++) {
            if (this.zzc[i7] != zArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i7) {
        zzk(i7);
        return Boolean.valueOf(this.zzc[i7]);
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iZza = 1;
        for (int i7 = 0; i7 < this.zzd; i7++) {
            iZza = (iZza * 31) + zzgzu.zza(this.zzc[i7]);
        }
        return iZza;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i7 = this.zzd;
        for (int i9 = 0; i9 < i7; i9++) {
            if (this.zzc[i9] == zBooleanValue) {
                return i9;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        zzdJ();
        zzk(i7);
        boolean[] zArr = this.zzc;
        boolean z3 = zArr[i7];
        if (i7 < this.zzd - 1) {
            System.arraycopy(zArr, i7 + 1, zArr, i7, (r2 - i7) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z3);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i7, int i9) {
        zzdJ();
        if (i9 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.zzc;
        System.arraycopy(zArr, i9, zArr, i7, this.zzd - i9);
        this.zzd -= i9 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zzdJ();
        zzk(i7);
        boolean[] zArr = this.zzc;
        boolean z3 = zArr[i7];
        zArr[i7] = zBooleanValue;
        return Boolean.valueOf(z3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgzt
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final zzgzj zzf(int i7) {
        if (i7 >= this.zzd) {
            return new zzgxp(i7 == 0 ? zza : Arrays.copyOf(this.zzc, i7), this.zzd, true);
        }
        throw new IllegalArgumentException();
    }

    public final void zzg(boolean z3) {
        zzdJ();
        int i7 = this.zzd;
        int length = this.zzc.length;
        if (i7 == length) {
            boolean[] zArr = new boolean[zzi(length)];
            System.arraycopy(this.zzc, 0, zArr, 0, this.zzd);
            this.zzc = zArr;
        }
        boolean[] zArr2 = this.zzc;
        int i9 = this.zzd;
        this.zzd = i9 + 1;
        zArr2[i9] = z3;
    }

    public final boolean zzh(int i7) {
        zzk(i7);
        return this.zzc[i7];
    }

    private zzgxp(boolean[] zArr, int i7, boolean z3) {
        super(z3);
        this.zzc = zArr;
        this.zzd = i7;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzg(((Boolean) obj).booleanValue());
        return true;
    }
}
