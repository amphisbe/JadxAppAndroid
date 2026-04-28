package com.kwai.network.library.crash.message;

import androidx.annotation.Keep;
import com.kwai.network.a.C3139f;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class OfflineMemExceptionMessage extends ExceptionMessage {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public String f24020G = "";
    public String H = "";

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public String f24021I = "";

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public String f24022J = "";

    @Keep
    public OfflineMemExceptionMessage() {
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage
    public final String a() {
        return "offline_mem_";
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage, com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        this.f24020G = jSONObject.optString("mReason");
        this.H = jSONObject.optString("mMessageQueueDetail");
        this.f24021I = jSONObject.optString("mThreadDetail");
        this.f24022J = jSONObject.optString("mThreadStatus");
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage, com.kwai.network.a.u7
    public final JSONObject toJson() {
        JSONObject json = super.toJson();
        C3139f.a(json, "mReason", this.f24020G);
        C3139f.a(json, "mMessageQueueDetail", this.H);
        C3139f.a(json, "mThreadDetail", this.f24021I);
        C3139f.a(json, "mThreadStatus", this.f24022J);
        return json;
    }
}
