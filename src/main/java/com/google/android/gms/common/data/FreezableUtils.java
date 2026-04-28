package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import db.C3326a;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class FreezableUtils {
    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@NonNull ArrayList<E> arrayList) {
        C3326a c3326a = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            c3326a.add(arrayList.get(i7).freeze());
        }
        return c3326a;
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(@NonNull Iterable<E> iterable) {
        C3326a c3326a = (ArrayList<T>) new ArrayList();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            c3326a.add(it.next().freeze());
        }
        return c3326a;
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@NonNull E[] eArr) {
        C3326a c3326a = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e2 : eArr) {
            c3326a.add(e2.freeze());
        }
        return c3326a;
    }
}
