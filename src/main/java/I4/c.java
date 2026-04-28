package I4;

import android.content.SharedPreferences;
import com.facebook.F;
import com.facebook.H;
import com.facebook.internal.E;
import com.facebook.internal.L;
import com.facebook.t;
import com.facebook.v;
import com.facebook.z;
import com.ss.texturerender.TextureRenderKeys;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y6.u0;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3936a;

    public /* synthetic */ c(int i7) {
        this.f3936a = i7;
    }

    @Override // com.facebook.z
    public final void a(F response) {
        H h9 = H.f19426d;
        switch (this.f3936a) {
            case 0:
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(response, "response");
                t tVar = response.f19417c;
                boolean zBooleanValue = false;
                Object obj = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                LinkedHashMap linkedHashMap = null;
                if (tVar != null) {
                    B8.c cVar = E.f19623c;
                    B8.c.p(h9, "I4.d", " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", tVar.toString(), String.valueOf(response.f19417c.f19950i));
                    if (!Y4.a.b(d.class)) {
                        try {
                            SharedPreferences sharedPreferences = v.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
                            if (sharedPreferences != null) {
                                String string = sharedPreferences.getString("dataset_id", null);
                                String string2 = sharedPreferences.getString("endpoint", null);
                                String string3 = sharedPreferences.getString(TextureRenderKeys.KEY_IS_BMF_VQSCORE_ACCESS_KEY, null);
                                if (string != null && !u.R(string) && string2 != null && !u.R(string2) && string3 != null && !u.R(string3)) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("endpoint", string2);
                                    linkedHashMap2.put("dataset_id", string);
                                    linkedHashMap2.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_ACCESS_KEY, string3);
                                    B8.c.p(h9, "I4.d".toString(), " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", string, string2, string3);
                                    linkedHashMap = linkedHashMap2;
                                }
                            }
                        } catch (Throwable th) {
                            Y4.a.a(d.class, th);
                        }
                    }
                    if (linkedHashMap != null) {
                        URL url = new URL(String.valueOf(linkedHashMap.get("endpoint")));
                        HashSet hashSet = l.f3956a;
                        l.a(String.valueOf(linkedHashMap.get("dataset_id")), url.getProtocol() + "://" + ((Object) url.getHost()), String.valueOf(linkedHashMap.get(TextureRenderKeys.KEY_IS_BMF_VQSCORE_ACCESS_KEY)));
                        d.f3937a = true;
                        return;
                    }
                    return;
                }
                B8.c cVar2 = E.f19623c;
                B8.c.p(h9, "I4.d", " \n\nGraph Response Received: \n================\n%s\n\n ", response);
                JSONObject jSONObject = response.f19416b;
                if (jSONObject != null) {
                    try {
                        obj = jSONObject.get("data");
                    } catch (NullPointerException e2) {
                        B8.c cVar3 = E.f19623c;
                        Intrinsics.checkNotNullExpressionValue("I4.d", "TAG");
                        B8.c.p(h9, "I4.d", "CloudBridge Settings API response is not a valid json: \n%s ", u0.J(e2));
                        return;
                    } catch (JSONException e10) {
                        B8.c cVar4 = E.f19623c;
                        Intrinsics.checkNotNullExpressionValue("I4.d", "TAG");
                        B8.c.p(h9, "I4.d", "CloudBridge Settings API response is not a valid json: \n%s ", u0.J(e10));
                        return;
                    }
                }
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                }
                HashMap mapI = L.i(new JSONObject((String) K9.t.E0(L.h((JSONArray) obj))));
                String str = (String) mapI.get("endpoint");
                String str2 = (String) mapI.get("dataset_id");
                String str3 = (String) mapI.get(TextureRenderKeys.KEY_IS_BMF_VQSCORE_ACCESS_KEY);
                if (str == null || str2 == null || str3 == null) {
                    Intrinsics.checkNotNullExpressionValue("I4.d", "TAG");
                    B8.c.o(h9, "I4.d", "CloudBridge Settings API response doesn't have valid data");
                    return;
                }
                try {
                    l.a(str2, str, str3);
                    d.t(mapI);
                    if (mapI.get("is_enabled") != null) {
                        Object obj2 = mapI.get("is_enabled");
                        if (obj2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                        zBooleanValue = ((Boolean) obj2).booleanValue();
                    }
                    d.f3937a = zBooleanValue;
                    return;
                } catch (MalformedURLException e11) {
                    B8.c cVar5 = E.f19623c;
                    Intrinsics.checkNotNullExpressionValue("I4.d", "TAG");
                    B8.c.p(h9, "I4.d", "CloudBridge Settings API response doesn't have valid url\n %s ", u0.J(e11));
                    return;
                }
            case 1:
                Intrinsics.checkNotNullParameter(response, "it");
                B8.c cVar6 = E.f19623c;
                B8.c.o(h9, J4.l.a(), "App index sent to FB!");
                return;
            default:
                Intrinsics.checkNotNullParameter(response, "response");
                return;
        }
    }
}
