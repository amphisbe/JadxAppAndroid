package com.google.android.gms.internal.ads;

import com.ss.texturerender.TextureRenderKeys;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: loaded from: classes2.dex */
final class zzgbs extends AbstractList implements RandomAccess, Serializable {
    final int[] zza;
    final int zzb;
    final int zzc;

    public zzgbs(int[] iArr, int i7, int i9) {
        this.zza = iArr;
        this.zzb = i7;
        this.zzc = i9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return (obj instanceof Integer) && zzgbt.zza(this.zza, ((Integer) obj).intValue(), this.zzb, this.zzc) != -1;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgbs)) {
            return super.equals(obj);
        }
        zzgbs zzgbsVar = (zzgbs) obj;
        int i7 = this.zzc;
        int i9 = this.zzb;
        int i10 = zzgbsVar.zzc;
        int i11 = zzgbsVar.zzb;
        int i12 = i7 - i9;
        if (i10 - i11 != i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (this.zza[i9 + i13] != zzgbsVar.zza[i11 + i13]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        int i9 = this.zzc;
        int i10 = this.zzb;
        zzfvp.zza(i7, i9 - i10, TextureRenderKeys.KEY_IS_INDEX);
        return Integer.valueOf(this.zza[i10 + i7]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i7 = 1;
        for (int i9 = this.zzb; i9 < this.zzc; i9++) {
            i7 = (i7 * 31) + this.zza[i9];
        }
        return i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int[] iArr = this.zza;
        int iIntValue = ((Integer) obj).intValue();
        int i7 = this.zzb;
        int iZza = zzgbt.zza(iArr, iIntValue, i7, this.zzc);
        if (iZza >= 0) {
            return iZza - i7;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Integer) {
            int[] iArr = this.zza;
            int iIntValue = ((Integer) obj).intValue();
            int i7 = this.zzb;
            int i9 = this.zzc - 1;
            while (true) {
                if (i9 < i7) {
                    i9 = -1;
                    break;
                }
                if (iArr[i9] == iIntValue) {
                    break;
                }
                i9--;
            }
            if (i9 >= 0) {
                return i9 - i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        int i9 = this.zzc;
        int i10 = this.zzb;
        Integer num = (Integer) obj;
        zzfvp.zza(i7, i9 - i10, TextureRenderKeys.KEY_IS_INDEX);
        int[] iArr = this.zza;
        int i11 = i10 + i7;
        int i12 = iArr[i11];
        num.getClass();
        iArr[i11] = num.intValue();
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc - this.zzb;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return Spliterators.spliterator(this.zza, this.zzb, this.zzc, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i7, int i9) {
        int i10 = this.zzc;
        int i11 = this.zzb;
        zzfvp.zzk(i7, i9, i10 - i11);
        return i7 == i9 ? Collections.emptyList() : new zzgbs(this.zza, i7 + i11, i11 + i9);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        int i7 = this.zzc;
        int i9 = this.zzb;
        StringBuilder sb2 = new StringBuilder((i7 - i9) * 5);
        sb2.append('[');
        int[] iArr = this.zza;
        sb2.append(iArr[i9]);
        while (true) {
            i9++;
            if (i9 >= i7) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(iArr[i9]);
        }
    }
}
