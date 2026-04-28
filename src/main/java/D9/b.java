package D9;

import J4.l;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import com.facebook.C;
import com.facebook.G;
import com.facebook.appevents.t;
import com.facebook.internal.AbstractC3003j;
import com.facebook.internal.C2996c;
import com.facebook.v;
import io.objectbox.BoxStore;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1526b;

    public /* synthetic */ b(String str, int i7) {
        this.f1525a = i7;
        this.f1526b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3 = true;
        Locale locale = null;
        switch (this.f1525a) {
            case 0:
                BoxStore.h(this.f1526b, true);
                BoxStore.f33268p = null;
                return;
            case 1:
                String str = this.f1526b;
                if (Y4.a.b(J4.d.class)) {
                    return;
                }
                try {
                    Bundle bundle = new Bundle();
                    C2996c c2996cB = AbstractC3003j.b(v.a());
                    JSONArray jSONArray = new JSONArray();
                    String str2 = Build.MODEL;
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONArray.put(str2);
                    if ((c2996cB == null ? null : c2996cB.a()) != null) {
                        jSONArray.put(c2996cB.a());
                    } else {
                        jSONArray.put("");
                    }
                    jSONArray.put("0");
                    jSONArray.put(O4.e.c() ? "1" : "0");
                    try {
                        locale = v.a().getResources().getConfiguration().locale;
                        break;
                    } catch (Exception unused) {
                    }
                    if (locale == null) {
                        locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                    }
                    jSONArray.put(locale.getLanguage() + '_' + ((Object) locale.getCountry()));
                    String string = jSONArray.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "extInfoArray.toString()");
                    bundle.putString("device_session_id", J4.d.a());
                    bundle.putString("extinfo", string);
                    String str3 = C.j;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str4 = String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "java.lang.String.format(locale, format, *args)");
                    JSONObject jSONObject = new C(null, str4, bundle, G.f19421b, null).c().f19416b;
                    AtomicBoolean atomicBoolean = J4.d.f4361g;
                    if (jSONObject == null || !jSONObject.optBoolean("is_app_indexing_enabled", false)) {
                        z3 = false;
                    }
                    atomicBoolean.set(z3);
                    if (atomicBoolean.get()) {
                        l lVar = J4.d.f4358d;
                        if (lVar != null) {
                            lVar.c();
                        }
                    } else {
                        J4.d.f4359e = null;
                    }
                    J4.d.f4362h = false;
                    return;
                } catch (Throwable th) {
                    Y4.a.a(J4.d.class, th);
                    return;
                }
            default:
                String value = this.f1526b;
                if (Y4.a.b(t.class)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter("com.facebook.appevents.UserDataStore.internalUserData", "$key");
                    Intrinsics.checkNotNullParameter(value, "$value");
                    if (!t.f19552c.get()) {
                        t.f19550a.b();
                    }
                    SharedPreferences sharedPreferences = t.f19551b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("com.facebook.appevents.UserDataStore.internalUserData", value).apply();
                        return;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
                        throw null;
                    }
                } catch (Throwable th2) {
                    Y4.a.a(t.class, th2);
                    return;
                }
        }
    }
}
