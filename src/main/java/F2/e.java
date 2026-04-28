package F2;

import D2.B;
import D2.o;
import X2.j;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o f2910d;

    @Override // X2.j
    public final int b(Object obj) {
        B b8 = (B) obj;
        if (b8 == null) {
            return 1;
        }
        return b8.getSize();
    }

    @Override // X2.j
    public final void c(Object obj, Object obj2) {
        B b8 = (B) obj2;
        o oVar = this.f2910d;
        if (oVar == null || b8 == null) {
            return;
        }
        oVar.f1343e.q(b8, true);
    }
}
