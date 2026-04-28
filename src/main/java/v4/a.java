package V4;

import I5.n;
import com.facebook.F;
import com.facebook.z;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7927b;

    public /* synthetic */ a(Object obj, int i7) {
        this.f7926a = i7;
        this.f7927b = obj;
    }

    @Override // com.facebook.z
    public final void a(F response) {
        switch (this.f7926a) {
            case 0:
                d instrumentData = (d) this.f7927b;
                Intrinsics.checkNotNullParameter(instrumentData, "$instrumentData");
                Intrinsics.checkNotNullParameter(response, "response");
                try {
                    if (response.f19417c == null) {
                        JSONObject jSONObject = response.f19418d;
                        if (Intrinsics.areEqual(jSONObject == null ? null : Boolean.valueOf(jSONObject.getBoolean("success")), Boolean.TRUE)) {
                            Yb.d.T(instrumentData.f7936a);
                        }
                    }
                } catch (JSONException unused) {
                    return;
                }
                break;
            case 1:
                ArrayList validReports = (ArrayList) this.f7927b;
                Intrinsics.checkNotNullParameter(validReports, "$validReports");
                Intrinsics.checkNotNullParameter(response, "response");
                try {
                    if (response.f19417c == null) {
                        JSONObject jSONObject2 = response.f19418d;
                        if (Intrinsics.areEqual(jSONObject2 == null ? null : Boolean.valueOf(jSONObject2.getBoolean("success")), Boolean.TRUE)) {
                            Iterator it = validReports.iterator();
                            while (it.hasNext()) {
                                Yb.d.T(((Z4.a) it.next()).f8761a);
                                break;
                            }
                        }
                    }
                } catch (JSONException unused2) {
                    return;
                }
                break;
            default:
                n refreshResult = (n) this.f7927b;
                Intrinsics.checkNotNullParameter(refreshResult, "$refreshResult");
                Intrinsics.checkNotNullParameter(response, "response");
                JSONObject jSONObject3 = response.f19418d;
                if (jSONObject3 != null) {
                    refreshResult.f4070c = jSONObject3.optString("access_token");
                    refreshResult.f4068a = jSONObject3.optInt("expires_at");
                    refreshResult.f4069b = jSONObject3.optInt("expires_in");
                    refreshResult.f4071d = Long.valueOf(jSONObject3.optLong("data_access_expiration_time"));
                    refreshResult.f4072e = jSONObject3.optString("graph_domain", null);
                    break;
                }
                break;
        }
    }
}
