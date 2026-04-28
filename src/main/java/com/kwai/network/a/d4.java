package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNPackInfo;
import j8.C3712c;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class d4<T> implements z6<KNAdInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f4 f21908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3712c f21909b;

    public d4(f4 f4Var, C3712c c3712c) {
        this.f21908a = f4Var;
        this.f21909b = c3712c;
    }

    @Override // com.kwai.network.a.z6
    public void a(KNAdInfo kNAdInfo) throws JSONException {
        KNPackInfo.VideoInfo videoInfo;
        KNPackInfo.VideoInfo.CDN cdn;
        KNAdInfo response = kNAdInfo;
        gc.a("KwaiInterstitialAdLoader", "loadAd finish" + response);
        KNPackInfo kNPackInfo = response.knPackInfo;
        String str = null;
        String str2 = kNPackInfo != null ? kNPackInfo.riaidBase64Str : null;
        boolean z3 = str2 == null || str2.length() == 0;
        i4.f22338a.a(this.f21908a.f22056a, Long.valueOf(response.creativeId), true, !z3, !z3 ? "load success" : "riaid is not valid，empty");
        g4 g4Var = g4.f22139a;
        g4Var.b(this.f21908a.f22056a, "interstitial request success");
        f4 f4Var = this.f21908a;
        Intrinsics.checkNotNullExpressionValue(response, "response");
        p3 p3Var = new p3(new h4(response, this.f21908a.f22058c, this.f21909b));
        f4 f4Var2 = this.f21908a;
        f4Var2.f22058c.f35035a.onAdLoadSuccess(f4Var2.f22056a, p3Var);
        f4Var.f22057b = p3Var;
        String str3 = this.f21908a.f22056a;
        KNPackInfo kNPackInfo2 = response.knPackInfo;
        if (kNPackInfo2 != null && (videoInfo = kNPackInfo2.videoInfo) != null && (cdn = videoInfo.cdn) != null) {
            str = cdn.url;
        }
        if (str == null || str.length() == 0) {
            g4Var.a(str3, "video preload url is null or empty");
            return;
        }
        try {
            g4Var.b(str3, "tryPreloadVideo url = " + str);
            a0 a0Var = (a0) ServiceManager.get(a0.class);
            if (a0Var != null) {
                a0Var.a(ServiceManager.getContext(), str, 0L);
            }
        } catch (Exception e2) {
            g4.f22139a.a(str3, "tryPreloadVideo Fail", e2);
        }
    }
}
