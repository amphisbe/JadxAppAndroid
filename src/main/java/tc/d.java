package tc;

import Pb.V;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends a {
    @Override // tc.a
    public final a a(Object obj, String str) {
        qc.b bVar = new qc.b(str, obj);
        if (this.f37697e == null) {
            this.f37697e = new ArrayList();
        }
        this.f37697e.add(bVar);
        return this;
    }

    @Override // tc.a
    public final V d() {
        return null;
    }

    public final String toString() {
        String str = this.f37693a;
        return str.startsWith("http") ? wc.a.a(this.f37693a, this.f37697e).f6421i : str;
    }
}
