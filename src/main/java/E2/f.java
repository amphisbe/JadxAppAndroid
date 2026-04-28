package E2;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qc.c f2099a = new qc.c((byte) 0, 7);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f2100b = new e(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f2101c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f2102d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2104f;

    public f(int i7) {
        this.f2103e = i7;
    }

    public final void a(Class cls, int i7) {
        NavigableMap navigableMapF = f(cls);
        Integer num = (Integer) navigableMapF.get(Integer.valueOf(i7));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapF.remove(Integer.valueOf(i7));
                return;
            } else {
                navigableMapF.put(Integer.valueOf(i7), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i7 + ", this: " + this);
    }

    public final void b(int i7) {
        while (this.f2104f > i7) {
            Object objV = this.f2099a.v();
            X2.g.b(objV);
            b bVarD = d(objV.getClass());
            this.f2104f -= bVarD.b() * bVarD.a(objV);
            a(objV.getClass(), bVarD.a(objV));
            if (Log.isLoggable(bVarD.c(), 2)) {
                Log.v(bVarD.c(), "evicted: " + bVarD.a(objV));
            }
        }
    }

    public final synchronized Object c(Class cls, int i7) {
        d dVar;
        int i9;
        try {
            Integer num = (Integer) f(cls).ceilingKey(Integer.valueOf(i7));
            if (num == null || ((i9 = this.f2104f) != 0 && this.f2103e / i9 < 2 && num.intValue() > i7 * 8)) {
                e eVar = this.f2100b;
                h hVarD0 = (h) ((ArrayDeque) eVar.f369a).poll();
                if (hVarD0 == null) {
                    hVarD0 = eVar.D0();
                }
                dVar = (d) hVarD0;
                dVar.f2096b = i7;
                dVar.f2097c = cls;
            } else {
                e eVar2 = this.f2100b;
                int iIntValue = num.intValue();
                h hVarD02 = (h) ((ArrayDeque) eVar2.f369a).poll();
                if (hVarD02 == null) {
                    hVarD02 = eVar2.D0();
                }
                dVar = (d) hVarD02;
                dVar.f2096b = iIntValue;
                dVar.f2097c = cls;
            }
        } catch (Throwable th) {
            throw th;
        }
        return e(dVar, cls);
    }

    public final b d(Class cls) {
        HashMap map = this.f2102d;
        b bVar = (b) map.get(cls);
        if (bVar == null) {
            if (cls.equals(int[].class)) {
                bVar = new b(1);
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
                }
                bVar = new b(0);
            }
            map.put(cls, bVar);
        }
        return bVar;
    }

    public final Object e(d dVar, Class cls) {
        Object obj;
        b bVarD = d(cls);
        Object objI = this.f2099a.i(dVar);
        if (objI != null) {
            this.f2104f -= bVarD.b() * bVarD.a(objI);
            a(cls, bVarD.a(objI));
        }
        if (objI != null) {
            return objI;
        }
        if (Log.isLoggable(bVarD.c(), 2)) {
            Log.v(bVarD.c(), "Allocated " + dVar.f2096b + " bytes");
        }
        int i7 = dVar.f2096b;
        switch (bVarD.f2090a) {
            case 0:
                obj = new byte[i7];
                break;
            default:
                obj = new int[i7];
                break;
        }
        return obj;
    }

    public final NavigableMap f(Class cls) {
        HashMap map = this.f2101c;
        NavigableMap navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    public final synchronized void g(Object obj) {
        Class<?> cls = obj.getClass();
        b bVarD = d(cls);
        int iA = bVarD.a(obj);
        int iB = bVarD.b() * iA;
        if (iB <= this.f2103e / 2) {
            e eVar = this.f2100b;
            h hVarD0 = (h) ((ArrayDeque) eVar.f369a).poll();
            if (hVarD0 == null) {
                hVarD0 = eVar.D0();
            }
            d dVar = (d) hVarD0;
            dVar.f2096b = iA;
            dVar.f2097c = cls;
            this.f2099a.t(dVar, obj);
            NavigableMap navigableMapF = f(cls);
            Integer num = (Integer) navigableMapF.get(Integer.valueOf(dVar.f2096b));
            Integer numValueOf = Integer.valueOf(dVar.f2096b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapF.put(numValueOf, Integer.valueOf(iIntValue));
            this.f2104f += iB;
            b(this.f2103e);
        }
    }
}
