package com.applovin.impl.sdk.network;

import com.applovin.impl.i4;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.k;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f15849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f15850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JSONObject f15851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f15852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f15853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f15854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15855i;
    private final int j;
    private final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f15856l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f15857m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f15858n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f15859o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final i4.a f15860p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f15861q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f15862r;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.network.a$a, reason: collision with other inner class name */
    public static class C0033a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f15863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f15864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f15865c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Map f15867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        JSONObject f15868f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f15869g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f15871i;
        int j;
        boolean k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f15873m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f15874n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f15875o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f15876p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        i4.a f15877q;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f15870h = 1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f15872l = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Map f15866d = new HashMap();

        public C0033a(k kVar) {
            this.f15871i = ((Integer) kVar.a(l4.f14344L2)).intValue();
            this.j = ((Integer) kVar.a(l4.f14338K2)).intValue();
            this.f15873m = ((Boolean) kVar.a(l4.f14494h3)).booleanValue();
            this.f15874n = ((Boolean) kVar.a(l4.f14346L4)).booleanValue();
            this.f15877q = i4.a.a(((Integer) kVar.a(l4.f14353M4)).intValue());
            this.f15876p = ((Boolean) kVar.a(l4.f14518k5)).booleanValue();
        }

        public C0033a a(Map map) {
            this.f15867e = map;
            return this;
        }

        public C0033a b(String str) {
            this.f15864b = str;
            return this;
        }

        public C0033a c(String str) {
            this.f15863a = str;
            return this;
        }

        public C0033a d(boolean z3) {
            this.f15872l = z3;
            return this;
        }

        public C0033a e(boolean z3) {
            this.f15873m = z3;
            return this;
        }

        public C0033a f(boolean z3) {
            this.f15875o = z3;
            return this;
        }

        public C0033a a(JSONObject jSONObject) {
            this.f15868f = jSONObject;
            return this;
        }

        public C0033a b(Map map) {
            this.f15866d = map;
            return this;
        }

        public C0033a c(int i7) {
            this.f15871i = i7;
            return this;
        }

        public C0033a a(String str) {
            this.f15865c = str;
            return this;
        }

        public C0033a b(int i7) {
            this.j = i7;
            return this;
        }

        public C0033a c(boolean z3) {
            this.k = z3;
            return this;
        }

        public C0033a a(Object obj) {
            this.f15869g = obj;
            return this;
        }

        public C0033a b(boolean z3) {
            this.f15876p = z3;
            return this;
        }

        public C0033a a(int i7) {
            this.f15870h = i7;
            return this;
        }

        public C0033a a(boolean z3) {
            this.f15874n = z3;
            return this;
        }

        public C0033a a(i4.a aVar) {
            this.f15877q = aVar;
            return this;
        }

        public a a() {
            return new a(this);
        }
    }

    public a(C0033a c0033a) {
        this.f15847a = c0033a.f15864b;
        this.f15848b = c0033a.f15863a;
        this.f15849c = c0033a.f15866d;
        this.f15850d = c0033a.f15867e;
        this.f15851e = c0033a.f15868f;
        this.f15852f = c0033a.f15865c;
        this.f15853g = c0033a.f15869g;
        int i7 = c0033a.f15870h;
        this.f15854h = i7;
        this.f15855i = i7;
        this.j = c0033a.f15871i;
        this.k = c0033a.j;
        this.f15856l = c0033a.k;
        this.f15857m = c0033a.f15872l;
        this.f15858n = c0033a.f15873m;
        this.f15859o = c0033a.f15874n;
        this.f15860p = c0033a.f15877q;
        this.f15861q = c0033a.f15875o;
        this.f15862r = c0033a.f15876p;
    }

    public void a(String str) {
        this.f15847a = str;
    }

    public void b(String str) {
        this.f15848b = str;
    }

    public int c() {
        return this.f15854h - this.f15855i;
    }

    public Object d() {
        return this.f15853g;
    }

    public i4.a e() {
        return this.f15860p;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f15847a;
        if (str == null ? aVar.f15847a != null : !str.equals(aVar.f15847a)) {
            return false;
        }
        Map map = this.f15849c;
        if (map == null ? aVar.f15849c != null : !map.equals(aVar.f15849c)) {
            return false;
        }
        Map map2 = this.f15850d;
        if (map2 == null ? aVar.f15850d != null : !map2.equals(aVar.f15850d)) {
            return false;
        }
        String str2 = this.f15852f;
        if (str2 == null ? aVar.f15852f != null : !str2.equals(aVar.f15852f)) {
            return false;
        }
        String str3 = this.f15848b;
        if (str3 == null ? aVar.f15848b != null : !str3.equals(aVar.f15848b)) {
            return false;
        }
        JSONObject jSONObject = this.f15851e;
        if (jSONObject == null ? aVar.f15851e != null : !jSONObject.equals(aVar.f15851e)) {
            return false;
        }
        Object obj2 = this.f15853g;
        if (obj2 == null ? aVar.f15853g == null : obj2.equals(aVar.f15853g)) {
            return this.f15854h == aVar.f15854h && this.f15855i == aVar.f15855i && this.j == aVar.j && this.k == aVar.k && this.f15856l == aVar.f15856l && this.f15857m == aVar.f15857m && this.f15858n == aVar.f15858n && this.f15859o == aVar.f15859o && this.f15860p == aVar.f15860p && this.f15861q == aVar.f15861q && this.f15862r == aVar.f15862r;
        }
        return false;
    }

    public String f() {
        return this.f15847a;
    }

    public Map g() {
        return this.f15850d;
    }

    public String h() {
        return this.f15848b;
    }

    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.f15847a;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15852f;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f15848b;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Object obj = this.f15853g;
        int iB = ((((this.f15860p.b() + ((((((((((((((((((iHashCode4 + (obj != null ? obj.hashCode() : 0)) * 31) + this.f15854h) * 31) + this.f15855i) * 31) + this.j) * 31) + this.k) * 31) + (this.f15856l ? 1 : 0)) * 31) + (this.f15857m ? 1 : 0)) * 31) + (this.f15858n ? 1 : 0)) * 31) + (this.f15859o ? 1 : 0)) * 31)) * 31) + (this.f15861q ? 1 : 0)) * 31) + (this.f15862r ? 1 : 0);
        Map map = this.f15849c;
        if (map != null) {
            iB = (iB * 31) + map.hashCode();
        }
        Map map2 = this.f15850d;
        if (map2 != null) {
            iB = (iB * 31) + map2.hashCode();
        }
        JSONObject jSONObject = this.f15851e;
        if (jSONObject == null) {
            return iB;
        }
        char[] charArray = jSONObject.toString().toCharArray();
        Arrays.sort(charArray);
        return (iB * 31) + new String(charArray).hashCode();
    }

    public Map i() {
        return this.f15849c;
    }

    public int j() {
        return this.f15855i;
    }

    public int k() {
        return this.k;
    }

    public int l() {
        return this.j;
    }

    public boolean m() {
        return this.f15859o;
    }

    public boolean n() {
        return this.f15856l;
    }

    public boolean o() {
        return this.f15862r;
    }

    public boolean p() {
        return this.f15857m;
    }

    public boolean q() {
        return this.f15858n;
    }

    public boolean r() {
        return this.f15861q;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HttpRequest {endpoint=");
        sb2.append(this.f15847a);
        sb2.append(", backupEndpoint=");
        sb2.append(this.f15852f);
        sb2.append(", httpMethod=");
        sb2.append(this.f15848b);
        sb2.append(", httpHeaders=");
        sb2.append(this.f15850d);
        sb2.append(", body=");
        sb2.append(this.f15851e);
        sb2.append(", emptyResponse=");
        sb2.append(this.f15853g);
        sb2.append(", initialRetryAttempts=");
        sb2.append(this.f15854h);
        sb2.append(", retryAttemptsLeft=");
        sb2.append(this.f15855i);
        sb2.append(", timeoutMillis=");
        sb2.append(this.j);
        sb2.append(", retryDelayMillis=");
        sb2.append(this.k);
        sb2.append(", exponentialRetries=");
        sb2.append(this.f15856l);
        sb2.append(", retryOnAllErrors=");
        sb2.append(this.f15857m);
        sb2.append(", retryOnNoConnection=");
        sb2.append(this.f15858n);
        sb2.append(", encodingEnabled=");
        sb2.append(this.f15859o);
        sb2.append(", encodingType=");
        sb2.append(this.f15860p);
        sb2.append(", trackConnectionSpeed=");
        sb2.append(this.f15861q);
        sb2.append(", gzipBodyEncoding=");
        return Z1.a.o(sb2, this.f15862r, '}');
    }

    public String a() {
        return this.f15852f;
    }

    public JSONObject b() {
        return this.f15851e;
    }

    public void a(int i7) {
        this.f15855i = i7;
    }

    public static C0033a a(k kVar) {
        return new C0033a(kVar);
    }
}
