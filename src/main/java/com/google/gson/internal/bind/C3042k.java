package com.google.gson.internal.bind;

import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.gson.internal.bind.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3042k extends com.google.gson.H {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.I f20600c = new ObjectTypeAdapter$1(com.google.gson.F.f20511a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.gson.o f20601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.gson.G f20602b;

    public C3042k(com.google.gson.o oVar, com.google.gson.G g10) {
        this.f20601a = oVar;
        this.f20602b = g10;
    }

    public static com.google.gson.I a(com.google.gson.G g10) {
        return g10 == com.google.gson.F.f20511a ? f20600c : new ObjectTypeAdapter$1(g10);
    }

    public final Serializable b(C3517a c3517a, EnumC3518b enumC3518b) {
        int iOrdinal = enumC3518b.ordinal();
        if (iOrdinal == 5) {
            return c3517a.X();
        }
        if (iOrdinal == 6) {
            return this.f20602b.readNumber(c3517a);
        }
        if (iOrdinal == 7) {
            return Boolean.valueOf(c3517a.G());
        }
        if (iOrdinal == 8) {
            c3517a.U();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + enumC3518b);
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        Object arrayList;
        Serializable arrayList2;
        EnumC3518b enumC3518bZ = c3517a.Z();
        int iOrdinal = enumC3518bZ.ordinal();
        if (iOrdinal == 0) {
            c3517a.d();
            arrayList = new ArrayList();
        } else if (iOrdinal != 2) {
            arrayList = null;
        } else {
            c3517a.h();
            arrayList = new c7.l(true);
        }
        if (arrayList == null) {
            return b(c3517a, enumC3518bZ);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c3517a.u()) {
                String strQ = arrayList instanceof Map ? c3517a.Q() : null;
                EnumC3518b enumC3518bZ2 = c3517a.Z();
                int iOrdinal2 = enumC3518bZ2.ordinal();
                if (iOrdinal2 == 0) {
                    c3517a.d();
                    arrayList2 = new ArrayList();
                } else if (iOrdinal2 != 2) {
                    arrayList2 = null;
                } else {
                    c3517a.h();
                    arrayList2 = new c7.l(true);
                }
                boolean z3 = arrayList2 != null;
                if (arrayList2 == null) {
                    arrayList2 = b(c3517a, enumC3518bZ2);
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(strQ, arrayList2);
                }
                if (z3) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    c3517a.m();
                } else {
                    c3517a.n();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        if (obj == null) {
            c3519c.q();
            return;
        }
        Class<?> cls = obj.getClass();
        com.google.gson.o oVar = this.f20601a;
        oVar.getClass();
        com.google.gson.H hD = oVar.d(new C3471a(cls));
        if (!(hD instanceof C3042k)) {
            hD.write(c3519c, obj);
        } else {
            c3519c.k();
            c3519c.n();
        }
    }
}
