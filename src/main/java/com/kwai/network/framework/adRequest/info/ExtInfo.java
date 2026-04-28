package com.kwai.network.framework.adRequest.info;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.u7;
import com.kwai.network.maxadapter.BuildConfig;
import com.kwai.network.sdk.event.AllianceConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ExtInfo implements u7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23988a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23989b = "";

    @Keep
    public ExtInfo() {
    }

    @Override // com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.u7
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C3139f.a(jSONObject, "riaidVersion", "1.0.1689593247");
        C3139f.a(jSONObject, "sdkVersion", BuildConfig.VERSION_NAME);
        C3139f.a(jSONObject, AllianceConstants.Request.MEDIATION_TYPE, this.f23988a);
        if (!TextUtils.isEmpty(this.f23989b)) {
            C3139f.a(jSONObject, AllianceConstants.Request.MEDIATION_EXT_INFO, this.f23989b);
        }
        if (jSONObject.length() == 0) {
            return null;
        }
        return jSONObject;
    }
}
