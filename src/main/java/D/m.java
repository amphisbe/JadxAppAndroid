package D;

import F0.C0456c;
import F0.C0457d;
import F0.T;
import F0.V;
import android.view.View;
import com.applovin.impl.sdk.i;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.kwai.network.a.ms;
import com.ss.ttvideoengine.TTVideoEngineImpl;
import com.ss.ttvideoengine.strategy.StrategyManager;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1131c;

    public /* synthetic */ m(int i7, int i9, Object obj) {
        this.f1129a = i9;
        this.f1131c = obj;
        this.f1130b = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1129a) {
            case 0:
                ((b) this.f1131c).g(this.f1130b);
                break;
            case 1:
                C0457d c0457d = ((C0456c) this.f1131c).f2753b;
                c0457d.getClass();
                int i7 = this.f1130b;
                if (i7 == -3 || i7 == -2) {
                    if (i7 == -2) {
                        T t10 = c0457d.f2756c;
                        if (t10 != null) {
                            V v10 = t10.f2706a;
                            boolean zF0 = v10.F0();
                            v10.K0(0, zF0 ? 2 : 1, zF0);
                        }
                        c0457d.b(2);
                    } else {
                        c0457d.b(3);
                    }
                } else if (i7 == -1) {
                    T t11 = c0457d.f2756c;
                    if (t11 != null) {
                        V v11 = t11.f2706a;
                        boolean zF02 = v11.F0();
                        v11.K0(-1, zF02 ? 2 : 1, zF02);
                    }
                    c0457d.a();
                } else if (i7 == 1) {
                    c0457d.b(1);
                    T t12 = c0457d.f2756c;
                    if (t12 != null) {
                        V v12 = t12.f2706a;
                        v12.K0(1, 1, v12.F0());
                    }
                } else {
                    AbstractC4549a.m(38, i7, "Unknown focus change type: ", "AudioFocusManager");
                }
                break;
            case 2:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f1131c;
                View view = (View) sideSheetBehavior.f20309p.get();
                if (view != null) {
                    sideSheetBehavior.z(view, this.f1130b, false);
                }
                break;
            case 3:
                ((com.applovin.impl.adview.a) this.f1131c).a(this.f1130b);
                break;
            case 4:
                ((i.a) this.f1131c).a(this.f1130b);
                break;
            case 5:
                ((MaxAdPlacer) this.f1131c).a(this.f1130b);
                break;
            case 6:
                ((ms) this.f1131c).a(this.f1130b);
                break;
            case 7:
                ((TTVideoEngineImpl) this.f1131c).lambda$_renderStart$10(this.f1130b);
                break;
            default:
                ((StrategyManager) this.f1131c).lambda$preload$8(this.f1130b);
                break;
        }
    }
}
