package Aa;

import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.B;
import Za.c0;
import ab.C0723m;
import android.app.Activity;
import android.app.Application;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.sdk.AppLovinSdk;
import com.example.shortsky.ad.model.AdInfoModel;
import db.InterfaceC3329d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3818m;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import na.AbstractC4069g;
import ta.EnumC4453b;
import wa.C4568a;
import xa.C4610E;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements N3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f314e;

    public t(InterfaceC3818m interfaceC3818m, boolean z3, A5.e containerContext, EnumC4453b containerApplicabilityType, boolean z7) {
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        Intrinsics.checkNotNullParameter(containerApplicabilityType, "containerApplicabilityType");
        this.f312c = interfaceC3818m;
        this.f310a = z3;
        this.f313d = containerContext;
        this.f314e = containerApplicabilityType;
        this.f311b = z7;
    }

    public static void d(Object obj, ArrayList arrayList, b bVar) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) bVar.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                d(it.next(), arrayList, bVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    public static k e(W receiver) {
        ?? arrayList;
        j jVar;
        Intrinsics.checkNotNullParameter(receiver, "<this>");
        if (!(receiver instanceof C4610E)) {
            return null;
        }
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (receiver == null) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.getOrCreateKotlinClass(receiver.getClass())).toString());
        }
        List upperBounds = ((AbstractC4069g) receiver).getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        List<InterfaceC3329d> list = upperBounds;
        boolean z3 = list instanceof Collection;
        if (!z3 || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!com.bumptech.glide.d.Q((InterfaceC3329d) it.next())) {
                    if (!z3 || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (g((InterfaceC3329d) it2.next()) != null) {
                                arrayList = upperBounds;
                                break;
                            }
                        }
                    }
                    if (!z3 || !list.isEmpty()) {
                        for (InterfaceC3329d interfaceC3329d : list) {
                            Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
                            if (AbstractC0664c.g((AbstractC0685y) interfaceC3329d) != null) {
                                arrayList = new ArrayList();
                                for (InterfaceC3329d interfaceC3329d2 : list) {
                                    Intrinsics.checkNotNullParameter(interfaceC3329d2, "<this>");
                                    AbstractC0685y abstractC0685yG = AbstractC0664c.g((AbstractC0685y) interfaceC3329d2);
                                    if (abstractC0685yG != null) {
                                        arrayList.add(abstractC0685yG);
                                    }
                                }
                                Iterable iterable = (Iterable) arrayList;
                                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                                    jVar = j.f285b;
                                } else {
                                    Iterator it3 = iterable.iterator();
                                    while (it3.hasNext()) {
                                        if (!com.bumptech.glide.d.W((InterfaceC3329d) it3.next())) {
                                            jVar = j.f286c;
                                            break;
                                        }
                                    }
                                    jVar = j.f285b;
                                }
                                return new k(jVar, arrayList != upperBounds);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static Ia.e f(B b8) {
        Intrinsics.checkNotNullParameter(b8, "<this>");
        if (b8 == null) {
            c0.a(30);
            throw null;
        }
        bb.i iVar = c0.f8969a;
        InterfaceC3814i interfaceC3814iD = b8.h0().d();
        InterfaceC3811f interfaceC3811f = interfaceC3814iD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iD : null;
        if (interfaceC3811f != null) {
            return La.e.g(interfaceC3811f);
        }
        return null;
    }

    public static j g(InterfaceC3329d interfaceC3329d) {
        C0723m c0723m = C0723m.f9156a;
        if (com.bumptech.glide.d.U(c0723m.v0(interfaceC3329d))) {
            return j.f285b;
        }
        if (com.bumptech.glide.d.U(c0723m.e(interfaceC3329d))) {
            return null;
        }
        return j.f286c;
    }

    @Override // N3.b
    public void a(Activity context, N3.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.f311b) {
            y2.g.a("The app open ad is already showing.");
            return;
        }
        this.f313d = aVar;
        MaxAppOpenAd maxAppOpenAd = (MaxAppOpenAd) this.f314e;
        if (maxAppOpenAd == null) {
            aVar.q((AdInfoModel) this.f312c, "appOpenAd == null");
            return;
        }
        Intrinsics.checkNotNull(maxAppOpenAd);
        if (!maxAppOpenAd.isReady()) {
            aVar.q((AdInfoModel) this.f312c, "appOpenAd is not ready");
            return;
        }
        this.f311b = true;
        MaxAppOpenAd maxAppOpenAd2 = (MaxAppOpenAd) this.f314e;
        Intrinsics.checkNotNull(maxAppOpenAd2);
        AdInfoModel adInfoModel = (AdInfoModel) this.f312c;
        maxAppOpenAd2.showAd(adInfoModel != null ? adInfoModel.getPosition() : null);
    }

    @Override // N3.b
    public void b(Application context, AdInfoModel adInfo, N6.e eVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        if (!AppLovinSdk.getInstance(context).isInitialized()) {
            eVar.q((AdInfoModel) this.f312c, "AppLovinSdk is not initialized");
            return;
        }
        if (c()) {
            eVar.q(adInfo, "hasAd");
            return;
        }
        if (this.f310a) {
            return;
        }
        this.f310a = true;
        this.f312c = adInfo;
        MaxAppOpenAd maxAppOpenAd = new MaxAppOpenAd(adInfo.getCode());
        this.f314e = maxAppOpenAd;
        maxAppOpenAd.setListener(new com.facebook.applinks.a(14, eVar, adInfo, this));
        MaxAppOpenAd maxAppOpenAd2 = (MaxAppOpenAd) this.f314e;
        if (maxAppOpenAd2 != null) {
            maxAppOpenAd2.setRevenueListener(new J3.a(adInfo, 2));
        }
        MaxAppOpenAd maxAppOpenAd3 = (MaxAppOpenAd) this.f314e;
        if (maxAppOpenAd3 != null) {
            maxAppOpenAd3.loadAd();
        }
    }

    @Override // N3.b
    public boolean c() {
        MaxAppOpenAd maxAppOpenAd = (MaxAppOpenAd) this.f314e;
        if (maxAppOpenAd != null) {
            Intrinsics.checkNotNull(maxAppOpenAd);
            if (maxAppOpenAd.isReady()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [J9.g, java.lang.Object] */
    public ArrayList h(InterfaceC3329d interfaceC3329d) {
        A5.e eVar = (A5.e) this.f313d;
        ta.v vVar = (ta.v) eVar.f193e.getValue();
        C4568a c4568a = (C4568a) eVar.f190b;
        Intrinsics.checkNotNullParameter(interfaceC3329d, "<this>");
        c cVar = new c(interfaceC3329d, c4568a.f38614q.b(vVar, ((AbstractC0685y) interfaceC3329d).getAnnotations()), null);
        b bVar = new b(this, 0);
        ArrayList arrayList = new ArrayList(1);
        d(cVar, arrayList, bVar);
        return arrayList;
    }
}
