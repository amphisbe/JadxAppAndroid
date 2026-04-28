package com.kwai.network.feature.interstitial.kwai;

import Ab.f;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.fragment.app.N;
import com.formal.shortsky.R;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.a4;
import com.kwai.network.a.b3;
import com.kwai.network.a.b4;
import com.kwai.network.a.e5;
import com.kwai.network.a.g4;
import com.kwai.network.a.gc;
import com.kwai.network.a.h4;
import com.kwai.network.a.i4;
import com.kwai.network.a.pp;
import com.kwai.network.a.r3;
import com.kwai.network.a.s3;
import com.kwai.network.a.so;
import com.kwai.network.a.t3;
import com.kwai.network.a.tl;
import com.kwai.network.a.v3;
import com.kwai.network.a.w3;
import com.kwai.network.a.x3;
import com.kwai.network.a.y3;
import com.kwai.network.a.z3;
import com.kwai.network.feature.interstitial.kwai.view.KwaiInterstitialBrowserCanvas;
import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.view.DefaultEmptyView;
import com.ss.texturerender.effect.AbsEffect;
import k8.InterfaceC3785a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003R\u0016\u0010\u0018\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/kwai/network/feature/interstitial/kwai/KwaiInterstitialFragment;", "Lcom/kwai/network/feature/interstitial/kwai/mvp/AbsKwaiInterstitialView;", "<init>", "()V", "LJ9/A;", "adFinishProcess", "Lcom/kwai/network/feature/interstitial/kwai/mvp/AbsKwaiInterstitialPresenter;", "createPresenterInstance", "()Lcom/kwai/network/feature/interstitial/kwai/mvp/AbsKwaiInterstitialPresenter;", "finishAdPage", "Lcom/kwai/network/library/riaid/adbrowser/canvas/ADCanvas;", "getAdCanvasView", "()Lcom/kwai/network/library/riaid/adbrowser/canvas/ADCanvas;", "Landroid/content/Context;", "getAdContext", "()Landroid/content/Context;", "Landroid/view/View;", "getAdRootView", "()Landroid/view/View;", "onAdFirstFrameStarted", "", "onBackPressed", "()Z", "showNoDataView", "firstFrameStarted", "Z", "Lcom/kwai/network/feature/interstitial/kwai/view/KwaiInterstitialBrowserCanvas;", "interstitialBrowserCanvas", "Lcom/kwai/network/feature/interstitial/kwai/view/KwaiInterstitialBrowserCanvas;", "Lcom/kwai/network/framework/adCommon/view/DefaultEmptyView;", "interstitialEmptyView", "Lcom/kwai/network/framework/adCommon/view/DefaultEmptyView;", "Companion", "interstitial_release"}, k = 1, mv = {1, 4, 1})
public final class KwaiInterstitialFragment extends v3 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f23937E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public DefaultEmptyView f23938F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public KwaiInterstitialBrowserCanvas f23939G;

    @Keep
    public KwaiInterstitialFragment() {
    }

    @Override // com.kwai.network.framework.adCommon.interf.AbsCommonFragment
    public final boolean a() {
        so soVarB;
        g4 g4Var = g4.f22139a;
        g4Var.b(c().g(), "KwaiInterstitialFragmentonBackPressed");
        if (((t3) c()).f23289c == null || !this.f23937E) {
            l();
            return true;
        }
        t3 t3Var = (t3) c();
        t3Var.getClass();
        w3 w3Var = (w3) t3Var.f22958a;
        g4Var.b(w3Var != null ? w3Var.d() : null, "executeTrigger triggerKey = 108004");
        tl tlVar = t3Var.f23289c;
        if (tlVar == null || (soVarB = tlVar.f23341a.f23514e.b(108004)) == null) {
            return true;
        }
        soVarB.a();
        return true;
    }

    @Override // com.kwai.network.a.np
    public final pp b() {
        String stringExtra;
        Intent intent;
        N activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("key_interstitial_data")) == null) {
            stringExtra = "";
        }
        h4 h4Var = (h4) e5.a(stringExtra, h4.class);
        t3 t3Var = new t3(this);
        t3Var.f22958a = new r3(h4Var);
        return t3Var;
    }

    @Override // com.kwai.network.a.v3
    public final void d() {
        gc.a("KwaiInterstitialFragment", "finishAdPage");
        l();
    }

    public final void l() {
        g4.f22139a.b(c().g(), "adFinishProcess");
        t3 t3Var = (t3) c();
        t3Var.getClass();
        gc.d("AllianceRewardPresenter", "onFinished");
        tl tlVar = t3Var.f23289c;
        if (tlVar != null) {
            tlVar.e();
        }
        N activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        N activity2 = getActivity();
        if (activity2 != null) {
            activity2.overridePendingTransition(0, 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.kwai_network_fragment_interstitial_kwai_ad, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        KwaiInterstitialBrowserCanvas kwaiInterstitialBrowserCanvas;
        b3 b3VarG;
        InterfaceC3785a interfaceC3785aH;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        g4 g4Var = g4.f22139a;
        g4Var.b(c().g(), "KwaiInterstitialFragmentonViewCreated");
        View viewFindViewById = view.findViewById(R.id.kwai_network_interstitial_empty);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.k…twork_interstitial_empty)");
        this.f23938F = (DefaultEmptyView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.kwai_network_interstitial_canvas);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.k…work_interstitial_canvas)");
        this.f23939G = (KwaiInterstitialBrowserCanvas) viewFindViewById2;
        DefaultEmptyView defaultEmptyView = this.f23938F;
        if (defaultEmptyView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interstitialEmptyView");
        }
        defaultEmptyView.setOnCloseInvoke(new f(this, 9));
        w3 w3Var = (w3) ((t3) c()).f22958a;
        int i7 = 10004;
        if (!(w3Var != null ? w3Var.b() : false)) {
            c().a(10004, "页面数据为空");
            return;
        }
        t3 t3Var = (t3) c();
        t3Var.getClass();
        w3 w3Var2 = (w3) t3Var.f22958a;
        String str2 = null;
        g4Var.b(w3Var2 != null ? w3Var2.d() : null, "initBrowser");
        v3 v3Var = (v3) t3Var.f22959b;
        Context context = v3Var != null ? ((KwaiInterstitialFragment) v3Var).getContext() : null;
        v3 v3Var2 = (v3) t3Var.f22959b;
        View view2 = v3Var2 != null ? ((KwaiInterstitialFragment) v3Var2).getView() : null;
        v3 v3Var3 = (v3) t3Var.f22959b;
        if (v3Var3 != null) {
            KwaiInterstitialBrowserCanvas kwaiInterstitialBrowserCanvas2 = ((KwaiInterstitialFragment) v3Var3).f23939G;
            if (kwaiInterstitialBrowserCanvas2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interstitialBrowserCanvas");
            }
            kwaiInterstitialBrowserCanvas = kwaiInterstitialBrowserCanvas2;
        } else {
            kwaiInterstitialBrowserCanvas = null;
        }
        w3 w3Var3 = (w3) t3Var.f22958a;
        b3 b3VarG2 = w3Var3 != null ? w3Var3.g() : null;
        w3 w3Var4 = (w3) t3Var.f22958a;
        KNAdInfo kNAdInfoE = w3Var4 != null ? w3Var4.e() : null;
        w3 w3Var5 = (w3) t3Var.f22958a;
        if (w3Var5 != null && w3Var5.a()) {
            str = "广告已经展示过，就不能再次使用了";
            i7 = AbsEffect.OPTION_EFFECT_INT_VIEWPORT_X;
        } else {
            if (context == null || view2 == null || kwaiInterstitialBrowserCanvas == null) {
                t3Var.a(10004, "ADBrowser 初始化失败，context或view为空");
                return;
            }
            if (b3VarG2 == null) {
                str = "riaidModel解析为空";
            } else {
                if (C3139f.a("alliance_interstitial", b3VarG2)) {
                    w3 w3Var6 = (w3) t3Var.f22958a;
                    g4Var.b(w3Var6 != null ? w3Var6.d() : null, "real init browser template key = " + b3VarG2.f21770i);
                    tl tlVar = new tl(context, b3VarG2, kwaiInterstitialBrowserCanvas, new b4((w3) t3Var.f22958a), null);
                    t3Var.f23289c = tlVar;
                    w3 w3Var7 = (w3) t3Var.f22958a;
                    String strD = w3Var7 != null ? w3Var7.d() : null;
                    w3 w3Var8 = (w3) t3Var.f22958a;
                    long jC = w3Var8 != null ? w3Var8.c() : 0L;
                    w3 w3Var9 = (w3) t3Var.f22958a;
                    tlVar.a(new x3(context, strD, jC, w3Var9 != null ? w3Var9.h() : null));
                    tl tlVar2 = t3Var.f23289c;
                    if (tlVar2 != null) {
                        w3 w3Var10 = (w3) t3Var.f22958a;
                        String strD2 = w3Var10 != null ? w3Var10.d() : null;
                        w3 w3Var11 = (w3) t3Var.f22958a;
                        tlVar2.a(new a4(kNAdInfoE, strD2, w3Var11 != null ? w3Var11.h() : null, new s3(t3Var)));
                    }
                    tl tlVar3 = t3Var.f23289c;
                    if (tlVar3 != null) {
                        tlVar3.a(new z3());
                    }
                    tl tlVar4 = t3Var.f23289c;
                    if (tlVar4 != null) {
                        tlVar4.a(new y3((v3) t3Var.f22959b));
                    }
                    tl tlVar5 = t3Var.f23289c;
                    if (tlVar5 != null) {
                        tlVar5.d();
                    }
                    w3 w3Var12 = (w3) t3Var.f22958a;
                    if (w3Var12 != null && (interfaceC3785aH = w3Var12.h()) != null) {
                        interfaceC3785aH.onAdShow();
                    }
                    i4 i4Var = i4.f22338a;
                    w3 w3Var13 = (w3) t3Var.f22958a;
                    String strD3 = w3Var13 != null ? w3Var13.d() : null;
                    w3 w3Var14 = (w3) t3Var.f22958a;
                    Long lValueOf = w3Var14 != null ? Long.valueOf(w3Var14.c()) : null;
                    w3 w3Var15 = (w3) t3Var.f22958a;
                    if (w3Var15 != null && (b3VarG = w3Var15.g()) != null) {
                        str2 = b3VarG.f21770i;
                    }
                    i4Var.a(strD3, lValueOf, str2, true, (String) null);
                    return;
                }
                str = "联盟下发的模版数据不匹配";
            }
        }
        t3Var.a(i7, str);
    }
}
