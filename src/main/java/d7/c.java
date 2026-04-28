package D7;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import n3.C4015c;
import org.json.JSONObject;
import v7.i;
import y7.h;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f1508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f1509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1511f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(C4015c c4015c, HashSet hashSet, JSONObject jSONObject, long j, int i7) {
        super(c4015c);
        this.f1511f = i7;
        this.f1508c = new HashSet(hashSet);
        this.f1509d = jSONObject;
        this.f1510e = j;
    }

    @Override // D7.a
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        y7.c cVar;
        switch (this.f1511f) {
            case 0:
                y7.c cVar2 = y7.c.f39776c;
                if (cVar2 != null) {
                    for (i iVar : Collections.unmodifiableCollection(cVar2.f39777a)) {
                        if (this.f1508c.contains(iVar.f38341h)) {
                            A7.a aVar = iVar.f38338e;
                            if (this.f1510e >= aVar.f243f && aVar.f242e != 3) {
                                aVar.f242e = 3;
                                h.f39786a.a(aVar.f(), "setNativeViewHierarchy", str, aVar.f238a);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
            default:
                if (!TextUtils.isEmpty(str) && (cVar = y7.c.f39776c) != null) {
                    for (i iVar2 : Collections.unmodifiableCollection(cVar.f39777a)) {
                        if (this.f1508c.contains(iVar2.f38341h)) {
                            A7.a aVar2 = iVar2.f38338e;
                            if (this.f1510e >= aVar2.f243f) {
                                aVar2.f242e = 2;
                                h.f39786a.a(aVar2.f(), "setNativeViewHierarchy", str, aVar2.f238a);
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
        switch (this.f1511f) {
            case 0:
                return this.f1509d.toString();
            default:
                C4015c c4015c = this.f1507b;
                JSONObject jSONObject = (JSONObject) c4015c.f34895b;
                JSONObject jSONObject2 = this.f1509d;
                if (B7.b.e(jSONObject2, jSONObject)) {
                    return null;
                }
                c4015c.f34895b = jSONObject2;
                return jSONObject2.toString();
        }
    }

    @Override // D7.a, android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        switch (this.f1511f) {
            case 0:
                onPostExecute((String) obj);
                break;
            default:
                onPostExecute((String) obj);
                break;
        }
    }
}
