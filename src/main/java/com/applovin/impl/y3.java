package com.applovin.impl;

import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.InteractionType;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.adsession.media.Position;
import com.iab.omid.library.applovin.adsession.media.VastProperties;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class y3 extends s3 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final /* synthetic */ boolean f16372p = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b7 f16373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f16374i;
    private MediaEvents j;
    private final VastProperties k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicBoolean f16375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AtomicBoolean f16376m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AtomicBoolean f16377n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AtomicBoolean f16378o;

    public y3(b7 b7Var) {
        super(b7Var);
        this.f16374i = new AtomicBoolean();
        this.f16375l = new AtomicBoolean();
        this.f16376m = new AtomicBoolean();
        this.f16377n = new AtomicBoolean();
        this.f16378o = new AtomicBoolean();
        this.f16373h = b7Var;
        float fU1 = b7Var.u1();
        if (b7Var.u1() == -1) {
            this.k = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        } else {
            this.k = VastProperties.createVastPropertiesForSkippableMedia(fU1, true, Position.STANDALONE);
        }
    }

    public void A() {
        b("track resumed", new V0(this, 8));
    }

    public void B() {
        b("track skipped", new V0(this, 2));
    }

    public void C() {
        if (this.f16378o.compareAndSet(false, true)) {
            b("track third quartile", new V0(this, 7));
        }
    }

    @Override // com.applovin.impl.s3
    public AdSessionContext a(WebView webView) {
        if (!f16372p && this.f16373h.n1() == null) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        for (c7 c7Var : this.f16373h.n1().b()) {
            List<i7> listC = c7Var.c();
            if (listC.isEmpty()) {
                n7.a(c7Var.b(), g7.FAILED_TO_LOAD_RESOURCE, this.f15454b);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (i7 i7Var : listC) {
                    if (CampaignEx.KEY_OMID.equalsIgnoreCase(i7Var.b())) {
                        arrayList2.add(i7Var);
                    }
                }
                if (arrayList2.isEmpty()) {
                    n7.a(c7Var.b(), g7.API_FRAMEWORK_OR_LANGUAGE_TYPE_NOT_SUPPORTED, this.f15454b);
                } else {
                    ArrayList<URL> arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList3.add(new URL(((i7) it.next()).c()));
                        } catch (Throwable th) {
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f15455c.a(this.f15456d, "Failed to parse JavaScript resource url", th);
                            }
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        n7.a(c7Var.b(), g7.FAILED_TO_LOAD_RESOURCE, this.f15454b);
                    } else {
                        String strE = c7Var.e();
                        String strD = c7Var.d();
                        if (!StringUtils.isValidString(strE) || StringUtils.isValidString(strD)) {
                            for (URL url : arrayList3) {
                                arrayList.add(StringUtils.isValidString(strE) ? VerificationScriptResource.createVerificationScriptResourceWithParameters(strD, url, strE) : VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                            }
                        } else {
                            n7.a(c7Var.b(), g7.FAILED_TO_LOAD_RESOURCE, this.f15454b);
                        }
                    }
                }
            }
        }
        String strA = this.f15454b.d0().a();
        if (TextUtils.isEmpty(strA)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15455c.b(this.f15456d, "JavaScript SDK content not loaded successfully");
            }
            return null;
        }
        try {
            return AdSessionContext.createNativeAdSessionContext(this.f15454b.d0().b(), strA, arrayList, this.f16373h.getOpenMeasurementContentUrl(), this.f16373h.getOpenMeasurementCustomReferenceData());
        } catch (Throwable th2) {
            if (!com.applovin.impl.sdk.o.a()) {
                return null;
            }
            this.f15455c.a(this.f15456d, "Failed to create ad session context", th2);
            return null;
        }
    }

    public void b(final float f5, final boolean z3) {
        if (this.f16375l.compareAndSet(false, true)) {
            b("track started", new Runnable() { // from class: com.applovin.impl.W0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13475a.a(f5, z3);
                }
            });
        }
    }

    @Override // com.applovin.impl.s3
    public void h() {
        b("track loaded", new V0(this, 6));
    }

    public void v() {
        b("track clicked", new V0(this, 0));
    }

    public void w() {
        b("track completed", new V0(this, 9));
    }

    public void x() {
        if (this.f16376m.compareAndSet(false, true)) {
            b("track first quartile", new V0(this, 10));
        }
    }

    public void y() {
        if (this.f16377n.compareAndSet(false, true)) {
            b("track midpoint", new V0(this, 1));
        }
    }

    public void z() {
        b("track paused", new V0(this, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        this.j.bufferFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        this.j.bufferStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        this.j.adUserInteraction(InteractionType.CLICK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.j.complete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        this.j.firstQuartile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        this.f15459g.loaded(this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        this.j.midpoint();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        this.j.pause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        this.j.resume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        this.j.skipped();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        this.j.thirdQuartile();
    }

    public void i() {
        if (this.f16374i.compareAndSet(true, false)) {
            b("buffer finished", new V0(this, 3));
        }
    }

    public void j() {
        if (this.f16374i.compareAndSet(false, true)) {
            b("buffer started", new V0(this, 4));
        }
    }

    public void b(boolean z3) {
        b("track volume changed", new H0.k(1, this, z3));
    }

    @Override // com.applovin.impl.s3
    public AdSessionConfiguration a() {
        try {
            CreativeType creativeType = CreativeType.VIDEO;
            ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
            Owner owner = Owner.NATIVE;
            return AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15455c.a(this.f15456d, "Failed to create ad session configuration", th);
            }
            return null;
        }
    }

    @Override // com.applovin.impl.s3
    public void a(AdSession adSession) {
        try {
            this.j = MediaEvents.createMediaEvents(adSession);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15455c.a(this.f15456d, "Failed to create media events", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(float f5, boolean z3) {
        this.j.start(f5, z3 ? 0.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z3) {
        this.j.volumeChange(z3 ? 0.0f : 1.0f);
    }
}
