package y4;

import E4.C0404b;
import E4.b0;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.N;
import androidx.view.LifecycleOwnerKt;
import b4.AbstractC0947t2;
import b4.AbstractC0955v2;
import b4.AbstractC0971z2;
import com.example.shortsky.common.view.SignView;
import com.example.shortsky.data.JinbiInfoData;
import com.example.shortsky.data.QiandaoShuju;
import com.example.shortsky.data.ReWuData;
import com.example.shortsky.model.SignModel;
import com.example.shortsky.model.WDReward;
import com.example.shortsky.modules.coin.CoinDetailActivity;
import com.zhpan.bannerview.BannerViewPager;
import h0.AbstractC3574m;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;

/* JADX INFO: renamed from: y4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4673a implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f39340b;

    public /* synthetic */ C4673a(s sVar, int i7) {
        this.f39339a = i7;
        this.f39340b = sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // W9.l
    public final Object invoke(Object obj) throws IllegalAccessException, InvocationTargetException {
        AbstractC0971z2 abstractC0971z2;
        AbstractC0947t2 abstractC0947t2;
        Intent intent;
        N context;
        QiandaoShuju qiandaoShuju;
        int i7 = 0;
        BannerViewPager bannerViewPager = null;
        J9.A a3 = J9.A.f4453a;
        s this$0 = this.f39340b;
        switch (this.f39339a) {
            case 0:
                View it = (View) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                SignModel signModel = this$0.o().f39335o;
                if (signModel != null && !signModel.isSign()) {
                    Intrinsics.checkNotNullParameter("sign", "taskKey");
                    AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new E4.N("sign", null), 3);
                }
                b0.p(new c(this$0, i7));
                return a3;
            case 1:
                View it2 = (View) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                ((AbstractC0955v2) this$0.m()).f11623y.setVisibility(8);
                return a3;
            case 2:
                t8.f it3 = (t8.f) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it3, "it");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new m(this$0, null), 3);
                return a3;
            case 3:
                r3.b onBind = (r3.b) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
                SignModel signModel2 = (SignModel) onBind.r();
                if (signModel2.isToday()) {
                    AnimatorSet animatorSet = this$0.f39380J;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        animatorSet.removeAllListeners();
                    }
                    AnimatorSet animatorSet2 = this$0.f39381K;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                        animatorSet2.removeAllListeners();
                    }
                    this$0.f39380J = null;
                    this$0.f39381K = null;
                    if (!signModel2.isSign()) {
                        AbstractC3574m abstractC3574m = onBind.f36881w;
                        if (abstractC3574m == null) {
                            Object objInvoke = AbstractC0971z2.class.getMethod("B", View.class).invoke(null, onBind.itemView);
                            if (objInvoke == null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.databinding.RewardsSignItemBinding");
                            }
                            abstractC0971z2 = (AbstractC0971z2) objInvoke;
                            onBind.f36881w = abstractC0971z2;
                        } else {
                            abstractC0971z2 = (AbstractC0971z2) abstractC3574m;
                        }
                        TextView tvReward = abstractC0971z2.f11732t;
                        Intrinsics.checkNotNullExpressionValue(tvReward, "tvReward");
                        this$0.f39380J = C0404b.o(tvReward, 1.3f, 0L, 0, 28);
                        ImageView ivCoins = abstractC0971z2.f11730r;
                        Intrinsics.checkNotNullExpressionValue(ivCoins, "ivCoins");
                        this$0.f39381K = C0404b.o(ivCoins, 1.3f, 0L, 0, 28);
                    }
                }
                return a3;
            case 4:
                r3.b onBind2 = (r3.b) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onBind2, "$this$onBind");
                WDReward wDReward = (WDReward) onBind2.r();
                if (wDReward.isGet()) {
                    AbstractC3574m abstractC3574m2 = onBind2.f36881w;
                    if (abstractC3574m2 == null) {
                        Object objInvoke2 = AbstractC0947t2.class.getMethod("B", View.class).invoke(null, onBind2.itemView);
                        if (objInvoke2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.databinding.RewardTaskWatchItemSubGetBinding");
                        }
                        abstractC0947t2 = (AbstractC0947t2) objInvoke2;
                        onBind2.f36881w = abstractC0947t2;
                    } else {
                        abstractC0947t2 = (AbstractC0947t2) abstractC3574m2;
                    }
                    ImageView imgFinger = abstractC0947t2.f11570r;
                    Intrinsics.checkNotNullExpressionValue(imgFinger, "imgFinger");
                    if (Intrinsics.areEqual(wDReward, this$0.o().f39336p) && this$0.f39384N) {
                        i = 0;
                    }
                    imgFinger.setVisibility(i);
                    if (this$0.f39384N && Intrinsics.areEqual(wDReward, this$0.o().f39336p)) {
                        AnimatorSet animatorSet3 = this$0.f39382L;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            animatorSet3.removeAllListeners();
                        }
                        this$0.f39382L = null;
                        ImageView imgFinger2 = abstractC0947t2.f11570r;
                        Intrinsics.checkNotNullExpressionValue(imgFinger2, "imgFinger");
                        this$0.f39382L = C0404b.o(imgFinger2, 1.3f, 0L, 0, 28);
                    }
                }
                return a3;
            case 5:
                View it4 = (View) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it4, "it");
                J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                Context context2 = this$0.getContext();
                if (context2 != null) {
                    J9.j[] jVarArr2 = (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length);
                    intent = new Intent(context2, (Class<?>) CoinDetailActivity.class);
                    if (jVarArr2.length != 0) {
                        com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
                    }
                } else {
                    intent = new Intent();
                }
                this$0.startActivity(intent);
                return a3;
            case 6:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (zBooleanValue) {
                    y2.g.a("observeBus: 登录成功");
                    AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new l(this$0, null), 3);
                }
                return a3;
            case 7:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (((Boolean) obj).booleanValue()) {
                    if (this$0.f39385O == null && (context = this$0.getActivity()) != null) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        this$0.f39385O = new S3.g(context);
                    }
                    S3.g gVar = this$0.f39385O;
                    if (gVar != null) {
                        gVar.q();
                    }
                } else {
                    S3.g gVar2 = this$0.f39385O;
                    if (gVar2 != null) {
                        gVar2.c();
                    }
                }
                return a3;
            case 8:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                ReWuData reWuData = (ReWuData) this$0.o().f39326d.getValue();
                if (reWuData != null && (qiandaoShuju = reWuData.getQiandaoShuju()) != null) {
                    if (qiandaoShuju.getYiqiandao() == 1) {
                        ((AbstractC0955v2) this$0.m()).f11623y.setVisibility(8);
                    } else if (s.f39377P) {
                        s.f39377P = false;
                        ((AbstractC0955v2) this$0.m()).f11623y.setVisibility(0);
                        SignView signView = ((AbstractC0955v2) this$0.m()).f11624z;
                        B bO = this$0.o();
                        List<SignModel> data = qiandaoShuju.getLiebiao();
                        if (data == null) {
                            data = K9.w.f4882a;
                        }
                        bO.getClass();
                        Intrinsics.checkNotNullParameter(data, "data");
                        int size = data.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size) {
                                if (data.get(i9).isSign()) {
                                    i9++;
                                } else {
                                    data.get(i9).setFirstNoSign(true);
                                }
                            }
                        }
                        signView.setData(data);
                        SignView signView2 = ((AbstractC0955v2) this$0.m()).f11624z;
                        SignModel signModel3 = this$0.o().f39335o;
                        signView2.f19214a.f10935r.setVisibility(signModel3 != null ? signModel3.getHasAd() : false ? 0 : 8);
                    }
                }
                if (this$0.f39383M) {
                    this$0.f39383M = false;
                    ((AbstractC0955v2) this$0.m()).f11619u.postDelayed(new d6.w(this$0, 10), 100L);
                }
                return a3;
            case 9:
                List list = (List) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNull(list);
                if (!list.isEmpty()) {
                    BannerViewPager bannerViewPager2 = this$0.H;
                    if (bannerViewPager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("banner");
                    } else {
                        bannerViewPager = bannerViewPager2;
                    }
                    bannerViewPager.getClass();
                    bannerViewPager.post(new com.vungle.ads.internal.b(17, bannerViewPager, list));
                }
                return a3;
            default:
                JinbiInfoData jinbiInfoData = (JinbiInfoData) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                N activity = this$0.getActivity();
                if (activity != null) {
                    Intrinsics.checkNotNull(jinbiInfoData);
                    C0404b.q(activity, jinbiInfoData, null, new C4673a(this$0, 2), 28);
                }
                return a3;
        }
    }
}
