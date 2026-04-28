package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1941Vy {
    public static String[] A01 = {"0TBfSTrFZZIPTbjcv3YvZ5KQe5wh6M4Z", "Y", "skEIHJjGP8F0E9LHs3c03M6jOmkdnZrb", "lNiM6G1VkMzjPhI0VWbHd", "xoZoqEy9j11lJxTnOEXOmkmQN9dBXrj3", "0lNV7cA9G3CxYQK", "ZSiJ5Be21P36sCEypxWEkyax05PjjigP", "3dFveWP5h629GmfNhsyVO5v38YfKmNKK"};
    public static final ThreadLocal<C1941Vy> A02 = new ThreadLocal<>();
    public final C1924Vh A00 = new C1924Vh();

    public static C1924Vh A00() {
        return A02().A00;
    }

    public static C1924Vh A01(C1940Vx c1940Vx) {
        C1924Vh currentStackTraces = new C1924Vh(A00());
        currentStackTraces.add(c1940Vx);
        return currentStackTraces;
    }

    public static C1941Vy A02() {
        C1941Vy c1941Vy = A02.get();
        if (c1941Vy == null) {
            C1941Vy c1941Vy2 = new C1941Vy();
            A02.set(c1941Vy2);
            return c1941Vy2;
        }
        return c1941Vy;
    }

    public static void A03(AbstractRunnableC1936Vt abstractRunnableC1936Vt) {
        C1924Vh c1924VhA06 = abstractRunnableC1936Vt.A06();
        if (c1924VhA06 != null) {
            C1924Vh createRunnableAsyncStackTrace = A02().A00;
            createRunnableAsyncStackTrace.addAll(c1924VhA06);
        }
    }

    public static void A04(AbstractRunnableC1936Vt abstractRunnableC1936Vt) {
        C1924Vh c1924VhA06 = abstractRunnableC1936Vt.A06();
        if (c1924VhA06 != null) {
            C1924Vh c1924Vh = A02().A00;
            String[] strArr = A01;
            if (strArr[1].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A01[0] = "6tfOksRsBjIBNQljvPHCCYkD1Hr87lb7";
            c1924Vh.removeAll(c1924VhA06);
        }
    }
}
