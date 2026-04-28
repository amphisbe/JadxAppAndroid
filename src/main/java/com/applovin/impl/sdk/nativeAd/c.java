package com.applovin.impl.sdk.nativeAd;

import androidx.arch.core.util.Function;
import com.applovin.impl.v4;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15843b;

    public /* synthetic */ c(Object obj, int i7) {
        this.f15842a = i7;
        this.f15843b = obj;
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        switch (this.f15842a) {
            case 0:
                return ((AppLovinNativeAdImpl) this.f15843b).lambda$getDirectClickTrackingPostbacks$1((v4) obj);
            case 1:
                return ((AppLovinNativeAdImpl) this.f15843b).lambda$getOpenMeasurementVerificationScriptResources$2((JSONArray) obj);
            default:
                return AppLovinNativeAdImpl.lambda$getOpenMeasurementVerificationScriptResources$3((c) this.f15843b, (v4) obj);
        }
    }
}
