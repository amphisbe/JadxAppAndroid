package m;

import android.graphics.Color;
import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: m.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC3879d {
    public static /* synthetic */ int a(int i7) {
        int i9 = 1;
        if (i7 != 1) {
            i9 = 2;
            if (i7 != 2) {
                i9 = 3;
                if (i7 != 3) {
                    if (i7 == 4) {
                        return 4;
                    }
                    throw null;
                }
            }
        }
        return i9;
    }

    public static /* synthetic */ boolean b(int i7) {
        if (i7 == 1 || i7 == 2) {
            return false;
        }
        if (i7 == 3 || i7 == 4) {
            return true;
        }
        throw null;
    }

    public static /* synthetic */ boolean c(int i7) {
        if (i7 == 1 || i7 == 2) {
            return true;
        }
        if (i7 == 3 || i7 == 4) {
            return false;
        }
        throw null;
    }

    public static /* synthetic */ boolean d(int i7) {
        if (i7 == 1) {
            return true;
        }
        if (i7 == 2) {
            return false;
        }
        if (i7 == 3) {
            return true;
        }
        if (i7 == 4) {
            return false;
        }
        throw null;
    }

    public static float e(float f5, float f10, float f11, float f12) {
        return ((f5 - f10) * f11) + f12;
    }

    public static int f(int i7, int i9, String str) {
        return (str.hashCode() + i7) * i9;
    }

    public static int g(int i7, String str) {
        return String.valueOf(str).length() + i7;
    }

    public static Bundle h(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }

    public static BillingResult i(int i7, String str) {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(i7);
        builderNewBuilder.setDebugMessage(str);
        return builderNewBuilder.build();
    }

    public static Object j(int i7, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i7);
    }

    public static String k(int i7, String str) {
        return str + i7;
    }

    public static String l(int i7, String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(i7);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static String m(String str, String str2) {
        return str + str2;
    }

    public static String n(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String o(String str, StringBuilder sb2) {
        return str + ((Object) sb2);
    }

    public static String p(StringBuilder sb2, int i7, String str) {
        sb2.append(i7);
        sb2.append(str);
        return sb2.toString();
    }

    public static StringBuilder q(int i7, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i7);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder r(long j, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(j);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder s(String str, int i7, String str2, int i9, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i7);
        sb2.append(str2);
        sb2.append(i9);
        sb2.append(str3);
        return sb2;
    }

    public static void t(int i7, int i9, String str, int i10, HashMap map) {
        map.put(str, Integer.valueOf(Color.rgb(i7, i9, i10)));
    }

    public static void u(int i7, String str, String str2, String str3, StringBuilder sb2) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(i7);
        sb2.append(str3);
    }

    public static void v(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
    }

    public static void w(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }

    public static /* synthetic */ String x(int i7) {
        switch (i7) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }
}
