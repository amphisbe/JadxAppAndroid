package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzgzi extends zzgxl implements RandomAccess, zzgzp, zzhbb {
    private static final int[] zza;
    private static final zzgzi zzb;
    private int[] zzc;
    private int zzd;

    static {
        int[] iArr = new int[0];
        zza = iArr;
        zzb = new zzgzi(iArr, 0, false);
    }

    public zzgzi() {
        this(zza, 0, true);
    }

    public static zzgzi zzg() {
        return zzb;
    }

    private static int zzk(int i7) {
        return Math.max(((i7 * 3) / 2) + 1, 10);
    }

    private final String zzl(int i7) {
        return Z1.a.e(i7, this.zzd, "Index:", ", Size:");
    }

    private final void zzm(int i7) {
        if (i7 < 0 || i7 >= this.zzd) {
            throw new IndexOutOfBoundsException(zzl(i7));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i7, Object obj) {
        int i9;
        int iIntValue = ((Integer) obj).intValue();
        zzdJ();
        if (i7 < 0 || i7 > (i9 = this.zzd)) {
            throw new IndexOutOfBoundsException(zzl(i7));
        }
        int i10 = i7 + 1;
        int[] iArr = this.zzc;
        int length = iArr.length;
        if (i9 < length) {
            System.arraycopy(iArr, i7, iArr, i10, i9 - i7);
        } else {
            int[] iArr2 = new int[zzk(length)];
            System.arraycopy(this.zzc, 0, iArr2, 0, i7);
            System.arraycopy(this.zzc, i7, iArr2, i10, this.zzd - i7);
            this.zzc = iArr2;
        }
        this.zzc[i7] = iIntValue;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zzdJ();
        byte[] bArr = zzgzu.zzb;
        collection.getClass();
        if (!(collection instanceof zzgzi)) {
            return super.addAll(collection);
        }
        zzgzi zzgziVar = (zzgzi) collection;
        int i7 = zzgziVar.zzd;
        if (i7 == 0) {
            return false;
        }
        int i9 = this.zzd;
        if (Integer.MAX_VALUE - i9 < i7) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i7;
        int[] iArr = this.zzc;
        if (i10 > iArr.length) {
            this.zzc = Arrays.copyOf(iArr, i10);
        }
        System.arraycopy(zzgziVar.zzc, 0, this.zzc, this.zzd, zzgziVar.zzd);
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
        if (!(obj instanceof zzgzi)) {
            return super.equals(obj);
        }
        zzgzi zzgziVar = (zzgzi) obj;
        if (this.zzd != zzgziVar.zzd) {
            return false;
        }
        int[] iArr = zzgziVar.zzc;
        for (int i7 = 0; i7 < this.zzd; i7++) {
            if (this.zzc[i7] != iArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i7) {
        zzm(i7);
        return Integer.valueOf(this.zzc[i7]);
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i7 = 1;
        for (int i9 = 0; i9 < this.zzd; i9++) {
            i7 = (i7 * 31) + this.zzc[i9];
        }
        return i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i7 = this.zzd;
        for (int i9 = 0; i9 < i7; i9++) {
            if (this.zzc[i9] == iIntValue) {
                return i9;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        zzdJ();
        zzm(i7);
        int[] iArr = this.zzc;
        int i9 = iArr[i7];
        if (i7 < this.zzd - 1) {
            System.arraycopy(iArr, i7 + 1, iArr, i7, (r2 - i7) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i9);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i7, int i9) {
        zzdJ();
        if (i9 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.zzc;
        System.arraycopy(iArr, i9, iArr, i7, this.zzd - i9);
        this.zzd -= i9 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        return Integer.valueOf(zze(i7, ((Integer) obj).intValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgzp
    public final int zzd(int i7) {
        zzm(i7);
        return this.zzc[i7];
    }

    @Override // com.google.android.gms.internal.ads.zzgzp
    public final int zze(int i7, int i9) {
        zzdJ();
        zzm(i7);
        int[] iArr = this.zzc;
        int i10 = iArr[i7];
        iArr[i7] = i9;
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.zzgzt
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final zzgzp zzf(int i7) {
        if (i7 >= this.zzd) {
            return new zzgzi(i7 == 0 ? zza : Arrays.copyOf(this.zzc, i7), this.zzd, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.ads.zzgzp
    public final void zzi(int i7) {
        zzdJ();
        int i9 = this.zzd;
        int length = this.zzc.length;
        if (i9 == length) {
            int[] iArr = new int[zzk(length)];
            System.arraycopy(this.zzc, 0, iArr, 0, this.zzd);
            this.zzc = iArr;
        }
        int[] iArr2 = this.zzc;
        int i10 = this.zzd;
        this.zzd = i10 + 1;
        iArr2[i10] = i7;
    }

    public final void zzj(int i7) {
        int length = this.zzc.length;
        if (i7 <= length) {
            return;
        }
        if (length == 0) {
            this.zzc = new int[Math.max(i7, 10)];
            return;
        }
        while (length < i7) {
            length = zzk(length);
        }
        this.zzc = Arrays.copyOf(this.zzc, length);
    }

    private zzgzi(int[] iArr, int i7, boolean z3) {
        super(z3);
        this.zzc = iArr;
        this.zzd = i7;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzi(((Integer) obj).intValue());
        return true;
    }
}
