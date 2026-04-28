package C7;

import a.AbstractC0687a;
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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y7.e;
import z.C4733a;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f973g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Handler f974h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Handler f975i = null;
    public static final a j = new a(0);
    public static final a k = new a(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f981f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f976a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f977b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f979d = new d(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.viewpager.widget.b f978c = new androidx.viewpager.widget.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4015c f980e = new C4015c(new com.facebook.applinks.a(5), 5);

    public static void b() {
        if (f975i == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f975i = handler;
            handler.post(j);
            f975i.postDelayed(k, 200L);
        }
    }

    public final void a(View view, C4733a c4733a, JSONObject jSONObject, boolean z3) {
        Object obj;
        boolean z7;
        if (S3.b.a(view) == null) {
            d dVar = this.f979d;
            char c5 = ((HashSet) dVar.f987d).contains(view) ? (char) 1 : dVar.j ? (char) 2 : (char) 3;
            if (c5 == 3) {
                return;
            }
            JSONObject jSONObjectA = c4733a.a(view);
            B7.b.c(jSONObject, jSONObjectA);
            HashMap map = (HashMap) dVar.f984a;
            if (map.size() == 0) {
                obj = null;
            } else {
                obj = (String) map.get(view);
                if (obj != null) {
                    map.remove(view);
                }
            }
            boolean z10 = false;
            if (obj != null) {
                try {
                    jSONObjectA.put("adSessionId", obj);
                } catch (JSONException e2) {
                    AbstractC0687a.b("Error with setting ad session id", e2);
                }
                WeakHashMap weakHashMap = (WeakHashMap) dVar.f992i;
                if (weakHashMap.containsKey(view)) {
                    weakHashMap.put(view, Boolean.TRUE);
                } else {
                    z10 = true;
                }
                try {
                    jSONObjectA.put("hasWindowFocus", Boolean.valueOf(z10));
                } catch (JSONException e10) {
                    AbstractC0687a.b("Error with setting has window focus", e10);
                }
                boolean zContains = ((HashSet) dVar.f991h).contains(obj);
                Object objValueOf = Boolean.valueOf(zContains);
                if (zContains) {
                    try {
                        jSONObjectA.put("isPipActive", objValueOf);
                    } catch (JSONException e11) {
                        AbstractC0687a.b("Error with setting is picture-in-picture active", e11);
                    }
                }
                dVar.j = true;
                return;
            }
            HashMap map2 = (HashMap) dVar.f985b;
            c cVar = (c) map2.get(view);
            if (cVar != null) {
                map2.remove(view);
            }
            if (cVar != null) {
                e eVar = cVar.f982a;
                JSONArray jSONArray = new JSONArray();
                Iterator it = cVar.f983b.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                try {
                    jSONObjectA.put("isFriendlyObstructionFor", jSONArray);
                    jSONObjectA.put("friendlyObstructionClass", eVar.f39780b);
                    jSONObjectA.put("friendlyObstructionPurpose", eVar.f39781c);
                    jSONObjectA.put("friendlyObstructionReason", (Object) null);
                } catch (JSONException e12) {
                    AbstractC0687a.b("Error with setting friendly obstruction", e12);
                }
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z11 = z3 || z7;
            boolean z12 = c5 == 1;
            c4733a.getClass();
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int i7 = 0;
                if (!z12) {
                    while (i7 < viewGroup.getChildCount()) {
                        a(viewGroup.getChildAt(i7), c4733a, jSONObjectA, z11);
                        i7++;
                    }
                    return;
                }
                HashMap map3 = new HashMap();
                while (i7 < viewGroup.getChildCount()) {
                    View childAt = viewGroup.getChildAt(i7);
                    ArrayList arrayList = (ArrayList) map3.get(Float.valueOf(childAt.getZ()));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map3.put(Float.valueOf(childAt.getZ()), arrayList);
                    }
                    arrayList.add(childAt);
                    i7++;
                }
                ArrayList arrayList2 = new ArrayList(map3.keySet());
                Collections.sort(arrayList2);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Iterator it3 = ((ArrayList) map3.get((Float) it2.next())).iterator();
                    while (it3.hasNext()) {
                        a((View) it3.next(), c4733a, jSONObjectA, z11);
                    }
                }
            }
        }
    }
}
