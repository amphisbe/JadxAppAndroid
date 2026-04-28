package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfyw {
    public static Object zza(Iterable iterable, Object obj) {
        zzgaw it = ((zzgam) iterable).iterator();
        return it.hasNext() ? it.next() : obj;
    }

    public static boolean zzb(Iterable iterable, zzfvq zzfvqVar) {
        if ((iterable instanceof RandomAccess) && (iterable instanceof List)) {
            zzfvqVar.getClass();
            return zzd((List) iterable, zzfvqVar);
        }
        Iterator it = iterable.iterator();
        zzfvqVar.getClass();
        boolean z3 = false;
        while (it.hasNext()) {
            if (zzfvqVar.zza(it.next())) {
                it.remove();
                z3 = true;
            }
        }
        return z3;
    }

    private static void zzc(List list, zzfvq zzfvqVar, int i7, int i9) {
        int size = list.size();
        while (true) {
            size--;
            if (size <= i9) {
                break;
            } else if (zzfvqVar.zza(list.get(size))) {
                list.remove(size);
            }
        }
        while (true) {
            i9--;
            if (i9 < i7) {
                return;
            } else {
                list.remove(i9);
            }
        }
    }

    private static boolean zzd(List list, zzfvq zzfvqVar) {
        int i7 = 0;
        int i9 = 0;
        while (i7 < list.size()) {
            Object obj = list.get(i7);
            if (!zzfvqVar.zza(obj)) {
                if (i7 > i9) {
                    try {
                        list.set(i9, obj);
                    } catch (IllegalArgumentException unused) {
                        zzc(list, zzfvqVar, i9, i7);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        zzc(list, zzfvqVar, i9, i7);
                        return true;
                    }
                }
                i9++;
            }
            i7++;
        }
        list.subList(i9, list.size()).clear();
        return i7 != i9;
    }
}
