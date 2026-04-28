package com.applovin.impl;

import android.content.Context;

/* JADX INFO: renamed from: com.applovin.impl.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1106l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f14243a = new a("Age Restricted User", n4.f15113p);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f14244b = new a("Has User Consent", n4.f15112o);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f14245c = new a("\"Do Not Sell\"", n4.f15114q);

    /* JADX INFO: renamed from: com.applovin.impl.l0$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n4 f14247b;

        public a(String str, n4 n4Var) {
            this.f14246a = str;
            this.f14247b = n4Var;
        }

        public Boolean b(Context context) {
            if (context != null) {
                return (Boolean) o4.a(this.f14247b, (Object) null, context);
            }
            com.applovin.impl.sdk.o.h("AppLovinSdk", "Failed to get value for key: " + this.f14247b);
            return null;
        }

        public String a() {
            return this.f14246a;
        }

        public String a(Context context) {
            Boolean boolB = b(context);
            return boolB != null ? boolB.toString() : "No value set";
        }
    }

    public static a a() {
        return f14245c;
    }

    public static a b() {
        return f14244b;
    }

    public static a c() {
        return f14243a;
    }

    public static boolean a(boolean z3, Context context) {
        return a(n4.f15114q, Boolean.valueOf(z3), context);
    }

    public static boolean b(boolean z3, Context context) {
        return a(n4.f15112o, Boolean.valueOf(z3), context);
    }

    public static String a(Context context) {
        return a(f14244b, context) + a(f14245c, context);
    }

    private static boolean a(n4 n4Var, Boolean bool, Context context) {
        if (context == null) {
            com.applovin.impl.sdk.o.h("AppLovinSdk", "Failed to update compliance value for key: " + n4Var);
            return false;
        }
        try {
            Boolean bool2 = (Boolean) o4.a(n4Var, (Object) null, context);
            o4.b(n4Var, bool, context);
            return bool2 == null || bool2 != bool;
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("ComplianceManager", "Unable to update compliance", th);
            com.applovin.impl.sdk.k kVar = com.applovin.impl.sdk.k.f15684C0;
            if (kVar != null) {
                kVar.E().a("ComplianceManager", "updateCompliance", th);
            }
            return false;
        }
    }

    private static String a(a aVar, Context context) {
        return "\n" + aVar.f14246a + " - " + aVar.a(context);
    }
}
