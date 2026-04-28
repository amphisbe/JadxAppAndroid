package R4;

import android.util.Log;
import com.facebook.internal.A;
import com.facebook.internal.L;
import com.facebook.internal.x;
import com.facebook.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f6960b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f6959a = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f6961c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CopyOnWriteArraySet f6962d = new CopyOnWriteArraySet();

    public final String a(String str, String str2) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            try {
            } catch (Exception e2) {
                Log.w("R4.b", "getMatchedRuleType failed", e2);
            }
            for (a aVar : new ArrayList(f6961c)) {
                if (aVar != null && Intrinsics.areEqual(str, aVar.f6957a)) {
                    for (String str3 : aVar.f6958b.keySet()) {
                        if (Intrinsics.areEqual(str2, str3)) {
                            return (String) aVar.f6958b.get(str3);
                        }
                        return null;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final void b() {
        String str;
        if (Y4.a.b(this)) {
            return;
        }
        try {
            A a3 = A.f19612a;
            x xVarH = A.h(v.b(), false);
            if (xVarH != null && (str = xVarH.f19761l) != null && str.length() != 0) {
                JSONObject jSONObject = new JSONObject(str);
                ArrayList arrayList = f6961c;
                arrayList.clear();
                CopyOnWriteArraySet copyOnWriteArraySet = f6962d;
                copyOnWriteArraySet.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String eventName = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(eventName);
                    if (jSONObject2 != null) {
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                        Intrinsics.checkNotNullExpressionValue(eventName, "key");
                        HashMap restrictiveParams = new HashMap();
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        Intrinsics.checkNotNullParameter(restrictiveParams, "restrictiveParams");
                        a aVar = new a();
                        aVar.f6957a = eventName;
                        aVar.f6958b = restrictiveParams;
                        if (jSONObjectOptJSONObject != null) {
                            HashMap mapJ = L.j(jSONObjectOptJSONObject);
                            Intrinsics.checkNotNullParameter(mapJ, "<set-?>");
                            aVar.f6958b = mapJ;
                            arrayList.add(aVar);
                        }
                        if (jSONObject2.has("process_event_name")) {
                            copyOnWriteArraySet.add(eventName);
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
