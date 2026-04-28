package L4;

import com.facebook.appevents.e;
import com.facebook.internal.A;
import com.facebook.internal.L;
import com.facebook.internal.x;
import com.facebook.v;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f5314b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f5313a = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f5315c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashSet f5316d = new HashSet();

    public static final void b(ArrayList events) {
        if (Y4.a.b(b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(events, "events");
            if (f5314b) {
                Iterator it = events.iterator();
                while (it.hasNext()) {
                    if (f5316d.contains(((e) it.next()).f19510d)) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            Y4.a.a(b.class, th);
        }
    }

    public final synchronized void a() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            A a3 = A.f19612a;
            x xVarH = A.h(v.b(), false);
            if (xVarH == null) {
                return;
            }
            String str = xVarH.f19761l;
            if (str != null && str.length() > 0) {
                JSONObject jSONObject = new JSONObject(str);
                f5315c.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                    if (jSONObject2 != null) {
                        if (jSONObject2.optBoolean("is_deprecated_event")) {
                            HashSet hashSet = f5316d;
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            hashSet.add(key);
                        } else {
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            ArrayList deprecateParams = new ArrayList();
                            Intrinsics.checkNotNullParameter(key, "eventName");
                            Intrinsics.checkNotNullParameter(deprecateParams, "deprecateParams");
                            a aVar = new a();
                            aVar.f5311a = key;
                            aVar.f5312b = deprecateParams;
                            if (jSONArrayOptJSONArray != null) {
                                ArrayList arrayListH = L.h(jSONArrayOptJSONArray);
                                Intrinsics.checkNotNullParameter(arrayListH, "<set-?>");
                                aVar.f5312b = arrayListH;
                            }
                            f5315c.add(aVar);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
