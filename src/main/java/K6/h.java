package k6;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f33948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f33949g;

    public h(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Preconditions.checkState(!Strings.isEmptyOrWhitespace(str), "ApplicationId must be set.");
        this.f33944b = str;
        this.f33943a = str2;
        this.f33945c = str3;
        this.f33946d = str4;
        this.f33947e = str5;
        this.f33948f = str6;
        this.f33949g = str7;
    }

    public static h a(Context context) {
        StringResourceValueReader stringResourceValueReader = new StringResourceValueReader(context);
        String string = stringResourceValueReader.getString("google_app_id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new h(string, stringResourceValueReader.getString("google_api_key"), stringResourceValueReader.getString("firebase_database_url"), stringResourceValueReader.getString("ga_trackingId"), stringResourceValueReader.getString("gcm_defaultSenderId"), stringResourceValueReader.getString("google_storage_bucket"), stringResourceValueReader.getString("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Objects.equal(this.f33944b, hVar.f33944b) && Objects.equal(this.f33943a, hVar.f33943a) && Objects.equal(this.f33945c, hVar.f33945c) && Objects.equal(this.f33946d, hVar.f33946d) && Objects.equal(this.f33947e, hVar.f33947e) && Objects.equal(this.f33948f, hVar.f33948f) && Objects.equal(this.f33949g, hVar.f33949g);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f33944b, this.f33943a, this.f33945c, this.f33946d, this.f33947e, this.f33948f, this.f33949g);
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("applicationId", this.f33944b).add("apiKey", this.f33943a).add("databaseUrl", this.f33945c).add("gcmSenderId", this.f33947e).add("storageBucket", this.f33948f).add("projectId", this.f33949g).toString();
    }
}
