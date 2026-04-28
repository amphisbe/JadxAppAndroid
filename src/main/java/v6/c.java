package V6;

import Ba.m;
import Gb.l;
import H2.B;
import H2.C;
import H2.C0489b;
import H2.InterfaceC0488a;
import H2.r;
import H2.w;
import I0.d;
import Ia.f;
import K8.h;
import K9.t;
import M.F;
import M.InterfaceC0592z;
import M.L0;
import Sa.o;
import android.R;
import android.animation.ValueAnimator;
import android.app.UiModeManager;
import android.content.ContentResolver;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.view.MutableLiveData;
import b4.E3;
import b4.Y2;
import b9.k;
import c4.C1063k;
import c4.C1064l;
import com.adjust.sdk.Constants;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.bumptech.glide.e;
import com.bumptech.glide.load.data.j;
import com.example.shortsky.ad.model.AdInfoModel;
import com.example.shortsky.model.WithdrawModel;
import com.example.shortsky.modules.settings.AccountManageActivity;
import com.example.shortsky.modules.vip.VipStateActivity;
import com.facebook.appevents.g;
import com.facebook.appevents.i;
import com.facebook.v;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.hjq.bar.OnTitleBarListener;
import com.hjq.bar.TitleBar;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import h0.InterfaceC3566e;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import o4.q;
import org.json.JSONException;
import org.json.JSONObject;
import p4.C4205c;
import pa.C4226b;
import qa.n;
import sa.EnumC4419c;
import t.AbstractC4428f;
import wa.C4571d;
import xa.C4626p;
import xa.C4631u;
import y0.AbstractC4645g;
import za.EnumC4753f;

