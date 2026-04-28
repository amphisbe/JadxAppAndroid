package y5;

import android.util.SparseArray;
import java.util.HashMap;
import l5.c;
import m.AbstractC3879d;

/* JADX INFO: renamed from: y5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4675a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray f39414a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f39415b;

    static {
        HashMap map = new HashMap();
        f39415b = map;
        map.put(c.f34142a, 0);
        map.put(c.f34143b, 1);
        map.put(c.f34144c, 2);
        for (c cVar : map.keySet()) {
            f39414a.append(((Integer) f39415b.get(cVar)).intValue(), cVar);
        }
    }

    public static int a(c cVar) {
        Integer num = (Integer) f39415b.get(cVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + cVar);
    }

    public static c b(int i7) {
        c cVar = (c) f39414a.get(i7);
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalArgumentException(AbstractC3879d.k(i7, "Unknown Priority for value "));
    }
}
