package S1;

import androidx.work.r;
import androidx.work.s;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends I4.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f7192g = r.e("WorkContinuationImpl");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f7193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f7194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f7195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f7196e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7197f;

    public e(l lVar, List list) {
        this.f7193b = lVar;
        this.f7194c = list;
        this.f7195d = new ArrayList(list.size());
        for (int i7 = 0; i7 < list.size(); i7++) {
            String string = ((s) list.get(i7)).f10430a.toString();
            this.f7195d.add(string);
            this.f7196e.add(string);
        }
    }

    public static boolean v(e eVar, HashSet hashSet) {
        hashSet.addAll(eVar.f7195d);
        HashSet hashSetW = w(eVar);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (hashSetW.contains((String) it.next())) {
                return true;
            }
        }
        hashSet.removeAll(eVar.f7195d);
        return false;
    }

    public static HashSet w(e eVar) {
        HashSet hashSet = new HashSet();
        eVar.getClass();
        return hashSet;
    }
}
