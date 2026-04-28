package com.iab.omid.library.applovin.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.applovin.internal.c;
import com.iab.omid.library.applovin.internal.e;
import com.iab.omid.library.applovin.internal.f;
import com.iab.omid.library.applovin.internal.i;
import com.iab.omid.library.applovin.publisher.AdSessionStatePublisher;
import com.iab.omid.library.applovin.publisher.b;
import com.iab.omid.library.applovin.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdSessionContext f20747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionConfiguration f20748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f20749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.applovin.weakreference.a f20750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AdSessionStatePublisher f20751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f20752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f20753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20755i;
    private boolean j;
    private PossibleObstructionListener k;

    public a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f20755i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        if (this.f20753g) {
            return;
        }
        this.f20749c.a(view, friendlyObstructionPurpose, str);
    }

    public String c() {
        return this.f20754h;
    }

    public AdSessionStatePublisher d() {
        return this.f20751e;
    }

    public View e() {
        return this.f20750d.get();
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f20753g) {
            throw new IllegalStateException("AdSession is finished");
        }
        g.a(errorType, "Error type is null");
        g.a(str, "Message is null");
        d().a(errorType, str);
    }

    public List<e> f() {
        return this.f20749c.a();
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void finish() {
        if (this.f20753g) {
            return;
        }
        this.f20750d.clear();
        removeAllFriendlyObstructions();
        this.f20753g = true;
        d().f();
        c.c().b(this);
        d().b();
        this.f20751e = null;
        this.k = null;
    }

    public boolean g() {
        return this.k != null;
    }

    public boolean h() {
        return this.f20752f && !this.f20753g;
    }

    public boolean i() {
        return this.f20753g;
    }

    public boolean j() {
        return this.f20748b.isNativeImpressionOwner();
    }

    public boolean k() {
        return this.f20748b.isNativeMediaEventsOwner();
    }

    public boolean l() {
        return this.f20752f;
    }

    public void m() {
        a();
        d().g();
        this.f20755i = true;
    }

    public void n() {
        b();
        d().h();
        this.j = true;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void registerAdView(@Nullable View view) {
        if (this.f20753g || e() == view) {
            return;
        }
        b(view);
        d().a();
        a(view);
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f20753g) {
            return;
        }
        this.f20749c.b();
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f20753g) {
            return;
        }
        this.f20749c.c(view);
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void start() {
        if (this.f20752f || this.f20751e == null) {
            return;
        }
        this.f20752f = true;
        c.c().c(this);
        this.f20751e.a(i.c().b());
        this.f20751e.a(com.iab.omid.library.applovin.internal.a.a().b());
        this.f20751e.a(this, this.f20747a);
    }

    public a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f20749c = new f();
        this.f20752f = false;
        this.f20753g = false;
        this.f20748b = adSessionConfiguration;
        this.f20747a = adSessionContext;
        this.f20754h = str;
        b(null);
        this.f20751e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.applovin.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f20751e.i();
        c.c().a(this);
        this.f20751e.a(adSessionConfiguration);
    }

    private void a(@Nullable View view) {
        Collection<a> collectionB = c.c().b();
        if (collectionB == null || collectionB.isEmpty()) {
            return;
        }
        for (a aVar : collectionB) {
            if (aVar != this && aVar.e() == view) {
                aVar.f20750d.clear();
            }
        }
    }

    private void b(@Nullable View view) {
        this.f20750d = new com.iab.omid.library.applovin.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.applovin.weakreference.a> list) {
        if (g()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.iab.omid.library.applovin.weakreference.a> it = list.iterator();
            while (it.hasNext()) {
                View view = it.next().get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.k.onPossibleObstructionsDetected(this.f20754h, arrayList);
        }
    }

    public void a(@NonNull JSONObject jSONObject) {
        b();
        d().a(jSONObject);
        this.j = true;
    }
}
