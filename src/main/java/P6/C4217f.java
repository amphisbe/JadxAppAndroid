package p6;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import k6.AbstractC3777b;

/* JADX INFO: renamed from: p6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4217f implements InterfaceC4214c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C4216e f36052h = new C4216e(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f36053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f36054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f36055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f36056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4222k f36057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f36058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Z5.e f36059g;

    public C4217f(ArrayList arrayList, ArrayList arrayList2, Z5.e eVar) {
        q6.k kVar = q6.k.f36383a;
        this.f36053a = new HashMap();
        this.f36054b = new HashMap();
        this.f36055c = new HashMap();
        this.f36056d = new HashSet();
        this.f36058f = new AtomicReference();
        C4222k c4222k = new C4222k();
        this.f36057e = c4222k;
        this.f36059g = eVar;
        ArrayList<C4213b> arrayList3 = new ArrayList();
        arrayList3.add(C4213b.c(c4222k, C4222k.class, M6.b.class, M6.a.class));
        arrayList3.add(C4213b.c(this, C4217f.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C4213b c4213b = (C4213b) it.next();
            if (c4213b != null) {
                arrayList3.add(c4213b);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((O6.b) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.f36059g.A(componentRegistrar));
                        it3.remove();
                    }
                } catch (l e2) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e2);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                Object[] array = ((C4213b) it4.next()).f36045b.toArray();
                int length = array.length;
                int i7 = 0;
                while (true) {
                    if (i7 < length) {
                        Object obj = array[i7];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f36056d.contains(obj.toString())) {
                                it4.remove();
                                break;
                            }
                            this.f36056d.add(obj.toString());
                        }
                        i7++;
                    }
                }
            }
            if (this.f36053a.isEmpty()) {
                fc.a.l(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f36053a.keySet());
                arrayList6.addAll(arrayList3);
                fc.a.l(arrayList6);
            }
            for (C4213b c4213b2 : arrayList3) {
                this.f36053a.put(c4213b2, new m(new N6.b(2, this, c4213b2)));
            }
            arrayList5.addAll(j(arrayList3));
            arrayList5.addAll(k());
            i();
        }
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        Boolean bool = (Boolean) this.f36058f.get();
        if (bool != null) {
            h(this.f36053a, bool.booleanValue());
        }
    }

    @Override // p6.InterfaceC4214c
    public final synchronized O6.b b(q qVar) {
        AbstractC3777b.f(qVar, "Null interface requested.");
        return (O6.b) this.f36054b.get(qVar);
    }

    @Override // p6.InterfaceC4214c
    public final o c(q qVar) {
        O6.b bVarB = b(qVar);
        return bVarB == null ? new o(o.f36075c, o.f36076d) : bVarB instanceof o ? (o) bVarB : new o(null, bVarB);
    }

    @Override // p6.InterfaceC4214c
    public final synchronized O6.b e(q qVar) {
        n nVar = (n) this.f36055c.get(qVar);
        if (nVar != null) {
            return nVar;
        }
        return f36052h;
    }

    public final void h(HashMap map, boolean z3) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            C4213b c4213b = (C4213b) entry.getKey();
            O6.b bVar = (O6.b) entry.getValue();
            int i7 = c4213b.f36047d;
            if (i7 == 1 || (i7 == 2 && z3)) {
                bVar.get();
            }
        }
        C4222k c4222k = this.f36057e;
        synchronized (c4222k) {
            arrayDeque = c4222k.f36069b;
            if (arrayDeque != null) {
                c4222k.f36069b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw com.mbridge.msdk.video.bt.component.e.e(it);
            }
        }
    }

    public final void i() {
        for (C4213b c4213b : this.f36053a.keySet()) {
            for (C4220i c4220i : c4213b.f36046c) {
                boolean z3 = c4220i.f36066b == 2;
                q qVar = c4220i.f36065a;
                if (z3) {
                    HashMap map = this.f36055c;
                    if (!map.containsKey(qVar)) {
                        Set setEmptySet = Collections.emptySet();
                        n nVar = new n();
                        nVar.f36074b = null;
                        nVar.f36073a = Collections.newSetFromMap(new ConcurrentHashMap());
                        nVar.f36073a.addAll(setEmptySet);
                        map.put(qVar, nVar);
                    }
                }
                HashMap map2 = this.f36054b;
                if (map2.containsKey(qVar)) {
                    continue;
                } else {
                    int i7 = c4220i.f36066b;
                    if (i7 == 1) {
                        throw new C4221j("Unsatisfied dependency for component " + c4213b + ": " + qVar);
                    }
                    if (i7 != 2) {
                        map2.put(qVar, new o(o.f36075c, o.f36076d));
                    }
                }
            }
        }
    }

    public final ArrayList j(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C4213b c4213b = (C4213b) it.next();
            if (c4213b.f36048e == 0) {
                O6.b bVar = (O6.b) this.f36053a.get(c4213b);
                for (q qVar : c4213b.f36045b) {
                    HashMap map = this.f36054b;
                    if (map.containsKey(qVar)) {
                        arrayList2.add(new com.vungle.ads.internal.b(13, (o) ((O6.b) map.get(qVar)), bVar));
                    } else {
                        map.put(qVar, bVar);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList k() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f36053a.entrySet()) {
            C4213b c4213b = (C4213b) entry.getKey();
            if (c4213b.f36048e != 0) {
                O6.b bVar = (O6.b) entry.getValue();
                for (q qVar : c4213b.f36045b) {
                    if (!map.containsKey(qVar)) {
                        map.put(qVar, new HashSet());
                    }
                    ((Set) map.get(qVar)).add(bVar);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            Object key = entry2.getKey();
            HashMap map2 = this.f36055c;
            if (map2.containsKey(key)) {
                n nVar = (n) map2.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new com.vungle.ads.internal.b(14, nVar, (O6.b) it.next()));
                }
            } else {
                q qVar2 = (q) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                n nVar2 = new n();
                nVar2.f36074b = null;
                nVar2.f36073a = Collections.newSetFromMap(new ConcurrentHashMap());
                nVar2.f36073a.addAll(set);
                map2.put(qVar2, nVar2);
            }
        }
        return arrayList;
    }
}
