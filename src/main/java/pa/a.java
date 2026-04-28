package Pa;

import K9.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import na.C4061Q;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements jb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f6390a = new a();

    @Override // jb.b
    public final Iterable k(Object obj) {
        int i7 = e.f6396a;
        Collection collectionE = ((C4061Q) obj).e();
        ArrayList arrayList = new ArrayList(q.k0(collectionE, 10));
        Iterator it = ((ArrayList) collectionE).iterator();
        while (it.hasNext()) {
            arrayList.add(((C4061Q) it.next()).a());
        }
        return arrayList;
    }
}
