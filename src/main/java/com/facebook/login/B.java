package com.facebook.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.bytedance.vodsetting.Module;
import com.facebook.L;
import com.mbridge.msdk.MBridgeConstans;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f19789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f19790b;

    public B(u loginClient) {
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        Intrinsics.checkNotNullParameter(loginClient, "<set-?>");
        this.f19790b = loginClient;
    }

    public final void a(String str, String str2) {
        if (this.f19789a == null) {
            this.f19789a = new HashMap();
        }
        HashMap map = this.f19789a;
        if (map == null) {
            return;
        }
    }

    public void b() {
    }

    public final String c(String authId) {
        Intrinsics.checkNotNullParameter(authId, "authId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", authId);
            jSONObject.put("3_method", e());
            j(jSONObject);
        } catch (JSONException e2) {
            Log.w("LoginMethodHandler", Intrinsics.stringPlus("Error creating client state json: ", e2.getMessage()));
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "param.toString()");
        return string;
    }

    public final u d() {
        u uVar = this.f19790b;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loginClient");
        throw null;
    }

    public abstract String e();

    public String f() {
        return "fb" + com.facebook.v.b() + "://authorize/";
    }

    public final void g(String str) {
        r rVar = d().f19917g;
        String strB = rVar == null ? null : rVar.f19885d;
        if (strB == null) {
            strB = com.facebook.v.b();
        }
        com.facebook.appevents.k loggerImpl = new com.facebook.appevents.k(d().e(), strB);
        Intrinsics.checkNotNullParameter(loggerImpl, "loggerImpl");
        Bundle bundleH = AbstractC3879d.h("fb_web_login_e2e", str);
        bundleH.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundleH.putString(MBridgeConstans.APP_ID, strB);
        com.facebook.v vVar = com.facebook.v.f19952a;
        if (L.c()) {
            loggerImpl.f(bundleH, "fb_dialogs_web_login_dialog_complete");
        }
    }

    public boolean h(int i7, int i9, Intent intent) {
        return false;
    }

    public final void i(r request, Bundle values) throws Throwable {
        com.facebook.C cK;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(values, "values");
        String authorizationCode = values.getString(Module.ResponseKey.Code);
        if (com.facebook.internal.L.D(authorizationCode)) {
            throw new com.facebook.p("No code param found from the request");
        }
        if (authorizationCode == null) {
            cK = null;
        } else {
            String redirectUri = f();
            String codeVerifier = request.f19895p;
            if (codeVerifier == null) {
                codeVerifier = "";
            }
            com.facebook.G g10 = com.facebook.G.f19420a;
            Intrinsics.checkNotNullParameter(authorizationCode, "authorizationCode");
            Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
            Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
            Bundle bundle = new Bundle();
            bundle.putString(Module.ResponseKey.Code, authorizationCode);
            bundle.putString("client_id", com.facebook.v.b());
            bundle.putString("redirect_uri", redirectUri);
            bundle.putString("code_verifier", codeVerifier);
            String str = com.facebook.C.j;
            cK = Rb.c.K(null, "oauth/access_token", null);
            cK.f19393h = g10;
            Intrinsics.checkNotNullParameter(bundle, "<set-?>");
            cK.f19389d = bundle;
        }
        if (cK == null) {
            throw new com.facebook.p("Failed to create code exchange request");
        }
        com.facebook.F fC = cK.c();
        com.facebook.t tVar = fC.f19417c;
        if (tVar != null) {
            throw new com.facebook.x(tVar, tVar.a());
        }
        try {
            JSONObject jSONObject = fC.f19416b;
            String string = jSONObject != null ? jSONObject.getString("access_token") : null;
            if (jSONObject == null || com.facebook.internal.L.D(string)) {
                throw new com.facebook.p("No access token found from result");
            }
            values.putString("access_token", string);
            if (jSONObject.has("id_token")) {
                values.putString("id_token", jSONObject.getString("id_token"));
            }
        } catch (JSONException e2) {
            throw new com.facebook.p(Intrinsics.stringPlus("Fail to process code exchange response: ", e2.getMessage()));
        }
    }

    public void j(JSONObject param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public abstract int r(r rVar);

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        HashMap map = this.f19789a;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    public B(Parcel parcel) {
        HashMap map;
        Intrinsics.checkNotNullParameter(parcel, "source");
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i7 = parcel.readInt();
        if (i7 < 0) {
            map = null;
        } else {
            map = new HashMap();
            if (i7 > 0) {
                int i9 = 0;
                do {
                    i9++;
                    map.put(parcel.readString(), parcel.readString());
                } while (i9 < i7);
            }
        }
        this.f19789a = map != null ? K9.F.K(map) : null;
    }
}
