package H3;

import android.app.Activity;
import android.app.Application;
import com.example.shortsky.ad.model.AdInfoModel;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.appopen.AppOpenAd;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements N3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AdInfoModel f3810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AppOpenAd f3811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3814e;

    @Override // N3.b
    public final void a(Activity context, N3.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.f3813d) {
            y2.g.a("The app open ad is already showing.");
            return;
        }
        if (this.f3811b == null || new Date().getTime() - this.f3814e >= 14400000) {
            y2.g.a("The app open ad is not ready yet.");
            AdInfoModel adInfoModel = this.f3810a;
            if (adInfoModel != null) {
                aVar.q(adInfoModel, "The app open ad is not ready yet");
                return;
            }
            return;
        }
        AppOpenAd appOpenAd = this.f3811b;
        if (appOpenAd != null) {
            appOpenAd.setFullScreenContentCallback(new a(2, this, aVar));
        }
        this.f3813d = true;
        AppOpenAd appOpenAd2 = this.f3811b;
        if (appOpenAd2 != null) {
            appOpenAd2.show(context);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.String] */
    @Override // N3.b
    public final void b(Application context, AdInfoModel adInfo, N6.e eVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        if (c()) {
            eVar.q(adInfo, "hasAd");
            return;
        }
        if (this.f3812c) {
            return;
        }
        this.f3812c = true;
        this.f3810a = adInfo;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = adInfo.getCode();
        AdRequest adRequestBuild = new AdRequest.Builder().build();
        Intrinsics.checkNotNullExpressionValue(adRequestBuild, "build(...)");
        AppOpenAd.load(context, (String) objectRef.element, adRequestBuild, new e(this, eVar, adInfo, objectRef));
    }

    @Override // N3.b
    public final boolean c() {
        AppOpenAd appOpenAd = this.f3811b;
        return (appOpenAd == null || appOpenAd == null || new Date().getTime() - this.f3814e >= 14400000) ? false : true;
    }
}
