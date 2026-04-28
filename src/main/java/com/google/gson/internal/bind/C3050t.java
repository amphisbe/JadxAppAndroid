package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: renamed from: com.google.gson.internal.bind.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3050t extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        ArrayList arrayList = new ArrayList();
        c3517a.d();
        while (c3517a.u()) {
            try {
                arrayList.add(Integer.valueOf(c3517a.K()));
            } catch (NumberFormatException e2) {
                throw new com.google.gson.y(e2);
            }
        }
        c3517a.m();
        int size = arrayList.size();
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
        for (int i7 = 0; i7 < size; i7++) {
            atomicIntegerArray.set(i7, ((Integer) arrayList.get(i7)).intValue());
        }
        return atomicIntegerArray;
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        c3519c.h();
        int length = ((AtomicIntegerArray) obj).length();
        for (int i7 = 0; i7 < length; i7++) {
            c3519c.I(r6.get(i7));
        }
        c3519c.m();
    }
}
