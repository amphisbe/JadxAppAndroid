package J4;

import A0.p;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.C;
import com.facebook.F;
import com.facebook.H;
import com.facebook.internal.E;
import com.facebook.v;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.concurrent.RejectedExecutionException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f4390e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f4391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f4392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Timer f4393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4394d;

    static {
        String canonicalName = l.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        f4390e = canonicalName;
    }

    public l(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f4392b = new WeakReference(activity);
        this.f4394d = null;
        this.f4391a = new Handler(Looper.getMainLooper());
    }

    public static final /* synthetic */ String a() {
        if (Y4.a.b(l.class)) {
            return null;
        }
        try {
            return f4390e;
        } catch (Throwable th) {
            Y4.a.a(l.class, th);
            return null;
        }
    }

    public final void b(C c5, String str) {
        String str2 = f4390e;
        if (Y4.a.b(this) || c5 == null) {
            return;
        }
        try {
            F fC = c5.c();
            try {
                JSONObject jSONObject = fC.f19416b;
                if (jSONObject == null) {
                    Log.e(str2, Intrinsics.stringPlus("Error sending UI component tree to Facebook: ", fC.f19417c));
                    return;
                }
                if (Intrinsics.areEqual("true", jSONObject.optString("success"))) {
                    B8.c cVar = E.f19623c;
                    B8.c.o(H.f19426d, str2, "Successfully send UI component tree to server");
                    this.f4394d = str;
                }
                if (jSONObject.has("is_app_indexing_enabled")) {
                    boolean z3 = jSONObject.getBoolean("is_app_indexing_enabled");
                    d dVar = d.f4355a;
                    if (Y4.a.b(d.class)) {
                        return;
                    }
                    try {
                        d.f4361g.set(z3);
                    } catch (Throwable th) {
                        Y4.a.a(d.class, th);
                    }
                }
            } catch (JSONException e2) {
                Log.e(str2, "Error decoding server response.", e2);
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
        }
    }

    public final void c() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            try {
                v.c().execute(new p(11, this, new k(this)));
            } catch (RejectedExecutionException e2) {
                Log.e(f4390e, "Error scheduling indexing job", e2);
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
