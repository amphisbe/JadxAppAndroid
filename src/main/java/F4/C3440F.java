package f4;

import E4.C0405c;
import E4.l0;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.view.MutableLiveData;
import androidx.view.ViewModelLazy;
import b4.Y;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.custom.CustomCoinsRewardsView;
import com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener;
import com.formal.shortsky.R;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import e4.C3355c;
import e4.C3357e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.x0;
import r6.C4350b;

/* JADX INFO: renamed from: f4.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lf4/F;", "LP3/d;", "Lb4/Y;", "<init>", "()V", "r6/b", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDramaPlayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DramaPlayFragment.kt\ncom/example/shortsky/modules/drama/DramaPlayFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 4 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 7 View.kt\nandroidx/core/view/ViewKt\n+ 8 LifecycleKtx.kt\ncom/example/shortsky/common/ktx/LifecycleKtxKt\n*L\n1#1,556:1\n106#2,15:557\n54#3,12:572\n59#4,4:584\n63#4:589\n16#4:590\n64#4:591\n65#4:593\n13402#5:588\n13403#5:592\n13#6,6:594\n256#7,2:600\n188#7,3:602\n298#7,2:605\n256#7,2:607\n29#8,10:609\n72#8,2:619\n*S KotlinDebug\n*F\n+ 1 DramaPlayFragment.kt\ncom/example/shortsky/modules/drama/DramaPlayFragment\n*L\n61#1:557,15\n63#1:572,12\n152#1:584,4\n152#1:589\n152#1:590\n152#1:591\n152#1:593\n152#1:588\n152#1:592\n448#1:594,6\n516#1:600,2\n534#1:602,3\n542#1:605,2\n161#1:607,2\n468#1:609,10\n468#1:619,2\n*E\n"})
public final class C3440F extends P3.d<Y> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f31804G;
    public final D2.n H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public VideoModel f31805I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final MutableLiveData f31806J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public ShortPlayFragment f31807K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f31808L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f31809M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public x0 f31810N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final J9.n f31811O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final SparseArray f31812P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final ViewTreeObserverOnWindowFocusChangeListenerC3469u f31813Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f31814R;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f31803T = {com.mbridge.msdk.video.bt.component.e.d(C3440F.class, "shortPlayId", "getShortPlayId()J", 0)};

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final C4350b f31802S = new C4350b();

    /* JADX WARN: Type inference failed for: r0v9, types: [f4.u] */
    public C3440F() {
        J9.g gVarK = C8.a.k(J9.h.f4469c, new Ab.f(new Ab.f(this, 18), 19));
        this.f31804G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C3444J.class), new C3357e(gVarK, 2), new C3439E(this, gVarK), new C3438D(gVarK));
        this.H = com.bumptech.glide.e.x(new C3355c(6));
        this.f31806J = new MutableLiveData();
        this.f31811O = C8.a.l(new C0405c(26));
        this.f31812P = new SparseArray();
        this.f31813Q = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: f4.u
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z3) {
                C4350b c4350b = C3440F.f31802S;
                C3440F this$0 = this.f31900a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (z3) {
                    this$0.startPlay();
                    return;
                }
                ShortPlayFragment shortPlayFragment = this$0.f31807K;
                if (shortPlayFragment != null) {
                    shortPlayFragment.pausePlay();
                }
            }
        };
    }

    @Override // P3.d
    public final void l() {
        Window window;
        androidx.fragment.app.N activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.addFlags(128);
        }
        CustomCoinsRewardsView rewardsView = ((Y) m()).f11070u;
        Intrinsics.checkNotNullExpressionValue(rewardsView, "rewardsView");
        fc.a.A(rewardsView, new C3468t(this, 0));
        getChildFragmentManager().V(new C3458i(this, 1), true);
    }

    @Override // P3.d
    public final void n() {
        StateLayout stateLayout = ((Y) m()).f11071v;
        B4.d block = new B4.d(16);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.onLoading = block;
        A4.f block2 = new A4.f(this, 6);
        Intrinsics.checkNotNullParameter(block2, "block");
        stateLayout.f19196e = block2;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // P3.d
    public final P3.e o() {
        return (C3444J) this.f31804G.getValue();
    }

    @Override // P3.d, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        y2.g.a(Z1.a.f(t(), "onDestroyView: "));
        x0 x0Var = this.f31810N;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f31810N = null;
        this.f31812P.clear();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        ViewTreeObserver viewTreeObserver;
        super.onPause();
        View view = getView();
        if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnWindowFocusChangeListener(this.f31813Q);
    }

    @Override // P3.d, androidx.fragment.app.Fragment
    public final void onResume() {
        ViewTreeObserver viewTreeObserver;
        super.onResume();
        View view = getView();
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnWindowFocusChangeListener(this.f31813Q);
        }
        StateLayout state = ((Y) m()).f11071v;
        Intrinsics.checkNotNullExpressionValue(state, "state");
        Intrinsics.checkNotNullParameter(state, "<this>");
        if (state.getAndroidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String() == D3.f.f1417d) {
            l0 l0Var = l0.f2293a;
            int index = l0.d(t()).getIndex();
            if (this.f31808L == index) {
                View view2 = ((Y) m()).f32523d;
                Intrinsics.checkNotNullExpressionValue(view2, "getRoot(...)");
                view2.postDelayed(new C1.p(this, 21), 100L);
            } else {
                ShortPlayFragment shortPlayFragment = this.f31807K;
                if (shortPlayFragment != null) {
                    shortPlayFragment.startPlayIndex(index);
                }
            }
        }
    }

    @Override // P3.d
    public final int p() {
        return R.layout.drama_play_fragment;
    }

    @Override // P3.d
    public final void q() {
        this.f31806J.observe(getViewLifecycleOwner(), new C3437C(0, new C3468t(this, 1)));
        T3.f fVar = new T3.f(1, new C3468t(this, 2));
        Observable observable = LiveEventBus.get(new String[]{"login_success"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(getViewLifecycleOwner(), fVar);
    }

    public final void startPlay() {
        if (this.f31814R) {
            return;
        }
        ShortPlayFragment shortPlayFragment = this.f31807K;
        if (shortPlayFragment != null) {
            shortPlayFragment.startPlay();
        }
        CustomOverlayChangeListener updateCustomOverlay = (CustomOverlayChangeListener) this.f31812P.get(this.f31808L);
        if (updateCustomOverlay != null) {
            Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
            updateCustomOverlay.showOrHideErrorView(false, "");
        }
    }

    public final long t() {
        return ((Number) this.H.b(this, f31803T[0])).longValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object u(boolean r8, P9.c r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof f4.C3435A
            if (r0 == 0) goto L13
            r0 = r9
            f4.A r0 = (f4.C3435A) r0
            int r1 = r0.f31794e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31794e = r1
            goto L18
        L13:
            f4.A r0 = new f4.A
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f31792c
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f31794e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            boolean r8 = r0.f31791b
            f4.F r0 = r0.f31790a
            I4.d.u(r9)
            goto L50
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            I4.d.u(r9)
            E4.l0 r9 = E4.l0.f2293a
            long r4 = r7.t()
            f4.t r2 = new f4.t
            r6 = 3
            r2.<init>(r7, r6)
            r0.f31790a = r7
            r0.f31791b = r8
            r0.f31794e = r3
            java.lang.Object r9 = r9.e(r4, r2, r0)
            if (r9 != r1) goto L4f
            return r1
        L4f:
            r0 = r7
        L50:
            com.example.shortsky.model.VideoModel r9 = (com.example.shortsky.model.VideoModel) r9
            if (r9 == 0) goto L68
            h0.m r1 = r0.m()
            b4.Y r1 = (b4.Y) r1
            com.drake.statelayout.StateLayout r1 = r1.f11071v
            com.drake.statelayout.StateLayout.g(r1)
            r0.f31805I = r9
            if (r8 != 0) goto L68
            androidx.lifecycle.MutableLiveData r8 = r0.f31806J
            r8.setValue(r9)
        L68:
            J9.A r8 = J9.A.f4453a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.C3440F.u(boolean, P9.c):java.lang.Object");
    }
}
