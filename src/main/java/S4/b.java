package S4;

import K9.F;
import android.content.SharedPreferences;
import android.view.View;
import com.facebook.internal.L;
import com.facebook.v;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static SharedPreferences f7289c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f7287a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f7288b = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f7290d = new AtomicBoolean(false);

    public static final void a(String pathID, String predictedEvent) {
        if (Y4.a.b(b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(pathID, "pathID");
            Intrinsics.checkNotNullParameter(predictedEvent, "predictedEvent");
            if (!f7290d.get()) {
                f7287a.c();
            }
            LinkedHashMap linkedHashMap = f7288b;
            linkedHashMap.put(pathID, predictedEvent);
            SharedPreferences sharedPreferences = f7289c;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString("SUGGESTED_EVENTS_HISTORY", L.H(F.I(linkedHashMap))).apply();
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("shardPreferences");
                throw null;
            }
        } catch (Throwable th) {
            Y4.a.a(b.class, th);
        }
    }

    public static final String b(View view, String text) {
        if (Y4.a.b(b.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(text, "text");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(MimeTypes.BASE_TYPE_TEXT, text);
                JSONArray jSONArray = new JSONArray();
                while (view != null) {
                    jSONArray.put(view.getClass().getSimpleName());
                    view = K4.g.h(view);
                }
                jSONObject.put("classname", jSONArray);
            } catch (JSONException unused) {
            }
            return L.P(jSONObject.toString());
        } catch (Throwable th) {
            Y4.a.a(b.class, th);
            return null;
        }
    }

    public final void c() {
        String str = "";
        if (Y4.a.b(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f7290d;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences sharedPreferences = v.a().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(CLICKED_PATH_STORE, Context.MODE_PRIVATE)");
            f7289c = sharedPreferences;
            LinkedHashMap linkedHashMap = f7288b;
            if (sharedPreferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shardPreferences");
                throw null;
            }
            String string = sharedPreferences.getString("SUGGESTED_EVENTS_HISTORY", "");
            if (string != null) {
                str = string;
            }
            linkedHashMap.putAll(L.G(str));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
