package com.applovin.impl.sdk;

import com.applovin.impl.g1;
import com.applovin.impl.q2;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f15637b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f15638c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f15639d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f15640e = new Object();

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f15641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f15642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f15643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f15644d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f15645e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f15646f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f15647g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f15648h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final ArrayDeque f15649i;

        public String b() {
            return this.f15644d;
        }

        public String c() {
            return this.f15643c;
        }

        public String d() {
            return this.f15645e;
        }

        public String e() {
            return this.f15646f;
        }

        public String f() {
            return this.f15647g;
        }

        public String g() {
            return this.f15642b;
        }

        public String h() {
            return this.f15646f;
        }

        public c i() {
            return (c) this.f15649i.getLast();
        }

        public String toString() {
            return "AdInfo{state='" + i() + "', adUnitId='" + this.f15641a + "', format='" + this.f15642b + "', adapterName='" + this.f15643c + "', adapterClass='" + this.f15644d + "', adapterVersion='" + this.f15645e + "', bCode='" + this.f15646f + "', creativeId='" + this.f15647g + "', updated=" + this.f15648h + '}';
        }

        private b(q2 q2Var, c cVar) {
            this.f15649i = new ArrayDeque();
            this.f15641a = q2Var.getAdUnitId();
            this.f15642b = q2Var.getFormat().getLabel();
            this.f15643c = q2Var.c();
            this.f15644d = q2Var.b();
            this.f15645e = q2Var.z();
            this.f15646f = q2Var.C();
            this.f15647g = q2Var.getCreativeId();
            a(cVar);
        }

        public String a() {
            return this.f15641a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(c cVar) {
            this.f15648h = System.currentTimeMillis();
            this.f15649i.add(cVar);
        }
    }

    public enum c {
        LOADING("loading"),
        LOAD("load"),
        SHOW("show"),
        HIDE("hide"),
        CLICK(CampaignEx.JSON_NATIVE_VIDEO_CLICK),
        DESTROY("destroy"),
        SHOW_ERROR("show_error");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f15658a;

        c(String str) {
            this.f15658a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f15658a;
        }
    }

    public interface d {
        void a(b bVar);
    }

    public g(k kVar) {
        this.f15636a = kVar;
        a();
    }

    public void a(q2 q2Var, c cVar) {
        synchronized (this.f15640e) {
            try {
                String strC = q2Var.C();
                b bVar = (b) this.f15639d.get(strC);
                if (bVar == null) {
                    if (cVar == c.DESTROY) {
                        return;
                    }
                    bVar = new b(q2Var, cVar);
                    this.f15639d.put(strC, bVar);
                } else if (bVar.i() == cVar) {
                    return;
                } else {
                    bVar.a(cVar);
                }
                if (cVar == c.DESTROY) {
                    this.f15639d.remove(strC);
                }
                a(bVar, cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a() {
        synchronized (this.f15638c) {
            try {
                for (c cVar : c.values()) {
                    this.f15637b.put(cVar, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(d dVar, Set set) {
        synchronized (this.f15638c) {
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    a((c) it.next()).add(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(d dVar) {
        synchronized (this.f15638c) {
            try {
                Iterator it = this.f15637b.keySet().iterator();
                while (it.hasNext()) {
                    a((c) it.next()).remove(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Set a(c cVar) {
        synchronized (this.f15638c) {
            try {
                Set set = (Set) this.f15637b.get(cVar);
                if (g1.a(set)) {
                    return set;
                }
                return new HashSet();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(b bVar, c cVar) {
        synchronized (this.f15638c) {
            try {
                Iterator it = a(cVar).iterator();
                while (it.hasNext()) {
                    ((d) it.next()).a(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
