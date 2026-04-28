package com.kwai.network.a;

import android.text.TextUtils;
import com.kwai.network.a.c0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class ap {
    public final c0.c a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> mapA = r5.a(K9.w.f4882a, o5.f22900a.a(""), null);
        Intrinsics.checkNotNullExpressionValue(mapA, "ParamsHelper.buildCommon…ackId.generate(\"\"), null)");
        linkedHashMap.putAll(mapA);
        s5 rewardRequest = new s5();
        rewardRequest.f23368d = w5.f23567b;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) entry.getKey())) {
                rewardRequest.f23367c.put((String) entry.getKey(), entry.getValue());
            }
        }
        Intrinsics.checkNotNullExpressionValue(rewardRequest, "rewardRequest");
        return rewardRequest;
    }
}
