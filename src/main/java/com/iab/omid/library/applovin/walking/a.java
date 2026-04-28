package com.iab.omid.library.applovin.walking;

import android.view.View;
import com.iab.omid.library.applovin.internal.e;
import com.iab.omid.library.applovin.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f20849a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0185a> f20850b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f20851c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f20852d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f20853e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f20854f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f20855g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet<String> f20856h = new HashSet<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<View, Boolean> f20857i = new WeakHashMap();
    private boolean j;

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.a$a, reason: collision with other inner class name */
    public static class C0185a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f20858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f20859b = new ArrayList<>();

        public C0185a(e eVar, String str) {
            this.f20858a = eVar;
            a(str);
        }

        public e a() {
            return this.f20858a;
        }

        public ArrayList<String> b() {
            return this.f20859b;
        }

        public void a(String str) {
            this.f20859b.add(str);
        }
    }

    public View a(String str) {
        return this.f20851c.get(str);
    }

    public C0185a b(View view) {
        C0185a c0185a = this.f20850b.get(view);
        if (c0185a != null) {
            this.f20850b.remove(view);
        }
        return c0185a;
    }

    public String c(View view) {
        if (this.f20849a.size() == 0) {
            return null;
        }
        String str = this.f20849a.get(view);
        if (str != null) {
            this.f20849a.remove(view);
        }
        return str;
    }

    public c d(View view) {
        return this.f20852d.contains(view) ? c.PARENT_VIEW : this.j ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.applovin.internal.c cVarC = com.iab.omid.library.applovin.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.applovin.adsession.a aVar : cVarC.a()) {
                View viewE = aVar.e();
                if (aVar.h()) {
                    String strC = aVar.c();
                    if (viewE != null) {
                        boolean zE = h.e(viewE);
                        if (zE) {
                            this.f20856h.add(strC);
                        }
                        String strA = a(viewE, zE);
                        if (strA == null) {
                            this.f20853e.add(strC);
                            this.f20849a.put(viewE, strC);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f20854f.add(strC);
                            this.f20851c.put(strC, viewE);
                            this.f20855g.put(strC, strA);
                        }
                    } else {
                        this.f20854f.add(strC);
                        this.f20855g.put(strC, "noAdView");
                    }
                }
            }
        }
    }

    private Boolean a(View view) {
        if (view.hasWindowFocus()) {
            this.f20857i.remove(view);
            return Boolean.FALSE;
        }
        if (this.f20857i.containsKey(view)) {
            return this.f20857i.get(view);
        }
        Map<View, Boolean> map = this.f20857i;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public String b(String str) {
        return this.f20855g.get(str);
    }

    public HashSet<String> c() {
        return this.f20853e;
    }

    public void d() {
        this.j = true;
    }

    public boolean e(View view) {
        if (!this.f20857i.containsKey(view)) {
            return true;
        }
        this.f20857i.put(view, Boolean.TRUE);
        return false;
    }

    private String a(View view, boolean z3) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (a(view).booleanValue() && !z3) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String strA = h.a(view);
            if (strA != null) {
                return strA;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f20852d.addAll(hashSet);
        return null;
    }

    public HashSet<String> b() {
        return this.f20854f;
    }

    public boolean c(String str) {
        return this.f20856h.contains(str);
    }

    public void a() {
        this.f20849a.clear();
        this.f20850b.clear();
        this.f20851c.clear();
        this.f20852d.clear();
        this.f20853e.clear();
        this.f20854f.clear();
        this.f20855g.clear();
        this.j = false;
        this.f20856h.clear();
    }

    private void a(com.iab.omid.library.applovin.adsession.a aVar) {
        Iterator<e> it = aVar.f().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.applovin.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0185a c0185a = this.f20850b.get(view);
        if (c0185a != null) {
            c0185a.a(aVar.c());
        } else {
            this.f20850b.put(view, new C0185a(eVar, aVar.c()));
        }
    }
}
