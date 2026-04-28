package Y1;

import B.C0343u;
import B.M;
import B.N;
import B.O;
import B.P;
import B.Q;
import B.U;
import B.Z;
import B.a0;
import B.e0;
import Ba.m;
import Ba.n;
import Ba.q;
import D2.B;
import D2.C0373c;
import D2.ThreadFactoryC0372b;
import D2.t;
import D2.u;
import Da.C0387j;
import Da.C0396t;
import Da.E;
import F0.K;
import F0.L;
import K9.F;
import K9.w;
import L0.A;
import L0.AbstractC0537i;
import L0.C0542n;
import L0.C0546s;
import L0.C0549v;
import Na.s;
import Na.x;
import Va.C0633e;
import X6.S;
import X6.T;
import Ya.l;
import Za.AbstractC0685y;
import a2.C0697b;
import a5.AbstractC0702b;
import android.app.Activity;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.core.graphics.drawable.IconCompat;
import androidx.work.impl.WorkDatabase_Impl;
import b6.C0978d;
import b6.i;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.example.shortsky.ad.model.AdInfoModel;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import d2.InterfaceC3299a;
import f2.C3428b;
import f2.C3430d;
import f2.C3431e;
import f2.k;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import k0.r;
import ka.C3789D;
import ka.C3790E;
import ka.C3802Q;
import ka.C3829x;
import ka.InterfaceC3787B;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.V;
import kotlin.jvm.internal.Intrinsics;
import l.AbstractC3833b;
import l.InterfaceC3832a;
import la.InterfaceC3855b;
import m.MenuC3872C;
import m.MenuC3888m;
import m.MenuItemC3895t;
import n3.C4015c;
import na.C4061Q;
import ob.AbstractC4133C;
import ob.C4148g0;
import ob.InterfaceC4131A;
import ob.InterfaceC4150h0;
import p0.C4182k;
import p0.C4186o;
import p2.C4190b;
import pa.C4225a;
import q0.C4234a;
import qb.j;
import qb.o;
import qb.p;
import t6.InterfaceC4444a;
import u2.AbstractC4493e;
import u5.C4498c;
import u5.C4502g;
import w5.InterfaceC4565c;

