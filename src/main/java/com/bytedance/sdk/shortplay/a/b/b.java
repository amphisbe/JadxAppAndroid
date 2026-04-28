package com.bytedance.sdk.shortplay.a.b;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.shortplay.a.g;
import com.mbridge.msdk.video.bt.component.e;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f18757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f18758c;

    public b(String str, JSONObject jSONObject) {
        this.f18756a = str;
        this.f18757b = jSONObject;
    }

    @Nullable
    public final String a() {
        if (this.f18758c == null) {
            JSONObject jSONObject = this.f18757b;
            if (jSONObject == null) {
                return null;
            }
            String string = jSONObject.toString();
            if (string.isEmpty()) {
                return null;
            }
            String strC = g.c(string);
            if (TextUtils.isEmpty(strC)) {
                return null;
            }
            this.f18758c = e.i(new StringBuilder(), this.f18756a, strC);
        }
        return this.f18758c;
    }
}
