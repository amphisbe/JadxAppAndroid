package M7;

import A4.i;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.appevents.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import n3.C4015c;
import org.json.JSONException;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f5759g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Handler f5760h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Handler f5761i = null;
    public static final C7.a j = new C7.a(2);
    public static final C7.a k = new C7.a(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5767f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5762a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5763b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f5765d = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4015c f5764c = new C4015c(17);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4015c f5766e = new C4015c(new com.facebook.applinks.a(22), 20);

    public static void b() {
        if (f5761i == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f5761i = handler;
            handler.post(j);
            f5761i.postDelayed(k, 200L);
        }
    }

    public final void a(View view, i iVar, JSONObject jSONObject, boolean z3) {
        String str;
        if (fc.a.a(view) == null) {
            b bVar = this.f5765d;
            char c5 = bVar.f5771d.contains(view) ? (char) 1 : bVar.f5776i ? (char) 2 : (char) 3;
            if (c5 == 3) {
                return;
            }
            JSONObject jSONObjectF = iVar.f(view);
            L7.b.c(jSONObject, jSONObjectF);
            HashMap map = bVar.f5768a;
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
                    jSONObjectF.put("adSessionId", str);
                } catch (JSONException e2) {
                    g.a("Error with setting ad session id", e2);
                }
                WeakHashMap weakHashMap = bVar.f5775h;
                if (weakHashMap.containsKey(view)) {
                    weakHashMap.put(view, Boolean.TRUE);
                } else {
                    z7 = true;
                }
                try {
                    jSONObjectF.put("hasWindowFocus", Boolean.valueOf(z7));
                } catch (JSONException e10) {
                    g.a("Error with setting has window focus", e10);
                }
                bVar.f5776i = true;
                return;
            }
            AbstractC4549a.o(bVar.f5769b.get(view));
            boolean z10 = c5 == 1;
            iVar.getClass();
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int i7 = 0;
                if (!z10) {
                    while (i7 < viewGroup.getChildCount()) {
                        a(viewGroup.getChildAt(i7), iVar, jSONObjectF, z3);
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
                        a((View) it2.next(), iVar, jSONObjectF, z3);
                    }
                }
            }
        }
    }
}
