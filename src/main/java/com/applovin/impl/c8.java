package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c8 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c8 f13762f = new c8();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c8 f13763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f13765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f13766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final List f13767e;

    public c8(String str, Map map, c8 c8Var) {
        this.f13763a = c8Var;
        this.f13764b = str;
        this.f13765c = Collections.unmodifiableMap(map);
        this.f13767e = new ArrayList();
    }

    public Map a() {
        return this.f13765c;
    }

    public List b() {
        return Collections.unmodifiableList(this.f13767e);
    }

    public String c() {
        return this.f13764b;
    }

    public String d() {
        return this.f13766d;
    }

    public String toString() {
        return "XmlNode{elementName='" + this.f13764b + "', text='" + this.f13766d + "', attributes=" + this.f13765c + '}';
    }

    public List a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        ArrayList arrayList = new ArrayList(this.f13767e.size());
        for (c8 c8Var : this.f13767e) {
            if (str.equalsIgnoreCase(c8Var.c())) {
                arrayList.add(c8Var);
            }
        }
        return arrayList;
    }

    public c8 b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        if (this.f13767e.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        while (!arrayList.isEmpty()) {
            c8 c8Var = (c8) arrayList.get(0);
            arrayList.remove(0);
            if (str.equalsIgnoreCase(c8Var.c())) {
                return c8Var;
            }
            arrayList.addAll(c8Var.b());
        }
        return null;
    }

    public c8 c(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        for (c8 c8Var : this.f13767e) {
            if (str.equalsIgnoreCase(c8Var.c())) {
                return c8Var;
            }
        }
        return null;
    }

    private c8() {
        this.f13763a = null;
        this.f13764b = "";
        this.f13765c = Collections.emptyMap();
        this.f13766d = "";
        this.f13767e = Collections.emptyList();
    }
}
