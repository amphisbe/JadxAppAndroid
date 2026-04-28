package com.kwai.network.feature.reward.kwai;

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
import com.kwai.network.a.a5;
import com.kwai.network.a.b3;
import com.kwai.network.a.b5;
import com.kwai.network.a.c9;
import com.kwai.network.a.d9;
import com.kwai.network.a.e5;
import com.kwai.network.a.l4;
import com.kwai.network.a.m4;
import com.kwai.network.a.n4;
import com.kwai.network.a.o4;
import com.kwai.network.a.p4;
import com.kwai.network.a.pp;
import com.kwai.network.a.q4;
import com.kwai.network.a.r4;
import com.kwai.network.a.s4;
import com.kwai.network.a.so;
import com.kwai.network.a.t4;
import com.kwai.network.a.tl;
import com.kwai.network.a.u4;
import com.kwai.network.a.v4;
import com.kwai.network.feature.reward.kwai.view.KwaiRewardBrowserCanvas;
import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.view.DefaultEmptyView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.effect.AbsEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m8.InterfaceC3925a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0003R\u0016\u0010\u0018\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/kwai/network/feature/reward/kwai/KwaiRewardFragment;", "Lcom/kwai/network/feature/reward/kwai/mvp/AbsKwaiRewardView;", "<init>", "()V", "Lcom/kwai/network/feature/reward/kwai/mvp/AbsKwaiRewardPresenter;", "createPresenterInstance", "()Lcom/kwai/network/feature/reward/kwai/mvp/AbsKwaiRewardPresenter;", "Lcom/kwai/network/library/riaid/adbrowser/canvas/ADCanvas;", "getRewardCanvasView", "()Lcom/kwai/network/library/riaid/adbrowser/canvas/ADCanvas;", "Landroid/content/Context;", "getRewardContext", "()Landroid/content/Context;", "Landroid/view/View;", "getRewardRootView", "()Landroid/view/View;", "", "onBackPressed", "()Z", "LJ9/A;", "onFirstFrameStarted", "rewardFinish", "rewardFinishProcess", "showRewardNodeData", "firstFrameStarted", "Z", "Lcom/kwai/network/feature/reward/kwai/view/KwaiRewardBrowserCanvas;", "rewardBrowserCanvas", "Lcom/kwai/network/feature/reward/kwai/view/KwaiRewardBrowserCanvas;", "Lcom/kwai/network/framework/adCommon/view/DefaultEmptyView;", "rewardEmptyView", "Lcom/kwai/network/framework/adCommon/view/DefaultEmptyView;", "Companion", "reward_release"}, k = 1, mv = {1, 4, 1})
public final class KwaiRewardFragment extends p4 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f23940E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public DefaultEmptyView f23941F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public KwaiRewardBrowserCanvas f23942G;

    @Keep
    public KwaiRewardFragment() {
    }

    @Override // com.kwai.network.framework.adCommon.interf.AbsCommonFragment
    public final boolean a() {
        so soVarB;
        a5.f21715a.b(c().g(), "onBackPressed firstFrameStarted = " + this.f23940E);
        if (((n4) c()).f22787c == null || !this.f23940E) {
            d();
            return true;
        }
        tl tlVar = ((n4) c()).f22787c;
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
        if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("key_reward_data")) == null) {
            stringExtra = "";
        }
        b5 b5Var = (b5) e5.a(stringExtra, b5.class);
        n4 n4Var = new n4(this);
        n4Var.f22958a = new l4(b5Var);
        return n4Var;
    }

    public final void d() {
        a5.f21715a.b(c().g(), "rewardFinishProcess");
        tl tlVar = ((n4) c()).f22787c;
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
        return inflater.inflate(R.layout.kwai_network_fragment_reward_kwai_ad, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        KwaiRewardBrowserCanvas kwaiRewardBrowserCanvas;
        InterfaceC3925a interfaceC3925aF;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        a5 a5Var = a5.f21715a;
        a5Var.b(c().g(), "AllianceRewardFragment onViewCreated");
        View viewFindViewById = view.findViewById(R.id.kwai_network_reward_empty);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.kwai_network_reward_empty)");
        this.f23941F = (DefaultEmptyView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.kwai_network_reward_canvas);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.kwai_network_reward_canvas)");
        this.f23942G = (KwaiRewardBrowserCanvas) viewFindViewById2;
        DefaultEmptyView defaultEmptyView = this.f23941F;
        if (defaultEmptyView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardEmptyView");
        }
        defaultEmptyView.setOnCloseInvoke(new f(this, 11));
        q4 q4Var = (q4) ((n4) c()).f22958a;
        if (!(q4Var != null ? q4Var.b() : false)) {
            o4 o4VarC = c();
            Intrinsics.checkNotNullExpressionValue("页面数据为空", "ErrorMsg.ERROR_MSG_INFLATE_DATA");
            o4VarC.a(10004, "页面数据为空");
            return;
        }
        n4 n4Var = (n4) c();
        p4 p4Var = (p4) n4Var.f22959b;
        Context context = p4Var != null ? ((KwaiRewardFragment) p4Var).getContext() : null;
        p4 p4Var2 = (p4) n4Var.f22959b;
        if (p4Var2 != null) {
            KwaiRewardBrowserCanvas kwaiRewardBrowserCanvas2 = ((KwaiRewardFragment) p4Var2).f23942G;
            if (kwaiRewardBrowserCanvas2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardBrowserCanvas");
            }
            kwaiRewardBrowserCanvas = kwaiRewardBrowserCanvas2;
        } else {
            kwaiRewardBrowserCanvas = null;
        }
        q4 q4Var2 = (q4) n4Var.f22958a;
        b3 b3VarI = q4Var2 != null ? q4Var2.i() : null;
        q4 q4Var3 = (q4) n4Var.f22958a;
        KNAdInfo kNAdInfoJ = q4Var3 != null ? q4Var3.j() : null;
        q4 q4Var4 = (q4) n4Var.f22958a;
        String strD = q4Var4 != null ? q4Var4.d() : null;
        q4 q4Var5 = (q4) n4Var.f22958a;
        InterfaceC3925a interfaceC3925aF2 = q4Var5 != null ? q4Var5.f() : null;
        q4 q4Var6 = (q4) n4Var.f22958a;
        if (q4Var6 != null && q4Var6.a()) {
            Intrinsics.checkNotNullExpressionValue("广告已经展示过，就不能再次使用了", "ErrorMsg.ERROR_MSG_ALREADY_SHOWED");
            n4Var.a(AbsEffect.OPTION_EFFECT_INT_VIEWPORT_X, "广告已经展示过，就不能再次使用了");
            return;
        }
        if (context != null) {
            p4 p4Var3 = (p4) n4Var.f22959b;
            if ((p4Var3 != null ? ((KwaiRewardFragment) p4Var3).getView() : null) != null && kwaiRewardBrowserCanvas != null) {
                if (b3VarI == null) {
                    str = "ErrorMsg.ERROR_MSG_RIAID_NULL";
                    str2 = "riaidModel解析为空";
                } else {
                    if (C3139f.a("alliance_reward", b3VarI)) {
                        a5Var.b(strD, "real init browser template key = " + b3VarI.f21770i);
                        tl tlVar = new tl(context, b3VarI, kwaiRewardBrowserCanvas, new v4((q4) n4Var.f22958a), null);
                        n4Var.f22787c = tlVar;
                        q4 q4Var7 = (q4) n4Var.f22958a;
                        tlVar.a(new r4(context, strD, q4Var7 != null ? Long.valueOf(q4Var7.c()) : null, interfaceC3925aF2));
                        tl tlVar2 = n4Var.f22787c;
                        if (tlVar2 != null) {
                            tlVar2.a(new u4(kNAdInfoJ, strD, interfaceC3925aF2, new m4(n4Var)));
                        }
                        tl tlVar3 = n4Var.f22787c;
                        if (tlVar3 != null) {
                            tlVar3.a(new t4());
                        }
                        tl tlVar4 = n4Var.f22787c;
                        if (tlVar4 != null) {
                            tlVar4.a(new s4((p4) n4Var.f22959b));
                        }
                        tl tlVar5 = n4Var.f22787c;
                        if (tlVar5 != null) {
                            tlVar5.d();
                        }
                        q4 q4Var8 = (q4) n4Var.f22958a;
                        if (q4Var8 != null && (interfaceC3925aF = q4Var8.f()) != null) {
                            interfaceC3925aF.onAdShow();
                        }
                        q4 q4Var9 = (q4) n4Var.f22958a;
                        Long lValueOf = q4Var9 != null ? Long.valueOf(q4Var9.c()) : null;
                        String str3 = b3VarI.f21770i;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("success", 1);
                        jSONObject.put("msg", "reward show success");
                        if (strD != null) {
                            jSONObject.put("track_id", strD);
                        }
                        if (str3 != null) {
                            jSONObject.put("riaid_id", str3);
                        }
                        if (lValueOf != null) {
                            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, lValueOf.longValue());
                        }
                        ((d9) c9.f21862b).a("alliance_page_show_finish", jSONObject);
                        return;
                    }
                    str = "ErrorMsg.ERROR_MSG_RIAID_TEMPLATE_NOT_MATCH";
                    str2 = "联盟下发的模版数据不匹配";
                }
                Intrinsics.checkNotNullExpressionValue(str2, str);
                n4Var.a(10004, str2);
                return;
            }
        }
        Intrinsics.checkNotNullExpressionValue("ADBrowser 初始化失败，context或view为空", "ErrorMsg.ERROR_MSG_INIT");
        n4Var.a(10004, "ADBrowser 初始化失败，context或view为空");
    }
}
