package sb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import ob.r0;
import qb.EnumC4291a;
import rb.InterfaceC4368e;
import tb.AbstractC4469g;

/* JADX INFO: renamed from: sb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4422c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final N9.d[] f37300a = new N9.d[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G1.a f37301b = new G1.a("NULL", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G1.a f37302c = new G1.a("UNINITIALIZED", 1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G1.a f37303d = new G1.a("DONE", 1);

    public static /* synthetic */ InterfaceC4368e a(p pVar, r0 r0Var, int i7, EnumC4291a enumC4291a, int i9) {
        N9.i iVar = r0Var;
        if ((i9 & 1) != 0) {
            iVar = N9.j.f5971a;
        }
        if ((i9 & 2) != 0) {
            i7 = -3;
        }
        if ((i9 & 4) != 0) {
            enumC4291a = EnumC4291a.f36456a;
        }
        return pVar.j(iVar, i7, enumC4291a);
    }

    public static final Object b(N9.i iVar, Object obj, Object obj2, W9.p pVar, N9.d frame) {
        Object objM = AbstractC4469g.m(iVar, obj2);
        try {
            w wVar = new w(frame, iVar);
            Object objE = !(pVar instanceof P9.a) ? fc.a.E(pVar, obj, wVar) : ((W9.p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(pVar, 2)).invoke(obj, wVar);
            AbstractC4469g.h(iVar, objM);
            if (objE == O9.a.f6161a) {
                Intrinsics.checkNotNullParameter(frame, "frame");
            }
            return objE;
        } catch (Throwable th) {
            AbstractC4469g.h(iVar, objM);
            throw th;
        }
    }
}
