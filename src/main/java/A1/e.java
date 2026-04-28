package A1;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.TopicsManager;
import com.google.android.gms.ads.MobileAds;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f89b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(TopicsManager topicsManager, int i7) {
        super(topicsManager);
        this.f89b = i7;
    }

    @Override // A1.g
    public GetTopicsRequest a(a request) {
        switch (this.f89b) {
            case 1:
                Intrinsics.checkNotNullParameter(request, "request");
                GetTopicsRequest.Builder builderC = d.c();
                request.getClass();
                GetTopicsRequest getTopicsRequestBuild = builderC.setAdsSdkName(MobileAds.ERROR_DOMAIN).setShouldRecordObservation(request.f84a).build();
                Intrinsics.checkNotNullExpressionValue(getTopicsRequestBuild, "Builder()\n            .s…ion)\n            .build()");
                return getTopicsRequestBuild;
            default:
                return super.a(request);
        }
    }
}
