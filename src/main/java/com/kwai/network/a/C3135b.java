package com.kwai.network.a;

import com.kwai.network.a.C3137d;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: com.kwai.network.a.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3135b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f21757a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f21758b;

    static {
        Charset.forName("ISO-8859-1");
        f21758b = new Object();
    }

    public static Object a(int i7) {
        switch (i7) {
            case 1:
                return Double.valueOf(0.0d);
            case 2:
                return Float.valueOf(0.0f);
            case 3:
            case 4:
            case 6:
            case 16:
            case 18:
                return 0L;
            case 5:
            case 7:
            case 13:
            case 14:
            case 15:
            case 17:
                return 0;
            case 8:
                return Boolean.FALSE;
            case 9:
                return "";
            case 10:
            case 11:
            default:
                throw new IllegalArgumentException(AbstractC4549a.e(i7, "Type: ", " is not a primitive type."));
            case 12:
                return C3140g.f22109d;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> a(C3134a c3134a, Map<K, V> map, C3137d.b bVar, int i7, int i9, V v10, int i10, int i11) throws C3136c {
        ((C3137d.a) bVar).getClass();
        Object map2 = map;
        if (map == null) {
            map2 = new HashMap();
        }
        int iB = c3134a.b(c3134a.g());
        Object objA = null;
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == i10) {
                objA = c3134a.c(i7);
            } else if (iJ == i11) {
                if (i9 == 11) {
                    c3134a.a((AbstractC3138e) v10);
                } else {
                    v10 = (V) c3134a.c(i9);
                }
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        c3134a.a(0);
        c3134a.f21705g = iB;
        c3134a.k();
        if (objA == null) {
            objA = a(i7);
        }
        if (v10 == 0) {
            v10 = a(i9);
        }
        ((Map) map2).put(objA, v10);
        return (Map<K, V>) map2;
    }
}
