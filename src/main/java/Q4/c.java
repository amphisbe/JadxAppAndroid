package Q4;

import K9.t;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.facebook.internal.A;
import com.facebook.internal.x;
import com.facebook.v;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f6690a = new c();

    public static final Bundle a(d eventType, String applicationId, List appEvents) {
        if (Y4.a.b(c.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            Bundle bundle = new Bundle();
            bundle.putString(NotificationCompat.CATEGORY_EVENT, eventType.f6694a);
            bundle.putString(MBridgeConstans.APP_ID, applicationId);
            if (d.CUSTOM_APP_EVENTS == eventType) {
                JSONArray jSONArrayB = f6690a.b(applicationId, appEvents);
                if (jSONArrayB.length() == 0) {
                    return null;
                }
                bundle.putString("custom_events", jSONArrayB.toString());
            }
            return bundle;
        } catch (Throwable th) {
            Y4.a.a(c.class, th);
            return null;
        }
    }

    public final JSONArray b(String str, List list) {
        boolean zAreEqual;
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList<com.facebook.appevents.e> arrayListD1 = t.d1(list);
            L4.b.b(arrayListD1);
            boolean z3 = false;
            if (!Y4.a.b(this)) {
                try {
                    x xVarH = A.h(str, false);
                    if (xVarH != null) {
                        z3 = xVarH.f19752a;
                    }
                } catch (Throwable th) {
                    Y4.a.a(this, th);
                }
            }
            for (com.facebook.appevents.e eVar : arrayListD1) {
                String str2 = eVar.f19511e;
                JSONObject jSONObject = eVar.f19507a;
                if (str2 == null) {
                    zAreEqual = true;
                } else {
                    String string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
                    zAreEqual = Intrinsics.areEqual(B8.c.f(string), str2);
                }
                if (zAreEqual) {
                    boolean z7 = eVar.f19508b;
                    if (!z7 || (z7 && z3)) {
                        jSONArray.put(jSONObject);
                    }
                } else {
                    Intrinsics.stringPlus("Event with invalid checksum: ", eVar);
                    v vVar = v.f19952a;
                }
            }
            return jSONArray;
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
            return null;
        }
    }
}
