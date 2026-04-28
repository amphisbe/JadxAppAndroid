package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzgyy extends zzgxl implements RandomAccess, zzgzo, zzhbb {
    private static final float[] zza;
    private static final zzgyy zzb;
    private float[] zzc;
    private int zzd;

    static {
        float[] fArr = new float[0];
        zza = fArr;
        zzb = new zzgyy(fArr, 0, false);
    }

    public zzgyy() {
        this(zza, 0, true);
    }

    public static zzgyy zze() {
        return zzb;
    }

    private static int zzj(int i7) {
        return Math.max(((i7 * 3) / 2) + 1, 10);
    }

    private final String zzk(int i7) {
        return Z1.a.e(i7, this.zzd, "Index:", ", Size:");
    }

    private final void zzl(int i7) {
        if (i7 < 0 || i7 >= this.zzd) {
            throw new IndexOutOfBoundsException(zzk(i7));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i7, Object obj) {
        int i9;
        float fFloatValue = ((Float) obj).floatValue();
        zzdJ();
        if (i7 < 0 || i7 > (i9 = this.zzd)) {
            throw new IndexOutOfBoundsException(zzk(i7));
        }
        int i10 = i7 + 1;
        float[] fArr = this.zzc;
        int length = fArr.length;
        if (i9 < length) {
            System.arraycopy(fArr, i7, fArr, i10, i9 - i7);
        } else {
            float[] fArr2 = new float[zzj(length)];
            System.arraycopy(this.zzc, 0, fArr2, 0, i7);
            System.arraycopy(this.zzc, i7, fArr2, i10, this.zzd - i7);
            this.zzc = fArr2;
        }
        this.zzc[i7] = fFloatValue;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zzdJ();
        byte[] bArr = zzgzu.zzb;
        collection.getClass();
        if (!(collection instanceof zzgyy)) {
            return super.addAll(collection);
        }
        zzgyy zzgyyVar = (zzgyy) collection;
        int i7 = zzgyyVar.zzd;
        if (i7 == 0) {
            return false;
        }
        int i9 = this.zzd;
        if (Integer.MAX_VALUE - i9 < i7) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i7;
        float[] fArr = this.zzc;
        if (i10 > fArr.length) {
            this.zzc = Arrays.copyOf(fArr, i10);
        }
        System.arraycopy(zzgyyVar.zzc, 0, this.zzc, this.zzd, zzgyyVar.zzd);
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
        if (!(obj instanceof zzgyy)) {
            return super.equals(obj);
        }
        zzgyy zzgyyVar = (zzgyy) obj;
        if (this.zzd != zzgyyVar.zzd) {
            return false;
        }
        float[] fArr = zzgyyVar.zzc;
        for (int i7 = 0; i7 < this.zzd; i7++) {
            if (Float.floatToIntBits(this.zzc[i7]) != Float.floatToIntBits(fArr[i7])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i7) {
        zzl(i7);
        return Float.valueOf(this.zzc[i7]);
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i7 = 0; i7 < this.zzd; i7++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.zzc[i7]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i7 = this.zzd;
        for (int i9 = 0; i9 < i7; i9++) {
            if (this.zzc[i9] == fFloatValue) {
                return i9;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        zzdJ();
        zzl(i7);
        float[] fArr = this.zzc;
        float f5 = fArr[i7];
        if (i7 < this.zzd - 1) {
            System.arraycopy(fArr, i7 + 1, fArr, i7, (r2 - i7) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f5);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i7, int i9) {
        zzdJ();
        if (i9 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.zzc;
        System.arraycopy(fArr, i9, fArr, i7, this.zzd - i9);
        this.zzd -= i9 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        zzdJ();
        zzl(i7);
        float[] fArr = this.zzc;
        float f5 = fArr[i7];
        fArr[i7] = fFloatValue;
        return Float.valueOf(f5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    public final float zzd(int i7) {
        zzl(i7);
        return this.zzc[i7];
    }

    @Override // com.google.android.gms.internal.ads.zzgzt
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final zzgzo zzf(int i7) {
        if (i7 >= this.zzd) {
            return new zzgyy(i7 == 0 ? zza : Arrays.copyOf(this.zzc, i7), this.zzd, true);
        }
        throw new IllegalArgumentException();
    }

    public final void zzh(float f5) {
        zzdJ();
        int i7 = this.zzd;
        int length = this.zzc.length;
        if (i7 == length) {
            float[] fArr = new float[zzj(length)];
            System.arraycopy(this.zzc, 0, fArr, 0, this.zzd);
            this.zzc = fArr;
        }
        float[] fArr2 = this.zzc;
        int i9 = this.zzd;
        this.zzd = i9 + 1;
        fArr2[i9] = f5;
    }

    public final void zzi(int i7) {
        int length = this.zzc.length;
        if (i7 <= length) {
            return;
        }
        if (length == 0) {
            this.zzc = new float[Math.max(i7, 10)];
            return;
        }
        while (length < i7) {
            length = zzj(length);
        }
        this.zzc = Arrays.copyOf(this.zzc, length);
    }

    private zzgyy(float[] fArr, int i7, boolean z3) {
        super(z3);
        this.zzc = fArr;
        this.zzd = i7;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzh(((Float) obj).floatValue());
        return true;
    }
}
