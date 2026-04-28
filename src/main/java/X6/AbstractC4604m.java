package x6;

import R1.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: x6.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4604m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f38775a;

    static {
        K6.d dVar = new K6.d();
        C4592a c4592a = C4592a.f38740a;
        dVar.a(AbstractC4604m.class, c4592a);
        dVar.a(C4593b.class, c4592a);
        f38775a = new q(dVar, 22);
    }

    public static C4593b a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new C4593b(string, string2, string3, string4, j);
    }
}
