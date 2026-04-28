package w1;

import Fa.b;
import K9.x;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import tc.f;

/* JADX INFO: renamed from: w1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC4549a {
    public static /* synthetic */ boolean a(int i7) {
        if (i7 == 1 || i7 == 2 || i7 == 3) {
            return false;
        }
        if (i7 == 4 || i7 == 5) {
            return true;
        }
        throw null;
    }

    public static float b(float f5, int i7) {
        return TypedValue.applyDimension(i7, f5, Resources.getSystem().getDisplayMetrics());
    }

    public static int c(long j, int i7, int i9) {
        return (Long.hashCode(j) + i7) * i9;
    }

    public static int d(List list, int i7, int i9) {
        return (list.hashCode() + i7) * i9;
    }

    public static String e(int i7, String str, String str2) {
        return str + i7 + str2;
    }

    public static String f(String str, int i7, String str2, int i9, String str3) {
        return str + i7 + str2 + i9 + str3;
    }

    public static String g(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String h(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String i(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String j(Locale locale, String str, String str2, Locale locale2, String str3) {
        Intrinsics.checkNotNullExpressionValue(locale, str);
        String lowerCase = str2.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase, str3);
        return lowerCase;
    }

    public static f k(String str, Object[] objArr, boolean z3, nc.a aVar, x xVar) {
        f fVarZ = P4.f.z(str, objArr);
        fVarZ.N(z3);
        fVarZ.P(aVar);
        fVarZ.Q(xVar);
        return fVarZ;
    }

    public static f l(String str, Object[] objArr, boolean z3, nc.a aVar, Map map) {
        f fVarZ = P4.f.z(str, objArr);
        fVarZ.N(z3);
        fVarZ.P(aVar);
        fVarZ.Q(map);
        return fVarZ;
    }

    public static void m(int i7, int i9, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(i7);
        sb2.append(str);
        sb2.append(i9);
        Log.w(str2, sb2.toString());
    }

    public static void n(int i7, int i9, String str, String str2, HashMap map) {
        map.put(str, Integer.valueOf(i7));
        map.put(str2, Integer.valueOf(i9));
    }

    public static /* synthetic */ void o(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void p(StringBuilder sb2, String str, long j, String str2) {
        sb2.append(str);
        sb2.append(j);
        sb2.append(str2);
    }

    public static void q(HashMap map, String str, Integer num, int i7, String str2) {
        map.put(str, num);
        map.put(str2, Integer.valueOf(i7));
    }

    public static boolean r(b bVar, int i7, String str) {
        Boolean boolC = bVar.c(i7);
        Intrinsics.checkNotNullExpressionValue(boolC, str);
        return boolC.booleanValue();
    }

    public static String s(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static /* synthetic */ String t(int i7) {
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? i7 != 5 ? "null" : "MEMORY_CACHE" : "RESOURCE_DISK_CACHE" : "DATA_DISK_CACHE" : "REMOTE" : "LOCAL";
    }

    public static /* synthetic */ String u(int i7) {
        switch (i7) {
            case 1:
                return "INITIALIZE";
            case 2:
                return "RESOURCE_CACHE";
            case 3:
                return "DATA_CACHE";
            case 4:
                return "SOURCE";
            case 5:
                return "ENCODE";
            case 6:
                return "FINISHED";
            default:
                return "null";
        }
    }
}
