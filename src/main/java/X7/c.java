package X7;

import Q7.h;
import S7.g;
import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import n3.C4015c;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f8480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f8481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8483f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(C4015c c4015c, HashSet hashSet, JSONObject jSONObject, long j, int i7) {
        super(c4015c);
        this.f8483f = i7;
        this.f8480c = new HashSet(hashSet);
        this.f8481d = jSONObject;
        this.f8482e = j;
    }

    @Override // X7.a
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        S7.c cVar;
        switch (this.f8483f) {
            case 0:
                S7.c cVar2 = S7.c.f7318c;
                if (cVar2 != null) {
                    for (h hVar : Collections.unmodifiableCollection(cVar2.f7319a)) {
                        if (this.f8480c.contains(hVar.f6748h)) {
                            K7.a aVar = hVar.f6745e;
                            if (this.f8482e >= aVar.f4734d && aVar.f4733c != 3) {
                                aVar.f4733c = 3;
                                g.f7324a.a(aVar.g(), "setNativeViewHierarchy", str, aVar.f4732b);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
            default:
                if (!TextUtils.isEmpty(str) && (cVar = S7.c.f7318c) != null) {
                    for (h hVar2 : Collections.unmodifiableCollection(cVar.f7319a)) {
                        if (this.f8480c.contains(hVar2.f6748h)) {
                            K7.a aVar2 = hVar2.f6745e;
                            if (this.f8482e >= aVar2.f4734d) {
                                aVar2.f4733c = 2;
                                g.f7324a.a(aVar2.g(), "setNativeViewHierarchy", str, aVar2.f4732b);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        switch (this.f8483f) {
            case 0:
                return this.f8481d.toString();
            default:
                C4015c c4015c = this.f8479b;
                JSONObject jSONObject = (JSONObject) c4015c.f34895b;
                JSONObject jSONObject2 = this.f8481d;
                if (V7.b.e(jSONObject2, jSONObject)) {
                    return null;
                }
                c4015c.f34895b = jSONObject2;
                return jSONObject2.toString();
        }
    }

    @Override // X7.a, android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        switch (this.f8483f) {
            case 0:
                onPostExecute((String) obj);
                break;
            default:
                onPostExecute((String) obj);
                break;
        }
    }
}
