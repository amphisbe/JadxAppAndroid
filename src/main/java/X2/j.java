package X2;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f8301a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f8303c;

    public j(long j) {
        this.f8302b = j;
    }

    public final synchronized Object a(Object obj) {
        i iVar;
        iVar = (i) this.f8301a.get(obj);
        return iVar != null ? iVar.f8299a : null;
    }

    public int b(Object obj) {
        return 1;
    }

    public void c(Object obj, Object obj2) {
    }

    public final synchronized Object d(Object obj, Object obj2) {
        int iB = b(obj2);
        long j = iB;
        if (j >= this.f8302b) {
            c(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f8303c += j;
        }
        i iVar = (i) this.f8301a.put(obj, obj2 == null ? null : new i(obj2, iB));
        if (iVar != null) {
            this.f8303c -= (long) iVar.f8300b;
            if (!iVar.f8299a.equals(obj2)) {
                c(obj, iVar.f8299a);
            }
        }
        e(this.f8302b);
        return iVar != null ? iVar.f8299a : null;
    }

    public final synchronized void e(long j) {
        while (this.f8303c > j) {
            Iterator it = this.f8301a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            i iVar = (i) entry.getValue();
            this.f8303c -= (long) iVar.f8300b;
            Object key = entry.getKey();
            it.remove();
            c(key, iVar.f8299a);
        }
    }
}
