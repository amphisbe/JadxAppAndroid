package ob;

import tb.AbstractC4469g;
import vb.C4545e;

/* JADX INFO: loaded from: classes4.dex */
public abstract class r0 extends AbstractC4167w {
    public abstract r0 l();

    @Override // ob.AbstractC4167w
    public AbstractC4167w limitedParallelism(int i7, String str) {
        AbstractC4469g.c(i7);
        return str != null ? new tb.u(this, str) : this;
    }

    @Override // ob.AbstractC4167w
    public String toString() {
        r0 r0VarL;
        String str;
        C4545e c4545e = M.f35587a;
        r0 r0Var = tb.r.f37683a;
        if (this == r0Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                r0VarL = r0Var.l();
            } catch (UnsupportedOperationException unused) {
                r0VarL = null;
            }
            str = this == r0VarL ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        return getClass().getSimpleName() + '@' + AbstractC4133C.p(this);
    }
}