/* JADX INFO: loaded from: classes.dex */
public final class h implements m, n, A, I0.e, MaxAdListener, Va.f, InterfaceC3832a, t6.b, InterfaceC4444a, q5.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static h f8615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static h f8616g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8621e;

    public /* synthetic */ h(int i7, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f8617a = i7;
        this.f8618b = obj;
        this.f8619c = obj2;
        this.f8620d = obj3;
        this.f8621e = obj4;
    }

    public static final Message a(h hVar, ArrayList arrayList, int i7) {
        Object obj;
        hVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((Message) obj2).what == i7) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long when = ((Message) next).getWhen();
                do {
                    Object next2 = it.next();
                    long when2 = ((Message) next2).getWhen();
                    if (when < when2) {
                        next = next2;
                        when = when2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (Message) obj;
    }

    public static h p(Q7.d dVar, Q7.e eVar, Q7.f fVar, Q7.f fVar2) {
        if (fVar == Q7.f.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        Q7.d dVar2 = Q7.d.DEFINED_BY_JAVASCRIPT;
        Q7.f fVar3 = Q7.f.NATIVE;
        if (dVar == dVar2 && fVar == fVar3) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (eVar == Q7.e.DEFINED_BY_JAVASCRIPT && fVar == fVar3) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        return new h(dVar, eVar, fVar, fVar2);
    }

    public static h v() {
        if (f8616g == null) {
            f8616g = new h(17);
        }
        return f8616g;
    }

    public static synchronized h w(Context context, InterfaceC3299a interfaceC3299a) {
        try {
            if (f8615f == null) {
                h hVar = new h(0, false);
                Context applicationContext = context.getApplicationContext();
                hVar.f8618b = new a(applicationContext, interfaceC3299a);
                hVar.f8619c = new b(applicationContext, interfaceC3299a);
                hVar.f8620d = new f(applicationContext, interfaceC3299a);
                hVar.f8621e = new g(applicationContext, interfaceC3299a);
                f8615f = hVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f8615f;
    }

    public boolean A(int i7, C0549v c0549v) {
        C0549v c0549vP;
        AbstractC0537i abstractC0537i = (AbstractC0537i) this.f8621e;
        if (c0549v != null) {
            c0549vP = abstractC0537i.p(this.f8618b, c0549v);
            if (c0549vP == null) {
                return false;
            }
        } else {
            c0549vP = null;
        }
        abstractC0537i.getClass();
        I0.d dVar = (I0.d) this.f8619c;
        if (dVar.f3883a != i7 || !A0.A.a(dVar.f3884b, c0549vP)) {
            this.f8619c = new I0.d(abstractC0537i.f5144c.f3885c, i7, c0549vP);
        }
        I0.d dVar2 = (I0.d) this.f8620d;
        if (dVar2.f3883a == i7 && A0.A.a(dVar2.f3884b, c0549vP)) {
            return true;
        }
        this.f8620d = new I0.d(abstractC0537i.f5145d.f3885c, i7, c0549vP);
        return true;
    }

    public C0546s B(C0546s c0546s) {
        ((AbstractC0537i) this.f8621e).getClass();
        long j = c0546s.f5217d;
        long j9 = c0546s.f5217d;
        long j10 = c0546s.f5218e;
        if (j9 == j && j10 == j10) {
            return c0546s;
        }
        return new C0546s(c0546s.f5214a, c0546s.f5215b, c0546s.f5216c, j9, j10);
    }

    public void C(r rVar) throws Throwable {
        Object objF = ((j) this.f8620d).f(rVar);
        if (objF instanceof o) {
            o oVar = objF instanceof o ? (o) objF : null;
            Throwable th = oVar != null ? oVar.f36509a : null;
            if (th != null) {
                throw th;
            }
            throw new C3829x("Channel was closed normally");
        }
        if (objF instanceof p) {
            throw new IllegalStateException("Check failed.");
        }
        if (((AtomicInteger) this.f8621e).getAndIncrement() == 0) {
            AbstractC4133C.w((InterfaceC4131A) this.f8618b, null, null, new k0.o(this, null), 3);
        }
    }

    public void D(C0978d c0978d) {
        synchronized (this.f8618b) {
            try {
                if (x(c0978d)) {
                    i iVar = (i) this.f8620d;
                    if (!iVar.f11793c) {
                        iVar.f11793c = true;
                        ((Handler) this.f8619c).removeCallbacksAndMessages(iVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void E(Message message) {
        LinkedBlockingDeque linkedBlockingDeque = (LinkedBlockingDeque) this.f8620d;
        if (!linkedBlockingDeque.offer(message)) {
            Log.d("SessionLifecycleClient", "Failed to enqueue message " + message.what + ". Dropping.");
            return;
        }
        Log.d("SessionLifecycleClient", "Queued message " + message.what + ". Queue size " + linkedBlockingDeque.size());
    }

    public void F(C0978d c0978d) {
        synchronized (this.f8618b) {
            try {
                if (x(c0978d)) {
                    i iVar = (i) this.f8620d;
                    if (iVar.f11793c) {
                        iVar.f11793c = false;
                        G(iVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void G(i iVar) {
        int i7 = iVar.f11792b;
        if (i7 == -2) {
            return;
        }
        if (i7 <= 0) {
            i7 = i7 == -1 ? 1500 : 2750;
        }
        Handler handler = (Handler) this.f8619c;
        handler.removeCallbacksAndMessages(iVar);
        handler.sendMessageDelayed(Message.obtain(handler, 0, iVar), i7);
    }

    public void H(int i7) {
        ArrayList arrayList = new ArrayList();
        ((LinkedBlockingDeque) this.f8620d).drainTo(arrayList);
        Message messageObtain = Message.obtain(null, i7, 0, 0);
        Intrinsics.checkNotNullExpressionValue(messageObtain, "obtain(null, messageCode, 0, 0)");
        arrayList.add(messageObtain);
        AbstractC4133C.w(AbstractC4133C.b((N9.i) this.f8618b), null, null, new S(this, arrayList, null), 3);
    }

    public void I() {
        i iVar = (i) this.f8621e;
        if (iVar != null) {
            this.f8620d = iVar;
            this.f8621e = null;
            C0978d c0978d = (C0978d) iVar.f11791a.get();
            if (c0978d == null) {
                this.f8620d = null;
            } else {
                Handler handler = b6.f.f11764x;
                handler.sendMessage(handler.obtainMessage(0, c0978d.f11750a));
            }
        }
    }

    public m J(Ia.b classId, C4225a source) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(source, "source");
        return ((Ba.d) ((qc.c) this.f8620d).f36529b).E(classId, source, (ArrayList) this.f8619c);
    }

    public B6.e K(int i7, Ia.b classId, C4225a source) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(source, "source");
        q signature = (q) this.f8618b;
        Intrinsics.checkNotNullParameter(signature, "signature");
        q qVar = new q(signature.f625a + '@' + i7);
        qc.c cVar = (qc.c) this.f8621e;
        List arrayList = (List) ((HashMap) cVar.f36530c).get(qVar);
        if (arrayList == null) {
            arrayList = new ArrayList();
            ((HashMap) cVar.f36530c).put(qVar, arrayList);
        }
        return ((Ba.d) cVar.f36529b).E(classId, source, arrayList);
    }

    @Override // Ba.n
    public m Z(Ia.b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        ArrayList arrayList = new ArrayList();
        C3802Q NO_SOURCE = InterfaceC3803S.f33984a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        B6.e eVarD = ((Ba.d) this.f8619c).D(classId, NO_SOURCE, arrayList);
        Intrinsics.checkNotNull(eVarD);
        return new h(eVarD, this, arrayList);
    }

    @Override // Va.f
    public C0633e b(Ia.b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        C0387j c0387j = (C0387j) ((LinkedHashMap) this.f8621e).get(classId);
        if (c0387j == null) {
            return null;
        }
        return new C0633e((C4015c) this.f8618b, c0387j, (Ea.a) this.f8619c, (InterfaceC3803S) ((Aa.b) this.f8620d).invoke(classId));
    }

    @Override // Ba.n
    public void b0(Object obj) {
        ((ArrayList) this.f8618b).add(Ba.d.k((Ba.d) this.f8619c, (Ia.f) this.f8620d, obj));
    }

    @Override // t6.InterfaceC4444a
    public void c(Bundle bundle) {
        synchronized (this.f8620d) {
            try {
                s6.b bVar = s6.b.f37253a;
                bVar.f("Logging event _ae to Firebase Analytics with params " + bundle);
                this.f8621e = new CountDownLatch(1);
                ((o7.h) this.f8618b).c(bundle);
                bVar.f("Awaiting app exception callback from Analytics...");
                try {
                    if (((CountDownLatch) this.f8621e).await(500, (TimeUnit) this.f8619c)) {
                        bVar.f("App exception callback received from Analytics listener.");
                    } else {
                        bVar.g("Timeout exceeded while awaiting app exception callback from Analytics listener.", null);
                    }
                } catch (InterruptedException unused) {
                    Log.e("FirebaseCrashlytics", "Interrupted while awaiting app exception callback from Analytics listener.", null);
                }
                this.f8621e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Ba.n
    public void c0(Na.f value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((ArrayList) this.f8618b).add(new s(value));
    }

    public synchronized void d(t tVar, u uVar) {
        C0373c c0373c = (C0373c) ((HashMap) this.f8619c).put(tVar, new C0373c(tVar, uVar, (ReferenceQueue) this.f8620d));
        if (c0373c != null) {
            c0373c.f1267c = null;
            c0373c.clear();
        }
    }

    public k e() {
        J9.n nVarL = C8.a.l(new C3430d(this, 0));
        J9.n nVarL2 = C8.a.l(new C3430d(this, 1));
        J9.n nVarL3 = C8.a.l(C3431e.f31747e);
        C3428b c3428b = (C3428b) this.f8620d;
        if (c3428b == null) {
            w wVar = w.f4882a;
            c3428b = new C3428b(wVar, wVar, wVar, wVar, wVar);
        }
        return new k((Context) this.f8618b, (C4190b) this.f8619c, nVarL, nVarL2, nVarL3, c3428b, (u2.j) this.f8621e);
    }

    public boolean f(i iVar, int i7) {
        C0978d c0978d = (C0978d) iVar.f11791a.get();
        if (c0978d == null) {
            return false;
        }
        ((Handler) this.f8619c).removeCallbacksAndMessages(iVar);
        Handler handler = b6.f.f11764x;
        handler.sendMessage(handler.obtainMessage(1, i7, 0, c0978d.f11750a));
        return true;
    }

    @Override // l.InterfaceC3832a
    public boolean g(AbstractC3833b abstractC3833b, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f8618b).onActionItemClicked(r(abstractC3833b), new MenuItemC3895t((Context) this.f8619c, (G.a) menuItem));
    }

    @Override // I9.a
    public Object get() {
        return new C4502g((Executor) ((I9.a) this.f8618b).get(), (v5.d) ((I9.a) this.f8619c).get(), (C4498c) ((a2.f) this.f8620d).get(), (InterfaceC4565c) ((I9.a) this.f8621e).get());
    }

    @Override // l.InterfaceC3832a
    public boolean h(AbstractC3833b abstractC3833b, MenuC3888m menuC3888m) {
        l.g gVarR = r(abstractC3833b);
        r.k kVar = (r.k) this.f8621e;
        Menu menuC3872C = (Menu) kVar.getOrDefault(menuC3888m, null);
        if (menuC3872C == null) {
            menuC3872C = new MenuC3872C((Context) this.f8619c, menuC3888m);
            kVar.put(menuC3888m, menuC3872C);
        }
        return ((ActionMode.Callback) this.f8618b).onPrepareActionMode(gVarR, menuC3872C);
    }

    @Override // Ba.m
    public void i() {
        switch (this.f8617a) {
            case 2:
                ArrayList arrayList = (ArrayList) this.f8619c;
                if (!arrayList.isEmpty()) {
                    ((HashMap) ((qc.c) this.f8620d).f36530c).put((q) this.f8618b, arrayList);
                }
                break;
            case 3:
                ((B6.e) this.f8619c).i();
                ((ArrayList) ((h) this.f8620d).f8618b).add(new Na.a((InterfaceC3855b) K9.t.T0((ArrayList) this.f8621e)));
                break;
            default:
                ArrayList elements = (ArrayList) this.f8618b;
                B6.e eVar = (B6.e) this.f8621e;
                eVar.getClass();
                Intrinsics.checkNotNullParameter(elements, "elements");
                Ia.f fVar = (Ia.f) this.f8620d;
                if (fVar != null) {
                    C4061Q c4061qP = AbstractC0702b.p(fVar, (InterfaceC3811f) eVar.f549d);
                    if (c4061qP != null) {
                        HashMap map = (HashMap) eVar.f547b;
                        List value = jb.m.e(elements);
                        AbstractC0685y type = c4061qP.getType();
                        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                        Intrinsics.checkNotNullParameter(value, "value");
                        Intrinsics.checkNotNullParameter(type, "type");
                        map.put(fVar, new x(value, type));
                        break;
                    } else if (((Ba.d) eVar.f548c).C((Ia.b) eVar.f550e) && Intrinsics.areEqual(fVar.b(), AppMeasurementSdk.ConditionalUserProperty.VALUE)) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : elements) {
                            if (obj instanceof Na.a) {
                                arrayList2.add(obj);
                            }
                        }
                        List list = (List) eVar.f551f;
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            list.add((InterfaceC3855b) ((Na.a) it.next()).f5978a);
                        }
                        break;
                    }
                }
                break;
        }
    }

    @Override // Ba.m
    public n j(Ia.f fVar) {
        return ((B6.e) this.f8618b).j(fVar);
    }

    @Override // Ba.m
    public m k(Ia.b classId, Ia.f fVar) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        return ((B6.e) this.f8618b).k(classId, fVar);
    }

    @Override // l.InterfaceC3832a
    public boolean l(AbstractC3833b abstractC3833b, MenuC3888m menuC3888m) {
        l.g gVarR = r(abstractC3833b);
        r.k kVar = (r.k) this.f8621e;
        Menu menuC3872C = (Menu) kVar.getOrDefault(menuC3888m, null);
        if (menuC3872C == null) {
            menuC3872C = new MenuC3872C((Context) this.f8619c, menuC3888m);
            kVar.put(menuC3888m, menuC3872C);
        }
        return ((ActionMode.Callback) this.f8618b).onCreateActionMode(gVarR, menuC3872C);
    }

    @Override // Ba.m
    public void m(Ia.f fVar, Na.f value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((B6.e) this.f8618b).m(fVar, value);
    }

    @Override // Ba.n
    public void m0(Ia.b enumClassId, Ia.f enumEntryName) {
        Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
        Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
        ((ArrayList) this.f8618b).add(new Na.i(enumClassId, enumEntryName));
    }

    @Override // l.InterfaceC3832a
    public void n(AbstractC3833b abstractC3833b) {
        ((ActionMode.Callback) this.f8618b).onDestroyActionMode(r(abstractC3833b));
    }

    public void o(C0373c c0373c) {
        B b8;
        synchronized (this) {
            ((HashMap) this.f8619c).remove(c0373c.f1265a);
            if (c0373c.f1266b && (b8 = c0373c.f1267c) != null) {
                ((D2.o) this.f8621e).e(c0373c.f1265a, new u(b8, true, false, c0373c.f1265a, (D2.o) this.f8621e));
            }
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdClicked(MaxAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ((M3.a) this.f8618b).w((AdInfoModel) this.f8619c);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayFailed(MaxAd ad, MaxError error) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(error, "error");
        M3.a aVar = (M3.a) this.f8618b;
        StringBuilder sbP = Z1.a.p(error.getCode(), "code=", " msg=", error.getMessage(), " - ");
        AdInfoModel adInfoModel = (AdInfoModel) this.f8619c;
        sbP.append(adInfoModel);
        aVar.q(adInfoModel, sbP.toString());
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayed(MaxAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ((M3.a) this.f8618b).f((AdInfoModel) this.f8619c);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdHidden(MaxAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ((M3.a) this.f8618b).t((AdInfoModel) this.f8619c);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(String adUnitId, MaxError error) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(error, "error");
        M3.a aVar = (M3.a) this.f8618b;
        StringBuilder sbP = Z1.a.p(error.getCode(), "code=", " msg=", error.getMessage(), " - ");
        AdInfoModel adInfoModel = (AdInfoModel) this.f8619c;
        sbP.append(adInfoModel);
        aVar.q(adInfoModel, sbP.toString());
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(MaxAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        M3.a aVar = (M3.a) this.f8618b;
        AdInfoModel adInfoModel = (AdInfoModel) this.f8619c;
        aVar.v(adInfoModel);
        MaxInterstitialAd maxInterstitialAd = (MaxInterstitialAd) this.f8620d;
        if (maxInterstitialAd.isReady()) {
            maxInterstitialAd.showAd(adInfoModel.getPosition(), (Activity) this.f8621e);
        } else {
            aVar.q(adInfoModel, "not ready");
        }
    }

    @Override // L0.A
    public void onDownstreamFormatChanged(int i7, C0549v c0549v, C0546s c0546s) {
        switch (this.f8617a) {
            case 7:
                if (z(i7, c0549v)) {
                    ((I0.d) this.f8619c).b(c0546s);
                }
                break;
            default:
                if (A(i7, c0549v)) {
                    ((I0.d) this.f8619c).b(B(c0546s));
                }
                break;
        }
    }

    @Override // t6.b
    public void onEvent(String str, Bundle bundle) {
        CountDownLatch countDownLatch = (CountDownLatch) this.f8621e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }

    @Override // L0.A
    public void onLoadCanceled(int i7, C0549v c0549v, C0542n c0542n, C0546s c0546s) {
        switch (this.f8617a) {
            case 7:
                if (z(i7, c0549v)) {
                    ((I0.d) this.f8619c).c(c0542n, c0546s);
                }
                break;
            default:
                if (A(i7, c0549v)) {
                    ((I0.d) this.f8619c).c(c0542n, B(c0546s));
                }
                break;
        }
    }

    @Override // L0.A
    public void onLoadCompleted(int i7, C0549v c0549v, C0542n c0542n, C0546s c0546s) {
        switch (this.f8617a) {
            case 7:
                if (z(i7, c0549v)) {
                    ((I0.d) this.f8619c).d(c0542n, c0546s);
                }
                break;
            default:
                if (A(i7, c0549v)) {
                    ((I0.d) this.f8619c).d(c0542n, B(c0546s));
                }
                break;
        }
    }

    @Override // L0.A
    public void onLoadError(int i7, C0549v c0549v, C0542n c0542n, C0546s c0546s, IOException iOException, boolean z3) {
        switch (this.f8617a) {
            case 7:
                if (z(i7, c0549v)) {
                    ((I0.d) this.f8619c).e(c0542n, c0546s, iOException, z3);
                }
                break;
            default:
                if (A(i7, c0549v)) {
                    ((I0.d) this.f8619c).e(c0542n, B(c0546s), iOException, z3);
                }
                break;
        }
    }

    @Override // L0.A
    public void onLoadStarted(int i7, C0549v c0549v, C0542n c0542n, C0546s c0546s) {
        switch (this.f8617a) {
            case 7:
                if (z(i7, c0549v)) {
                    ((I0.d) this.f8619c).f(c0542n, c0546s);
                }
                break;
            default:
                if (A(i7, c0549v)) {
                    ((I0.d) this.f8619c).f(c0542n, B(c0546s));
                }
                break;
        }
    }

    public void q(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((r.k) this.f8619c).getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i7 = 0; i7 < size; i7++) {
                q(arrayList2.get(i7), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public l.g r(AbstractC3833b abstractC3833b) {
        ArrayList arrayList = (ArrayList) this.f8620d;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            l.g gVar = (l.g) arrayList.get(i7);
            if (gVar != null && gVar.f34057b == abstractC3833b) {
                return gVar;
            }
        }
        l.g gVar2 = new l.g((Context) this.f8619c, abstractC3833b);
        arrayList.add(gVar2);
        return gVar2;
    }

    @Override // Ba.m
    public void s(Ia.f fVar, Object obj) {
        ((B6.e) this.f8618b).s(fVar, obj);
    }

    public InterfaceC3811f t(Ia.b classId, List typeParametersCount) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(typeParametersCount, "typeParametersCount");
        return (InterfaceC3811f) ((Ya.e) this.f8621e).invoke(new C3790E(classId, typeParametersCount));
    }

    @Override // Ba.m
    public void u(Ia.f fVar, Ia.b enumClassId, Ia.f enumEntryName) {
        Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
        Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
        ((B6.e) this.f8618b).u(fVar, enumClassId, enumEntryName);
    }

    public boolean x(C0978d c0978d) {
        i iVar = (i) this.f8620d;
        return (iVar == null || c0978d == null || iVar.f11791a.get() != c0978d) ? false : true;
    }

    public boolean y(V descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!Intrinsics.areEqual((V) this.f8619c, descriptor)) {
            h hVar = (h) this.f8618b;
            if (!(hVar != null ? hVar.y(descriptor) : false)) {
                return false;
            }
        }
        return true;
    }

    public boolean z(int i7, C0549v c0549v) {
        K k = (K) this.f8618b;
        C0549v c0549vB = null;
        if (c0549v != null) {
            int i9 = 0;
            while (true) {
                if (i9 >= k.f2654c.size()) {
                    break;
                }
                if (((C0549v) k.f2654c.get(i9)).f38971d == c0549v.f38971d) {
                    c0549vB = c0549v.b(Pair.create(k.f2653b, c0549v.f38968a));
                    break;
                }
                i9++;
            }
            if (c0549vB == null) {
                return false;
            }
        }
        int i10 = i7 + k.f2655d;
        I0.d dVar = (I0.d) this.f8619c;
        int i11 = dVar.f3883a;
        L l9 = (L) this.f8621e;
        if (i11 != i10 || !A0.A.a(dVar.f3884b, c0549vB)) {
            this.f8619c = new I0.d(((I0.d) l9.f2663g).f3885c, i10, c0549vB);
        }
        I0.d dVar2 = (I0.d) this.f8620d;
        if (dVar2.f3883a == i10 && A0.A.a(dVar2.f3884b, c0549vB)) {
            return true;
        }
        this.f8620d = new I0.d(((I0.d) l9.f2664h).f3885c, i10, c0549vB);
        return true;
    }

    public /* synthetic */ h(int i7, boolean z3) {
        this.f8617a = i7;
    }

    public h(Q7.d dVar, Q7.e eVar, Q7.f fVar, Q7.f fVar2) {
        this.f8617a = 11;
        this.f8620d = dVar;
        this.f8621e = eVar;
        this.f8618b = fVar;
        this.f8619c = fVar2;
    }

    public h(Ya.o storageManager, InterfaceC3787B module) {
        this.f8617a = 20;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        this.f8618b = storageManager;
        this.f8619c = module;
        l lVar = (l) storageManager;
        this.f8620d = lVar.b(new C3789D(this, 0));
        this.f8621e = lVar.b(new C3789D(this, 1));
    }

    public h(E proto, C4015c nameResolver, Ea.a metadataVersion, Aa.b classSource) {
        this.f8617a = 12;
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(classSource, "classSource");
        this.f8618b = nameResolver;
        this.f8619c = metadataVersion;
        this.f8620d = classSource;
        List list = proto.f1577g;
        Intrinsics.checkNotNullExpressionValue(list, "getClass_List(...)");
        List list2 = list;
        int iA = F.A(K9.q.k0(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : list2) {
            linkedHashMap.put(com.bumptech.glide.e.o((C4015c) this.f8618b, ((C0387j) obj).f1896e), obj);
        }
        this.f8621e = linkedHashMap;
    }

    public h(WorkDatabase_Impl database) {
        this.f8617a = 16;
        this.f8618b = database;
        Intrinsics.checkNotNullParameter(database, "database");
        this.f8619c = new C0697b(database, 4);
        this.f8620d = new a2.e(database, 1);
        this.f8621e = new a2.e(database, 2);
    }

    public h(InterfaceC4131A scope, Ab.a onComplete, k0.t onUndeliveredElement, k0.u consumeMessage) {
        this.f8617a = 19;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onUndeliveredElement, "onUndeliveredElement");
        Intrinsics.checkNotNullParameter(consumeMessage, "consumeMessage");
        this.f8618b = scope;
        this.f8619c = consumeMessage;
        this.f8620d = Yb.d.F(Integer.MAX_VALUE, 6, null);
        this.f8621e = new AtomicInteger(0);
        InterfaceC4150h0 interfaceC4150h0 = (InterfaceC4150h0) scope.getCoroutineContext().get(C4148g0.f35625a);
        if (interfaceC4150h0 == null) {
            return;
        }
        interfaceC4150h0.k(new k0.n(0, onComplete, this, onUndeliveredElement));
    }

    public h(int i7) {
        this.f8617a = i7;
        switch (i7) {
            case 17:
                this.f8618b = new Object();
                this.f8619c = new Handler(Looper.getMainLooper(), new O2.f(this, 1));
                break;
            case 28:
                this.f8618b = new L.d(10);
                this.f8619c = new r.k();
                this.f8620d = new ArrayList();
                this.f8621e = new HashSet();
                break;
            default:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC0372b());
                this.f8619c = new HashMap();
                this.f8620d = new ReferenceQueue();
                this.f8618b = executorServiceNewSingleThreadExecutor;
                executorServiceNewSingleThreadExecutor.execute(new C1.p(this, 2));
                break;
        }
    }

    public h(N9.i backgroundDispatcher) {
        this.f8617a = 13;
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f8618b = backgroundDispatcher;
        this.f8620d = new LinkedBlockingDeque(20);
        this.f8621e = new T(this);
    }

    public h(o7.h hVar, TimeUnit timeUnit) {
        this.f8617a = 25;
        this.f8620d = new Object();
        this.f8618b = hVar;
        this.f8619c = timeUnit;
    }

    public h(B.K k) {
        String str;
        String str2;
        ArrayList<a0> arrayList;
        Bundle bundle;
        ArrayList arrayList2;
        Bundle[] bundleArr;
        String str3;
        String str4;
        ArrayList arrayList3;
        int i7;
        ArrayList arrayList4;
        Bundle bundle2;
        int i9;
        h hVar = this;
        hVar.f8617a = 1;
        new ArrayList();
        hVar.f8621e = new Bundle();
        hVar.f8620d = k;
        Context context = k.f354a;
        hVar.f8618b = context;
        Notification.Builder builderA = Q.a(context, k.f365n);
        hVar.f8619c = builderA;
        Notification notification = k.f367p;
        builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(k.f358e).setContentText(k.f359f).setContentInfo(null).setContentIntent(k.f360g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        IconCompat iconCompat = k.f361h;
        O.b(builderA, iconCompat == null ? null : F.c.g(iconCompat, context));
        builderA.setSubText(null).setUsesChronometer(false).setPriority(k.f362i);
        Iterator it = k.f355b.iterator();
        while (true) {
            str = "android.support.allowGeneratedReplies";
            str2 = "";
            if (!it.hasNext()) {
                break;
            }
            C0343u c0343u = (C0343u) it.next();
            if (c0343u.f418b == null && (i9 = c0343u.f424h) != 0) {
                c0343u.f418b = IconCompat.a(i9, "");
            }
            IconCompat iconCompat2 = c0343u.f418b;
            Notification.Action.Builder builderA2 = O.a(iconCompat2 != null ? F.c.g(iconCompat2, null) : null, c0343u.f425i, c0343u.j);
            e0[] e0VarArr = c0343u.f419c;
            if (e0VarArr != null) {
                int length = e0VarArr.length;
                RemoteInput[] remoteInputArr = new RemoteInput[length];
                for (int i10 = 0; i10 < e0VarArr.length; i10++) {
                    remoteInputArr[i10] = e0.a(e0VarArr[i10]);
                }
                for (int i11 = 0; i11 < length; i11++) {
                    M.c(builderA2, remoteInputArr[i11]);
                }
            }
            Bundle bundle3 = c0343u.f417a;
            if (bundle3 != null) {
                bundle2 = new Bundle(bundle3);
            } else {
                bundle2 = new Bundle();
            }
            boolean z3 = c0343u.f420d;
            bundle2.putBoolean("android.support.allowGeneratedReplies", z3);
            int i12 = Build.VERSION.SDK_INT;
            P.a(builderA2, z3);
            int i13 = c0343u.f422f;
            bundle2.putInt("android.support.action.semanticAction", i13);
            if (i12 >= 28) {
                B.S.b(builderA2, i13);
            }
            if (i12 >= 29) {
                B.T.c(builderA2, c0343u.f423g);
            }
            if (i12 >= 31) {
                U.a(builderA2, c0343u.k);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", c0343u.f421e);
            M.b(builderA2, bundle2);
            M.a((Notification.Builder) hVar.f8619c, M.d(builderA2));
        }
        Bundle bundle4 = k.f364m;
        if (bundle4 != null) {
            ((Bundle) hVar.f8621e).putAll(bundle4);
        }
        int i14 = Build.VERSION.SDK_INT;
        ((Notification.Builder) hVar.f8619c).setShowWhen(k.j);
        M.i((Notification.Builder) hVar.f8619c, k.f363l);
        M.g((Notification.Builder) hVar.f8619c, null);
        M.j((Notification.Builder) hVar.f8619c, null);
        M.h((Notification.Builder) hVar.f8619c, false);
        N.b((Notification.Builder) hVar.f8619c, null);
        N.c((Notification.Builder) hVar.f8619c, 0);
        N.f((Notification.Builder) hVar.f8619c, 0);
        N.d((Notification.Builder) hVar.f8619c, null);
        N.e((Notification.Builder) hVar.f8619c, notification.sound, notification.audioAttributes);
        ArrayList arrayList5 = k.f368q;
        ArrayList<a0> arrayList6 = k.f356c;
        if (i14 < 28) {
            if (arrayList6 == null) {
                arrayList4 = null;
            } else {
                arrayList4 = new ArrayList(arrayList6.size());
                for (a0 a0Var : arrayList6) {
                    String str5 = a0Var.f376c;
                    if (str5 == null) {
                        CharSequence charSequence = a0Var.f374a;
                        str5 = charSequence != null ? "name:" + ((Object) charSequence) : "";
                    }
                    arrayList4.add(str5);
                }
            }
            if (arrayList4 != null) {
                if (arrayList5 == null) {
                    arrayList5 = arrayList4;
                } else {
                    r.f fVar = new r.f(arrayList5.size() + arrayList4.size());
                    fVar.addAll(arrayList4);
                    fVar.addAll(arrayList5);
                    arrayList5 = new ArrayList(fVar);
                }
            }
        }
        if (arrayList5 != null && !arrayList5.isEmpty()) {
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                N.a((Notification.Builder) hVar.f8619c, (String) it2.next());
            }
        }
        ArrayList arrayList7 = k.f357d;
        if (arrayList7.size() > 0) {
            if (k.f364m == null) {
                k.f364m = new Bundle();
            }
            Bundle bundle5 = k.f364m.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i15 = 0;
            while (i15 < arrayList7.size()) {
                String string = Integer.toString(i15);
                C0343u c0343u2 = (C0343u) arrayList7.get(i15);
                Bundle bundle8 = new Bundle();
                if (c0343u2.f418b == null && (i7 = c0343u2.f424h) != 0) {
                    c0343u2.f418b = IconCompat.a(i7, str2);
                }
                IconCompat iconCompat3 = c0343u2.f418b;
                bundle8.putInt(RewardPlus.ICON, iconCompat3 != null ? iconCompat3.b() : 0);
                bundle8.putCharSequence(CampaignEx.JSON_KEY_TITLE, c0343u2.f425i);
                bundle8.putParcelable("actionIntent", c0343u2.j);
                Bundle bundle9 = c0343u2.f417a;
                if (bundle9 != null) {
                    bundle = new Bundle(bundle9);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean(str, c0343u2.f420d);
                bundle8.putBundle("extras", bundle);
                e0[] e0VarArr2 = c0343u2.f419c;
                if (e0VarArr2 == null) {
                    arrayList2 = arrayList7;
                    arrayList3 = arrayList6;
                    str3 = str;
                    str4 = str2;
                    bundleArr = null;
                } else {
                    arrayList2 = arrayList7;
                    bundleArr = new Bundle[e0VarArr2.length];
                    str3 = str;
                    str4 = str2;
                    int i16 = 0;
                    while (i16 < e0VarArr2.length) {
                        e0 e0Var = e0VarArr2[i16];
                        e0[] e0VarArr3 = e0VarArr2;
                        Bundle bundle10 = new Bundle();
                        ArrayList arrayList8 = arrayList6;
                        bundle10.putString("resultKey", e0Var.f381a);
                        bundle10.putCharSequence("label", e0Var.f382b);
                        bundle10.putCharSequenceArray("choices", e0Var.f383c);
                        bundle10.putBoolean("allowFreeFormInput", e0Var.f384d);
                        bundle10.putBundle("extras", e0Var.f386f);
                        HashSet hashSet = e0Var.f387g;
                        if (hashSet != null && !hashSet.isEmpty()) {
                            ArrayList<String> arrayList9 = new ArrayList<>(hashSet.size());
                            Iterator it3 = hashSet.iterator();
                            while (it3.hasNext()) {
                                arrayList9.add((String) it3.next());
                            }
                            bundle10.putStringArrayList("allowedDataTypes", arrayList9);
                        }
                        bundleArr[i16] = bundle10;
                        i16++;
                        e0VarArr2 = e0VarArr3;
                        arrayList6 = arrayList8;
                    }
                    arrayList3 = arrayList6;
                }
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", c0343u2.f421e);
                bundle8.putInt("semanticAction", c0343u2.f422f);
                bundle7.putBundle(string, bundle8);
                i15++;
                arrayList7 = arrayList2;
                str = str3;
                str2 = str4;
                arrayList6 = arrayList3;
            }
            arrayList = arrayList6;
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (k.f364m == null) {
                k.f364m = new Bundle();
            }
            k.f364m.putBundle("android.car.EXTENSIONS", bundle5);
            hVar = this;
            ((Bundle) hVar.f8621e).putBundle("android.car.EXTENSIONS", bundle6);
        } else {
            arrayList = arrayList6;
        }
        int i17 = Build.VERSION.SDK_INT;
        ((Notification.Builder) hVar.f8619c).setExtras(k.f364m);
        P.e((Notification.Builder) hVar.f8619c, null);
        Q.b((Notification.Builder) hVar.f8619c, 0);
        Q.e((Notification.Builder) hVar.f8619c, null);
        Q.f((Notification.Builder) hVar.f8619c, null);
        Q.g((Notification.Builder) hVar.f8619c, 0L);
        Q.d((Notification.Builder) hVar.f8619c, 0);
        if (!TextUtils.isEmpty(k.f365n)) {
            ((Notification.Builder) hVar.f8619c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i17 >= 28) {
            for (a0 a0Var2 : arrayList) {
                Notification.Builder builder = (Notification.Builder) hVar.f8619c;
                a0Var2.getClass();
                B.S.a(builder, Z.b(a0Var2));
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            B.T.a((Notification.Builder) hVar.f8619c, k.f366o);
            B.T.b((Notification.Builder) hVar.f8619c, null);
        }
    }

    public h(Typeface typeface, q0.b bVar) {
        int i7;
        int i9;
        this.f8617a = 22;
        this.f8621e = typeface;
        this.f8618b = bVar;
        this.f8620d = new C4186o(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i10 = iA + bVar.f5380a;
            i7 = ((ByteBuffer) bVar.f5383d).getInt(((ByteBuffer) bVar.f5383d).getInt(i10) + i10);
        } else {
            i7 = 0;
        }
        this.f8619c = new char[i7 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i11 = iA2 + bVar.f5380a;
            i9 = ((ByteBuffer) bVar.f5383d).getInt(((ByteBuffer) bVar.f5383d).getInt(i11) + i11);
        } else {
            i9 = 0;
        }
        for (int i12 = 0; i12 < i9; i12++) {
            C4182k c4182k = new C4182k(this, i12);
            C4234a c4234aC = c4182k.c();
            int iA3 = c4234aC.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) c4234aC.f5383d).getInt(iA3 + c4234aC.f5380a) : 0, (char[]) this.f8619c, i12 * 2);
            L.f.b("invalid metadata codepoint length", c4182k.b() > 0);
            ((C4186o) this.f8620d).a(c4182k, 0, c4182k.b() - 1);
        }
    }

    public h(qc.c cVar, q signature) {
        this.f8617a = 2;
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.f8621e = cVar;
        this.f8617a = 2;
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.f8620d = cVar;
        this.f8618b = signature;
        this.f8619c = new ArrayList();
    }

    public h(Context context) {
        this.f8617a = 18;
        this.f8618b = context.getApplicationContext();
        this.f8619c = AbstractC4493e.f37760a;
        this.f8620d = null;
        this.f8621e = new u2.j();
    }

    public h(Context context, ActionMode.Callback callback) {
        this.f8617a = 21;
        this.f8619c = context;
        this.f8618b = callback;
        this.f8620d = new ArrayList();
        this.f8621e = new r.k();
    }

    public h(Ba.d dVar, Ia.f fVar, B6.e eVar) {
        this.f8617a = 4;
        this.f8619c = dVar;
        this.f8620d = fVar;
        this.f8621e = eVar;
        this.f8618b = new ArrayList();
    }

    public h(B6.e eVar, h hVar, ArrayList arrayList) {
        this.f8617a = 3;
        this.f8619c = eVar;
        this.f8620d = hVar;
        this.f8621e = arrayList;
        this.f8618b = eVar;
    }

    public h(AbstractC0537i abstractC0537i, Object obj) {
        this.f8617a = 9;
        this.f8621e = abstractC0537i;
        int i7 = 0;
        C0549v c0549v = null;
        this.f8619c = new I0.d(abstractC0537i.f5144c.f3885c, i7, c0549v);
        this.f8620d = new I0.d(abstractC0537i.f5145d.f3885c, i7, c0549v);
        this.f8618b = obj;
    }

    public h(Xa.k kVar) {
        this.f8617a = 14;
        this.f8621e = kVar;
        List list = kVar.f8513e.f1909t;
        Intrinsics.checkNotNullExpressionValue(list, "getEnumEntryList(...)");
        List list2 = list;
        int iA = F.A(K9.q.k0(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : list2) {
            linkedHashMap.put(com.bumptech.glide.e.q((Fa.f) kVar.f8518l.f1489b, ((C0396t) obj).f1967d), obj);
        }
        this.f8618b = linkedHashMap;
        Xa.k kVar2 = (Xa.k) this.f8621e;
        this.f8619c = ((l) ((Va.j) kVar2.f8518l.f1488a).f7995a).c(new Aa.a(3, this, kVar2));
        Ya.o oVar = ((Va.j) ((Xa.k) this.f8621e).f8518l.f1488a).f7995a;
        Ka.g gVar = new Ka.g(this, 7);
        l lVar = (l) oVar;
        lVar.getClass();
        this.f8620d = new Ya.i(lVar, gVar);
    }

    public h(L l9, K k) {
        this.f8617a = 7;
        this.f8621e = l9;
        this.f8619c = (I0.d) l9.f2663g;
        this.f8620d = (I0.d) l9.f2664h;
        this.f8618b = k;
    }

    public h(y0.Z z3, boolean[] zArr) {
        this.f8617a = 10;
        this.f8618b = z3;
        this.f8619c = zArr;
        int i7 = z3.f39031a;
        this.f8620d = new boolean[i7];
        this.f8621e = new boolean[i7];
    }
}
