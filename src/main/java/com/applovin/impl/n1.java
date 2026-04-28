package com.applovin.impl;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class n1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f15085c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15083a = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f15086d = System.currentTimeMillis();

    public n1(String str, Map map) {
        this.f15084b = str;
        this.f15085c = map;
    }

    public long a() {
        return this.f15086d;
    }

    public String b() {
        return this.f15083a;
    }

    public String c() {
        return this.f15084b;
    }

    public Map d() {
        return this.f15085c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        n1 n1Var = (n1) obj;
        if (this.f15086d == n1Var.f15086d && Objects.equals(this.f15084b, n1Var.f15084b) && Objects.equals(this.f15085c, n1Var.f15085c)) {
            return Objects.equals(this.f15083a, n1Var.f15083a);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f15084b;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map map = this.f15085c;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        long j = this.f15086d;
        int i7 = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.f15083a;
        return i7 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Event{name='" + this.f15084b + "', id='" + this.f15083a + "', creationTimestampMillis=" + this.f15086d + ", parameters=" + this.f15085c + '}';
    }
}
