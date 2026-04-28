package com.mbridge.msdk.video.bt.component;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f29110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f29111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f29112c;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static c f29113a = new c();
    }

    public static c a() {
        return b.f29113a;
    }

    private c() {
        this.f29110a = "handlerNativeResult";
        this.f29111b = 0;
        this.f29112c = 1;
    }

    public void a(Object obj, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    String strOptString = jSONObject.optString("uniqueIdentifier");
                    String strOptString2 = jSONObject.optString("name");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("parameters");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                        int iOptInt = 0;
                        if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.toString())) {
                            iOptInt = jSONObjectOptJSONObject.optInt("type", 0);
                        }
                        a(this.f29111b, "receivedMessage", obj);
                        if (strOptString.equalsIgnoreCase("reporter")) {
                            com.mbridge.msdk.mbsignalcommon.Report.a.a().a(obj, strOptString2, jSONArrayOptJSONArray, iOptInt);
                            return;
                        } else {
                            if (strOptString.equalsIgnoreCase("MediaPlayer")) {
                                com.mbridge.msdk.video.bt.component.b.a().a(obj, strOptString2, jSONArrayOptJSONArray, iOptInt);
                                return;
                            }
                            return;
                        }
                    }
                    a(this.f29112c, "module or method is null", obj);
                    return;
                }
            } catch (Exception e2) {
                p0.a("HandlerH5MessageManager", e2.getMessage());
                a(this.f29112c, e2.getMessage(), obj);
                return;
            } catch (Throwable th) {
                p0.a("HandlerH5MessageManager", th.getMessage());
                a(this.f29112c, th.getMessage(), obj);
                return;
            }
        }
        a(this.f29112c, "params is null", obj);
    }

    public void a(int i7, String str, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Module.ResponseKey.Code, i7);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e2) {
            p0.a("HandlerH5MessageManager", e2.getMessage());
        } catch (Throwable th) {
            p0.a("HandlerH5MessageManager", th.getMessage());
        }
    }
}
