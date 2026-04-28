package ob;

import tb.AbstractC4460A;
import vb.C4545e;

/* JADX INFO: loaded from: classes4.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f35572a;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String property;
        H h9;
        int i7 = AbstractC4460A.f37641a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            C4545e c4545e = M.f35587a;
            r0 r0Var = tb.r.f37683a;
            h9 = ((r0Var.l() instanceof tb.s) || !(r0Var instanceof H)) ? RunnableC4134D.f35569h : (H) r0Var;
        } else {
            h9 = RunnableC4134D.f35569h;
        }
        f35572a = h9;
    }
}
