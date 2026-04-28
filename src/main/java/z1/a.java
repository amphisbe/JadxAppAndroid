package Z1;

import J9.j;
import K9.F;
import android.util.Log;
import androidx.datastore.preferences.protobuf.C0732i;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import r3.d;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static int A(int i7, int i9, int i10, int i11) {
        return ((i7 * i9) / i10) + i11;
    }

    public static /* synthetic */ String B(int i7) {
        switch (i7) {
            case 1:
                return "NOT_REQUIRED";
            case 2:
                return "CONNECTED";
            case 3:
                return "UNMETERED";
            case 4:
                return "NOT_ROAMING";
            case 5:
                return "METERED";
            case 6:
                return "TEMPORARILY_UNMETERED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String C(int i7) {
        switch (i7) {
            case 1:
                return "ENQUEUED";
            case 2:
                return "RUNNING";
            case 3:
                return "SUCCEEDED";
            case 4:
                return "FAILED";
            case 5:
                return "BLOCKED";
            case 6:
                return "CANCELLED";
            default:
                return "null";
        }
    }

    public static final boolean a(int i7) {
        return i7 == 3 || i7 == 4 || i7 == 6;
    }

    public static int b(int i7, int i9, int i10, int i11) {
        return C0732i.M(i7) + i9 + i10 + i11;
    }

    public static Integer c(Number number, Object obj, String str, int i7) {
        number.intValue();
        Intrinsics.checkNotNullParameter(obj, str);
        return Integer.valueOf(i7);
    }

    public static Object d(int i7, List list) {
        return list.get(list.size() - i7);
    }

    public static String e(int i7, int i9, String str, String str2) {
        return str + i7 + str2 + i9;
    }

    public static String f(long j, String str) {
        return str + j;
    }

    public static String g(long j, String str, StringBuilder sb2) {
        sb2.append(j);
        sb2.append(str);
        return sb2.toString();
    }

    public static String h(RecyclerView recyclerView, StringBuilder sb2) {
        sb2.append(recyclerView.exceptionLabel());
        return sb2.toString();
    }

    public static String i(Class cls, String str) {
        return str + cls;
    }

    public static String j(Number number, String str) {
        return number.getClass().getName().concat(str);
    }

    public static String k(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String l(String str, String str2) {
        return str + str2;
    }

    public static String m(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static String n(StringBuilder sb2, Throwable th) {
        sb2.append(th.getMessage());
        return sb2.toString();
    }

    public static String o(StringBuilder sb2, boolean z3, char c5) {
        sb2.append(z3);
        sb2.append(c5);
        return sb2.toString();
    }

    public static StringBuilder p(int i7, String str, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i7);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2;
    }

    public static StringBuilder q(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    public static HashMap r(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put(str, str2);
        map.put(str3, str4);
        return map;
    }

    public static Map s() {
        return Collections.synchronizedMap(new HashMap());
    }

    public static Map t(String str, String str2) {
        return F.B(new j(str, str2));
    }

    public static JSONArray u(String str, JSONObject jSONObject) {
        return JsonUtils.getJSONArray(jSONObject, str, new JSONArray());
    }

    public static void v(int i7, int i9, String str, String str2, HashMap map) {
        map.put(str, Integer.valueOf(i7));
        map.put(str2, Integer.valueOf(i9));
    }

    public static void w(int i7, String str, String str2) {
        Log.w(str2, str + i7);
    }

    public static void x(Class cls, StringBuilder sb2, String str) {
        sb2.append(cls.getName());
        sb2.append(str);
    }

    public static void y(String str, String str2, o oVar, String str3) {
        oVar.a(str3, str + str2);
    }

    public static boolean z(d dVar, String str, RecyclerView recyclerView, String str2, Class cls) {
        Intrinsics.checkNotNullParameter(dVar, str);
        Intrinsics.checkNotNullParameter(recyclerView, str2);
        return Modifier.isInterface(cls.getModifiers());
    }
}
