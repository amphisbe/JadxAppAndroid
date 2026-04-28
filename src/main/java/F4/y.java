package f4;

import E4.C0419q;
import E4.l0;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.view.LifecycleCoroutineScope;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import b4.Y;
import c4.C1042G;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener;
import com.example.shortsky.modules.drama.custom.CustomOverlayView2;
import com.formal.shortsky.R;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.ss.ttvideoengine.Resolution;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import ob.AbstractC4133C;
import ob.x0;
import r6.C4350b;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements PSSDK.ShortPlayDetailPageListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3440F f31907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VideoModel f31908b;

    public y(C3440F c3440f, VideoModel videoModel) {
        this.f31907a = c3440f;
        this.f31908b = videoModel;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final boolean isNeedBlock(ShortPlay shortPlay, int i7) {
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        StringBuilder sb2 = new StringBuilder("isNeedBlock() called with: shortPlay = [");
        sb2.append(shortPlay);
        sb2.append("], index = [");
        y2.g.a(AbstractC3879d.p(sb2, i7, "]"));
        return false;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onEnterImmersiveMode() {
        y2.g.a("onEnterImmersiveMode() called");
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onExitImmersiveMode() {
        y2.g.a("onExitImmersiveMode() called");
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onItemSelected(int i7, PSSDK.ShortPlayDetailPageListener.ItemType type, int i9) {
        Intrinsics.checkNotNullParameter(type, "type");
        y2.g.a("onItemSelected: " + i7);
        C3440F c3440f = this.f31907a;
        c3440f.f31808L = i9;
        c3440f.f31809M = 0;
        ((C0419q) c3440f.f31811O.getValue()).f2308a.clear();
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final List onObtainPlayerControlViews() {
        ArrayList arrayList = new ArrayList();
        final C3440F c3440f = this.f31907a;
        Context contextRequireContext = c3440f.requireContext();
        SparseArray sparseArray = c3440f.f31812P;
        C3468t c3468t = new C3468t(c3440f, 4);
        C3468t c3468t2 = new C3468t(c3440f, 5);
        final int i7 = 0;
        W9.a aVar = new W9.a() { // from class: f4.w
            @Override // W9.a
            public final Object invoke() {
                VideoModel videoModel = null;
                J9.A a3 = J9.A.f4453a;
                C3440F this$0 = c3440f;
                switch (i7) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        VideoModel videoModel2 = this$0.f31805I;
                        if (videoModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoModel");
                        } else {
                            videoModel = videoModel2;
                        }
                        C1042G c1042g = new C1042G(videoModel.getShareUrl(), 1);
                        S3.c.t(c1042g, new C3468t(this$0, 7), new C3468t(this$0, 8), 53);
                        c1042g.q();
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        Context contextRequireContext2 = this$0.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                        VideoModel videoModel3 = this$0.f31805I;
                        if (videoModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoModel");
                        } else {
                            videoModel = videoModel3;
                        }
                        Z5.e.z(eVar, contextRequireContext2, videoModel.getId(), 0, false, this$0.f31809M, 12);
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        C4350b c4350b = C3440F.f31802S;
                        this$0.getClass();
                        ImageView playIc = ((Y) this$0.m()).f11068s;
                        Intrinsics.checkNotNullExpressionValue(playIc, "playIc");
                        if (playIc.getVisibility() != 0) {
                            ShortPlayFragment shortPlayFragment = this$0.f31807K;
                            if (shortPlayFragment != null) {
                                shortPlayFragment.pausePlay();
                            }
                        } else {
                            this$0.startPlay();
                        }
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.startPlay();
                        FrameLayout playIcFl = ((Y) this$0.m()).f11069t;
                        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
                        playIcFl.setVisibility(0);
                        break;
                }
                return a3;
            }
        };
        final int i9 = 1;
        W9.a aVar2 = new W9.a() { // from class: f4.w
            @Override // W9.a
            public final Object invoke() {
                VideoModel videoModel = null;
                J9.A a3 = J9.A.f4453a;
                C3440F this$0 = c3440f;
                switch (i9) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        VideoModel videoModel2 = this$0.f31805I;
                        if (videoModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoModel");
                        } else {
                            videoModel = videoModel2;
                        }
                        C1042G c1042g = new C1042G(videoModel.getShareUrl(), 1);
                        S3.c.t(c1042g, new C3468t(this$0, 7), new C3468t(this$0, 8), 53);
                        c1042g.q();
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        Context contextRequireContext2 = this$0.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                        VideoModel videoModel3 = this$0.f31805I;
                        if (videoModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoModel");
                        } else {
                            videoModel = videoModel3;
                        }
                        Z5.e.z(eVar, contextRequireContext2, videoModel.getId(), 0, false, this$0.f31809M, 12);
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        C4350b c4350b = C3440F.f31802S;
                        this$0.getClass();
                        ImageView playIc = ((Y) this$0.m()).f11068s;
                        Intrinsics.checkNotNullExpressionValue(playIc, "playIc");
                        if (playIc.getVisibility() != 0) {
                            ShortPlayFragment shortPlayFragment = this$0.f31807K;
                            if (shortPlayFragment != null) {
                                shortPlayFragment.pausePlay();
                            }
                        } else {
                            this$0.startPlay();
                        }
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.startPlay();
                        FrameLayout playIcFl = ((Y) this$0.m()).f11069t;
                        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
                        playIcFl.setVisibility(0);
                        break;
                }
                return a3;
            }
        };
        final int i10 = 2;
        W9.a aVar3 = new W9.a() { // from class: f4.w
            @Override // W9.a
            public final Object invoke() {
                VideoModel videoModel = null;
                J9.A a3 = J9.A.f4453a;
                C3440F this$0 = c3440f;
                switch (i10) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        VideoModel videoModel2 = this$0.f31805I;
                        if (videoModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoModel");
                        } else {
                            videoModel = videoModel2;
                        }
                        C1042G c1042g = new C1042G(videoModel.getShareUrl(), 1);
                        S3.c.t(c1042g, new C3468t(this$0, 7), new C3468t(this$0, 8), 53);
                        c1042g.q();
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        Context contextRequireContext2 = this$0.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                        VideoModel videoModel3 = this$0.f31805I;
                        if (videoModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoModel");
                        } else {
                            videoModel = videoModel3;
                        }
                        Z5.e.z(eVar, contextRequireContext2, videoModel.getId(), 0, false, this$0.f31809M, 12);
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        C4350b c4350b = C3440F.f31802S;
                        this$0.getClass();
                        ImageView playIc = ((Y) this$0.m()).f11068s;
                        Intrinsics.checkNotNullExpressionValue(playIc, "playIc");
                        if (playIc.getVisibility() != 0) {
                            ShortPlayFragment shortPlayFragment = this$0.f31807K;
                            if (shortPlayFragment != null) {
                                shortPlayFragment.pausePlay();
                            }
                        } else {
                            this$0.startPlay();
                        }
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.startPlay();
                        FrameLayout playIcFl = ((Y) this$0.m()).f11069t;
                        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
                        playIcFl.setVisibility(0);
                        break;
                }
                return a3;
            }
        };
        final int i11 = 3;
        arrayList.add(new CustomOverlayView2(contextRequireContext, sparseArray, c3468t, c3468t2, aVar, aVar2, aVar3, new W9.a() { // from class: f4.w
            @Override // W9.a
            public final Object invoke() {
                VideoModel videoModel = null;
                J9.A a3 = J9.A.f4453a;
                C3440F this$0 = c3440f;
                switch (i11) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        VideoModel videoModel2 = this$0.f31805I;
                        if (videoModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoModel");
                        } else {
                            videoModel = videoModel2;
                        }
                        C1042G c1042g = new C1042G(videoModel.getShareUrl(), 1);
                        S3.c.t(c1042g, new C3468t(this$0, 7), new C3468t(this$0, 8), 53);
                        c1042g.q();
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        Context contextRequireContext2 = this$0.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                        VideoModel videoModel3 = this$0.f31805I;
                        if (videoModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoModel");
                        } else {
                            videoModel = videoModel3;
                        }
                        Z5.e.z(eVar, contextRequireContext2, videoModel.getId(), 0, false, this$0.f31809M, 12);
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        C4350b c4350b = C3440F.f31802S;
                        this$0.getClass();
                        ImageView playIc = ((Y) this$0.m()).f11068s;
                        Intrinsics.checkNotNullExpressionValue(playIc, "playIc");
                        if (playIc.getVisibility() != 0) {
                            ShortPlayFragment shortPlayFragment = this$0.f31807K;
                            if (shortPlayFragment != null) {
                                shortPlayFragment.pausePlay();
                            }
                        } else {
                            this$0.startPlay();
                        }
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.startPlay();
                        FrameLayout playIcFl = ((Y) this$0.m()).f11069t;
                        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
                        playIcFl.setVisibility(0);
                        break;
                }
                return a3;
            }
        }, new C3468t(c3440f, 6)));
        return arrayList;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final boolean onPlayFailed(PSSDK.ErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        y2.g.a("onPlayFailed() called with: errorInfo = [" + errorInfo + "]");
        C4350b c4350b = C3440F.f31802S;
        C3440F c3440f = this.f31907a;
        FrameLayout playIcFl = ((Y) c3440f.m()).f11069t;
        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
        playIcFl.setVisibility(8);
        CustomOverlayChangeListener updateCustomOverlay = (CustomOverlayChangeListener) c3440f.f31812P.get(c3440f.f31808L);
        if (updateCustomOverlay != null) {
            Intrinsics.checkNotNullParameter(errorInfo, "$errorInfo");
            Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
            String string = errorInfo.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            updateCustomOverlay.showOrHideErrorView(true, com.facebook.appevents.i.t(string));
        }
        try {
            VideoModel videoModel = c3440f.f31805I;
            if (videoModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoModel");
                videoModel = null;
            }
            l0 l0Var = l0.f2293a;
            long id = videoModel.getId();
            String title = videoModel.getTitle();
            int i7 = c3440f.f31808L;
            String factory = videoModel.getFactory();
            String strValueOf = String.valueOf(errorInfo.code);
            String msg = errorInfo.msg;
            Intrinsics.checkNotNullExpressionValue(msg, "msg");
            l0.f(id, title, i7, factory, strValueOf, msg, "recommend_play", c3440f.f31809M);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return true;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onProgressChange(ShortPlay shortPlay, int i7, int i9, int i10) {
        LifecycleCoroutineScope lifecycleScope;
        C3440F c3440f = this.f31907a;
        c3440f.f31809M = i9;
        CustomOverlayChangeListener updateCustomOverlay = (CustomOverlayChangeListener) c3440f.f31812P.get(c3440f.f31808L);
        if (updateCustomOverlay != null) {
            Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
            updateCustomOverlay.onProgressChanged(i9, i10);
        }
        int i11 = S.f31842b;
        S.h(c3440f.t(), i7, i10);
        x0 x0Var = c3440f.f31810N;
        if (x0Var == null || x0Var.K()) {
            LifecycleOwner lifecycleOwnerS = com.bumptech.glide.c.s(c3440f);
            x0 x0VarW = null;
            if (lifecycleOwnerS != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerS)) != null) {
                x0VarW = AbstractC4133C.w(lifecycleScope, null, null, new x(c3440f, null), 3);
            }
            c3440f.f31810N = x0VarW;
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onShortPlayPlayed(ShortPlay shortPlay, int i7) {
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        StringBuilder sb2 = new StringBuilder("onShortPlayPlayed() called with: shortPlay = [");
        sb2.append(shortPlay);
        sb2.append("], index = [");
        y2.g.a(AbstractC3879d.p(sb2, i7, "]"));
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onVideoInfoFetched(ShortPlay shortPlay, int i7, PSSDK.VideoPlayInfo videoPlayInfo) {
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        Intrinsics.checkNotNullParameter(videoPlayInfo, "videoPlayInfo");
        C4350b c4350b = C3440F.f31802S;
        this.f31907a.getClass();
        Resolution[] resolutionArr = videoPlayInfo.supportResolutions;
        y2.g.a("onVideoInfoFetched: currentResolution=" + videoPlayInfo.currentResolution);
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onVideoPlayCompleted(ShortPlay shortPlay, int i7) {
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        y2.g.a("onVideoPlayCompleted: index=" + i7);
        int total = this.f31908b.getTotal();
        C3440F c3440f = this.f31907a;
        if (i7 == total) {
            ShortPlayFragment shortPlayFragment = c3440f.f31807K;
            if (shortPlayFragment != null) {
                shortPlayFragment.setCurrentPlayTimeSeconds(0);
            }
            LiveEventBus.get("recommend_next").post(Boolean.TRUE);
            return;
        }
        ShortPlayFragment shortPlayFragment2 = c3440f.f31807K;
        if (shortPlayFragment2 != null) {
            shortPlayFragment2.setCurrentPlayTimeSeconds(0);
        }
        Z5.e eVar = DramaPlayActivity.f19263w;
        Context contextRequireContext = c3440f.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        VideoModel videoModel = c3440f.f31805I;
        if (videoModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoModel");
            videoModel = null;
        }
        Z5.e.z(eVar, contextRequireContext, videoModel.getId(), c3440f.f31808L + 1, false, 0, 24);
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onVideoPlayStateChanged(ShortPlay shortPlay, int i7, int i9) {
        x0 x0Var;
        View view;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        y2.g.a("onVideoPlayStateChanged: playbackState=" + i9);
        C3440F c3440f = this.f31907a;
        ShortPlayFragment shortPlayFragment = c3440f.f31807K;
        if (shortPlayFragment != null && (view = shortPlayFragment.getView()) != null && (imageView = (ImageView) view.findViewById(R.id.pssdk_item_video_play)) != null) {
            imageView.setVisibility(8);
        }
        if (i9 == 2) {
            int i10 = S.f31842b;
            S.b();
            S.g();
        }
        int i11 = c3440f.f31808L;
        if (i7 == i11) {
            SparseArray sparseArray = c3440f.f31812P;
            if (i9 == 1) {
                CustomOverlayChangeListener updateCustomOverlay = (CustomOverlayChangeListener) sparseArray.get(i11);
                if (updateCustomOverlay != null) {
                    Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
                    updateCustomOverlay.showOrHideErrorView(false, "");
                }
            } else if (i9 == 2 && (x0Var = c3440f.f31810N) != null) {
                x0Var.a(null);
            }
            boolean z3 = i9 == 1;
            ImageView playIc = ((Y) c3440f.m()).f11068s;
            Intrinsics.checkNotNullExpressionValue(playIc, "playIc");
            playIc.setVisibility(z3 ? 8 : 0);
            CustomOverlayChangeListener updateCustomOverlay2 = (CustomOverlayChangeListener) sparseArray.get(c3440f.f31808L);
            if (updateCustomOverlay2 != null) {
                Intrinsics.checkNotNullParameter(updateCustomOverlay2, "$this$updateCustomOverlay");
                updateCustomOverlay2.onVideoPlayStateChanged(i9);
            }
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void showAdIfNeed(ShortPlay shortPlay, int i7, PSSDK.ShortPlayBlockResultListener listener) {
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        Intrinsics.checkNotNullParameter(listener, "listener");
        y2.g.a("showAdIfNeed() called with: shortPlay = [" + shortPlay + "], index = [" + i7 + "], listener = [" + listener + "]");
    }
}
