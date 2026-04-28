package com.bytedance.sdk.shortplay.a.a;

import com.bytedance.sdk.shortplay.a.i;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public interface h extends PSSDK.ShortPlayDetailPageListener {
    void a(i iVar);

    void a(i iVar, PSSDK.ShortPlayBlockResultListener shortPlayBlockResultListener);

    void a(JSONObject jSONObject);

    int b(i iVar);

    long c(i iVar);

    void c();

    String d();

    boolean e();

    ShortPlayFragment f();

    boolean g();
}
