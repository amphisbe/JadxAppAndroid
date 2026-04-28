package com.kwai.network.library.crash.model.message;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.gc;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class AnrExceptionMessage extends ExceptionMessage {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public String f24032G = "";
    public String H = "";

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public String f24033I = "";

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public String f24034J = "";

    @Keep
    public AnrExceptionMessage() {
        this.f24052e = 3;
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage
    public final String a() {
        return "ANR_";
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage, com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        this.f24032G = jSONObject.optString("mReason");
        this.H = jSONObject.optString("mMessageQueueDetail");
        this.f24033I = jSONObject.optString("mThreadDetail");
        this.f24034J = jSONObject.optString("mThreadStatus");
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage, com.kwai.network.a.u7
    public final JSONObject toJson() {
        JSONObject json = super.toJson();
        C3139f.a(json, "mReason", this.f24032G);
        C3139f.a(json, "mMessageQueueDetail", this.H);
        C3139f.a(json, "mThreadDetail", this.f24033I);
        C3139f.a(json, "mThreadStatus", this.f24034J);
        return json;
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(super.toString());
        try {
            if (!TextUtils.isEmpty(this.f24032G)) {
                sb2.append("ANR 原因:\n");
                sb2.append(this.f24032G);
                sb2.append("\n");
            }
            if (!TextUtils.isEmpty(this.f24034J)) {
                sb2.append("线程状态: \n");
                sb2.append(this.f24034J);
                sb2.append("\n");
            }
            if (!TextUtils.isEmpty(this.f24033I)) {
                sb2.append("线程状态: \n");
                sb2.append(this.f24033I);
                sb2.append("\n");
            }
            if (!TextUtils.isEmpty(this.H)) {
                sb2.append("消息队列: \n");
                sb2.append(this.H);
                sb2.append("\n");
            }
        } catch (Exception e2) {
            gc.b(e2);
        }
        return sb2.substring(0);
    }
}
