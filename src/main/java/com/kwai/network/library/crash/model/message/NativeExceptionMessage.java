package com.kwai.network.library.crash.model.message;

import androidx.annotation.Keep;
import com.kwai.network.a.C3139f;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class NativeExceptionMessage extends ExceptionMessage {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public String f24083G = "Unknown";
    public String H = "Unknown";

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public String f24084I = "Unknown";

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public String f24085J = "Unknown";

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public String f24086K = "Unknown";

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f24087L = "Unknown";

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f24088M = "Unknown";

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public String f24089N = "";

    @Keep
    public NativeExceptionMessage() {
        this.f24052e = 4;
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage
    public final String a() {
        return "NATIVE_";
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage, com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        this.f24083G = jSONObject.optString("mFingerprint");
        this.H = jSONObject.optString("mRevision");
        this.f24084I = jSONObject.optString("mRegister");
        this.f24085J = jSONObject.optString("mSignal");
        this.f24086K = jSONObject.optString("mCode");
        this.f24087L = jSONObject.optString("mManuallyKill");
        this.f24088M = jSONObject.optString("mFaultAddr");
        this.f24089N = jSONObject.optString("mAbortMsg");
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage, com.kwai.network.a.u7
    public final JSONObject toJson() {
        JSONObject json = super.toJson();
        C3139f.a(json, "mFingerprint", this.f24083G);
        C3139f.a(json, "mRevision", this.H);
        C3139f.a(json, "mRegister", this.f24084I);
        C3139f.a(json, "mSignal", this.f24085J);
        C3139f.a(json, "mCode", this.f24086K);
        C3139f.a(json, "mManuallyKill", this.f24087L);
        C3139f.a(json, "mFaultAddr", this.f24088M);
        C3139f.a(json, "mAbortMsg", this.f24089N);
        return json;
    }
}
