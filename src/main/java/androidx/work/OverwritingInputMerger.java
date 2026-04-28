package androidx.work;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends l {
    @Override // androidx.work.l
    public final i a(ArrayList arrayList) throws Throwable {
        h hVar = new h();
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            map.putAll(Collections.unmodifiableMap(((i) it.next()).f10386a));
        }
        hVar.a(map);
        i iVar = new i(hVar.f10383a);
        i.c(iVar);
        return iVar;
    }
}
