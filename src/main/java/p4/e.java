package P4;

import K9.p;
import K9.q;
import aa.C0709e;
import aa.C0710f;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.C;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import k6.AbstractC3777b;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f6345a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f6346b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f6347c = p.f0("other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f6348d = p.f0(DevicePublicKeyStringDef.NONE, "address", "health");

    public static final File d() {
        c task = c.f6335b;
        if (Y4.a.b(e.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(task, "task");
            d dVar = (d) f6346b.get(task.b());
            if (dVar == null) {
                return null;
            }
            return dVar.f6342f;
        } catch (Throwable th) {
            Y4.a.a(e.class, th);
            return null;
        }
    }

    public static final String[] f(c task, float[][] denses, String[] texts) {
        if (Y4.a.b(e.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(denses, "denses");
            Intrinsics.checkNotNullParameter(texts, "texts");
            d dVar = (d) f6346b.get(task.b());
            b bVar = dVar == null ? null : dVar.f6343g;
            if (bVar == null) {
                return null;
            }
            float[] fArr = dVar.f6341e;
            int length = texts.length;
            int length2 = denses[0].length;
            a aVar = new a(new int[]{length, length2});
            if (length > 0) {
                int i7 = 0;
                while (true) {
                    int i9 = i7 + 1;
                    System.arraycopy(denses[i7], 0, aVar.f6322c, i7 * length2, length2);
                    if (i9 >= length) {
                        break;
                    }
                    i7 = i9;
                }
            }
            a aVarA = bVar.a(aVar, texts, task.a());
            if (aVarA != null && fArr != null && aVarA.f6322c.length != 0 && fArr.length != 0) {
                int iOrdinal = task.ordinal();
                e eVar = f6345a;
                if (iOrdinal == 0) {
                    return eVar.g(aVarA, fArr);
                }
                if (iOrdinal == 1) {
                    return eVar.h(aVarA, fArr);
                }
                throw new A0.f();
            }
            return null;
        } catch (Throwable th) {
            Y4.a.a(e.class, th);
            return null;
        }
    }

    public final void a(JSONObject jSONObject) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    d dVarE = AbstractC3777b.e(jSONObject.getJSONObject(itKeys.next()));
                    if (dVarE != null) {
                        f6346b.put(dVarE.f6337a, dVarE);
                    }
                } catch (JSONException unused) {
                    return;
                }
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0080 A[Catch: all -> 0x008c, TryCatch #2 {all -> 0x008c, blocks: (B:5:0x0007, B:6:0x001a, B:8:0x0020, B:10:0x003e, B:12:0x0050, B:24:0x0080, B:23:0x007c, B:27:0x008e, B:29:0x009a, B:31:0x00ac, B:34:0x00be, B:36:0x00c4, B:15:0x0057, B:19:0x0069), top: B:42:0x0007, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: P4.e.b():void");
    }

    public final JSONObject c() {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
            String str = C.j;
            C cK = Rb.c.K(null, "app/model_asset", null);
            Intrinsics.checkNotNullParameter(bundle, "<set-?>");
            cK.f19389d = bundle;
            JSONObject jSONObject = cK.c().f19416b;
            if (jSONObject == null) {
                return null;
            }
            return e(jSONObject);
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final JSONObject e(JSONObject jSONObject) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("data");
                int length = jSONArray.length();
                if (length <= 0) {
                    return jSONObject2;
                }
                int i7 = 0;
                while (true) {
                    int i9 = i7 + 1;
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i7);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                    jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                    jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                    jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                    if (jSONObject3.has("rules_uri")) {
                        jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                    }
                    jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
                    if (i9 >= length) {
                        return jSONObject2;
                    }
                    i7 = i9;
                }
            } catch (JSONException unused) {
                return new JSONObject();
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
        Y4.a.a(this, th);
        return null;
    }

    public final String[] g(a aVar, float[] fArr) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            int[] iArr = aVar.f6320a;
            int i7 = iArr[0];
            int i9 = iArr[1];
            float[] fArr2 = aVar.f6322c;
            if (i9 != fArr.length) {
                return null;
            }
            C0710f c0710fO = S3.b.O(0, i7);
            ArrayList arrayList = new ArrayList(q.k0(c0710fO, 10));
            Iterator it = c0710fO.iterator();
            while (((C0709e) it).f9131c) {
                int iNextInt = ((K9.C) it).nextInt();
                Object obj = DevicePublicKeyStringDef.NONE;
                int length = fArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    if (fArr2[(iNextInt * i9) + i11] >= fArr[i10]) {
                        obj = f6348d.get(i11);
                    }
                    i10++;
                    i11 = i12;
                }
                arrayList.add((String) obj);
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final String[] h(a aVar, float[] fArr) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            int[] iArr = aVar.f6320a;
            int i7 = iArr[0];
            int i9 = iArr[1];
            float[] fArr2 = aVar.f6322c;
            if (i9 != fArr.length) {
                return null;
            }
            C0710f c0710fO = S3.b.O(0, i7);
            ArrayList arrayList = new ArrayList(q.k0(c0710fO, 10));
            Iterator it = c0710fO.iterator();
            while (((C0709e) it).f9131c) {
                int iNextInt = ((K9.C) it).nextInt();
                Object obj = "other";
                int length = fArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    if (fArr2[(iNextInt * i9) + i11] >= fArr[i10]) {
                        obj = f6347c.get(i11);
                    }
                    i10++;
                    i11 = i12;
                }
                arrayList.add((String) obj);
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }
}
