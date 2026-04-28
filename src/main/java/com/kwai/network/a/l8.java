package com.kwai.network.a;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class l8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f22585a = new JSONObject();

    public final void a(String str, Object obj) {
        try {
            this.f22585a.put(str, obj);
        } catch (Throwable th) {
            gc.b(th);
        }
    }

    public String toString() {
        return this.f22585a.toString();
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str2) || str2.length() > 100) {
            gc.a("AdExceptionCollector", "string value to long ,max is 100");
        } else {
            a(str, (Object) str2);
        }
    }
}
