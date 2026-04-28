package F0;

import C1.C0357c;
import Pb.AbstractC0616y;
import Pb.InterfaceC0602j;
import Pb.InterfaceC0615x;
import R0.InterfaceC0623f;
import android.content.Context;
import android.util.Log;
import android.view.Display;
import android.view.Surface;
import androidx.arch.core.util.Function;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.HiddenActivity;
import com.applovin.impl.sdk.c;
import com.applovin.impl.v4;
import com.facebook.internal.InterfaceC3010q;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.tasks.OnSuccessListener;
import com.kwai.network.a.an;
import com.kwai.network.a.b0;
import com.kwai.network.a.oo;
import com.kwai.network.a.p6;
import com.kwai.network.a.ps;
import com.kwai.network.a.qo;
import com.kwai.network.a.ts;
import com.kwai.network.a.xo;
import com.kwai.network.a.yn;
import com.kwai.network.a.z6;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngineImpl;
import com.vungle.ads.internal.Constants;
import f.C3410a;
import f.InterfaceC3411b;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;
import p6.InterfaceC4215d;
import y0.C4651m;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements A0.k, A0.l, OnPaidEventListener, J0.v, InterfaceC4215d, O4.i, InterfaceC0615x, InterfaceC0623f, l5.d, OnSuccessListener, Function, c.b, InterfaceC3010q, InterfaceC3411b, b0.a.InterfaceC0194a, b0.a.d, an, yn.b, p6, z6, VideoSurface.OnSetSurfaceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2839b;

    public /* synthetic */ r(Object obj, int i7) {
        this.f2838a = i7;
        this.f2839b = obj;
    }

    @Override // com.kwai.network.a.p6
    public void a() {
        ts.a((ps) this.f2839b);
    }

    @Override // l5.d
    public Object apply(Object obj) {
        switch (this.f2838a) {
            case 12:
                X6.G g10 = (X6.G) obj;
                ((A4.i) this.f2839b).getClass();
                String strB = X6.H.f8344b.B(g10);
                Intrinsics.checkNotNullExpressionValue(strB, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)");
                g10.getClass();
                Log.d("EventGDTLogger", "Session Event Type: SESSION_START");
                byte[] bytes = strB.getBytes(AbstractC3930a.f34522a);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                return bytes;
            default:
                return com.applovin.impl.sdk.ad.b.a((com.applovin.impl.sdk.ad.e) this.f2839b, (v4) obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0118  */
    @Override // O4.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.io.File r20) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.r.b(java.io.File):void");
    }

    @Override // A0.l
    public void c(Object obj, C4651m c4651m) {
        ((y0.M) obj).onEvents((y0.P) this.f2839b, new y0.N(c4651m));
    }

    @Override // Pb.InterfaceC0615x
    public AbstractC0616y create(InterfaceC0602j it) {
        byte[] bArr = Qb.c.f6778a;
        AbstractC0616y this_asFactory = (AbstractC0616y) this.f2839b;
        Intrinsics.checkNotNullParameter(this_asFactory, "$this_asFactory");
        Intrinsics.checkNotNullParameter(it, "it");
        return this_asFactory;
    }

    @Override // R0.InterfaceC0623f
    public long d(long j) {
        R0.s sVar = (R0.s) this.f2839b;
        return A0.A.k((j * ((long) sVar.f6884e)) / 1000000, 0L, sVar.j - 1);
    }

    @Override // J0.v
    public int e(Object obj) {
        try {
            return ((J0.n) obj).c((C4655q) this.f2839b) ? 1 : 0;
        } catch (J0.t unused) {
            return -1;
        }
    }

    @Override // com.facebook.internal.InterfaceC3010q
    public void f(boolean z3) {
        String str = (String) this.f2839b;
        if (z3) {
            try {
                Z4.a aVar = new Z4.a(str);
                if ((aVar.f8762b == null || aVar.f8763c == null) ? false : true) {
                    Yb.d.l0(aVar.f8761a, aVar.toString());
                }
            } catch (Exception unused) {
            }
        }
    }

    public void g(Display display) {
        P0.m mVar = (P0.m) this.f2839b;
        mVar.getClass();
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            mVar.k = refreshRate;
            mVar.f6259l = (refreshRate * 80) / 100;
        } else {
            Log.w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            mVar.k = -9223372036854775807L;
            mVar.f6259l = -9223372036854775807L;
        }
    }

    @Override // A0.k
    public void invoke(Object obj) {
        ((y0.M) obj).onMediaMetadataChanged((y0.C) this.f2839b);
    }

    @Override // f.InterfaceC3411b
    public void onActivityResult(Object obj) {
        C0357c tmp0 = (C0357c) this.f2839b;
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke((C3410a) obj);
    }

    @Override // com.google.android.gms.ads.OnPaidEventListener
    public void onPaidEvent(AdValue adValue) {
        String adUnitId;
        H3.d this$0 = (H3.d) this.f2839b;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adValue, "adValue");
        InterstitialAd interstitialAd = this$0.f3804a;
        if (interstitialAd != null) {
            O3.c.a(adValue, this$0.f3805b, interstitialAd.getResponseInfo());
        }
        InterstitialAd interstitialAd2 = this$0.f3804a;
        if (interstitialAd2 == null || (adUnitId = interstitialAd2.getAdUnitId()) == null) {
            adUnitId = "";
        }
        InterstitialAd interstitialAd3 = this$0.f3804a;
        O3.c.c(Constants.PLACEMENT_TYPE_INTERSTITIAL, adUnitId, interstitialAd3 != null ? interstitialAd3.getResponseInfo() : null, adValue);
    }

    @Override // com.ss.texturerender.VideoSurface.OnSetSurfaceListener
    public int onSetSurface(VideoSurface videoSurface, Surface surface) {
        return ((TTVideoEngineImpl) this.f2839b).lambda$setupTextureRender$2(videoSurface, surface);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        Object obj2 = this.f2839b;
        switch (this.f2838a) {
            case 13:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$0((Y.d) obj2, obj);
                break;
            case 14:
                int i7 = HiddenActivity.f9721c;
                Y.f tmp0 = (Y.f) obj2;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                tmp0.invoke(obj);
                break;
            case 15:
                int i9 = HiddenActivity.f9721c;
                Y.f tmp02 = (Y.f) obj2;
                Intrinsics.checkNotNullParameter(tmp02, "$tmp0");
                tmp02.invoke(obj);
                break;
            case 16:
                int i10 = HiddenActivity.f9721c;
                Y.f tmp03 = (Y.f) obj2;
                Intrinsics.checkNotNullParameter(tmp03, "$tmp0");
                tmp03.invoke(obj);
                break;
            default:
                int i11 = HiddenActivity.f9721c;
                Y.f tmp04 = (Y.f) obj2;
                Intrinsics.checkNotNullParameter(tmp04, "$tmp0");
                tmp04.invoke(obj);
                break;
        }
    }

    @Override // com.kwai.network.a.an
    public void a(int i7, float[] fArr) {
        ((oo) this.f2839b).a(i7, fArr);
    }

    @Override // com.kwai.network.a.yn.b
    public void a(long j, long j9, long j10) {
        ((qo) this.f2839b).a(j, j9, j10);
    }

    @Override // com.applovin.impl.sdk.c.b
    public void a(c.a aVar) {
        ((com.applovin.impl.sdk.d) this.f2839b).c(aVar);
    }

    @Override // com.kwai.network.a.z6
    public void a(Object obj) {
        ((xo) this.f2839b).a((AllianceSwitchModel) obj);
    }

    @Override // p6.InterfaceC4215d
    public Object a(Ba.d dVar) {
        return new N6.d((Context) dVar.a(Context.class), ((k6.g) dVar.a(k6.g.class)).d(), dVar.f(p6.q.a(N6.e.class)), dVar.d(V6.b.class), (Executor) dVar.g((p6.q) this.f2839b));
    }
}
