package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class m2 implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f14696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v2 f14697d;

    public m2(String str, String str2, boolean z3, v2 v2Var) {
        this.f14694a = str;
        this.f14695b = str2;
        this.f14696c = z3;
        this.f14697d = v2Var;
    }

    public String a() {
        return this.f14695b;
    }

    public List b() {
        List listL = this.f14697d.l();
        return (listL == null || listL.isEmpty()) ? Collections.singletonList(this.f14694a) : listL;
    }

    public String c() {
        return this.f14694a;
    }

    public v2 d() {
        return this.f14697d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        m2 m2Var = (m2) obj;
        String str = this.f14694a;
        if (str == null ? m2Var.f14694a != null : !str.equals(m2Var.f14694a)) {
            return false;
        }
        String str2 = this.f14695b;
        if (str2 == null ? m2Var.f14695b == null : str2.equals(m2Var.f14695b)) {
            return this.f14696c == m2Var.f14696c;
        }
        return false;
    }

    public int hashCode() {
        String str = this.f14694a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f14695b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f14696c ? 1 : 0);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(m2 m2Var) {
        return this.f14695b.compareToIgnoreCase(m2Var.f14695b);
    }
}
