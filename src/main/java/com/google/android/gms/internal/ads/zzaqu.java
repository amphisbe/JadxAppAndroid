package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaqu {
    protected static final Comparator zza = new zzaqt();
    private final List zzb = new ArrayList();
    private final List zzc = new ArrayList(64);
    private int zzd = 0;

    public zzaqu(int i7) {
    }

    private final synchronized void zzc() {
        while (this.zzd > 4096) {
            byte[] bArr = (byte[]) this.zzb.remove(0);
            this.zzc.remove(bArr);
            this.zzd -= bArr.length;
        }
    }

    public final synchronized void zza(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if (length <= 4096) {
                this.zzb.add(bArr);
                List list = this.zzc;
                int iBinarySearch = Collections.binarySearch(list, bArr, zza);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                list.add(iBinarySearch, bArr);
                this.zzd += length;
                zzc();
            }
        }
    }

    public final synchronized byte[] zzb(int i7) {
        int i9 = 0;
        while (true) {
            List list = this.zzc;
            if (i9 >= list.size()) {
                return new byte[i7];
            }
            byte[] bArr = (byte[]) list.get(i9);
            int length = bArr.length;
            if (length >= i7) {
                this.zzd -= length;
                list.remove(i9);
                this.zzb.remove(bArr);
                return bArr;
            }
            i9++;
        }
    }
}
