package R0;

import C1.C0356b;
import M.InterfaceC0585s;
import Va.C0633e;
import a.AbstractC0687a;
import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.C0750a0;
import androidx.view.MediatorLiveData;
import androidx.view.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import b4.G2;
import com.applovin.impl.N;
import com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.chuckerteam.chucker.internal.data.room.ChuckerDatabase;
import com.chuckerteam.chucker.internal.data.room.ChuckerDatabase_Impl;
import com.example.shortsky.ad.model.AdInfoModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.help.FeedbackHistoryActivity;
import com.example.shortsky.modules.help.SubmitFeedbackActivity;
import com.facebook.ads.MediaView;
import com.facebook.ads.MediaViewListener;
import com.facebook.internal.L;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.tabs.TabLayout;
import com.hjq.bar.OnTitleBarListener;
import com.hjq.bar.TitleBar;
import com.kwai.network.sdk.KwaiAdSDK;
import com.kwai.network.sdk.api.KwaiInitCallback;
import com.kwai.network.sdk.api.SdkConfig;
import d4.C3303a;
import e5.C3373e;
import f4.C3437C;
import f9.C3476c;
import h0.InterfaceC3566e;
import h6.AbstractC3622t;
import h6.C3626x;
import i.C3641C;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import k5.C3769c;
import ka.InterfaceC3792G;
import ka.InterfaceC3796K;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import m.InterfaceC3886k;
import m.MenuC3888m;
import n.C3968i;
import n.InterfaceC3974l;
import n.k1;
import n3.C4015c;
import n3.CallableC4013a;
import ob.AbstractC4133C;
import ob.AbstractC4167w;
import org.json.JSONObject;
import p9.EnumC4224a;
import w1.AbstractC4549a;
import y6.u0;

