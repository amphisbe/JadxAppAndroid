package O4;

import K9.F;
import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.facebook.H;
import com.facebook.internal.C2996c;
import com.facebook.internal.E;
import com.facebook.internal.L;
import com.kuaishou.weapon.p0.t;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f6137a = F.z(new J9.j(f.f6134a, "MOBILE_APP_INSTALL"), new J9.j(f.f6135b, "CUSTOM_APP_EVENTS"));

    public static final JSONObject a(f activityType, C2996c c2996c, String str, boolean z3, Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, f6137a.get(activityType));
        ReentrantReadWriteLock reentrantReadWriteLock = com.facebook.appevents.c.f19499a;
        if (!com.facebook.appevents.c.f19501c) {
            Log.w(t.j, "initStore should have been called before calling setUserID");
            com.facebook.appevents.c.a();
        }
        ReentrantReadWriteLock reentrantReadWriteLock2 = com.facebook.appevents.c.f19499a;
        reentrantReadWriteLock2.readLock().lock();
        try {
            String str2 = com.facebook.appevents.c.f19500b;
            reentrantReadWriteLock2.readLock().unlock();
            if (str2 != null) {
                jSONObject.put("app_user_id", str2);
            }
            L.N(jSONObject, c2996c, str, z3, context);
            try {
                L.O(jSONObject, context);
            } catch (Exception e2) {
                B8.c cVar = E.f19623c;
                B8.c.p(H.f19426d, "AppEvents", "Fetching extended device info parameters failed: '%s'", e2.toString());
            }
            JSONObject jSONObjectP = L.p();
            if (jSONObjectP != null) {
                Iterator<String> itKeys = jSONObjectP.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectP.get(next));
                }
            }
            jSONObject.put("application_package_name", context.getPackageName());
            return jSONObject;
        } catch (Throwable th) {
            com.facebook.appevents.c.f19499a.readLock().unlock();
            throw th;
        }
    }
}
