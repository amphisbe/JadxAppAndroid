package rb;

import java.util.concurrent.atomic.AtomicReference;
import sb.AbstractC4421b;
import sb.AbstractC4422c;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends sb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f37076a = new AtomicReference(null);

    @Override // sb.d
    public final boolean a(AbstractC4421b abstractC4421b) {
        AtomicReference atomicReference = this.f37076a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(W.f37046b);
        return true;
    }

    @Override // sb.d
    public final N9.d[] b(AbstractC4421b abstractC4421b) {
        this.f37076a.set(null);
        return AbstractC4422c.f37300a;
    }
}
