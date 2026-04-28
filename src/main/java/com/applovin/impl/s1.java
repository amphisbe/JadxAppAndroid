package com.applovin.impl;

import android.app.Activity;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.impl.r5;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class s1 extends r1 {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final t1 f15449N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private C1088c0 f15450O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private long f15451P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final AtomicBoolean f15452Q;

    public s1(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, com.applovin.impl.sdk.k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.f15449N = new t1(this.f15364a, this.f15367d, this.f15365b);
        this.f15452Q = new AtomicBoolean();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.a("AppLovinFullscreenActivity", "Marking ad as fully watched");
        }
        this.f15452Q.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H() {
        this.f15378q = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        ArrayList arrayList = new ArrayList();
        com.applovin.impl.adview.g gVar = this.k;
        if (gVar != null) {
            arrayList.add(new u3(gVar, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        com.applovin.impl.adview.k kVar = this.j;
        if (kVar != null && kVar.a()) {
            com.applovin.impl.adview.k kVar2 = this.j;
            arrayList.add(new u3(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier()));
        }
        this.f15364a.getAdEventTracker().b(this.f15372i, arrayList);
    }

    @Override // com.applovin.impl.r1
    public void B() {
        this.f15449N.a(this.f15373l);
        this.f15378q = SystemClock.elapsedRealtime();
        this.f15452Q.set(true);
    }

    public void J() {
        long jZ;
        long millis = 0;
        if (this.f15364a.Y() >= 0 || this.f15364a.Z() >= 0) {
            if (this.f15364a.Y() >= 0) {
                jZ = this.f15364a.Y();
            } else {
                if (this.f15364a.f1()) {
                    int iP1 = (int) ((com.applovin.impl.sdk.ad.a) this.f15364a).p1();
                    if (iP1 > 0) {
                        millis = TimeUnit.SECONDS.toMillis(iP1);
                    } else {
                        int iS = (int) this.f15364a.s();
                        if (iS > 0) {
                            millis = TimeUnit.SECONDS.toMillis(iS);
                        }
                    }
                }
                jZ = (long) ((((double) this.f15364a.Z()) / 100.0d) * millis);
            }
            c(jZ);
        }
    }

    @Override // com.applovin.impl.c2.a
    public void a() {
    }

    @Override // com.applovin.impl.c2.a
    public void b() {
    }

    @Override // com.applovin.impl.r1
    public void f() {
        super.f();
        B();
    }

    @Override // com.applovin.impl.r1
    public void g() {
        super.g();
        B();
    }

    @Override // com.applovin.impl.r1
    public void n() {
        super.a(E(), false, F(), -2L);
    }

    @Override // com.applovin.impl.r1
    public void w() {
    }

    @Override // com.applovin.impl.r1
    public void x() {
        a((ViewGroup) null);
    }

    @Override // com.applovin.impl.r1
    public void y() {
        super.y();
        this.f15452Q.set(true);
    }

    private long D() {
        com.applovin.impl.sdk.ad.b bVar = this.f15364a;
        if (!(bVar instanceof com.applovin.impl.sdk.ad.a)) {
            return 0L;
        }
        float fP1 = ((com.applovin.impl.sdk.ad.a) bVar).p1();
        if (fP1 <= 0.0f) {
            fP1 = this.f15364a.s();
        }
        return (long) ((((double) this.f15364a.I()) / 100.0d) * a7.c(fP1));
    }

    private int E() {
        C1088c0 c1088c0;
        int iMin = 100;
        if (i()) {
            if (!F() && (c1088c0 = this.f15450O) != null) {
                iMin = (int) Math.min(100.0d, ((this.f15451P - c1088c0.b()) / this.f15451P) * 100.0d);
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f15366c.a("AppLovinFullscreenActivity", "Ad engaged at " + iMin + "%");
            }
        }
        return iMin;
    }

    public boolean F() {
        if (!(this.f15361K && this.f15364a.j1()) && i()) {
            return this.f15452Q.get();
        }
        return true;
    }

    @Override // com.applovin.impl.r1
    public void a(ViewGroup viewGroup) {
        this.f15449N.a(this.k, this.j, this.f15372i, viewGroup);
        if (a(false)) {
            return;
        }
        com.applovin.impl.adview.k kVar = this.j;
        if (kVar != null) {
            kVar.b();
        }
        this.f15372i.renderAd(this.f15364a);
        a("javascript:al_onPoststitialShow();", this.f15364a.H());
        if (i()) {
            long jD = D();
            this.f15451P = jD;
            if (jD > 0) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f15366c.a("AppLovinFullscreenActivity", Z1.a.g(this.f15451P, "ms...", new StringBuilder("Scheduling timer for ad fully watched in ")));
                }
                final int i7 = 0;
                this.f15450O = C1088c0.a(this.f15451P, this.f15365b, new Runnable(this) { // from class: com.applovin.impl.L0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ s1 f13424b;

                    {
                        this.f13424b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i7) {
                            case 0:
                                this.f13424b.G();
                                break;
                            case 1:
                                this.f13424b.H();
                                break;
                            default:
                                this.f13424b.I();
                                break;
                        }
                    }
                });
            }
        }
        if (this.k != null) {
            if (this.f15364a.s() >= 0) {
                final int i9 = 1;
                a(this.k, this.f15364a.s(), new Runnable(this) { // from class: com.applovin.impl.L0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ s1 f13424b;

                    {
                        this.f13424b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i9) {
                            case 0:
                                this.f13424b.G();
                                break;
                            case 1:
                                this.f13424b.H();
                                break;
                            default:
                                this.f13424b.I();
                                break;
                        }
                    }
                });
            } else {
                this.k.setVisibility(0);
            }
        }
        J();
        final int i10 = 2;
        this.f15365b.q0().a(new f6(this.f15365b, "updateMainViewOM", new Runnable(this) { // from class: com.applovin.impl.L0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ s1 f13424b;

            {
                this.f13424b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        this.f13424b.G();
                        break;
                    case 1:
                        this.f13424b.H();
                        break;
                    default:
                        this.f13424b.I();
                        break;
                }
            }
        }), r5.b.OTHER, TimeUnit.SECONDS.toMillis(1L));
        q();
        super.c(a7.e(this.f15365b));
    }

    @Override // com.applovin.impl.r1
    public void b(long j) {
    }

    @Override // com.applovin.impl.r1
    public void a(String str) {
        if (!((Boolean) this.f15365b.a(l4.f14526l6)).booleanValue()) {
            com.applovin.impl.sdk.ad.b bVar = this.f15364a;
            if (bVar != null) {
                bVar.a(str);
            }
            n();
        }
        C1088c0 c1088c0 = this.f15450O;
        if (c1088c0 != null) {
            c1088c0.a();
            this.f15450O = null;
        }
        super.a(str);
    }
}
