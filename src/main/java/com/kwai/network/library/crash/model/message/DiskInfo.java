package com.kwai.network.library.crash.model.message;

import androidx.annotation.Keep;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.u7;
import java.io.Serializable;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class DiskInfo implements u7, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f24038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f24039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f24040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f24041d;

    @Keep
    public DiskInfo() {
    }

    @Override // com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f24038a = jSONObject.optDouble("mDataTotalGB");
        this.f24039b = jSONObject.optDouble("mDataAvailableGB");
        this.f24040c = jSONObject.optDouble("mExternalStorageTotalGB");
        this.f24041d = jSONObject.optDouble("mExternalStorageAvailableGB");
    }

    @Override // com.kwai.network.a.u7
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C3139f.a(jSONObject, "mDataTotalGB", this.f24038a);
        C3139f.a(jSONObject, "mDataAvailableGB", this.f24039b);
        C3139f.a(jSONObject, "mExternalStorageTotalGB", this.f24040c);
        C3139f.a(jSONObject, "mExternalStorageAvailableGB", this.f24041d);
        return jSONObject;
    }

    public final String toString() {
        StringBuilder sbB = AbstractC4428f.b("\t总存储空间: ");
        sbB.append(this.f24038a);
        sbB.append(" (GB)\n\t可用存储空间: ");
        sbB.append(this.f24039b);
        sbB.append(" (GB)\n\t总SD卡空间: ");
        sbB.append(this.f24040c);
        sbB.append(" (GB)\n\t可用SD卡空间: ");
        sbB.append(this.f24041d);
        sbB.append(" (GB)\n");
        return sbB.substring(0);
    }
}
