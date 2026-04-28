package W4;

import Yb.d;
import com.facebook.F;
import com.facebook.z;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f8098b;

    public /* synthetic */ b(List list, int i7) {
        this.f8097a = i7;
        this.f8098b = list;
    }

    @Override // com.facebook.z
    public final void a(F response) {
        switch (this.f8097a) {
            case 0:
                List validReports = this.f8098b;
                if (!Y4.a.b(c.class)) {
                    try {
                        Intrinsics.checkNotNullParameter(validReports, "$validReports");
                        Intrinsics.checkNotNullParameter(response, "response");
                        try {
                            if (response.f19417c == null) {
                                JSONObject jSONObject = response.f19418d;
                                if (Intrinsics.areEqual(jSONObject == null ? null : Boolean.valueOf(jSONObject.getBoolean("success")), Boolean.TRUE)) {
                                    Iterator it = validReports.iterator();
                                    while (it.hasNext()) {
                                        d.T(((V4.d) it.next()).f7936a);
                                    }
                                }
                            }
                        } catch (JSONException unused) {
                            return;
                        }
                    } catch (Throwable th) {
                        Y4.a.a(c.class, th);
                        return;
                    }
                    break;
                }
                break;
            default:
                List validReports2 = this.f8098b;
                Intrinsics.checkNotNullParameter(validReports2, "$validReports");
                Intrinsics.checkNotNullParameter(response, "response");
                try {
                    if (response.f19417c == null) {
                        JSONObject jSONObject2 = response.f19418d;
                        if (Intrinsics.areEqual(jSONObject2 == null ? null : Boolean.valueOf(jSONObject2.getBoolean("success")), Boolean.TRUE)) {
                            Iterator it2 = validReports2.iterator();
                            while (it2.hasNext()) {
                                d.T(((V4.d) it2.next()).f7936a);
                            }
                        }
                    }
                } catch (JSONException unused2) {
                    return;
                }
                break;
        }
    }
}
