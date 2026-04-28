package Z6;

import D2.y;
import K9.F;
import K9.w;
import K9.x;
import Za.AbstractC0685y;
import a.AbstractC0687a;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import c7.u;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.example.shortsky.Config;
import com.example.shortsky.ad.model.AdInfoModel;
import com.example.shortsky.modules.coin.CoinDetailActivity;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.giftcard.GiftCardDetailActivity;
import com.example.shortsky.modules.help.FeedbackDetailsActivity;
import com.example.shortsky.modules.help.HelpContentActivity;
import com.facebook.L;
import com.facebook.v;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.gson.t;
import com.hjq.bar.OnTitleBarListener;
import com.hjq.bar.TitleBar;
import f2.C3429c;
import f4.U;
import f9.C3476c;
import h2.C3588b;
import h2.C3589c;
import h2.C3592f;
import h2.C3593g;
import i.C3641C;
import i.r;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import k0.C3735a;
import k0.InterfaceC3736b;
import k2.C3759l;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3811f;
import ka.InterfaceC3826u;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import la.InterfaceC3861h;
import m.AbstractC3879d;
import m.InterfaceC3886k;
import m.InterfaceC3900y;
import m.MenuC3888m;
import m.SubMenuC3875F;
import n.C3968i;
import n.InterfaceC3974l;
import n9.C4043a;
import n9.C4044b;
import na.C4082t;
import s2.InterfaceC4409c;
import va.C4538e;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements InterfaceC3826u, c7.m, X8.b, OnTitleBarListener, N3.a, InterfaceC3900y, InterfaceC3886k, i1.b, PAGNativeAdInteractionListener, InterfaceC3736b, InterfaceC3974l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8862b;

    public /* synthetic */ a(Object obj, int i7) {
        this.f8861a = i7;
        this.f8862b = obj;
    }

    public static p2.o I(C3759l c3759l, p2.h hVar, n2.b bVar, n2.c cVar) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(hVar.f35868a.getResources(), cVar.f34879a);
        Map map = cVar.f34880b;
        Object obj = map.get("coil#disk_cache_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("coil#is_sampled");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Bitmap.Config[] configArr = u2.g.f37762a;
        return new p2.o(bitmapDrawable, hVar, 1, bVar, str, zBooleanValue, c3759l != null && c3759l.f33787g);
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u A(InterfaceC3811f owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return this;
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u B() {
        return this;
    }

    public void C(String str) {
        int i7;
        C4043a c4043a = new C4043a();
        LinkedList linkedList = new LinkedList();
        if (!TextUtils.isEmpty(str)) {
            while (str.startsWith("/")) {
                str = str.substring(1);
            }
            while (true) {
                if (!str.endsWith("/")) {
                    break;
                } else {
                    str = str.substring(0, str.length() - 1);
                }
            }
            for (String str2 : str.split("/")) {
                linkedList.add(new C4044b(str2, str2.contains("{")));
            }
        }
        c4043a.f35038a = Collections.unmodifiableList(linkedList);
        ((LinkedList) this.f8862b).add(c4043a);
    }

    public C3593g D() {
        C3589c c3589cD;
        G1.b bVar = (G1.b) this.f8862b;
        C3592f c3592f = (C3592f) bVar.f3230e;
        synchronized (c3592f) {
            bVar.c(true);
            c3589cD = c3592f.d(((C3588b) bVar.f3228c).f32588a);
        }
        if (c3589cD != null) {
            return new C3593g(c3589cD);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public n2.c E(p2.h r18, n2.b r19, q2.C4249f r20, int r21) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Z6.a.E(p2.h, n2.b, q2.f, int):n2.c");
    }

    public Boolean F() {
        Bundle bundle = (Bundle) this.f8862b;
        if (bundle.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(bundle.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    public void G(Bundle bundle, String str) {
        v vVar = v.f19952a;
        if (L.c()) {
            ((com.facebook.appevents.k) this.f8862b).f(bundle, str);
        }
    }

    public n2.b H(p2.h hVar, Object obj, p2.l lVar, C3429c c3429c) {
        String strA;
        Map linkedHashMap;
        hVar.getClass();
        List list = ((f2.k) this.f8862b).f31772g.f31741c;
        int size = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                strA = null;
                break;
            }
            J9.j jVar = (J9.j) list.get(i7);
            l2.b bVar = (l2.b) jVar.f4471a;
            if (((Class) jVar.f4472b).isAssignableFrom(obj.getClass())) {
                Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                strA = bVar.a(obj, lVar);
                if (strA != null) {
                    break;
                }
            }
            i7++;
        }
        if (strA == null) {
            return null;
        }
        Map map = hVar.f35885t.f35908a;
        boolean zIsEmpty = map.isEmpty();
        x xVar = x.f4883a;
        if (zIsEmpty) {
            F.x();
            linkedHashMap = xVar;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = map.entrySet().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getValue().getClass();
                throw new ClassCastException();
            }
        }
        List list2 = hVar.f35873f;
        if (list2.isEmpty() && linkedHashMap.isEmpty()) {
            F.x();
            return new n2.b(strA, xVar);
        }
        LinkedHashMap linkedHashMapK = F.K(linkedHashMap);
        if (!list2.isEmpty()) {
            int size2 = list2.size();
            for (int i9 = 0; i9 < size2; i9++) {
                linkedHashMapK.put(AbstractC3879d.k(i9, "coil#transformation_"), ((InterfaceC4409c) list2.get(i9)).b());
            }
            linkedHashMapK.put("coil#transformation_size", lVar.f35897d.toString());
        }
        return new n2.b(strA, linkedHashMapK);
    }

    public void J(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        ((b6.f) this.f8862b).a(0);
    }

    @Override // m.InterfaceC3900y
    public void a(MenuC3888m menuC3888m, boolean z3) {
        switch (this.f8861a) {
            case 16:
                ((i.v) this.f8862b).r(menuC3888m);
                break;
            default:
                if (menuC3888m instanceof SubMenuC3875F) {
                    ((SubMenuC3875F) menuC3888m).f34309z.k().c(false);
                }
                InterfaceC3900y interfaceC3900y = ((C3968i) this.f8862b).f34724e;
                if (interfaceC3900y != null) {
                    interfaceC3900y.a(menuC3888m, z3);
                }
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [W9.l, kotlin.jvm.internal.Lambda] */
    @Override // k0.InterfaceC3736b
    public Object b(C3735a c3735a) {
        return ((Lambda) this.f8862b).invoke(c3735a);
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3827v build() {
        return (bb.c) this.f8862b;
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u c(List parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return this;
    }

    @Override // c7.m
    public Object construct() {
        switch (this.f8861a) {
            case 3:
                Class cls = (Class) this.f8862b;
                try {
                    return u.f12219a.a(cls);
                } catch (Exception e2) {
                    throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e2);
                }
            case 4:
                Type type = (Type) this.f8862b;
                if (!(type instanceof ParameterizedType)) {
                    throw new t("Invalid EnumSet type: " + type.toString());
                }
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new t("Invalid EnumSet type: " + type.toString());
            default:
                Constructor constructor = (Constructor) this.f8862b;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e10) {
                    AbstractC0687a abstractC0687a = e7.c.f31467a;
                    throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e10);
                } catch (InstantiationException e11) {
                    throw new RuntimeException("Failed to invoke constructor '" + e7.c.b(constructor) + "' with no args", e11);
                } catch (InvocationTargetException e12) {
                    throw new RuntimeException("Failed to invoke constructor '" + e7.c.b(constructor) + "' with no args", e12.getCause());
                }
        }
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u d(C4082t c4082t) {
        return this;
    }

    @Override // m.InterfaceC3886k
    public void e(MenuC3888m menuC3888m) {
        C3641C c3641c = (C3641C) this.f8862b;
        boolean zQ = c3641c.f32956a.f34780a.q();
        r rVar = c3641c.f32957b;
        if (zQ) {
            rVar.onPanelClosed(108, menuC3888m);
        } else if (rVar.onPreparePanel(0, null, menuC3888m)) {
            rVar.onMenuOpened(108, menuC3888m);
        }
    }

    @Override // N3.a
    public void f(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.n0(adInfoModel);
    }

    @Override // m.InterfaceC3900y
    public boolean g(MenuC3888m menuC3888m) {
        switch (this.f8861a) {
            case 16:
                Window.Callback callback = ((i.v) this.f8862b).f33126l.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(108, menuC3888m);
                return true;
            default:
                C3968i c3968i = (C3968i) this.f8862b;
                if (menuC3888m == c3968i.f34722c) {
                    return false;
                }
                ((SubMenuC3875F) menuC3888m).f34308A.getClass();
                c3968i.getClass();
                InterfaceC3900y interfaceC3900y = c3968i.f34724e;
                if (interfaceC3900y != null) {
                    return interfaceC3900y.g(menuC3888m);
                }
                return false;
        }
    }

    @Override // i1.b
    public List getCues(long j) {
        return j >= 0 ? (List) this.f8862b : Collections.emptyList();
    }

    @Override // i1.b
    public long getEventTime(int i7) {
        A0.b.e(i7 == 0);
        return 0L;
    }

    @Override // i1.b
    public int getEventTimeCount() {
        return 1;
    }

    @Override // i1.b
    public int getNextEventTimeIndex(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u h() {
        return this;
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u i() {
        return this;
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u j(Ia.f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this;
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u k() {
        w parameters = w.f4882a;
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return this;
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u l(EnumC3808c enumC3808c) {
        EnumC3808c kind = EnumC3808c.f33991b;
        Intrinsics.checkNotNullParameter(kind, "kind");
        return this;
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u m(C3821p visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return this;
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u n() {
        return this;
    }

    @Override // N3.a
    public void o(AdInfoModel adInfoModel, boolean z3) {
        com.bumptech.glide.d.i0(adInfoModel);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdClicked() {
        MediationNativeAdCallback mediationNativeAdCallback = ((k5.k) this.f8862b).f33911f;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdDismissed() {
    }

    @Override // X8.b
    public void onAdLoaded() {
        C6.c cVar = (C6.c) this.f8862b;
        ((Z8.a) cVar.f962d).f8916b.put(((X8.c) cVar.f961c).f8484a, (C3476c) cVar.f960b);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdShowed() {
        MediationNativeAdCallback mediationNativeAdCallback = ((k5.k) this.f8862b).f33911f;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdImpression();
        }
    }

    @Override // com.hjq.bar.OnTitleBarListener
    public void onLeftClick(TitleBar titleBar) {
        switch (this.f8861a) {
            case 10:
                ((CoinDetailActivity) this.f8862b).finish();
                break;
            case 20:
                ((GiftCardDetailActivity) this.f8862b).finish();
                break;
            case 28:
                ((FeedbackDetailsActivity) this.f8862b).finish();
                break;
            default:
                ((HelpContentActivity) this.f8862b).finish();
                break;
        }
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u p(InterfaceC3861h additionalAnnotations) {
        Intrinsics.checkNotNullParameter(additionalAnnotations, "additionalAnnotations");
        return this;
    }

    @Override // N3.a
    public void q(AdInfoModel adInfoModel, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Z5.e eVar = DramaPlayActivity.f19263w;
        ((DramaPlayActivity) this.f8862b).z();
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.j0(adInfoModel);
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u s() {
        return this;
    }

    @Override // N3.a
    public void t(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        Z5.e eVar = DramaPlayActivity.f19263w;
        long jElapsedRealtime = SystemClock.elapsedRealtime() / ((long) 1000);
        eVar.getClass();
        DramaPlayActivity.f19266z = jElapsedRealtime;
        DramaPlayActivity dramaPlayActivity = (DramaPlayActivity) this.f8862b;
        dramaPlayActivity.z();
        U u10 = dramaPlayActivity.l().f31832g;
        W3.a aVar = new W3.a(27);
        u10.getClass();
        U.a(aVar);
        y2.g.a(AbstractC3879d.k(Config.INSTANCE.getDayWatchModel().getWatchCount(), "completePlayAd: 当前观看次数: "));
        E3.h.a(dramaPlayActivity, "skit_interlude");
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u u() {
        Oa.b userDataKey = C4538e.f38349G;
        Intrinsics.checkNotNullParameter(userDataKey, "userDataKey");
        return this;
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
        return false;
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u y(AbstractC0685y type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this;
    }

    @Override // ka.InterfaceC3826u
    public InterfaceC3826u z(EnumC3786A modality) {
        Intrinsics.checkNotNullParameter(modality, "modality");
        return this;
    }

    public a(y yVar) {
        this.f8861a = 6;
        this.f8862b = Collections.unmodifiableMap(new HashMap(yVar.f1396a));
    }

    public a(com.facebook.appevents.k loggerImpl) {
        this.f8861a = 7;
        Intrinsics.checkNotNullParameter(loggerImpl, "loggerImpl");
        this.f8862b = loggerImpl;
    }

    public a(Context context) {
        this.f8861a = 0;
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.f8862b = bundle == null ? Bundle.EMPTY : bundle;
    }

    public a(f2.k kVar, a2.f fVar) {
        this.f8861a = 26;
        this.f8862b = kVar;
    }

    public a(int i7) {
        this.f8861a = i7;
        switch (i7) {
            case 19:
                this.f8862b = new HashSet();
                break;
            case 27:
                this.f8862b = new LinkedList();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(W9.l produceNewData) {
        this.f8861a = 22;
        Intrinsics.checkNotNullParameter(produceNewData, "produceNewData");
        this.f8862b = (Lambda) produceNewData;
    }

    public a(Field field) {
        this.f8861a = 15;
        this.f8862b = field;
        field.setAccessible(true);
    }
}
