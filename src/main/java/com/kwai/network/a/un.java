package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class un implements dl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final dn f23436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23437b;

    public un(@NonNull dn dnVar, String str) {
        this.f23436a = dnVar;
        this.f23437b = str;
    }

    @Override // com.kwai.network.a.dl
    public void a(@NonNull String str, @NonNull JSONObject jSONObject) {
        if (!TextUtils.isEmpty(this.f23437b)) {
            C3139f.a(jSONObject, "template_name", this.f23437b);
        }
        this.f23436a.a(str, jSONObject);
    }
}
