package N7;

import G7.j;
import I7.g;
import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import n3.C4015c;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f5961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f5962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5964f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(C4015c c4015c, HashSet hashSet, JSONObject jSONObject, long j, int i7) {
        super(c4015c);
        this.f5964f = i7;
        this.f5961c = new HashSet(hashSet);
        this.f5962d = jSONObject;
        this.f5963e = j;
    }

    @Override // N7.a
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        I7.c cVar;
        switch (this.f5964f) {
            case 0:
                I7.c cVar2 = I7.c.f4082c;
                if (cVar2 != null) {
                    for (j jVar : Collections.unmodifiableCollection(cVar2.f4083a)) {
                        if (this.f5961c.contains(jVar.f3303h)) {
                            K7.a aVar = jVar.f3300e;
                            if (this.f5963e >= aVar.f4734d && aVar.f4733c != 3) {
                                aVar.f4733c = 3;
                                g.f4091a.a(aVar.g(), "setNativeViewHierarchy", str, aVar.f4732b);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
            default:
                if (!TextUtils.isEmpty(str) && (cVar = I7.c.f4082c) != null) {
                    for (j jVar2 : Collections.unmodifiableCollection(cVar.f4083a)) {
                        if (this.f5961c.contains(jVar2.f3303h)) {
                            K7.a aVar2 = jVar2.f3300e;
                            if (this.f5963e >= aVar2.f4734d) {
                                aVar2.f4733c = 2;
                                g.f4091a.a(aVar2.g(), "setNativeViewHierarchy", str, aVar2.f4732b);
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
        switch (this.f5964f) {
            case 0:
                return this.f5962d.toString();
            default:
                C4015c c4015c = this.f5960b;
                JSONObject jSONObject = (JSONObject) c4015c.f34895b;
                JSONObject jSONObject2 = this.f5962d;
                if (L7.b.e(jSONObject2, jSONObject)) {
                    return null;
                }
                c4015c.f34895b = jSONObject2;
                return jSONObject2.toString();
        }
    }

    @Override // N7.a, android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        switch (this.f5964f) {
            case 0:
                onPostExecute((String) obj);
                break;
            default:
                onPostExecute((String) obj);
                break;
        }
    }
}
