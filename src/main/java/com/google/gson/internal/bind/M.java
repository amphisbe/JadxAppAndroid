package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class M extends com.google.gson.H {
    public static com.google.gson.s a(C3517a c3517a, EnumC3518b enumC3518b) {
        int iOrdinal = enumC3518b.ordinal();
        if (iOrdinal == 5) {
            return new com.google.gson.x(c3517a.X());
        }
        if (iOrdinal == 6) {
            return new com.google.gson.x(new c7.h(c3517a.X()));
        }
        if (iOrdinal == 7) {
            return new com.google.gson.x(Boolean.valueOf(c3517a.G()));
        }
        if (iOrdinal == 8) {
            c3517a.U();
            return com.google.gson.u.f20689a;
        }
        throw new IllegalStateException("Unexpected token: " + enumC3518b);
    }

    public static void b(com.google.gson.s sVar, C3519c c3519c) throws IOException {
        if (sVar == null || (sVar instanceof com.google.gson.u)) {
            c3519c.q();
            return;
        }
        if (sVar instanceof com.google.gson.x) {
            com.google.gson.x xVarH = sVar.h();
            Serializable serializable = xVarH.f20691a;
            if (serializable instanceof Number) {
                c3519c.P(xVarH.m());
                return;
            } else if (serializable instanceof Boolean) {
                c3519c.R(xVarH.l());
                return;
            } else {
                c3519c.Q(xVarH.j());
                return;
            }
        }
        boolean z3 = sVar instanceof com.google.gson.r;
        if (z3) {
            c3519c.h();
            if (!z3) {
                throw new IllegalStateException("Not a JSON Array: " + sVar);
            }
            Iterator it = ((com.google.gson.r) sVar).f20688a.iterator();
            while (it.hasNext()) {
                b((com.google.gson.s) it.next(), c3519c);
            }
            c3519c.m();
            return;
        }
        boolean z7 = sVar instanceof com.google.gson.v;
        if (!z7) {
            throw new IllegalArgumentException("Couldn't write " + sVar.getClass());
        }
        c3519c.k();
        if (!z7) {
            throw new IllegalStateException("Not a JSON Object: " + sVar);
        }
        Iterator it2 = ((c7.j) ((com.google.gson.v) sVar).f20690a.entrySet()).iterator();
        while (((c7.i) it2).hasNext()) {
            c7.k kVarB = ((c7.i) it2).b();
            c3519c.o((String) kVarB.getKey());
            b((com.google.gson.s) kVarB.getValue(), c3519c);
        }
        c3519c.n();
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        com.google.gson.s rVar;
        com.google.gson.s rVar2;
        if (c3517a instanceof C3037f) {
            C3037f c3037f = (C3037f) c3517a;
            EnumC3518b enumC3518bZ = c3037f.Z();
            if (enumC3518bZ != EnumC3518b.f32366e && enumC3518bZ != EnumC3518b.f32363b && enumC3518bZ != EnumC3518b.f32365d && enumC3518bZ != EnumC3518b.j) {
                com.google.gson.s sVar = (com.google.gson.s) c3037f.n0();
                c3037f.g0();
                return sVar;
            }
            throw new IllegalStateException("Unexpected " + enumC3518bZ + " when reading a JsonElement.");
        }
        EnumC3518b enumC3518bZ2 = c3517a.Z();
        int iOrdinal = enumC3518bZ2.ordinal();
        if (iOrdinal == 0) {
            c3517a.d();
            rVar = new com.google.gson.r();
        } else if (iOrdinal != 2) {
            rVar = null;
        } else {
            c3517a.h();
            rVar = new com.google.gson.v();
        }
        if (rVar == null) {
            return a(c3517a, enumC3518bZ2);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c3517a.u()) {
                String strQ = rVar instanceof com.google.gson.v ? c3517a.Q() : null;
                EnumC3518b enumC3518bZ3 = c3517a.Z();
                int iOrdinal2 = enumC3518bZ3.ordinal();
                if (iOrdinal2 == 0) {
                    c3517a.d();
                    rVar2 = new com.google.gson.r();
                } else if (iOrdinal2 != 2) {
                    rVar2 = null;
                } else {
                    c3517a.h();
                    rVar2 = new com.google.gson.v();
                }
                boolean z3 = rVar2 != null;
                if (rVar2 == null) {
                    rVar2 = a(c3517a, enumC3518bZ3);
                }
                if (rVar instanceof com.google.gson.r) {
                    ((com.google.gson.r) rVar).f20688a.add(rVar2);
                } else {
                    com.google.gson.v vVar = (com.google.gson.v) rVar;
                    vVar.getClass();
                    vVar.f20690a.put(strQ, rVar2);
                }
                if (z3) {
                    arrayDeque.addLast(rVar);
                    rVar = rVar2;
                }
            } else {
                if (rVar instanceof com.google.gson.r) {
                    c3517a.m();
                } else {
                    c3517a.n();
                }
                if (arrayDeque.isEmpty()) {
                    return rVar;
                }
                rVar = (com.google.gson.s) arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.H
    public final /* bridge */ /* synthetic */ void write(C3519c c3519c, Object obj) throws IOException {
        b((com.google.gson.s) obj, c3519c);
    }
}
