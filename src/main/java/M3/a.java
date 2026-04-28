package M3;

import android.app.Activity;
import com.bumptech.glide.d;
import com.example.shortsky.ad.model.AdInfoModel;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements N3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N3.a f5626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f5627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f5628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5629e;

    public /* synthetic */ a(N3.a aVar, Activity activity, String str, int i7, int i9) {
        this.f5625a = i9;
        this.f5626b = aVar;
        this.f5627c = activity;
        this.f5628d = str;
        this.f5629e = i7;
    }

    @Override // N3.a
    public final void f(AdInfoModel ad) {
        switch (this.f5625a) {
            case 0:
                Intrinsics.checkNotNullParameter(ad, "ad");
                ad.setZhanshi(true);
                b.b();
                this.f5626b.f(ad);
                break;
            default:
                d.n0(ad);
                break;
        }
    }

    @Override // N3.a
    public final void o(AdInfoModel adInfoModel, boolean z3) {
        switch (this.f5625a) {
            case 0:
                d.i0(adInfoModel);
                break;
            default:
                d.i0(adInfoModel);
                break;
        }
    }

    @Override // N3.a
    public final void q(AdInfoModel model, String errMsg) {
        Activity activity = this.f5627c;
        N3.a aVar = this.f5626b;
        String str = this.f5628d;
        int i7 = this.f5629e;
        int i9 = this.f5625a;
        Intrinsics.checkNotNullParameter(errMsg, "error");
        switch (i9) {
            case 0:
                String msg = "onAdError = [" + errMsg + "]";
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/logAdError", ITTVideoEngineEventSource.KEY_TAG);
                b.f5631b = false;
                if (model != null) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new O3.a(model, 4, errMsg, null), 3);
                }
                b.c(i7 + 1, aVar, activity, str);
                break;
            default:
                String msg2 = "预加载插屏失败 : " + errMsg;
                Intrinsics.checkNotNullParameter(msg2, "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/logAdError", ITTVideoEngineEventSource.KEY_TAG);
                if (model != null) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new O3.a(model, 4, errMsg, null), 3);
                }
                boolean z3 = b.f5630a;
                b.d(i7 + 1, aVar, activity, str);
                break;
        }
    }

    @Override // N3.a
    public final void r(AdInfoModel ad) {
        switch (this.f5625a) {
            case 0:
                Intrinsics.checkNotNullParameter(ad, "ad");
                this.f5626b.r(ad);
                break;
            default:
                d.j0(ad);
                break;
        }
    }

    @Override // N3.a
    public final void t(AdInfoModel model) {
        switch (this.f5625a) {
            case 0:
                Intrinsics.checkNotNullParameter(model, "ad");
                b.f5631b = false;
                b.b();
                model.setWancheng(true);
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(" ", "errMsg");
                AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new O3.a(model, 4, " ", null), 3);
                this.f5626b.t(model);
                break;
            default:
                d.h0(model);
                break;
        }
    }

    @Override // N3.a
    public final void v(AdInfoModel ad) {
        switch (this.f5625a) {
            case 0:
                Intrinsics.checkNotNullParameter(ad, "ad");
                ad.setLaqu(true);
                b.f5631b = true;
                this.f5626b.v(ad);
                break;
            default:
                Intrinsics.checkNotNullParameter(ad, "ad");
                ad.setLaqu(true);
                String msg = "预加载插屏成功 :" + ad;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/preLoadAd", ITTVideoEngineEventSource.KEY_TAG);
                N3.a aVar = this.f5626b;
                if (aVar != null) {
                    aVar.v(ad);
                }
                break;
        }
    }

    @Override // N3.a
    public final void w(AdInfoModel ad) {
        switch (this.f5625a) {
            case 0:
                Intrinsics.checkNotNullParameter(ad, "ad");
                ad.setClick(true);
                this.f5626b.w(ad);
                break;
            default:
                d.g0(ad);
                break;
        }
    }
}
