package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNAdInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class p5 extends Lambda implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ KNAdInfo f22980a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(KNAdInfo kNAdInfo) {
        super(1);
        this.f22980a = kNAdInfo;
    }

    @Override // W9.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("campaignId", this.f22980a.campaignId);
        it.put("unitId", this.f22980a.unitId);
        it.put("creativeId", this.f22980a.creativeId);
        it.put("sourceType", this.f22980a.sourceType);
        return J9.A.f4453a;
    }
}
