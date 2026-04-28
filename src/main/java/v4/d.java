package V4;

import android.os.Build;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f7937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONArray f7938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f7939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f7940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f7941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f7942g;

    public final boolean a() {
        b bVar = this.f7937b;
        int i7 = bVar == null ? -1 : c.f7935a[bVar.ordinal()];
        Long l9 = this.f7942g;
        if (i7 != 1) {
            String str = this.f7941f;
            if (i7 != 2) {
                if ((i7 != 3 && i7 != 4 && i7 != 5) || str == null || l9 == null) {
                    return false;
                }
            } else if (str == null || this.f7940e == null || l9 == null) {
                return false;
            }
        } else if (this.f7938c == null || l9 == null) {
            return false;
        }
        return true;
    }

    public final void b() {
        if (a()) {
            Yb.d.l0(this.f7936a, toString());
        }
    }

    public final String toString() {
        b bVar = this.f7937b;
        int i7 = bVar == null ? -1 : c.f7935a[bVar.ordinal()];
        Long l9 = this.f7942g;
        JSONObject jSONObject = null;
        try {
            if (i7 == 1) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray = this.f7938c;
                if (jSONArray != null) {
                    jSONObject2.put("feature_names", jSONArray);
                }
                if (l9 != null) {
                    jSONObject2.put(CampaignEx.JSON_KEY_TIMESTAMP, l9);
                }
                jSONObject = jSONObject2;
            } else if (i7 == 2 || i7 == 3 || i7 == 4 || i7 == 5) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("device_os_version", Build.VERSION.RELEASE);
                jSONObject3.put("device_model", Build.MODEL);
                String str = this.f7939d;
                if (str != null) {
                    jSONObject3.put("app_version", str);
                }
                if (l9 != null) {
                    jSONObject3.put(CampaignEx.JSON_KEY_TIMESTAMP, l9);
                }
                String str2 = this.f7940e;
                if (str2 != null) {
                    jSONObject3.put("reason", str2);
                }
                String str3 = this.f7941f;
                if (str3 != null) {
                    jSONObject3.put("callstack", str3);
                }
                if (bVar != null) {
                    jSONObject3.put("type", bVar);
                }
                jSONObject = jSONObject3;
            }
        } catch (JSONException unused) {
        }
        if (jSONObject == null) {
            String string = new JSONObject().toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONObject().toString()");
            return string;
        }
        String string2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "params.toString()");
        return string2;
    }
}
