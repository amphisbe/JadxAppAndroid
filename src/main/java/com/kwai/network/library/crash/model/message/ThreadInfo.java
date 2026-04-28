package com.kwai.network.library.crash.model.message;

import androidx.annotation.Keep;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.u7;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class ThreadInfo implements u7, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f24090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f24091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24093d;

    @Keep
    public ThreadInfo() {
    }

    @Override // com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f24090a = jSONObject.optString("mName");
        this.f24091b = jSONObject.optString("mTrace");
        this.f24092c = jSONObject.optInt("mTid");
        this.f24093d = jSONObject.optInt("mIndex");
    }

    @Override // com.kwai.network.a.u7
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C3139f.a(jSONObject, "mName", this.f24090a);
        C3139f.a(jSONObject, "mTrace", this.f24091b);
        C3139f.a(jSONObject, "mTid", this.f24092c);
        C3139f.a(jSONObject, "mIndex", this.f24093d);
        return jSONObject;
    }
}
