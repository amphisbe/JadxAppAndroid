package S4;

import android.app.Activity;
import com.facebook.internal.A;
import com.facebook.internal.x;
import com.facebook.v;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f7293a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f7294b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashSet f7295c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashSet f7296d = new LinkedHashSet();

    public static final synchronized void a() {
        if (Y4.a.b(d.class)) {
            return;
        }
        try {
            v.c().execute(new H4.a(9));
        } catch (Throwable th) {
            Y4.a.a(d.class, th);
        }
    }

    public static final void d(Activity activity) {
        if (Y4.a.b(d.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                if (f7294b.get()) {
                    boolean z3 = false;
                    if (!Y4.a.b(a.class)) {
                        try {
                            z3 = a.f7286f;
                        } catch (Throwable th) {
                            Y4.a.a(a.class, th);
                        }
                    }
                    if (z3) {
                        if (f7295c.isEmpty()) {
                            if (!f7296d.isEmpty()) {
                            }
                        }
                        HashMap map = e.f7297d;
                        U8.b.R(activity);
                        return;
                    }
                }
                HashMap map2 = e.f7297d;
                U8.b.S(activity);
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            Y4.a.a(d.class, th2);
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
            if (xVarH == null || (str = xVarH.k) == null) {
                return;
            }
            c(str);
            if (f7295c.isEmpty() && f7296d.isEmpty()) {
                return;
            }
            File fileD = P4.e.d();
            if (fileD == null) {
                return;
            }
            a.f(fileD);
            WeakReference weakReference = O4.d.k;
            Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
            if (activity != null) {
                d(activity);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final void c(String str) {
        JSONArray jSONArray;
        int length;
        JSONArray jSONArray2;
        int length2;
        if (Y4.a.b(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i7 = 0;
            if (jSONObject.has("production_events") && (length2 = (jSONArray2 = jSONObject.getJSONArray("production_events")).length()) > 0) {
                int i9 = 0;
                while (true) {
                    int i10 = i9 + 1;
                    LinkedHashSet linkedHashSet = f7295c;
                    String string = jSONArray2.getString(i9);
                    Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                    linkedHashSet.add(string);
                    if (i10 >= length2) {
                        break;
                    } else {
                        i9 = i10;
                    }
                }
            }
            if (!jSONObject.has("eligible_for_prediction_events") || (length = (jSONArray = jSONObject.getJSONArray("eligible_for_prediction_events")).length()) <= 0) {
                return;
            }
            while (true) {
                int i11 = i7 + 1;
                LinkedHashSet linkedHashSet2 = f7296d;
                String string2 = jSONArray.getString(i7);
                Intrinsics.checkNotNullExpressionValue(string2, "jsonArray.getString(i)");
                linkedHashSet2.add(string2);
                if (i11 >= length) {
                    return;
                } else {
                    i7 = i11;
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
