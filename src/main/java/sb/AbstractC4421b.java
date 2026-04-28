package sb;

import J9.A;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4421b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d[] f37297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37299c;

    public final d a() {
        d dVarB;
        synchronized (this) {
            try {
                d[] dVarArrC = this.f37297a;
                if (dVarArrC == null) {
                    dVarArrC = c();
                    this.f37297a = dVarArrC;
                } else if (this.f37298b >= dVarArrC.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArrC, dVarArrC.length * 2);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.f37297a = (d[]) objArrCopyOf;
                    dVarArrC = (d[]) objArrCopyOf;
                }
                int i7 = this.f37299c;
                do {
                    dVarB = dVarArrC[i7];
                    if (dVarB == null) {
                        dVarB = b();
                        dVarArrC[i7] = dVarB;
                    }
                    i7++;
                    if (i7 >= dVarArrC.length) {
                        i7 = 0;
                    }
                    Intrinsics.checkNotNull(dVarB, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!dVarB.a(this));
                this.f37299c = i7;
                this.f37298b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVarB;
    }

    public abstract d b();

    public abstract d[] c();

    public final void d(d dVar) {
        int i7;
        N9.d[] dVarArrB;
        synchronized (this) {
            try {
                int i9 = this.f37298b - 1;
                this.f37298b = i9;
                if (i9 == 0) {
                    this.f37299c = 0;
                }
                Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                dVarArrB = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (N9.d dVar2 : dVarArrB) {
            if (dVar2 != null) {
                dVar2.resumeWith(A.f4453a);
            }
        }
    }
}
