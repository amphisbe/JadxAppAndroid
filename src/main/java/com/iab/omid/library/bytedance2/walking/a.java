package com.iab.omid.library.bytedance2.walking;

import android.view.View;
import com.iab.omid.library.bytedance2.internal.e;
import com.iab.omid.library.bytedance2.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f20973a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0189a> f20974b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f20975c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f20976d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f20977e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f20978f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f20979g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f20980h = new WeakHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20981i;

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.a$a, reason: collision with other inner class name */
    public static class C0189a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f20982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f20983b = new ArrayList<>();

        public C0189a(e eVar, String str) {
            this.f20982a = eVar;
            a(str);
        }

        public e a() {
            return this.f20982a;
        }

        public ArrayList<String> b() {
            return this.f20983b;
        }

        public void a(String str) {
            this.f20983b.add(str);
        }
    }

    private Boolean b(View view) {
        if (view.hasWindowFocus()) {
            this.f20980h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f20980h.containsKey(view)) {
            return this.f20980h.get(view);
        }
        Map<View, Boolean> map = this.f20980h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public View a(String str) {
        return this.f20975c.get(str);
    }

    public C0189a c(View view) {
        C0189a c0189a = this.f20974b.get(view);
        if (c0189a != null) {
            this.f20974b.remove(view);
        }
        return c0189a;
    }

    public String d(View view) {
        if (this.f20973a.size() == 0) {
            return null;
        }
        String str = this.f20973a.get(view);
        if (str != null) {
            this.f20973a.remove(view);
        }
        return str;
    }

    public c e(View view) {
        return this.f20976d.contains(view) ? c.PARENT_VIEW : this.f20981i ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public boolean f(View view) {
        if (!this.f20980h.containsKey(view)) {
            return true;
        }
        this.f20980h.put(view, Boolean.TRUE);
        return false;
    }

    private String a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (b(view).booleanValue()) {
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
        this.f20976d.addAll(hashSet);
        return null;
    }

    public String b(String str) {
        return this.f20979g.get(str);
    }

    public HashSet<String> c() {
        return this.f20977e;
    }

    public void d() {
        this.f20981i = true;
    }

    public void e() {
        com.iab.omid.library.bytedance2.internal.c cVarC = com.iab.omid.library.bytedance2.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.bytedance2.adsession.a aVar : cVarC.a()) {
                View viewC = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (viewC != null) {
                        String strA = a(viewC);
                        if (strA == null) {
                            this.f20977e.add(adSessionId);
                            this.f20973a.put(viewC, adSessionId);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f20978f.add(adSessionId);
                            this.f20975c.put(adSessionId, viewC);
                            this.f20979g.put(adSessionId, strA);
                        }
                    } else {
                        this.f20978f.add(adSessionId);
                        this.f20979g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public void a() {
        this.f20973a.clear();
        this.f20974b.clear();
        this.f20975c.clear();
        this.f20976d.clear();
        this.f20977e.clear();
        this.f20978f.clear();
        this.f20979g.clear();
        this.f20981i = false;
    }

    public HashSet<String> b() {
        return this.f20978f;
    }

    private void a(com.iab.omid.library.bytedance2.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.bytedance2.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0189a c0189a = this.f20974b.get(view);
        if (c0189a != null) {
            c0189a.a(aVar.getAdSessionId());
        } else {
            this.f20974b.put(view, new C0189a(eVar, aVar.getAdSessionId()));
        }
    }
}
