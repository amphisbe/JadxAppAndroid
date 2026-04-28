package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class z6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f16434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16436c = a(n4.j);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f16437d = a(n4.k);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f16438e = (String) o4.a(n4.f15109l, (Object) null, com.applovin.impl.sdk.k.o());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f16439f = (String) o4.a(n4.f15110m, (Object) null, com.applovin.impl.sdk.k.o());

    public z6(com.applovin.impl.sdk.k kVar) {
        this.f16434a = kVar;
        a(f());
    }

    private String f() {
        if (!((Boolean) this.f16434a.a(l4.A3)).booleanValue()) {
            this.f16434a.c(n4.f15108i);
        }
        String str = (String) this.f16434a.a(n4.f15108i);
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        this.f16434a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f16434a.O().a("AppLovinSdk", "Using identifier (" + str + ") from previous session");
        }
        return str;
    }

    public String a() {
        return this.f16437d;
    }

    public String b() {
        return this.f16438e;
    }

    public String c() {
        return this.f16436c;
    }

    public String d() {
        return this.f16439f;
    }

    public String e() {
        return this.f16435b;
    }

    private String a(n4 n4Var) {
        String str = (String) o4.a(n4Var, (Object) null, com.applovin.impl.sdk.k.o());
        if (StringUtils.isValidString(str)) {
            return str;
        }
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        o4.b(n4Var, lowerCase, com.applovin.impl.sdk.k.o());
        return lowerCase;
    }

    public void b(String str) {
        this.f16438e = str;
        o4.b(n4.f15109l, str, com.applovin.impl.sdk.k.o());
    }

    public void c(String str) {
        this.f16439f = str;
        o4.b(n4.f15110m, str, com.applovin.impl.sdk.k.o());
    }

    public void a(String str) {
        if (((Boolean) this.f16434a.a(l4.A3)).booleanValue()) {
            this.f16434a.b(n4.f15108i, str);
        }
        this.f16435b = str;
        this.f16434a.u().b(str, a());
    }

    public static String a(com.applovin.impl.sdk.k kVar) {
        n4 n4Var = n4.f15111n;
        String str = (String) kVar.a(n4Var);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strValueOf = String.valueOf(((int) (Math.random() * 100.0d)) + 1);
        kVar.b(n4Var, strValueOf);
        return strValueOf;
    }
}
