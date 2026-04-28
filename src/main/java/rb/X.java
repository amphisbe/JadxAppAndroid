package rb;

import ob.C4155k;
import sb.AbstractC4421b;

/* JADX INFO: loaded from: classes4.dex */
public final class X extends sb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f37048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4155k f37049b;

    @Override // sb.d
    public final boolean a(AbstractC4421b abstractC4421b) {
        V v10 = (V) abstractC4421b;
        if (this.f37048a >= 0) {
            return false;
        }
        long j = v10.f37043h;
        if (j < v10.f37044i) {
            v10.f37044i = j;
        }
        this.f37048a = j;
        return true;
    }

    @Override // sb.d
    public final N9.d[] b(AbstractC4421b abstractC4421b) {
        long j = this.f37048a;
        this.f37048a = -1L;
        this.f37049b = null;
        return ((V) abstractC4421b).s(j);
    }
}
