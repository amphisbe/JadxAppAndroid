package N0;

import A0.A;
import F0.Q;
import y0.Z;
import y0.g0;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f5920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f5922e;

    public l(Q[] qArr, b[] bVarArr, g0 g0Var, l lVar) {
        this.f5919b = qArr;
        this.f5920c = (b[]) bVarArr.clone();
        this.f5921d = g0Var;
        this.f5922e = lVar;
        this.f5918a = qArr.length;
    }

    public boolean a(l lVar, int i7) {
        return lVar != null && A.a(((Q[]) this.f5919b)[i7], ((Q[]) lVar.f5919b)[i7]) && A.a(((b[]) this.f5920c)[i7], ((b[]) lVar.f5920c)[i7]);
    }

    public boolean b(int i7) {
        return ((Q[]) this.f5919b)[i7] != null;
    }

    public l(int[] iArr, Z[] zArr, int[][][] iArr2, Z z3) {
        this.f5919b = iArr;
        this.f5920c = zArr;
        this.f5921d = iArr2;
        this.f5922e = z3;
        this.f5918a = iArr.length;
    }
}