/* JADX INFO: loaded from: classes.dex */
public class G implements Va.f, Ya.n, X8.b, InterfaceC3566e, c7.m, KwaiInitCallback, MediaViewListener, N3.a, BiddingTokenCallback, PAGAppOpenAdInteractionListener, PAGRewardedAdInteractionListener, InterfaceC3886k, OnTitleBarListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6803b;

    public /* synthetic */ G(int i7, boolean z3) {
        this.f6802a = i7;
    }

    @Override // h0.InterfaceC3566e
    public void a() {
        MutableLiveData mutableLiveData;
        G2 g22 = (G2) this.f6803b;
        String strK = com.facebook.appevents.i.k(g22.f10706u);
        z4.k kVar = g22.H;
        if (kVar == null || (mutableLiveData = kVar.f39932c) == null) {
            return;
        }
        mutableLiveData.setValue(strK);
    }

    @Override // Va.f
    public C0633e b(Ia.b classId) {
        C0633e c0633eB;
        Intrinsics.checkNotNullParameter(classId, "classId");
        for (InterfaceC3792G interfaceC3792G : AbstractC0687a.t((InterfaceC3796K) this.f6803b, classId.f4102a)) {
            if ((interfaceC3792G instanceof Wa.d) && (c0633eB = ((Wa.d) interfaceC3792G).f8135i.b(classId)) != null) {
                return c0633eB;
            }
        }
        return null;
    }

    public JSONObject c(View view) {
        if (view == null) {
            return V7.b.a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        int[] iArr = (int[]) this.f6803b;
        view.getLocationOnScreen(iArr);
        return V7.b.a(iArr[0], iArr[1], width, height);
    }

    @Override // c7.m
    public Object construct() {
        Type type = (Type) this.f6803b;
        if (!(type instanceof ParameterizedType)) {
            throw new com.google.gson.t("Invalid EnumMap type: " + type.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return new EnumMap((Class) type2);
        }
        throw new com.google.gson.t("Invalid EnumMap type: " + type.toString());
    }

    public void d(String str) {
        String upperCase;
        EnumC4224a enumC4224a;
        LinkedList linkedList = (LinkedList) this.f6803b;
        upperCase = str.toUpperCase(Locale.ENGLISH);
        upperCase.getClass();
        switch (upperCase) {
            case "OPTIONS":
                enumC4224a = EnumC4224a.OPTIONS;
                break;
            case "GET":
                enumC4224a = EnumC4224a.GET;
                break;
            case "PUT":
                enumC4224a = EnumC4224a.PUT;
                break;
            case "HEAD":
                enumC4224a = EnumC4224a.HEAD;
                break;
            case "POST":
                enumC4224a = EnumC4224a.POST;
                break;
            case "PATCH":
                enumC4224a = EnumC4224a.PATCH;
                break;
            case "TRACE":
                enumC4224a = EnumC4224a.TRACE;
                break;
            case "DELETE":
                enumC4224a = EnumC4224a.DELETE;
                break;
            default:
                throw new UnsupportedOperationException(String.format("The value %1$s is not supported.", upperCase));
        }
        linkedList.add(enumC4224a);
    }

    @Override // m.InterfaceC3886k
    public void e(MenuC3888m menuC3888m) {
        switch (this.f6802a) {
            case 24:
                InterfaceC3886k interfaceC3886k = ((ActionMenuView) this.f6803b).f9293v;
                if (interfaceC3886k != null) {
                    interfaceC3886k.e(menuC3888m);
                }
                break;
            default:
                Toolbar toolbar = (Toolbar) this.f6803b;
                C3968i c3968i = toolbar.f9388a.f9291t;
                if (c3968i == null || !c3968i.k()) {
                    Iterator it = toolbar.f9375G.f5550b.iterator();
                    while (it.hasNext()) {
                        ((C0750a0) ((InterfaceC0585s) it.next())).f9990a.t(menuC3888m);
                    }
                }
                Z6.a aVar = toolbar.f9382O;
                if (aVar != null) {
                    aVar.e(menuC3888m);
                }
                break;
        }
    }

    @Override // N3.a
    public void f(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.n0(adInfoModel);
    }

    public Object g(P9.j jVar) {
        Object objG;
        C4015c c4015cP = ((ChuckerDatabase) this.f6803b).p();
        c4015cP.getClass();
        J4.j jVar2 = new J4.j(c4015cP, 3);
        ChuckerDatabase_Impl chuckerDatabase_Impl = (ChuckerDatabase_Impl) c4015cP.f34895b;
        if (chuckerDatabase_Impl.l() && chuckerDatabase_Impl.g().getWritableDatabase().n()) {
            objG = jVar2.call();
        } else {
            if (jVar.getContext().get(C1.F.f743a) != null) {
                throw new ClassCastException();
            }
            Map map = chuckerDatabase_Impl.k;
            Object objN = map.get("TransactionDispatcher");
            if (objN == null) {
                C1.G g10 = chuckerDatabase_Impl.f818c;
                if (g10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("internalTransactionExecutor");
                    g10 = null;
                }
                objN = AbstractC4133C.n(g10);
                map.put("TransactionDispatcher", objN);
            }
            Intrinsics.checkNotNull(objN, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            objG = AbstractC4133C.G((AbstractC4167w) objN, new C0356b(jVar2, null), jVar);
        }
        return objG == O9.a.f6161a ? objG : J9.A.f4453a;
    }

    public C1.C h(String code, String path) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(path, "path");
        String strG = path.length() > 0 ? AbstractC4549a.g("%", path, "%") : "%";
        C4015c c4015cP = ((ChuckerDatabase) this.f6803b).p();
        c4015cP.getClass();
        C1.z zVarA = C1.z.a(3, "SELECT id, requestDate, tookMs, protocol, method, host, path, scheme, responseCode, requestPayloadSize, responsePayloadSize, error, graphQLDetected, graphQlOperationName FROM transactions WHERE responseCode LIKE ? AND (path LIKE ? OR graphQlOperationName LIKE ?) ORDER BY requestDate DESC");
        zVarA.g(1, code + "%");
        zVarA.g(2, strG);
        zVarA.g(3, strG);
        return ((ChuckerDatabase_Impl) c4015cP.f34895b).f820e.a(new String[]{"transactions"}, new CallableC4013a(c4015cP, zVarA, 0));
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object] */
    public MediatorLiveData i(long j) {
        C4015c c4015cP = ((ChuckerDatabase) this.f6803b).p();
        c4015cP.getClass();
        C1.z zVarA = C1.z.a(1, "SELECT * FROM transactions WHERE id = ?");
        zVarA.E(1, j);
        ChuckerDatabase_Impl chuckerDatabase_Impl = (ChuckerDatabase_Impl) c4015cP.f34895b;
        CallableC4013a callableC4013a = new CallableC4013a(c4015cP, zVarA, 1);
        C1.C cA = chuckerDatabase_Impl.f820e.a(new String[]{"transactions"}, callableC4013a);
        B4.d areEqual = new B4.d(19);
        Executor executor = ArchTaskExecutor.getIOThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executor, "getIOThreadExecutor(...)");
        Intrinsics.checkNotNullParameter(cA, "<this>");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(areEqual, "areEqual");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = o3.n.f35403a;
        mediatorLiveData.addSource(cA, new C3437C(1, new o3.m(executor, objectRef, areEqual, mediatorLiveData)));
        return mediatorLiveData;
    }

    public void j(String str, Object... objArr) {
        List listAsList = Arrays.asList(objArr);
        C3626x c3626x = (C3626x) this.f6803b;
        Collection collection = (Collection) c3626x.get(str);
        if (collection != null) {
            for (Object obj : listAsList) {
                AbstractC3622t.c(str, obj);
                collection.add(obj);
            }
            return;
        }
        Iterator it = listAsList.iterator();
        if (it.hasNext()) {
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                Object next = it.next();
                AbstractC3622t.c(str, next);
                arrayList.add(next);
            }
            c3626x.put(str, arrayList);
        }
    }

    @Override // Ya.n
    public void lock() {
        ((Lock) this.f6803b).lock();
    }

    @Override // N3.a
    public void o(AdInfoModel adInfoModel, boolean z3) {
        com.bumptech.glide.d.i0(adInfoModel);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdClicked() {
        switch (this.f6802a) {
            case 21:
                MediationAppOpenAdCallback mediationAppOpenAdCallback = ((C3769c) this.f6803b).f33883e;
                if (mediationAppOpenAdCallback != null) {
                    mediationAppOpenAdCallback.reportAdClicked();
                }
                break;
            default:
                MediationRewardedAdCallback mediationRewardedAdCallback = ((k5.m) this.f6803b).f33918e;
                if (mediationRewardedAdCallback != null) {
                    mediationRewardedAdCallback.reportAdClicked();
                }
                break;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdDismissed() {
        switch (this.f6802a) {
            case 21:
                MediationAppOpenAdCallback mediationAppOpenAdCallback = ((C3769c) this.f6803b).f33883e;
                if (mediationAppOpenAdCallback != null) {
                    mediationAppOpenAdCallback.onAdClosed();
                }
                break;
            default:
                MediationRewardedAdCallback mediationRewardedAdCallback = ((k5.m) this.f6803b).f33918e;
                if (mediationRewardedAdCallback != null) {
                    mediationRewardedAdCallback.onAdClosed();
                }
                break;
        }
    }

    @Override // X8.b
    public void onAdLoaded() {
        switch (this.f6802a) {
            case 6:
                C6.c cVar = (C6.c) this.f6803b;
                ((Z8.a) cVar.f962d).f8916b.put(((X8.c) cVar.f961c).f8484a, (b9.f) cVar.f960b);
                break;
            default:
                C6.c cVar2 = (C6.c) this.f6803b;
                ((Z8.a) cVar2.f962d).f8916b.put(((X8.c) cVar2.f961c).f8484a, (C3476c) cVar2.f960b);
                break;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdShowed() {
        switch (this.f6802a) {
            case 21:
                C3769c c3769c = (C3769c) this.f6803b;
                MediationAppOpenAdCallback mediationAppOpenAdCallback = c3769c.f33883e;
                if (mediationAppOpenAdCallback != null) {
                    mediationAppOpenAdCallback.onAdOpened();
                    c3769c.f33883e.reportAdImpression();
                }
                break;
            default:
                k5.m mVar = (k5.m) this.f6803b;
                MediationRewardedAdCallback mediationRewardedAdCallback = mVar.f33918e;
                if (mediationRewardedAdCallback != null) {
                    mediationRewardedAdCallback.onAdOpened();
                    mVar.f33918e.reportAdImpression();
                }
                break;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
    public void onBiddingTokenCollected(String str) {
        ((SignalCallbacks) this.f6803b).onSuccess(str);
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onComplete(MediaView mediaView) {
        MediationNativeAdCallback mediationNativeAdCallback = ((C3373e) this.f6803b).f31460d;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onVideoComplete();
        }
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onEnterFullscreen(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onExitFullscreen(MediaView mediaView) {
    }

    @Override // com.kwai.network.sdk.api.KwaiInitCallback
    public void onFail(int i7, String str) {
        ((SdkConfig) this.f6803b).ksInitCallback.onFail(i7, str);
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onFullscreenBackground(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onFullscreenForeground(MediaView mediaView) {
    }

    @Override // com.hjq.bar.OnTitleBarListener
    public void onLeftClick(TitleBar titleBar) {
        switch (this.f6802a) {
            case 27:
                ((FeedbackHistoryActivity) this.f6803b).finish();
                break;
            default:
                ((SubmitFeedbackActivity) this.f6803b).finish();
                break;
        }
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onPause(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onPlay(MediaView mediaView) {
    }

    @Override // com.kwai.network.sdk.api.KwaiInitCallback
    public void onSuccess() {
        KwaiAdSDK.sHasInit.set(true);
        ((SdkConfig) this.f6803b).ksInitCallback.onSuccess();
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
    public void onUserEarnedReward(PAGRewardItem pAGRewardItem) {
        MediationRewardedAdCallback mediationRewardedAdCallback = ((k5.m) this.f6803b).f33918e;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onUserEarnedReward();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
    public void onUserEarnedRewardFail(int i7, String str) {
        Log.d(PangleMediationAdapter.TAG, u0.q(i7, "Failed to reward user: " + str).toString());
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onVolumeChange(MediaView mediaView, float f5) {
    }

    @Override // N3.a
    public void q(AdInfoModel adInfoModel, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.j0(adInfoModel);
    }

    @Override // N3.a
    public void t(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        Z5.e eVar = DramaPlayActivity.f19263w;
        long jElapsedRealtime = SystemClock.elapsedRealtime() / ((long) 1000);
        eVar.getClass();
        DramaPlayActivity.f19265y = jElapsedRealtime;
        Activity activity = (Activity) this.f6803b;
        Intrinsics.checkNotNull(activity);
        E3.h.a(activity, "back_interstitial");
    }

    @Override // Ya.n
    public void unlock() {
        ((Lock) this.f6803b).unlock();
    }

    @Override // N3.a
    public void v(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.m0(adInfoModel);
    }

    @Override // N3.a
    public void w(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.g0(adInfoModel);
    }

    @Override // m.InterfaceC3886k
    public boolean x(MenuC3888m menuC3888m, MenuItem menuItem) {
        boolean zOnMenuItemSelected;
        switch (this.f6802a) {
            case 24:
                InterfaceC3974l interfaceC3974l = ((ActionMenuView) this.f6803b).f9286A;
                if (interfaceC3974l == null) {
                    return false;
                }
                Toolbar toolbar = (Toolbar) ((Z6.a) interfaceC3974l).f8862b;
                if (toolbar.f9375G.a(menuItem)) {
                    zOnMenuItemSelected = true;
                } else {
                    k1 k1Var = toolbar.f9376I;
                    zOnMenuItemSelected = k1Var != null ? ((C3641C) ((C3303a) k1Var).f31009b).f32957b.f33066a.onMenuItemSelected(0, menuItem) : false;
                }
                return zOnMenuItemSelected;
            default:
                Z6.a aVar = ((Toolbar) this.f6803b).f9382O;
                return false;
        }
    }

    public /* synthetic */ G(Object obj, int i7) {
        this.f6802a = i7;
        this.f6803b = obj;
    }

    public G(ChuckerDatabase database) {
        this.f6802a = 23;
        Intrinsics.checkNotNullParameter(database, "database");
        this.f6803b = database;
    }

    public G(InterfaceC3796K packageFragmentProvider) {
        this.f6802a = 4;
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        this.f6803b = packageFragmentProvider;
    }

    public G(String action, Bundle bundle) {
        Uri uriB;
        this.f6802a = 11;
        Intrinsics.checkNotNullParameter(action, "action");
        bundle = bundle == null ? new Bundle() : bundle;
        com.facebook.internal.B[] bArrValuesCustom = com.facebook.internal.B.valuesCustom();
        ArrayList arrayList = new ArrayList(bArrValuesCustom.length);
        for (com.facebook.internal.B b8 : bArrValuesCustom) {
            arrayList.add(b8.f19619a);
        }
        if (arrayList.contains(action)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            com.facebook.v vVar = com.facebook.v.f19952a;
            uriB = L.b(N.m("%s", "java.lang.String.format(format, *args)", 1, new Object[]{"fb.gg"}), Intrinsics.stringPlus("/dialog/", action), bundle);
        } else {
            Intrinsics.checkNotNullParameter(action, "action");
            uriB = L.b(L.q(), com.facebook.v.d() + "/dialog/" + action, bundle);
        }
        this.f6803b = uriB;
    }

    public G(int i7) {
        Handler handler;
        Handler handlerA;
        this.f6802a = i7;
        switch (i7) {
            case 3:
                this.f6803b = new int[2];
                return;
            case 18:
                this.f6803b = C3626x.a();
                return;
            case 26:
                this.f6803b = new LinkedList();
                return;
            default:
                Looper mainLooper = Looper.getMainLooper();
                if (Build.VERSION.SDK_INT >= 28) {
                    handlerA = I.j.a(mainLooper);
                } else {
                    try {
                        handler = (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(mainLooper, null, Boolean.TRUE);
                    } catch (IllegalAccessException e2) {
                        e = e2;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                    } catch (InstantiationException e10) {
                        e = e10;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                    } catch (NoSuchMethodException e11) {
                        e = e11;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                    } catch (InvocationTargetException e12) {
                        Throwable cause = e12.getCause();
                        if (!(cause instanceof RuntimeException)) {
                            if (cause instanceof Error) {
                                throw ((Error) cause);
                            }
                            throw new RuntimeException(cause);
                        }
                        throw ((RuntimeException) cause);
                    }
                    handlerA = handler;
                    break;
                }
                this.f6803b = handlerA;
                return;
        }
    }

    public G(CoordinatorLayout coordinatorLayout, TabLayout tabLayout, MaterialToolbar materialToolbar, TextView textView, ViewPager viewPager) {
        this.f6802a = 9;
        this.f6803b = textView;
    }

    public G(Lock lock) {
        this.f6802a = 5;
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.f6803b = lock;
    }

    public G(p2.m mVar) {
        this.f6802a = 29;
        this.f6803b = K9.F.K(mVar.f35908a);
    }

    public G(UUID uuid, int i7, byte[] bArr) {
        this.f6802a = 17;
        this.f6803b = uuid;
    }
}