/* JADX INFO: loaded from: classes3.dex */
public class c implements OnTitleBarListener, m, r2.b, N3.a, r, InterfaceC0488a, B, X8.b, InterfaceC3566e, InterfaceC0592z, OnUserEarnedRewardListener, InstallReferrerStateListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile c f7950c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f7952b;

    public /* synthetic */ c(Object obj, int i7) {
        this.f7951a = i7;
        this.f7952b = obj;
    }

    public int A() {
        return 1;
    }

    public void B() {
        View view = (View) this.f7952b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C(int r17, boolean r18) {
        /*
            Method dump skipped, instruction units count: 773
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: V6.c.C(int, boolean):void");
    }

    public void D(d dVar) {
    }

    public void E(P8.a aVar, int i7) {
        h hVar = (h) this.f7952b;
        if (hVar.f4849x0 == null && i7 != 0) {
            hVar.f4849x0 = new Paint();
        }
        if (aVar.equals(hVar.f4843u0)) {
            hVar.f4779D0 = i7;
        } else if (aVar.equals(hVar.f4845v0)) {
            hVar.f4781E0 = i7;
        }
    }

    public InterfaceC3811f F(n javaClass) {
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        Ia.c cVarC = javaClass.c();
        if (cVarC != null) {
            EnumC4753f[] enumC4753fArr = EnumC4753f.f39948a;
        }
        Class<?> declaringClass = javaClass.f36427a.getDeclaringClass();
        n nVar = declaringClass != null ? new n(declaringClass) : null;
        if (nVar != null) {
            InterfaceC3811f interfaceC3811fF = F(nVar);
            o oVarH = interfaceC3811fF != null ? interfaceC3811fF.H() : null;
            InterfaceC3814i interfaceC3814iG = oVarH != null ? oVarH.g(javaClass.e(), EnumC4419c.f37294h) : null;
            if (interfaceC3814iG instanceof InterfaceC3811f) {
                return (InterfaceC3811f) interfaceC3814iG;
            }
            return null;
        }
        if (cVarC == null) {
            return null;
        }
        Ia.c cVarE = cVarC.e();
        Intrinsics.checkNotNullExpressionValue(cVarE, "parent(...)");
        C4626p c4626p = (C4626p) t.E0(((C4571d) this.f7952b).a(cVarE));
        if (c4626p == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(javaClass, "jClass");
        C4631u c4631u = c4626p.j.f38796d;
        c4631u.getClass();
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        return c4631u.v(javaClass.e(), javaClass);
    }

    public void G(M8.b bVar) {
        int iOrdinal = bVar.ordinal();
        h hVar = (h) this.f7952b;
        switch (iOrdinal) {
            case 0:
                M8.b bVar2 = hVar.f4773A0;
                M8.b bVar3 = M8.b.None;
                if (bVar2 != bVar3 && hVar.f4807b == 0) {
                    hVar.v(bVar3);
                } else if (hVar.f4807b != 0) {
                    h(0);
                }
                break;
            case 1:
                if (!hVar.f4773A0.f5805e && hVar.s(hVar.f4774B)) {
                    hVar.v(M8.b.PullDownToRefresh);
                } else {
                    hVar.setViceState(M8.b.PullDownToRefresh);
                }
                break;
            case 2:
                if (hVar.s(hVar.f4776C)) {
                    M8.b bVar4 = hVar.f4773A0;
                    if (!bVar4.f5805e && !bVar4.f5806f && (!hVar.f4801T || !hVar.H || !hVar.f4802U)) {
                        hVar.v(M8.b.PullUpToLoad);
                    }
                }
                hVar.setViceState(M8.b.PullUpToLoad);
                break;
            case 3:
                if (!hVar.f4773A0.f5805e && hVar.s(hVar.f4774B)) {
                    hVar.v(M8.b.PullDownCanceled);
                    G(M8.b.None);
                } else {
                    hVar.setViceState(M8.b.PullDownCanceled);
                }
                break;
            case 4:
                if (!hVar.s(hVar.f4776C) || hVar.f4773A0.f5805e || (hVar.f4801T && hVar.H && hVar.f4802U)) {
                    hVar.setViceState(M8.b.PullUpCanceled);
                } else {
                    hVar.v(M8.b.PullUpCanceled);
                    G(M8.b.None);
                }
                break;
            case 5:
                if (!hVar.f4773A0.f5805e && hVar.s(hVar.f4774B)) {
                    hVar.v(M8.b.ReleaseToRefresh);
                } else {
                    hVar.setViceState(M8.b.ReleaseToRefresh);
                }
                break;
            case 6:
                if (hVar.s(hVar.f4776C)) {
                    M8.b bVar5 = hVar.f4773A0;
                    if (!bVar5.f5805e && !bVar5.f5806f && (!hVar.f4801T || !hVar.H || !hVar.f4802U)) {
                        hVar.v(M8.b.ReleaseToLoad);
                    }
                }
                hVar.setViceState(M8.b.ReleaseToLoad);
                break;
            case 7:
                if (!hVar.f4773A0.f5805e && hVar.s(hVar.f4774B)) {
                    hVar.v(M8.b.ReleaseToTwoLevel);
                } else {
                    hVar.setViceState(M8.b.ReleaseToTwoLevel);
                }
                break;
            case 8:
            default:
                hVar.v(bVar);
                break;
            case 9:
                if (!hVar.f4773A0.f5805e && hVar.s(hVar.f4774B)) {
                    hVar.v(M8.b.RefreshReleased);
                } else {
                    hVar.setViceState(M8.b.RefreshReleased);
                }
                break;
            case 10:
                if (!hVar.f4773A0.f5805e && hVar.s(hVar.f4776C)) {
                    hVar.v(M8.b.LoadReleased);
                } else {
                    hVar.setViceState(M8.b.LoadReleased);
                }
                break;
            case 11:
                hVar.setStateRefreshing(true);
                break;
            case 12:
                hVar.setStateLoading(true);
                break;
        }
    }

    public void H() {
        View viewFindViewById;
        View view = (View) this.f7952b;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new F(0, viewFindViewById));
    }

    @Override // h0.InterfaceC3566e
    public void a() {
        MutableLiveData mutableLiveData;
        MutableLiveData<String> accountData;
        switch (this.f7951a) {
            case 23:
                Y2 y22 = (Y2) this.f7952b;
                String strK = i.k(y22.f11061s);
                q qVar = y22.f11066x;
                if (qVar != null && (mutableLiveData = qVar.f35472c) != null) {
                    mutableLiveData.setValue(strK);
                    break;
                }
                break;
            default:
                E3 e32 = (E3) this.f7952b;
                String strK2 = i.k(e32.f10665J);
                WithdrawModel withdrawModel = e32.f10610w;
                if (withdrawModel != null && (accountData = withdrawModel.getAccountData()) != null) {
                    accountData.setValue(strK2);
                    break;
                }
                break;
        }
    }

    @Override // r2.b
    public void b(Drawable result) {
        Intrinsics.checkNotNullParameter(result, "result");
        ((C4205c) this.f7952b).invoke(result);
    }

    public JSONObject d(View view) {
        int currentModeType;
        JSONObject jSONObjectA = L7.b.a(0, 0, 0, 0);
        UiModeManager uiModeManager = e.f16573a;
        try {
            jSONObjectA.put("noOutputDevice", L7.a.f5358a[AbstractC4428f.d((uiModeManager == null || (currentModeType = uiModeManager.getCurrentModeType()) == 1 || currentModeType != 4) ? 2 : i.f19516a)] == 1);
        } catch (JSONException e2) {
            g.a("Error with setting output device status", e2);
        }
        return jSONObjectA;
    }

    @Override // N3.a
    public void f(AdInfoModel adInfoModel) {
        switch (this.f7951a) {
            case 6:
                com.bumptech.glide.d.n0(adInfoModel);
                break;
            default:
                com.bumptech.glide.d.n0(adInfoModel);
                break;
        }
    }

    public void g(d dVar) {
    }

    public ValueAnimator h(int i7) {
        h hVar = (h) this.f7952b;
        return hVar.m(i7, 0, hVar.f4852z, hVar.f4815f);
    }

    @Override // Ba.m
    public void i() {
    }

    @Override // Ba.m
    public Ba.n j(f fVar) {
        String strB = fVar.b();
        if ("data".equals(strB) || "filePartClassNames".equals(strB)) {
            return new Ca.d(this, 0);
        }
        if ("strings".equals(strB)) {
            return new Ca.d(this, 1);
        }
        return null;
    }

    @Override // Ba.m
    public m k(Ia.b bVar, f fVar) {
        return null;
    }

    @Override // H2.B
    public com.bumptech.glide.load.data.e l(Uri uri) {
        return new com.bumptech.glide.load.data.a((ContentResolver) this.f7952b, uri, 1);
    }

    @Override // Ba.m
    public void m(f fVar, Na.f fVar2) {
    }

    public Object n(Cb.g descriptor) {
        Gb.m key = l.f3431a;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) ((ConcurrentHashMap) this.f7952b).get(descriptor);
        Object obj = map != null ? map.get(key) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }

    @Override // N3.a
    public void o(AdInfoModel ad, boolean z3) {
        switch (this.f7951a) {
            case 6:
                Intrinsics.checkNotNullParameter(ad, "ad");
                ((W9.a) this.f7952b).invoke();
                break;
            default:
                com.bumptech.glide.d.i0(ad);
                break;
        }
    }

    @Override // X8.b
    public void onAdLoaded() {
        C6.c cVar = (C6.c) this.f7952b;
        ((Z8.a) cVar.f962d).f8916b.put(((X8.c) cVar.f961c).f8484a, (b9.f) cVar.f960b);
    }

    @Override // M.InterfaceC0592z
    public L0 onApplyWindowInsets(View view, L0 l0) {
        int iA = l0.a();
        b6.f fVar = (b6.f) this.f7952b;
        fVar.f11777m = iA;
        fVar.f11778n = l0.b();
        fVar.f11779o = l0.c();
        fVar.e();
        return l0;
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerServiceDisconnected() {
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerSetupFinished(int i7) {
        if (Y4.a.b(this)) {
            return;
        }
        InstallReferrerClient installReferrerClient = (InstallReferrerClient) this.f7952b;
        try {
            if (i7 == 0) {
                try {
                    ReferrerDetails installReferrer = installReferrerClient.getInstallReferrer();
                    Intrinsics.checkNotNullExpressionValue(installReferrer, "{\n                      referrerClient.installReferrer\n                    }");
                    String installReferrer2 = installReferrer.getInstallReferrer();
                    if (installReferrer2 != null && (u.F(installReferrer2, "fb", false) || u.F(installReferrer2, "facebook", false))) {
                        v.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString(Constants.INSTALL_REFERRER, installReferrer2).apply();
                    }
                    v.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
                } catch (RemoteException unused) {
                    return;
                }
            } else if (i7 == 2) {
                v.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
            }
            try {
                installReferrerClient.endConnection();
            } catch (Exception unused2) {
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    @Override // com.hjq.bar.OnTitleBarListener
    public void onLeftClick(TitleBar titleBar) {
        switch (this.f7951a) {
            case 1:
                ((AccountManageActivity) this.f7952b).finish();
                break;
            default:
                ((VipStateActivity) this.f7952b).finish();
                break;
        }
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem rewardItem) {
        ((k) this.f7952b).f11821c.onUserEarnedReward();
    }

    public I0.b p() {
        return (I0.b) this.f7952b;
    }

    @Override // N3.a
    public void q(AdInfoModel adInfoModel, String str) {
        switch (this.f7951a) {
            case 6:
                com.bumptech.glide.d.k0(adInfoModel, str);
                break;
            default:
                com.bumptech.glide.d.k0(adInfoModel, str);
                break;
        }
    }

    @Override // H2.r
    public H2.q q0(w wVar) {
        switch (this.f7951a) {
            case 10:
                return new C0489b(0, (AssetManager) this.f7952b, this);
            default:
                return new C(this);
        }
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        switch (this.f7951a) {
            case 6:
                com.bumptech.glide.d.j0(adInfoModel);
                break;
            default:
                com.bumptech.glide.d.j0(adInfoModel);
                break;
        }
    }

    @Override // Ba.m
    public void s(f fVar, Object obj) {
        String strB = fVar.b();
        boolean zEquals = "version".equals(strB);
        Ca.e eVar = (Ca.e) this.f7952b;
        if (zEquals) {
            if (obj instanceof int[]) {
                eVar.f1051a = (int[]) obj;
            }
        } else if ("multifileClassName".equals(strB)) {
            eVar.f1052b = obj instanceof String ? (String) obj : null;
        }
    }

    @Override // N3.a
    public void t(AdInfoModel adInfoModel) {
        switch (this.f7951a) {
            case 6:
                com.bumptech.glide.d.h0(adInfoModel);
                break;
            default:
                com.bumptech.glide.d.h0(adInfoModel);
                break;
        }
    }

    @Override // Ba.m
    public void u(f fVar, Ia.b bVar, f fVar2) {
    }

    @Override // N3.a
    public void v(AdInfoModel adInfoModel) {
        switch (this.f7951a) {
            case 6:
                com.bumptech.glide.d.m0(adInfoModel);
                break;
            default:
                com.bumptech.glide.d.m0(adInfoModel);
                break;
        }
    }

    @Override // N3.a
    public void w(AdInfoModel ad) {
        switch (this.f7951a) {
            case 6:
                com.bumptech.glide.d.g0(ad);
                break;
            default:
                Intrinsics.checkNotNullParameter(ad, "ad");
                com.bumptech.glide.d.g0(ad);
                C1064l c1064l = (C1064l) this.f7952b;
                if (!c1064l.f12105C) {
                    c1064l.f12105C = true;
                    long jCurrentTimeMillis = (c1064l.f12103A * ((long) 1000)) + System.currentTimeMillis();
                    Intrinsics.checkNotNullParameter("yyyy-MM-dd HH:mm", "format");
                    String str = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date(jCurrentTimeMillis));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    String msg = "DownloadAdDialog 完成时间 " + str;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
                    y2.t.f39290g.f39293b.add(new C1063k(c1064l, jCurrentTimeMillis));
                    break;
                }
                break;
        }
    }

    @Override // H2.InterfaceC0488a
    public com.bumptech.glide.load.data.e x(AssetManager assetManager, String str) {
        return new j(assetManager, str, 0);
    }

    public Object y(Cb.g descriptor, W9.a defaultValue) {
        Gb.m key = l.f3431a;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Object objN = n(descriptor);
        if (objN != null) {
            return objN;
        }
        Object value = defaultValue.invoke();
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f7952b;
        Object concurrentHashMap2 = concurrentHashMap.get(descriptor);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap(1);
            concurrentHashMap.put(descriptor, concurrentHashMap2);
        }
        ((Map) concurrentHashMap2).put(key, value);
        return value;
    }

    public UUID z() {
        return AbstractC4645g.f39107a;
    }

    public c(C4226b kotlinJvmBinaryClass) {
        this.f7951a = 2;
        Intrinsics.checkNotNullParameter(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
        this.f7952b = kotlinJvmBinaryClass;
    }

    public c(C4571d packageFragmentProvider) {
        this.f7951a = 17;
        ua.h javaResolverCache = ua.h.f37886b;
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(javaResolverCache, "javaResolverCache");
        this.f7952b = packageFragmentProvider;
    }

    public c(int i7) {
        this.f7951a = i7;
        switch (i7) {
            case 7:
                this.f7952b = new ArrayDeque();
                break;
            case 9:
                this.f7952b = new ConcurrentHashMap(1);
                break;
            case 16:
                this.f7952b = new CopyOnWriteArrayList();
                break;
            case 18:
                break;
            case 20:
                this.f7952b = new LinkedHashSet();
                break;
            case 28:
                SharedPreferences sharedPreferences = v.a().getSharedPreferences("com.facebook.AuthenticationTokenManager.SharedPreferences", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "FacebookSdk.getApplicationContext()\n              .getSharedPreferences(\n                  AuthenticationTokenManager.SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
                Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
                this.f7952b = sharedPreferences;
                break;
            default:
                this.f7952b = new HashSet();
                break;
        }
    }

    public c(InstallReferrerClient installReferrerClient, N6.e eVar) {
        this.f7951a = 29;
        this.f7952b = installReferrerClient;
    }
}
