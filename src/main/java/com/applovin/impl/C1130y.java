package com.applovin.impl;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1130y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f16277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f16278b;

    public C1130y(Map map, List list) {
        this.f16277a = map;
        this.f16278b = list;
    }

    public boolean a(Object obj) {
        return obj instanceof C1130y;
    }

    public List b() {
        return this.f16278b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1130y)) {
            return false;
        }
        C1130y c1130y = (C1130y) obj;
        if (!c1130y.a(this)) {
            return false;
        }
        Map mapA = a();
        Map mapA2 = c1130y.a();
        if (mapA != null ? !mapA.equals(mapA2) : mapA2 != null) {
            return false;
        }
        List listB = b();
        List listB2 = c1130y.b();
        return listB != null ? listB.equals(listB2) : listB2 == null;
    }

    public int hashCode() {
        Map mapA = a();
        int iHashCode = mapA == null ? 43 : mapA.hashCode();
        List listB = b();
        return ((iHashCode + 59) * 59) + (listB != null ? listB.hashCode() : 43);
    }

    public String toString() {
        return "AppAdsTxt(domainEntries=" + a() + ", invalidEntries=" + b() + ")";
    }

    public Map a() {
        return this.f16277a;
    }
}
