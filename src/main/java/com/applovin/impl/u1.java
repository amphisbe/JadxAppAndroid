package com.applovin.impl;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.impl.C1127w0;
import com.applovin.impl.b7;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class u1 extends v1 {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final b7 f16064q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final Set f16065r0;

    public class a implements C1127w0.b {
        public a() {
        }

        @Override // com.applovin.impl.C1127w0.b
        public void a() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(u1.this.f16111h0 - ((long) (u1.this.f16094Q.getDuration() - u1.this.f16094Q.getCurrentPosition())));
            int iD = u1.this.D();
            HashSet hashSet = new HashSet();
            for (l7 l7Var : new HashSet(u1.this.f16065r0)) {
                if (l7Var.a(seconds, iD)) {
                    hashSet.add(l7Var);
                    u1.this.f16065r0.remove(l7Var);
                }
            }
            u1.this.a(hashSet);
            if (iD >= 25 && iD < 50) {
                u1.this.f16064q0.getAdEventTracker().x();
                return;
            }
            if (iD >= 50 && iD < 75) {
                u1.this.f16064q0.getAdEventTracker().y();
            } else if (iD >= 75) {
                u1.this.f16064q0.getAdEventTracker().C();
            }
        }

        @Override // com.applovin.impl.C1127w0.b
        public boolean b() {
            return !u1.this.f16114k0;
        }
    }

    public u1(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, com.applovin.impl.sdk.k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        HashSet hashSet = new HashSet();
        this.f16065r0 = hashSet;
        b7 b7Var = (b7) bVar;
        this.f16064q0 = b7Var;
        if (b7Var.z1()) {
            ImageView imageViewA = h7.a(b7Var.t1().e(), activity, kVar);
            this.f16102Y = imageViewA;
            imageViewA.setOnClickListener(new Q0(0, this, activity, kVar));
        }
        b7.d dVar = b7.d.VIDEO;
        hashSet.addAll(b7Var.a(dVar, m7.f14716a));
        a(b7.d.IMPRESSION);
        a(dVar, "creativeView");
        b7Var.getAdEventTracker().g();
    }

    private void Y() {
        if (!H() || this.f16065r0.isEmpty()) {
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.k("AppLovinFullscreenActivity", "Firing " + this.f16065r0.size() + " un-fired video progress trackers when video was completed.");
        }
        a(this.f16065r0);
    }

    @Override // com.applovin.impl.v1
    public void E() {
        a(b7.d.VIDEO, "skip");
        this.f16064q0.getAdEventTracker().B();
        super.E();
    }

    @Override // com.applovin.impl.v1
    public void F() {
        super.F();
        b7 b7Var = this.f16064q0;
        if (b7Var != null) {
            b7Var.getAdEventTracker().i();
        }
    }

    @Override // com.applovin.impl.v1
    public void P() {
        long jZ;
        int iS;
        long millis = 0;
        if (this.f16064q0.Y() >= 0 || this.f16064q0.Z() >= 0) {
            if (this.f16064q0.Y() >= 0) {
                jZ = this.f16064q0.Y();
            } else {
                b7 b7Var = this.f16064q0;
                o7 o7VarX1 = b7Var.x1();
                if (o7VarX1 == null || o7VarX1.d() <= 0) {
                    long j = this.f16111h0;
                    if (j > 0) {
                        millis = j;
                    }
                } else {
                    millis = TimeUnit.SECONDS.toMillis(o7VarX1.d());
                }
                if (b7Var.f1() && (iS = (int) b7Var.s()) > 0) {
                    millis += TimeUnit.SECONDS.toMillis(iS);
                }
                jZ = (long) ((((double) this.f16064q0.Z()) / 100.0d) * millis);
            }
            c(jZ);
        }
    }

    @Override // com.applovin.impl.v1
    public void T() {
        super.T();
        b7 b7Var = this.f16064q0;
        if (b7Var != null) {
            b7Var.getAdEventTracker().j();
        }
    }

    @Override // com.applovin.impl.v1
    public void U() {
        Y();
        if (!n7.a(this.f16064q0)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15366c.a("AppLovinFullscreenActivity", "VAST ad does not have valid companion ad - dismissing...");
            }
            a("no_valid_companion_ad");
        } else {
            if (this.f16114k0) {
                return;
            }
            a(b7.d.COMPANION, "creativeView");
            this.f16064q0.getAdEventTracker().w();
            super.U();
        }
    }

    @Override // com.applovin.impl.v1
    public void W() {
        super.W();
        a(b7.d.VIDEO, this.f16110g0 ? "mute" : CampaignEx.JSON_NATIVE_VIDEO_UNMUTE);
        this.f16064q0.getAdEventTracker().b(this.f16110g0);
    }

    @Override // com.applovin.impl.v1
    public void d(long j) {
        super.d(j);
        this.f16064q0.getAdEventTracker().b(TimeUnit.MILLISECONDS.toSeconds(j), a7.e(this.f15365b));
    }

    @Override // com.applovin.impl.v1
    public void g(String str) {
        a(b7.d.ERROR, g7.MEDIA_FILE_ERROR);
        this.f16064q0.getAdEventTracker().b(str);
        super.g(str);
    }

    @Override // com.applovin.impl.r1
    public void t() {
        super.t();
        a(this.f16114k0 ? b7.d.COMPANION : b7.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        this.f16064q0.getAdEventTracker().z();
    }

    @Override // com.applovin.impl.r1
    public void u() {
        super.u();
        a(this.f16114k0 ? b7.d.COMPANION : b7.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
        this.f16064q0.getAdEventTracker().A();
    }

    @Override // com.applovin.impl.v1, com.applovin.impl.r1
    public void w() {
        this.f16107d0.c();
        super.w();
    }

    @Override // com.applovin.impl.v1, com.applovin.impl.r1
    public void x() {
        a((ViewGroup) null);
    }

    private boolean X() {
        return this.f16102Y != null && this.f16064q0.z1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Activity activity, com.applovin.impl.sdk.k kVar, View view) {
        Uri uriC = this.f16064q0.t1().c();
        if (uriC != null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15366c.a("AppLovinFullscreenActivity", "Industry Icon clicked, opening URL: " + uriC);
            }
            a(b7.d.INDUSTRY_ICON_CLICK);
            x6.a(uriC, activity, kVar);
        }
    }

    @Override // com.applovin.impl.v1, com.applovin.impl.r1
    public void a(String str) {
        if (this.f16064q0 != null) {
            a(b7.d.VIDEO, "close");
            a(b7.d.COMPANION, "close");
        }
        super.a(str);
    }

    @Override // com.applovin.impl.v1, com.applovin.impl.r1
    public void a(ViewGroup viewGroup) {
        super.a(viewGroup);
        if (X()) {
            a(b7.d.INDUSTRY_ICON_IMPRESSION);
            this.f16102Y.setVisibility(0);
        }
        this.f16107d0.a("PROGRESS_TRACKING", TimeUnit.SECONDS.toMillis(1L), new a());
        ArrayList arrayList = new ArrayList();
        C1083a c1083a = this.f16095R;
        if (c1083a != null) {
            arrayList.add(new u3(c1083a, FriendlyObstructionPurpose.OTHER, "video stream buffering indicator"));
        }
        com.applovin.impl.adview.g gVar = this.f16096S;
        if (gVar != null) {
            arrayList.add(new u3(gVar, FriendlyObstructionPurpose.CLOSE_AD, "skip button"));
        }
        C1092e0 c1092e0 = this.f16097T;
        if (c1092e0 != null) {
            arrayList.add(new u3(c1092e0, FriendlyObstructionPurpose.OTHER, "countdown clock"));
        }
        ProgressBar progressBar = this.f16100W;
        if (progressBar != null) {
            arrayList.add(new u3(progressBar, FriendlyObstructionPurpose.OTHER, "progress bar"));
        }
        ProgressBar progressBar2 = this.f16101X;
        if (progressBar2 != null) {
            arrayList.add(new u3(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        ImageView imageView = this.f16098U;
        if (imageView != null) {
            arrayList.add(new u3(imageView, FriendlyObstructionPurpose.VIDEO_CONTROLS, "mute button"));
        }
        com.applovin.impl.adview.l lVar = this.f16099V;
        if (lVar != null) {
            arrayList.add(new u3(lVar, FriendlyObstructionPurpose.VIDEO_CONTROLS, "generic webview overlay containing HTML controls"));
        }
        com.applovin.impl.adview.k kVar = this.j;
        if (kVar != null && kVar.a()) {
            com.applovin.impl.adview.k kVar2 = this.j;
            arrayList.add(new u3(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier()));
        }
        this.f16064q0.getAdEventTracker().b(this.f16094Q, arrayList);
    }

    @Override // com.applovin.impl.v1
    public void a(MotionEvent motionEvent, Bundle bundle) {
        a(b7.d.VIDEO_CLICK);
        this.f16064q0.getAdEventTracker().v();
        super.a(motionEvent, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Set set) {
        a(set, g7.UNSPECIFIED);
    }

    private void a(b7.d dVar) {
        a(dVar, g7.UNSPECIFIED);
    }

    private void a(b7.d dVar, String str) {
        a(dVar, str, g7.UNSPECIFIED);
    }

    private void a(b7.d dVar, g7 g7Var) {
        a(dVar, "", g7Var);
    }

    private void a(b7.d dVar, String str, g7 g7Var) {
        a(this.f16064q0.a(dVar, str), g7Var);
    }

    private void a(Set set, g7 g7Var) {
        if (set == null || set.isEmpty()) {
            return;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(this.f16094Q.getCurrentPosition());
        p7 p7VarY1 = this.f16064q0.y1();
        Uri uriD = p7VarY1 != null ? p7VarY1.d() : null;
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.a("AppLovinFullscreenActivity", "Firing " + set.size() + " tracker(s): " + set);
        }
        n7.a(set, seconds, uriD, g7Var, this.f15365b);
    }
}
