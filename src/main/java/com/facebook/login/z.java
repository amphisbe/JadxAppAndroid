package com.facebook.login;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f19932a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static w f19933b;

    public static final a2.f a(JSONObject jSONObject) throws JSONException {
        String strOptString;
        JSONArray jSONArray = jSONObject.getJSONObject("permissions").getJSONArray("data");
        ArrayList grantedPermissions = new ArrayList();
        ArrayList declinedPermissions = new ArrayList();
        ArrayList expiredPermissions = new ArrayList();
        int length = jSONArray.length();
        if (length > 0) {
            int i7 = 0;
            while (true) {
                int i9 = i7 + 1;
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                String permission = jSONObjectOptJSONObject.optString("permission");
                Intrinsics.checkNotNullExpressionValue(permission, "permission");
                if (permission.length() != 0 && !Intrinsics.areEqual(permission, "installed") && (strOptString = jSONObjectOptJSONObject.optString(NotificationCompat.CATEGORY_STATUS)) != null) {
                    int iHashCode = strOptString.hashCode();
                    if (iHashCode != -1309235419) {
                        if (iHashCode != 280295099) {
                            if (iHashCode == 568196142 && strOptString.equals("declined")) {
                                declinedPermissions.add(permission);
                            }
                        } else if (strOptString.equals("granted")) {
                            grantedPermissions.add(permission);
                        }
                    } else if (strOptString.equals("expired")) {
                        expiredPermissions.add(permission);
                    }
                }
                if (i9 >= length) {
                    break;
                }
                i7 = i9;
            }
        }
        Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
        Intrinsics.checkNotNullParameter(declinedPermissions, "declinedPermissions");
        Intrinsics.checkNotNullParameter(expiredPermissions, "expiredPermissions");
        a2.f fVar = new a2.f(3, false);
        fVar.f9076b = grantedPermissions;
        fVar.f9077c = declinedPermissions;
        fVar.f9078d = expiredPermissions;
        return fVar;
    }

    public static final Bundle b(String str) {
        ScheduledExecutorService scheduledExecutorService = w.f19925d;
        Bundle bundle = new Bundle();
        bundle.putLong("1_timestamp_ms", System.currentTimeMillis());
        bundle.putString("0_auth_logger_id", str);
        bundle.putString("3_method", "");
        bundle.putString("2_result", "");
        bundle.putString("5_error_message", "");
        bundle.putString("4_error_code", "");
        bundle.putString("6_extras", "");
        return bundle;
    }

    public static boolean e(String str) {
        if (str != null) {
            return mb.u.g0(str, "publish", false) || mb.u.g0(str, "manage", false) || A.f19785c.contains(str);
        }
        return false;
    }

    public A c() {
        if (A.f19787e == null) {
            synchronized (this) {
                A.f19787e = new A();
            }
        }
        A a3 = A.f19787e;
        if (a3 != null) {
            return a3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("instance");
        throw null;
    }

    public synchronized w d(Activity activity) {
        w wVar;
        Context contextA = activity;
        synchronized (this) {
            if (activity == null) {
                try {
                    contextA = com.facebook.v.a();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (f19933b == null) {
                f19933b = new w(contextA, com.facebook.v.b());
            }
            wVar = f19933b;
        }
        return wVar;
    }
}
