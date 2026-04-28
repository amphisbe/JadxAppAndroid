package W7;

import C7.d;
import R0.G;
import V7.b;
import a5.AbstractC0702b;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import n3.C4015c;
import org.json.JSONException;
import org.json.JSONObject;
import qc.c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f8121g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Handler f8122h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Handler f8123i = null;
    public static final C7.a j = new C7.a(4);
    public static final C7.a k = new C7.a(5);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f8129f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8124a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f8125b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f8127d = new d(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f8126c = new c((byte) 0, 23);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4015c f8128e = new C4015c(new com.facebook.applinks.a(26), 27);

    public static void b() {
        if (f8123i == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f8123i = handler;
            handler.post(j);
            f8123i.postDelayed(k, 200L);
        }
    }

    public final void a(View view, G g10, JSONObject jSONObject, boolean z3) {
        String str;
        if (com.bumptech.glide.c.a(view) == null) {
            d dVar = this.f8127d;
            char c5 = ((HashSet) dVar.f987d).contains(view) ? (char) 1 : dVar.j ? (char) 2 : (char) 3;
            if (c5 == 3) {
                return;
            }
            JSONObject jSONObjectC = g10.c(view);
            b.c(jSONObject, jSONObjectC);
            HashMap map = (HashMap) dVar.f984a;
            if (map.size() == 0) {
                str = null;
            } else {
                String str2 = (String) map.get(view);
                if (str2 != null) {
                    map.remove(view);
                }
                str = str2;
            }
            boolean z7 = false;
            if (str != null) {
                try {
                    jSONObjectC.put("adSessionId", str);
                } catch (JSONException e2) {
                    AbstractC0702b.b("Error with setting ad session id", e2);
                }
                WeakHashMap weakHashMap = (WeakHashMap) dVar.f992i;
                if (weakHashMap.containsKey(view)) {
                    weakHashMap.put(view, Boolean.TRUE);
                } else {
                    z7 = true;
                }
                try {
                    jSONObjectC.put("hasWindowFocus", Boolean.valueOf(z7));
                } catch (JSONException e10) {
                    AbstractC0702b.b("Error with setting has window focus", e10);
                }
                boolean zContains = ((HashSet) dVar.f991h).contains(str);
                Boolean boolValueOf = Boolean.valueOf(zContains);
                if (zContains) {
                    try {
                        jSONObjectC.put("isPipActive", boolValueOf);
                    } catch (JSONException e11) {
                        AbstractC0702b.b("Error with setting is picture-in-picture active", e11);
                    }
                }
                dVar.j = true;
                return;
            }
            AbstractC4549a.o(((HashMap) dVar.f985b).get(view));
            boolean z10 = c5 == 1;
            g10.getClass();
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int i7 = 0;
                if (!z10) {
                    while (i7 < viewGroup.getChildCount()) {
                        a(viewGroup.getChildAt(i7), g10, jSONObjectC, z3);
                        i7++;
                    }
                    return;
                }
                HashMap map2 = new HashMap();
                while (i7 < viewGroup.getChildCount()) {
                    View childAt = viewGroup.getChildAt(i7);
                    ArrayList arrayList = (ArrayList) map2.get(Float.valueOf(childAt.getZ()));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map2.put(Float.valueOf(childAt.getZ()), arrayList);
                    }
                    arrayList.add(childAt);
                    i7++;
                }
                ArrayList arrayList2 = new ArrayList(map2.keySet());
                Collections.sort(arrayList2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((ArrayList) map2.get((Float) it.next())).iterator();
                    while (it2.hasNext()) {
                        a((View) it2.next(), g10, jSONObjectC, z3);
                    }
                }
            }
        }
    }
}
