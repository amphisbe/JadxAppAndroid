package g4;

import J9.A;
import K9.t;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.view.LifecycleCoroutineScope;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModelLazy;
import b4.AbstractC0897h;
import ba.z;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.source.UrlSource;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.bytedance.sdk.shortplay.api.view.PSPlayLoadingView;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.ali.VideoSubtitleView;
import com.example.shortsky.modules.drama.custom.CustomErrorView;
import com.example.shortsky.modules.drama.custom.CustomOverlayView;
import com.example.shortsky.modules.drama.custom.CustomOverlayView2;
import com.example.shortsky.modules.drama.custom.CustomPSErrorView;
import com.formal.shortsky.R;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.Resolution;
import e4.C3355c;
import e4.C3357e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import ob.AbstractC4133C;
import ob.M;
import vb.C4545e;
import vb.ExecutorC4544d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lg4/l;", "Lg4/s;", "Lb4/h;", "<init>", "()V", "g4/c", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAliDramaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AliDramaFragment.kt\ncom/example/shortsky/modules/drama/ali/AliDramaFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,568:1\n106#2,15:569\n54#3,12:584\n54#3,12:596\n54#3,12:608\n54#3,12:620\n1863#4,2:632\n1863#4,2:634\n1863#4,2:638\n256#5,2:636\n256#5,2:640\n256#5,2:642\n256#5,2:644\n256#5,2:646\n256#5,2:648\n*S KotlinDebug\n*F\n+ 1 AliDramaFragment.kt\ncom/example/shortsky/modules/drama/ali/AliDramaFragment\n*L\n43#1:569,15\n45#1:584,12\n46#1:596,12\n47#1:608,12\n49#1:620,12\n103#1:632,2\n159#1:634,2\n488#1:638,2\n427#1:636,2\n538#1:640,2\n544#1:642,2\n114#1:644,2\n302#1:646,2\n303#1:648,2\n*E\n"})
public final class l extends s<AbstractC0897h> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f32276G;
    public final D2.n H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final D2.n f32277I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final D2.n f32278J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final D2.n f32279K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public PSSDK.ShortPlayDetailPageListener f32280L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public List f32281M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public AliPlayer f32282N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f32283O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f32284P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f32285Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f32286R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f32287S;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ z[] f32275U = {com.mbridge.msdk.video.bt.component.e.d(l.class, "model", "getModel()Lcom/example/shortsky/model/VideoModel;", 0), com.mbridge.msdk.video.bt.component.e.d(l.class, TextureRenderKeys.KEY_IS_INDEX, "getIndex()I", 0), com.mbridge.msdk.video.bt.component.e.d(l.class, "showPlayIc", "getShowPlayIc()Z", 0), com.mbridge.msdk.video.bt.component.e.d(l.class, "subtitleBottom", "getSubtitleBottom()I", 0)};

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final c f32274T = new c();

    public l() {
        J9.g gVarK = C8.a.k(J9.h.f4469c, new Ab.f(new Ab.f(this, 22), 23));
        this.f32276G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(r.class), new C3357e(gVarK, 3), new k(this, gVarK), new j(gVarK));
        this.H = com.bumptech.glide.e.x(new C3355c(7));
        this.f32277I = com.bumptech.glide.e.x(new C3355c(8));
        this.f32278J = com.bumptech.glide.e.x(new C3355c(9));
        this.f32279K = com.bumptech.glide.e.x(new C3355c(10));
        this.f32283O = true;
    }

    public static ShortPlay r() {
        return new ShortPlay(0L, "", 0, 0, "", "", "");
    }

    @Override // g4.s
    public final void l() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner);
        C4545e c4545e = M.f35587a;
        AbstractC4133C.w(lifecycleScope, ExecutorC4544d.f38378a, null, new f(this, null), 2);
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f32280L;
        List<View> listOnObtainPlayerControlViews = shortPlayDetailPageListener != null ? shortPlayDetailPageListener.onObtainPlayerControlViews() : null;
        this.f32281M = listOnObtainPlayerControlViews;
        if (listOnObtainPlayerControlViews != null) {
            for (View view : listOnObtainPlayerControlViews) {
                if (!(view instanceof CustomErrorView)) {
                    ((AbstractC0897h) m()).f11261t.addView(view);
                }
            }
        }
        ((AbstractC0897h) m()).f11265x.setOnClickListener(new B4.e(this, 9));
        VideoSubtitleView videoSubtitleView = ((AbstractC0897h) m()).f11264w;
        ViewGroup.LayoutParams layoutParams = videoSubtitleView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = ((Number) this.f32279K.b(this, f32275U[3])).intValue();
        videoSubtitleView.setLayoutParams(marginLayoutParams);
    }

    @Override // g4.s
    public final void n() {
        o().f32307c.setValue((VideoModel) this.H.b(this, f32275U[0]));
        o().f32308d = s();
        StateLayout stateLayout = ((AbstractC0897h) m()).f11263v;
        final int i7 = 0;
        W9.p block = new W9.p(this) { // from class: g4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ l f32261b;

            {
                this.f32261b = this;
            }

            @Override // W9.p
            public final Object invoke(Object obj, Object obj2) {
                A a3 = A.f4453a;
                l this$0 = this.f32261b;
                switch (i7) {
                    case 0:
                        View onLoading = (View) obj;
                        c cVar = l.f32274T;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(onLoading, "$this$onLoading");
                        this$0.v(true);
                        break;
                    case 1:
                        View onError = (View) obj;
                        c cVar2 = l.f32274T;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(onError, "$this$onError");
                        this$0.v(false);
                        CustomPSErrorView customPSErrorView = (CustomPSErrorView) onError.findViewById(R.id.errorView);
                        if (customPSErrorView != null) {
                            customPSErrorView.setRetryClickListener(new C4.i(this$0, 6));
                        }
                        break;
                    default:
                        StateLayout onRefresh = (StateLayout) obj;
                        c cVar3 = l.f32274T;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                        LifecycleOwner viewLifecycleOwner = this$0.getViewLifecycleOwner();
                        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new g(this$0, onRefresh, null), 3);
                        break;
                }
                return a3;
            }
        };
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.onLoading = block;
        final int i9 = 1;
        W9.p block2 = new W9.p(this) { // from class: g4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ l f32261b;

            {
                this.f32261b = this;
            }

            @Override // W9.p
            public final Object invoke(Object obj, Object obj2) {
                A a3 = A.f4453a;
                l this$0 = this.f32261b;
                switch (i9) {
                    case 0:
                        View onLoading = (View) obj;
                        c cVar = l.f32274T;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(onLoading, "$this$onLoading");
                        this$0.v(true);
                        break;
                    case 1:
                        View onError = (View) obj;
                        c cVar2 = l.f32274T;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(onError, "$this$onError");
                        this$0.v(false);
                        CustomPSErrorView customPSErrorView = (CustomPSErrorView) onError.findViewById(R.id.errorView);
                        if (customPSErrorView != null) {
                            customPSErrorView.setRetryClickListener(new C4.i(this$0, 6));
                        }
                        break;
                    default:
                        StateLayout onRefresh = (StateLayout) obj;
                        c cVar3 = l.f32274T;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                        LifecycleOwner viewLifecycleOwner = this$0.getViewLifecycleOwner();
                        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new g(this$0, onRefresh, null), 3);
                        break;
                }
                return a3;
            }
        };
        Intrinsics.checkNotNullParameter(block2, "block");
        stateLayout.onError = block2;
        final int i10 = 2;
        W9.p block3 = new W9.p(this) { // from class: g4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ l f32261b;

            {
                this.f32261b = this;
            }

            @Override // W9.p
            public final Object invoke(Object obj, Object obj2) {
                A a3 = A.f4453a;
                l this$0 = this.f32261b;
                switch (i10) {
                    case 0:
                        View onLoading = (View) obj;
                        c cVar = l.f32274T;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(onLoading, "$this$onLoading");
                        this$0.v(true);
                        break;
                    case 1:
                        View onError = (View) obj;
                        c cVar2 = l.f32274T;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(onError, "$this$onError");
                        this$0.v(false);
                        CustomPSErrorView customPSErrorView = (CustomPSErrorView) onError.findViewById(R.id.errorView);
                        if (customPSErrorView != null) {
                            customPSErrorView.setRetryClickListener(new C4.i(this$0, 6));
                        }
                        break;
                    default:
                        StateLayout onRefresh = (StateLayout) obj;
                        c cVar3 = l.f32274T;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                        LifecycleOwner viewLifecycleOwner = this$0.getViewLifecycleOwner();
                        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new g(this$0, onRefresh, null), 3);
                        break;
                }
                return a3;
            }
        };
        Intrinsics.checkNotNullParameter(block3, "block");
        stateLayout.f19196e = block3;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // g4.s, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        y2.g.a(AbstractC3879d.k(s(), "onDestroyView: "));
        List<View> list = this.f32281M;
        if (list != null) {
            for (View view : list) {
                if (view instanceof CustomOverlayView) {
                    ((CustomOverlayView) view).onDestroyView(s());
                } else if (view instanceof CustomOverlayView2) {
                    ((CustomOverlayView2) view).onDestroyView(s());
                }
            }
        }
        try {
            AliPlayer aliPlayer = this.f32282N;
            if (aliPlayer != null) {
                aliPlayer.releaseAsync();
            }
            this.f32282N = null;
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        AliPlayer aliPlayer = this.f32282N;
        this.f32284P = aliPlayer != null ? aliPlayer.getPlayerStatus() : 0;
        AliPlayer aliPlayer2 = this.f32282N;
        if (aliPlayer2 != null) {
            aliPlayer2.pause();
        }
        requestStopImmersiveMode();
    }

    @Override // g4.s
    public final int p() {
        return R.layout.ali_drama_fragment;
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void pausePlay() {
        AliPlayer aliPlayer = this.f32282N;
        if (aliPlayer != null) {
            aliPlayer.pause();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void preLoadVideo(PSSDK.ActionResultListener actionResultListener) {
    }

    @Override // g4.s
    public final void q(boolean z3) {
        if (this.f32284P == 3) {
            startPlay();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void requestStartImmersiveMode() {
        FrameLayout overlays = ((AbstractC0897h) m()).f11261t;
        Intrinsics.checkNotNullExpressionValue(overlays, "overlays");
        overlays.setVisibility(8);
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f32280L;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onEnterImmersiveMode();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void requestStopImmersiveMode() {
        FrameLayout overlays = ((AbstractC0897h) m()).f11261t;
        Intrinsics.checkNotNullExpressionValue(overlays, "overlays");
        overlays.setVisibility(0);
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f32280L;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onExitImmersiveMode();
        }
    }

    public final int s() {
        return ((Number) this.f32277I.b(this, f32275U[1])).intValue();
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setBottomExtraViewContent(View view, ShortPlayFragment.BottomViewType bottomViewType) {
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setCurrentPlayTimeSeconds(int i7) {
        AliPlayer aliPlayer = this.f32282N;
        if (aliPlayer != null) {
            aliPlayer.seekTo(((long) i7) * ((long) 1000));
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setMuted(boolean z3) {
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setResolution(Resolution resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        int i7 = d.f32263a[resolution.ordinal()];
        String str = i7 != 1 ? i7 != 2 ? i7 != 3 ? null : (String) t.F0(2, o().f32309e) : (String) t.F0(1, o().f32309e) : (String) t.F0(0, o().f32309e);
        if (str != null) {
            r rVarO = o();
            rVarO.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            rVarO.f32310f = str;
            int i9 = this.f32286R;
            u(str);
            setCurrentPlayTimeSeconds(i9);
            w(resolution);
            v(true);
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setVideoSpeed(float f5) {
        try {
            AliPlayer aliPlayer = this.f32282N;
            if (aliPlayer != null) {
                aliPlayer.setSpeed(f5);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void startPlay() {
        if (this.f32287S) {
            v(true);
            int i7 = this.f32286R;
            u(o().f32310f);
            setCurrentPlayTimeSeconds(i7);
            this.f32287S = false;
            return;
        }
        if (!isResumed()) {
            this.f32284P = 3;
            return;
        }
        AliPlayer aliPlayer = this.f32282N;
        if (aliPlayer != null) {
            aliPlayer.start();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void startPlayIndex(int i7) {
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void startPlayIndexAndTimeSeconds(int i7, int i9) {
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void stopPlay() {
        AliPlayer aliPlayer = this.f32282N;
        if (aliPlayer != null) {
            aliPlayer.stop();
        }
    }

    @Override // g4.s
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final r o() {
        return (r) this.f32276G.getValue();
    }

    public final void u(String str) {
        UrlSource urlSource = new UrlSource();
        urlSource.setUri(str);
        AliPlayer aliPlayer = this.f32282N;
        if (aliPlayer != null) {
            aliPlayer.setDataSource(urlSource);
        }
        AliPlayer aliPlayer2 = this.f32282N;
        if (aliPlayer2 != null) {
            aliPlayer2.prepare();
        }
    }

    public final void v(boolean z3) {
        PSPlayLoadingView loadingView = ((AbstractC0897h) m()).f11260s;
        Intrinsics.checkNotNullExpressionValue(loadingView, "loadingView");
        loadingView.setVisibility(z3 ? 0 : 8);
    }

    public final void w(Resolution currentResolution) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f32280L;
        if (shortPlayDetailPageListener != null) {
            ShortPlay shortPlayR = r();
            int iS = s();
            Intrinsics.checkNotNullParameter(currentResolution, "currentResolution");
            shortPlayDetailPageListener.onVideoInfoFetched(shortPlayR, iS, new PSSDK.VideoPlayInfo(new Resolution[]{Resolution.High, Resolution.SuperHigh, Resolution.ExtremelyHigh}, currentResolution));
        }
    }
}
