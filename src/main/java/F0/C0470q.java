package F0;

import E4.C0404b;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Trace;
import c3.C1034b;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapters.GoogleMediationAdapter;
import com.applovin.mediation.adapters.UnityAdsMediationAdapter;
import com.example.shortsky.ad.model.AdInfoModel;
import com.example.shortsky.model.HomeBannerModel;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.FirebaseCommonRegistrar;
import com.kwai.network.a.b0;
import com.kwai.network.a.cl;
import com.kwai.network.a.d8;
import com.kwai.network.a.j5;
import com.kwai.network.a.l8;
import com.kwai.network.a.qj;
import com.kwai.network.a.qp;
import com.kwai.network.a.wo;
import com.kwai.network.a.yn;
import com.kwai.network.sdk.core.IKwaiAdSDK;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.zhpan.bannerview.BannerViewPager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p6.C4213b;
import p6.InterfaceC4215d;
import r5.EnumC4344c;
import u5.C4501f;
import v5.C4525a;
import w5.InterfaceC4564b;
import y0.C4651m;
import y0.a0;
import y0.h0;

/* JADX INFO: renamed from: F0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0470q implements A0.k, A0.l, OnUserEarnedRewardListener, O4.i, InterfaceC4215d, IUnityAdsTokenListener, b0.a.g, b0.a.c, b0.a.b, b0.a.e, d8, yn.b, s9.b, O6.a, InterfaceC4564b, v5.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2837c;

    public /* synthetic */ C0470q(int i7, Object obj, Object obj2) {
        this.f2835a = i7;
        this.f2836b = obj;
        this.f2837c = obj2;
    }

    @Override // com.kwai.network.a.d8
    public l8 a(int i7) {
        return qp.a((IKwaiAdSDK) this.f2836b, (Context) this.f2837c, 0, i7);
    }

    @Override // v5.f
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        v5.h hVar = (v5.h) this.f2836b;
        C4525a c4525a = hVar.f38200d;
        int i7 = c4525a.f38186b;
        o5.i iVar = (o5.i) this.f2837c;
        ArrayList arrayListH = hVar.h(sQLiteDatabase, iVar, i7);
        for (l5.c cVar : l5.c.values()) {
            if (cVar != iVar.f35505c) {
                int size = c4525a.f38186b - arrayListH.size();
                if (size <= 0) {
                    break;
                }
                arrayListH.addAll(hVar.h(sQLiteDatabase, iVar.b(cVar), size));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i9 = 0; i9 < arrayListH.size(); i9++) {
            sb2.append(((v5.b) arrayListH.get(i9)).f38190a);
            if (i9 < arrayListH.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", AppMeasurementSdk.ConditionalUserProperty.VALUE}, sb2.toString(), null, null, null, null);
        try {
            Cursor cursor = cursorQuery;
            while (cursor.moveToNext()) {
                long j = cursor.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j), hashSet);
                }
                hashSet.add(new v5.g(cursor.getString(1), cursor.getString(2)));
            }
            cursorQuery.close();
            ListIterator listIterator = arrayListH.listIterator();
            while (listIterator.hasNext()) {
                v5.b bVar = (v5.b) listIterator.next();
                if (map.containsKey(Long.valueOf(bVar.f38190a))) {
                    C1034b c1034bC = bVar.f38192c.c();
                    long j9 = bVar.f38190a;
                    for (v5.g gVar : (Set) map.get(Long.valueOf(j9))) {
                        c1034bC.a(gVar.f38194a, gVar.f38195b);
                    }
                    listIterator.set(new v5.b(j9, bVar.f38191b, c1034bC.f()));
                }
            }
            return arrayListH;
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    @Override // O4.i
    public void b(File file) {
        P4.d slave = (P4.d) this.f2836b;
        Intrinsics.checkNotNullParameter(slave, "$slave");
        Intrinsics.checkNotNullParameter(file, "file");
        slave.f6343g = (P4.b) this.f2837c;
        slave.f6342f = file;
        Runnable runnable = slave.f6344h;
        if (runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // A0.l
    public void c(Object obj, C4651m c4651m) {
        if (obj != null) {
            throw new ClassCastException();
        }
        ((G0.w) this.f2836b).lambda$setPlayer$1((y0.P) this.f2837c, null, c4651m);
    }

    @Override // s9.b
    public void d(int i7) {
        BannerViewPager this_run = (BannerViewPager) this.f2836b;
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        p4.m this$0 = (p4.m) this.f2837c;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this_run.getData().isEmpty()) {
            return;
        }
        HomeBannerModel homeBannerModel = (HomeBannerModel) this_run.getData().get(i7);
        androidx.fragment.app.N nRequireActivity = this$0.requireActivity();
        Intrinsics.checkNotNullExpressionValue(nRequireActivity, "requireActivity(...)");
        C0404b.j(nRequireActivity, homeBannerModel.getRedirect(), homeBannerModel.getTaskParams());
    }

    @Override // O6.a
    public void e(O6.b bVar) {
        ((O6.a) this.f2836b).e(bVar);
        ((O6.a) this.f2837c).e(bVar);
    }

    @Override // w5.InterfaceC4564b
    public Object execute() {
        switch (this.f2835a) {
            case 26:
                v5.h hVar = (v5.h) ((C4501f) this.f2836b).f37834c;
                hVar.getClass();
                Iterable iterable = (Iterable) this.f2837c;
                if (iterable.iterator().hasNext()) {
                    hVar.d().compileStatement("DELETE FROM events WHERE _id in " + v5.h.k(iterable)).execute();
                    break;
                }
                break;
            default:
                C4501f c4501f = (C4501f) this.f2836b;
                c4501f.getClass();
                Iterator it = ((HashMap) this.f2837c).entrySet().iterator();
                while (it.hasNext()) {
                    ((v5.h) c4501f.f37840i).i(((Integer) r2.getValue()).intValue(), EnumC4344c.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    public void f() {
        int i7 = 1;
        String appId = (String) this.f2837c;
        if (Y4.a.b(J4.d.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(appId, "$appId");
            com.facebook.internal.x xVar = (com.facebook.internal.x) this.f2836b;
            boolean zA = false;
            boolean z3 = xVar != null && xVar.f19758g;
            com.facebook.v vVar = com.facebook.v.f19952a;
            com.facebook.L l9 = com.facebook.L.f19444a;
            if (!Y4.a.b(com.facebook.L.class)) {
                try {
                    com.facebook.L.f19444a.e();
                    zA = com.facebook.L.f19450g.a();
                } catch (Throwable th) {
                    Y4.a.a(com.facebook.L.class, th);
                }
            }
            if (z3 && zA) {
                J4.d dVar = J4.d.f4355a;
                if (Y4.a.b(dVar)) {
                    return;
                }
                try {
                    if (J4.d.f4362h) {
                        return;
                    }
                    J4.d.f4362h = true;
                    com.facebook.v.c().execute(new D9.b(appId, i7));
                } catch (Throwable th2) {
                    Y4.a.a(dVar, th2);
                }
            }
        } catch (Throwable th3) {
            Y4.a.a(J4.d.class, th3);
        }
    }

    @Override // A0.k
    public void invoke(Object obj) {
        switch (this.f2835a) {
            case 0:
                ((y0.M) obj).onTracksChanged(((M) this.f2836b).f2674h, (a0) this.f2837c);
                return;
            case 1:
                if (obj != null) {
                    throw new ClassCastException();
                }
                ((G0.y) null).k0();
                return;
            case 2:
                if (obj != null) {
                    throw new ClassCastException();
                }
                ((G0.y) null).D();
                return;
            case 3:
                if (obj != null) {
                    throw new ClassCastException();
                }
                ((G0.y) null).f0();
                return;
            case 4:
                if (obj != null) {
                    throw new ClassCastException();
                }
                ((G0.y) null).N();
                return;
            case 5:
                if (obj != null) {
                    throw new ClassCastException();
                }
                G0.w.lambda$onVideoSizeChanged$22((G0.x) this.f2836b, (h0) this.f2837c, null);
                return;
            case 6:
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                ((G0.y) null).a0();
                return;
            case 7:
                if (obj != null) {
                    throw new ClassCastException();
                }
                ((G0.y) null).b0();
                return;
        }
    }

    @Override // com.unity3d.ads.IUnityAdsTokenListener
    public void onUnityAdsTokenReady(String str) {
        ((UnityAdsMediationAdapter) this.f2836b).lambda$collectSignal$0((MaxSignalCollectionListener) this.f2837c, str);
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem it) {
        switch (this.f2835a) {
            case 9:
                AdInfoModel adInfo = (AdInfoModel) this.f2837c;
                Intrinsics.checkNotNullParameter(adInfo, "$adInfo");
                Intrinsics.checkNotNullParameter(it, "it");
                ((J0.c) this.f2836b).r(adInfo);
                break;
            default:
                ((GoogleMediationAdapter) this.f2836b).lambda$showRewardedAd$1((String) this.f2837c, it);
                break;
        }
    }

    @Override // com.kwai.network.a.yn.b
    public void a(long j, long j9, long j10) {
        ((wo) this.f2836b).a((qj) this.f2837c, j, j9, j10);
    }

    @Override // com.kwai.network.a.b0.a.b, com.kwai.network.a.b0.a.e
    public void a(b0.a aVar) {
        switch (this.f2835a) {
            case 19:
                ((j5) this.f2836b).a((cl.b) this.f2837c, aVar);
                break;
            default:
                ((j5) this.f2836b).a((cl.e) this.f2837c, aVar);
                break;
        }
    }

    @Override // com.kwai.network.a.b0.a.g
    public void a(b0.a aVar, int i7, int i9, int i10, int i11) {
        ((j5) this.f2836b).a((cl.f) this.f2837c, aVar, i7, i9, i10, i11);
    }

    @Override // com.kwai.network.a.b0.a.c
    public boolean a(b0.a aVar, int i7, int i9) {
        return ((j5) this.f2836b).a((cl.c) this.f2837c, aVar, i7, i9);
    }

    @Override // p6.InterfaceC4215d
    public Object a(Ba.d dVar) {
        String strValueOf;
        switch (this.f2835a) {
            case 12:
                Context context = (Context) dVar.a(Context.class);
                switch (((com.facebook.appevents.l) this.f2837c).f19528a) {
                    case 14:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            strValueOf = String.valueOf(applicationInfo.targetSdkVersion);
                        } else {
                            strValueOf = "";
                        }
                        break;
                    case 15:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            strValueOf = String.valueOf(applicationInfo2.minSdkVersion);
                        } else {
                            strValueOf = "";
                        }
                        break;
                    case 16:
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            strValueOf = "tv";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            strValueOf = "watch";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            strValueOf = "auto";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            strValueOf = "embedded";
                        } else {
                            strValueOf = "";
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        strValueOf = installerPackageName == null ? "" : FirebaseCommonRegistrar.a(installerPackageName);
                        break;
                }
                return new V6.a((String) this.f2836b, strValueOf);
            default:
                String str = (String) this.f2836b;
                C4213b c4213b = (C4213b) this.f2837c;
                try {
                    Trace.beginSection(str);
                    return c4213b.f36049f.a(dVar);
                } finally {
                    Trace.endSection();
                }
        }
    }
}
