package N4;

import com.facebook.internal.A;
import com.facebook.internal.L;
import com.facebook.internal.x;
import com.facebook.v;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f5939b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f5938a = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HashMap f5940c = new HashMap();

    public final void a() {
        int length;
        HashSet hashSetG;
        if (Y4.a.b(this)) {
            return;
        }
        try {
            A a3 = A.f19612a;
            int i7 = 0;
            x xVarH = A.h(v.b(), false);
            if (xVarH == null) {
                return;
            }
            try {
                f5940c = new HashMap();
                JSONArray jSONArray = xVarH.f19765p;
                if (jSONArray == null || jSONArray.length() == 0 || (length = jSONArray.length()) <= 0) {
                    return;
                }
                while (true) {
                    int i9 = i7 + 1;
                    JSONObject jSONObject = jSONArray.getJSONObject(i7);
                    boolean zHas = jSONObject.has("key");
                    boolean zHas2 = jSONObject.has(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                    if (zHas && zHas2) {
                        String redactedString = jSONObject.getString("key");
                        JSONArray jSONArray2 = jSONObject.getJSONArray(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                        if (redactedString != null && (hashSetG = L.g(jSONArray2)) != null) {
                            HashMap map = f5940c;
                            Intrinsics.checkNotNullExpressionValue(redactedString, "redactedString");
                            map.put(redactedString, hashSetG);
                        }
                    }
                    if (i9 >= length) {
                        return;
                    } else {
                        i7 = i9;
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
