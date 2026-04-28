package c3;

import B2.j;
import B2.k;
import H2.q;
import H2.r;
import H2.s;
import H2.t;
import H2.v;
import H2.w;
import Pb.C;
import S2.d;
import S2.e;
import com.bumptech.glide.load.data.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import m.AbstractC3879d;
import o5.h;

/* JADX INFO: renamed from: c3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1034b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f11994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f11995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f11996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f11997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f11998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f11999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f12000i;
    public Object j;

    public void a(String str, String str2) {
        HashMap map = (HashMap) this.f11997f;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put(str, str2);
    }

    public void b(Class cls, B2.b bVar) {
        P2.c cVar = (P2.c) this.f11993b;
        synchronized (cVar) {
            cVar.f6300a.add(new S2.a(cls, bVar));
        }
    }

    public void c(Class cls, k kVar) {
        C c5 = (C) this.f11995d;
        synchronized (c5) {
            c5.f6403a.add(new e(cls, kVar));
        }
    }

    public void d(Class cls, Class cls2, r rVar) {
        t tVar = (t) this.f11992a;
        synchronized (tVar) {
            w wVar = tVar.f3770a;
            synchronized (wVar) {
                try {
                    v vVar = new v(cls, cls2, rVar);
                    ArrayList arrayList = wVar.f3784a;
                    arrayList.add(arrayList.size(), vVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            ((HashMap) tVar.f3771b.f6940b).clear();
        }
    }

    public void e(String str, Class cls, Class cls2, j jVar) {
        qc.c cVar = (qc.c) this.f11994c;
        synchronized (cVar) {
            cVar.p(str).add(new d(cls, cls2, jVar));
        }
    }

    public h f() {
        String strM = ((String) this.f11992a) == null ? " transportName" : "";
        if (((o5.k) this.f11994c) == null) {
            strM = strM.concat(" encodedPayload");
        }
        if (((Long) this.f11995d) == null) {
            strM = AbstractC3879d.m(strM, " eventMillis");
        }
        if (((Long) this.f11996e) == null) {
            strM = AbstractC3879d.m(strM, " uptimeMillis");
        }
        if (((HashMap) this.f11997f) == null) {
            strM = AbstractC3879d.m(strM, " autoMetadata");
        }
        if (strM.isEmpty()) {
            return new h((String) this.f11992a, (Integer) this.f11993b, (o5.k) this.f11994c, ((Long) this.f11995d).longValue(), ((Long) this.f11996e).longValue(), (HashMap) this.f11997f, (Integer) this.f11998g, (String) this.f11999h, (byte[]) this.f12000i, (byte[]) this.j);
        }
        throw new IllegalStateException("Missing required properties:".concat(strM));
    }

    public ArrayList g() {
        ArrayList arrayList;
        S2.b bVar = (S2.b) this.f11998g;
        synchronized (bVar) {
            arrayList = bVar.f7242a;
        }
        if (arrayList.isEmpty()) {
            throw new com.bumptech.glide.h("Failed to find image header parser.");
        }
        return arrayList;
    }

    public List h(Object obj) {
        List listUnmodifiableList;
        t tVar = (t) this.f11992a;
        tVar.getClass();
        Class<?> cls = obj.getClass();
        synchronized (tVar) {
            s sVar = (s) ((HashMap) tVar.f3771b.f6940b).get(cls);
            listUnmodifiableList = sVar == null ? null : sVar.f3769a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(tVar.f3770a.b(cls));
                if (((s) ((HashMap) tVar.f3771b.f6940b).put(cls, new s(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new com.bumptech.glide.h("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }
        int size = listUnmodifiableList.size();
        List listEmptyList = Collections.emptyList();
        boolean z3 = true;
        for (int i7 = 0; i7 < size; i7++) {
            q qVar = (q) listUnmodifiableList.get(i7);
            if (qVar.a(obj)) {
                if (z3) {
                    listEmptyList = new ArrayList(size - i7);
                    z3 = false;
                }
                listEmptyList.add(qVar);
            }
        }
        if (!listEmptyList.isEmpty()) {
            return listEmptyList;
        }
        throw new com.bumptech.glide.h("Found ModelLoaders for model class: " + listUnmodifiableList + ", but none that handle this specific model instance: " + obj);
    }

    public void i(f fVar) {
        com.bumptech.glide.load.data.h hVar = (com.bumptech.glide.load.data.h) this.f11996e;
        synchronized (hVar) {
            ((HashMap) hVar.f16624b).put(fVar.b(), fVar);
        }
    }

    public void j(Class cls, Class cls2, P2.a aVar) {
        P2.c cVar = (P2.c) this.f11997f;
        synchronized (cVar) {
            cVar.f6300a.add(new P2.b(cls, cls2, aVar));
        }
    }
}
