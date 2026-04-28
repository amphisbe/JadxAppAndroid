package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.AbstractC3034c;
import com.google.gson.internal.bind.C3033b;
import f7.C3471a;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Excluder f20675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC3030h f20677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f20678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f20679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f20680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f20683i;
    public boolean j;
    public j k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f20684l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public G f20685m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final F f20686n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayDeque f20687o;

    public p() {
        this.f20675a = Excluder.f20516c;
        this.f20676b = 1;
        this.f20677c = EnumC3030h.f20514a;
        this.f20678d = new HashMap();
        this.f20679e = new ArrayList();
        this.f20680f = new ArrayList();
        this.f20681g = false;
        j jVar = o.f20653u;
        this.f20682h = 2;
        this.f20683i = 2;
        this.j = true;
        this.k = o.f20653u;
        this.f20684l = true;
        this.f20685m = o.f20655w;
        this.f20686n = o.f20656x;
        this.f20687o = new ArrayDeque();
    }

    public final o a() {
        I iA;
        I iA2;
        ArrayList arrayList = this.f20679e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f20680f;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size + 3);
        arrayList3.addAll(arrayList);
        Collections.reverse(arrayList3);
        ArrayList arrayList4 = new ArrayList(arrayList2);
        Collections.reverse(arrayList4);
        arrayList3.addAll(arrayList4);
        boolean z3 = com.google.gson.internal.sql.e.f20638a;
        C3033b c3033b = AbstractC3034c.f20578b;
        int i7 = this.f20682h;
        int i9 = this.f20683i;
        if (i7 != 2 || i9 != 2) {
            I iA3 = c3033b.a(i7, i9);
            if (z3) {
                iA = com.google.gson.internal.sql.e.f20640c.a(i7, i9);
                iA2 = com.google.gson.internal.sql.e.f20639b.a(i7, i9);
            } else {
                iA = null;
                iA2 = null;
            }
            arrayList3.add(iA3);
            if (z3) {
                arrayList3.add(iA);
                arrayList3.add(iA2);
            }
        }
        return new o(this.f20675a, this.f20677c, new HashMap(this.f20678d), this.f20681g, this.j, this.k, this.f20684l, this.f20676b, this.f20682h, this.f20683i, new ArrayList(arrayList), new ArrayList(arrayList2), arrayList3, this.f20685m, this.f20686n, new ArrayList(this.f20687o));
    }

    public final void b(Class cls, wc.b bVar) {
        Objects.requireNonNull(cls);
        if (cls == Object.class || s.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException(Z1.a.i(cls, "Cannot override built-in adapter for "));
        }
        this.f20679e.add(com.google.gson.internal.bind.r.c(new C3471a(cls), bVar));
    }

    public p(o oVar) {
        this.f20675a = Excluder.f20516c;
        this.f20676b = 1;
        this.f20677c = EnumC3030h.f20514a;
        HashMap map = new HashMap();
        this.f20678d = map;
        ArrayList arrayList = new ArrayList();
        this.f20679e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f20680f = arrayList2;
        this.f20681g = false;
        j jVar = o.f20653u;
        this.f20682h = 2;
        this.f20683i = 2;
        this.j = true;
        this.k = o.f20653u;
        this.f20684l = true;
        this.f20685m = o.f20655w;
        this.f20686n = o.f20656x;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f20687o = arrayDeque;
        this.f20675a = oVar.f20662f;
        this.f20677c = oVar.f20663g;
        map.putAll(oVar.f20664h);
        this.f20681g = oVar.f20665i;
        this.j = oVar.j;
        this.k = oVar.k;
        this.f20676b = oVar.f20674t;
        this.f20682h = oVar.f20667m;
        this.f20683i = oVar.f20668n;
        arrayList.addAll(oVar.f20669o);
        arrayList2.addAll(oVar.f20670p);
        this.f20684l = oVar.f20666l;
        this.f20685m = oVar.f20671q;
        this.f20686n = oVar.f20672r;
        arrayDeque.addAll(oVar.f20673s);
    }
}
