package f4;

import E4.AbstractC0416n;
import E4.C0419q;
import E4.C0420s;
import E4.j0;
import E4.l0;
import T3.C0626b;
import android.content.Intent;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.view.LifecycleOwnerKt;
import b4.W;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.example.shortsky.Config;
import com.example.shortsky.data.VideoIndexData;
import com.example.shortsky.model.UnlockModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.drama.custom.CustomCoinsRewardsView;
import com.example.shortsky.modules.drama.custom.CustomFrameLayout;
import com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener;
import com.example.shortsky.modules.drama.custom.CustomOverlayView;
import com.example.shortsky.modules.vip.BuyVipActivity;
import com.formal.shortsky.R;
import com.tencent.mmkv.MMKV;
import i4.C3678i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import ob.AbstractC4133C;
import ob.x0;
import tb.C4465c;
import vb.C4545e;
import w1.AbstractC4549a;
import y3.C4671a;

/* JADX INFO: renamed from: f4.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3457h implements PSSDK.ShortPlayDetailPageListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DramaPlayActivity f31870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VideoModel f31871b;

    public C3457h(DramaPlayActivity dramaPlayActivity, VideoModel videoModel) {
        this.f31870a = dramaPlayActivity;
        this.f31871b = videoModel;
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
        CustomOverlayChangeListener updateCustomOverlay;
        Intrinsics.checkNotNullParameter(type, "type");
        y2.g.a("onItemSelected: " + i7);
        DramaPlayActivity dramaPlayActivity = this.f31870a;
        dramaPlayActivity.f19273l = i9;
        dramaPlayActivity.f19279r = 0;
        CustomFrameLayout customFrameLayout = ((W) dramaPlayActivity.j()).f11030t;
        int i10 = dramaPlayActivity.f19273l;
        VideoModel videoModel = this.f31871b;
        customFrameLayout.setIntercept(i10 == videoModel.getTotal());
        y3.f fVar = dramaPlayActivity.f19283v;
        if (fVar != null) {
            fVar.d();
        }
        Config config = Config.INSTANCE;
        long effectivePlayTimes = config.getPlayingAdData().getEffectivePlayTimes();
        Long lValueOf = Long.valueOf(effectivePlayTimes);
        if (effectivePlayTimes <= 0) {
            lValueOf = null;
        }
        y3.f fVar2 = new y3.f(lValueOf != null ? lValueOf.longValue() : 60L, TimeUnit.SECONDS, 0L, 24);
        y3.f.f(fVar2, dramaPlayActivity);
        fVar2.i(new B4.d(14));
        fVar2.e(new C3450a(dramaPlayActivity, 1));
        dramaPlayActivity.f19283v = fVar2;
        x0 x0Var = dramaPlayActivity.f19276o;
        if (x0Var != null) {
            x0Var.a(null);
        }
        dramaPlayActivity.f19276o = null;
        dramaPlayActivity.z();
        ((C0419q) dramaPlayActivity.l().f31828c.getValue()).f2308a.clear();
        if (i9 > dramaPlayActivity.l().f31832g.f31854a.getFreeEpisodes()) {
            U.a(new W3.a(26));
            y2.g.a(AbstractC3879d.k(config.getDayWatchModel().getWatchCount(), "recordVideoPlay: 当前观看次数: "));
        }
        View view = ((W) dramaPlayActivity.j()).f32523d;
        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
        view.postDelayed(new C1.p(dramaPlayActivity, 20), 400L);
        CustomCoinsRewardsView rewardsView = ((W) dramaPlayActivity.j()).f11035y;
        Intrinsics.checkNotNullExpressionValue(rewardsView, "rewardsView");
        rewardsView.setVisibility(dramaPlayActivity.f19275n ? 8 : 0);
        if (config.getPlayingAdData().showEpisodeCp((SystemClock.elapsedRealtime() / ((long) 1000)) - DramaPlayActivity.f19266z)) {
            ((C0626b) dramaPlayActivity.f19282u.getValue()).a(new C3463n(dramaPlayActivity, null));
        }
        UnlockModel it = dramaPlayActivity.l().d(dramaPlayActivity.f19273l);
        if (it != null && (updateCustomOverlay = (CustomOverlayChangeListener) dramaPlayActivity.f19274m.get(dramaPlayActivity.f19273l)) != null) {
            Intrinsics.checkNotNullParameter(it, "$it");
            Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
            updateCustomOverlay.showLockView(it);
        }
        ((W) dramaPlayActivity.j()).f11031u.setText(AbstractC4549a.f("(", dramaPlayActivity.f19273l, "/", videoModel.getTotal(), ")"));
        ShortPlayFragment shortPlayFragment = dramaPlayActivity.j;
        if (shortPlayFragment != null) {
            shortPlayFragment.setVideoSpeed(((Number) dramaPlayActivity.l().j.get(dramaPlayActivity.l().k)).floatValue());
        }
        int i11 = S.f31842b;
        S.f31849i = false;
        S.f31850l = true;
        S.g();
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final List onObtainPlayerControlViews() {
        ArrayList arrayList = new ArrayList();
        new FrameLayout.LayoutParams(-2, -2);
        SparseArray sparseArray = this.f31870a.f19274m;
        final DramaPlayActivity dramaPlayActivity = this.f31870a;
        C3451b c3451b = new C3451b(dramaPlayActivity, 8);
        C3451b c3451b2 = new C3451b(dramaPlayActivity, 16);
        C3451b c3451b3 = new C3451b(dramaPlayActivity, 17);
        C3451b c3451b4 = new C3451b(dramaPlayActivity, 18);
        C3451b c3451b5 = new C3451b(dramaPlayActivity, 9);
        C3451b c3451b6 = new C3451b(dramaPlayActivity, 10);
        final int i7 = 0;
        W9.a aVar = new W9.a() { // from class: f4.e
            @Override // W9.a
            public final Object invoke() {
                J9.A a3 = J9.A.f4453a;
                DramaPlayActivity this$0 = dramaPlayActivity;
                switch (i7) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        VideoModel videoModel = this$0.l().f31829d;
                        if (videoModel != null) {
                            new C3678i(videoModel.getCoin(), new C3451b(this$0, 11)).q();
                        }
                        return a3;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.l().f31833h = false;
                        return a3;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        this$0.z();
                        return a3;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        ShortPlayFragment shortPlayFragment = this$0.j;
                        if (shortPlayFragment != null) {
                            shortPlayFragment.pausePlay();
                        }
                        return a3;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent = new Intent(this$0, (Class<?>) BuyVipActivity.class);
                        if (jVarArr.length != 0) {
                            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent);
                        }
                        this$0.startActivity(intent);
                        return a3;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar2 = DramaPlayActivity.f19263w;
                        this$0.z();
                        FrameLayout playIcFl = ((W) this$0.j()).f11034x;
                        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
                        playIcFl.setVisibility(0);
                        return a3;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.y(this$0.f19273l);
                        return a3;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        return Boolean.valueOf(this$0.f19275n);
                }
            }
        };
        final int i9 = 1;
        W9.a aVar2 = new W9.a() { // from class: f4.e
            @Override // W9.a
            public final Object invoke() {
                J9.A a3 = J9.A.f4453a;
                DramaPlayActivity this$0 = dramaPlayActivity;
                switch (i9) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        VideoModel videoModel = this$0.l().f31829d;
                        if (videoModel != null) {
                            new C3678i(videoModel.getCoin(), new C3451b(this$0, 11)).q();
                        }
                        return a3;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.l().f31833h = false;
                        return a3;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        this$0.z();
                        return a3;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        ShortPlayFragment shortPlayFragment = this$0.j;
                        if (shortPlayFragment != null) {
                            shortPlayFragment.pausePlay();
                        }
                        return a3;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent = new Intent(this$0, (Class<?>) BuyVipActivity.class);
                        if (jVarArr.length != 0) {
                            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent);
                        }
                        this$0.startActivity(intent);
                        return a3;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar2 = DramaPlayActivity.f19263w;
                        this$0.z();
                        FrameLayout playIcFl = ((W) this$0.j()).f11034x;
                        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
                        playIcFl.setVisibility(0);
                        return a3;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.y(this$0.f19273l);
                        return a3;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        return Boolean.valueOf(this$0.f19275n);
                }
            }
        };
        final int i10 = 2;
        W9.a aVar3 = new W9.a() { // from class: f4.e
            @Override // W9.a
            public final Object invoke() {
                J9.A a3 = J9.A.f4453a;
                DramaPlayActivity this$0 = dramaPlayActivity;
                switch (i10) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        VideoModel videoModel = this$0.l().f31829d;
                        if (videoModel != null) {
                            new C3678i(videoModel.getCoin(), new C3451b(this$0, 11)).q();
                        }
                        return a3;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.l().f31833h = false;
                        return a3;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        this$0.z();
                        return a3;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        ShortPlayFragment shortPlayFragment = this$0.j;
                        if (shortPlayFragment != null) {
                            shortPlayFragment.pausePlay();
                        }
                        return a3;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent = new Intent(this$0, (Class<?>) BuyVipActivity.class);
                        if (jVarArr.length != 0) {
                            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent);
                        }
                        this$0.startActivity(intent);
                        return a3;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar2 = DramaPlayActivity.f19263w;
                        this$0.z();
                        FrameLayout playIcFl = ((W) this$0.j()).f11034x;
                        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
                        playIcFl.setVisibility(0);
                        return a3;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.y(this$0.f19273l);
                        return a3;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        return Boolean.valueOf(this$0.f19275n);
                }
            }
        };
        final int i11 = 3;
        W9.a aVar4 = new W9.a() { // from class: f4.e
            @Override // W9.a
            public final Object invoke() {
                J9.A a3 = J9.A.f4453a;
                DramaPlayActivity this$0 = dramaPlayActivity;
                switch (i11) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        VideoModel videoModel = this$0.l().f31829d;
                        if (videoModel != null) {
                            new C3678i(videoModel.getCoin(), new C3451b(this$0, 11)).q();
                        }
                        return a3;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.l().f31833h = false;
                        return a3;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        this$0.z();
                        return a3;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        ShortPlayFragment shortPlayFragment = this$0.j;
                        if (shortPlayFragment != null) {
                            shortPlayFragment.pausePlay();
                        }
                        return a3;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent = new Intent(this$0, (Class<?>) BuyVipActivity.class);
                        if (jVarArr.length != 0) {
                            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent);
                        }
                        this$0.startActivity(intent);
                        return a3;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar2 = DramaPlayActivity.f19263w;
                        this$0.z();
                        FrameLayout playIcFl = ((W) this$0.j()).f11034x;
                        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
                        playIcFl.setVisibility(0);
                        return a3;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.y(this$0.f19273l);
                        return a3;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        return Boolean.valueOf(this$0.f19275n);
                }
            }
        };
        final int i12 = 4;
        W9.a aVar5 = new W9.a() { // from class: f4.e
            @Override // W9.a
            public final Object invoke() {
                J9.A a3 = J9.A.f4453a;
                DramaPlayActivity this$0 = dramaPlayActivity;
                switch (i12) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        VideoModel videoModel = this$0.l().f31829d;
                        if (videoModel != null) {
                            new C3678i(videoModel.getCoin(), new C3451b(this$0, 11)).q();
                        }
                        return a3;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.l().f31833h = false;
                        return a3;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        this$0.z();
                        return a3;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        ShortPlayFragment shortPlayFragment = this$0.j;
                        if (shortPlayFragment != null) {
                            shortPlayFragment.pausePlay();
                        }
                        return a3;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent = new Intent(this$0, (Class<?>) BuyVipActivity.class);
                        if (jVarArr.length != 0) {
                            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent);
                        }
                        this$0.startActivity(intent);
                        return a3;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar2 = DramaPlayActivity.f19263w;
                        this$0.z();
                        FrameLayout playIcFl = ((W) this$0.j()).f11034x;
                        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
                        playIcFl.setVisibility(0);
                        return a3;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.y(this$0.f19273l);
                        return a3;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        return Boolean.valueOf(this$0.f19275n);
                }
            }
        };
        final int i13 = 5;
        W9.a aVar6 = new W9.a() { // from class: f4.e
            @Override // W9.a
            public final Object invoke() {
                J9.A a3 = J9.A.f4453a;
                DramaPlayActivity this$0 = dramaPlayActivity;
                switch (i13) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        VideoModel videoModel = this$0.l().f31829d;
                        if (videoModel != null) {
                            new C3678i(videoModel.getCoin(), new C3451b(this$0, 11)).q();
                        }
                        return a3;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.l().f31833h = false;
                        return a3;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        this$0.z();
                        return a3;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        ShortPlayFragment shortPlayFragment = this$0.j;
                        if (shortPlayFragment != null) {
                            shortPlayFragment.pausePlay();
                        }
                        return a3;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent = new Intent(this$0, (Class<?>) BuyVipActivity.class);
                        if (jVarArr.length != 0) {
                            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent);
                        }
                        this$0.startActivity(intent);
                        return a3;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar2 = DramaPlayActivity.f19263w;
                        this$0.z();
                        FrameLayout playIcFl = ((W) this$0.j()).f11034x;
                        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
                        playIcFl.setVisibility(0);
                        return a3;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.y(this$0.f19273l);
                        return a3;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        return Boolean.valueOf(this$0.f19275n);
                }
            }
        };
        final int i14 = 6;
        final int i15 = 7;
        arrayList.add(new CustomOverlayView(dramaPlayActivity, sparseArray, c3451b, c3451b2, c3451b3, c3451b4, c3451b5, c3451b6, aVar, aVar2, aVar3, aVar4, aVar5, aVar6, new W9.a() { // from class: f4.e
            @Override // W9.a
            public final Object invoke() {
                J9.A a3 = J9.A.f4453a;
                DramaPlayActivity this$0 = dramaPlayActivity;
                switch (i14) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        VideoModel videoModel = this$0.l().f31829d;
                        if (videoModel != null) {
                            new C3678i(videoModel.getCoin(), new C3451b(this$0, 11)).q();
                        }
                        return a3;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.l().f31833h = false;
                        return a3;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        this$0.z();
                        return a3;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        ShortPlayFragment shortPlayFragment = this$0.j;
                        if (shortPlayFragment != null) {
                            shortPlayFragment.pausePlay();
                        }
                        return a3;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent = new Intent(this$0, (Class<?>) BuyVipActivity.class);
                        if (jVarArr.length != 0) {
                            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent);
                        }
                        this$0.startActivity(intent);
                        return a3;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar2 = DramaPlayActivity.f19263w;
                        this$0.z();
                        FrameLayout playIcFl = ((W) this$0.j()).f11034x;
                        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
                        playIcFl.setVisibility(0);
                        return a3;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.y(this$0.f19273l);
                        return a3;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        return Boolean.valueOf(this$0.f19275n);
                }
            }
        }, new C0420s(3, this.f31871b, dramaPlayActivity), new W9.a() { // from class: f4.e
            @Override // W9.a
            public final Object invoke() {
                J9.A a3 = J9.A.f4453a;
                DramaPlayActivity this$0 = dramaPlayActivity;
                switch (i15) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        VideoModel videoModel = this$0.l().f31829d;
                        if (videoModel != null) {
                            new C3678i(videoModel.getCoin(), new C3451b(this$0, 11)).q();
                        }
                        return a3;
                    case 1:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.l().f31833h = false;
                        return a3;
                    case 2:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        this$0.z();
                        return a3;
                    case 3:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        ShortPlayFragment shortPlayFragment = this$0.j;
                        if (shortPlayFragment != null) {
                            shortPlayFragment.pausePlay();
                        }
                        return a3;
                    case 4:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent = new Intent(this$0, (Class<?>) BuyVipActivity.class);
                        if (jVarArr.length != 0) {
                            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent);
                        }
                        this$0.startActivity(intent);
                        return a3;
                    case 5:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Z5.e eVar2 = DramaPlayActivity.f19263w;
                        this$0.z();
                        FrameLayout playIcFl = ((W) this$0.j()).f11034x;
                        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
                        playIcFl.setVisibility(0);
                        return a3;
                    case 6:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.y(this$0.f19273l);
                        return a3;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        return Boolean.valueOf(this$0.f19275n);
                }
            }
        }, new C3451b(dramaPlayActivity, 15)));
        return arrayList;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final boolean onPlayFailed(PSSDK.ErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        y2.g.a("onPlayFailed() called with: errorInfo = [" + errorInfo + "]");
        Z5.e eVar = DramaPlayActivity.f19263w;
        DramaPlayActivity dramaPlayActivity = this.f31870a;
        FrameLayout playIcFl = ((W) dramaPlayActivity.j()).f11034x;
        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
        playIcFl.setVisibility(8);
        CustomOverlayChangeListener updateCustomOverlay = (CustomOverlayChangeListener) dramaPlayActivity.f19274m.get(dramaPlayActivity.f19273l);
        if (updateCustomOverlay != null) {
            Intrinsics.checkNotNullParameter(errorInfo, "$errorInfo");
            Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
            String string = errorInfo.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            updateCustomOverlay.showOrHideErrorView(true, com.facebook.appevents.i.t(string));
        }
        try {
            VideoModel videoModel = dramaPlayActivity.l().f31829d;
            if (videoModel != null) {
                l0 l0Var = l0.f2293a;
                long id = videoModel.getId();
                String title = videoModel.getTitle();
                int i7 = dramaPlayActivity.f19273l;
                String factory = videoModel.getFactory();
                String strValueOf = String.valueOf(errorInfo.code);
                String msg = errorInfo.msg;
                Intrinsics.checkNotNullExpressionValue(msg, "msg");
                l0.f(id, title, i7, factory, strValueOf, msg, "detail_play", dramaPlayActivity.f19279r);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return true;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onProgressChange(ShortPlay shortPlay, int i7, int i9, int i10) {
        DramaPlayActivity dramaPlayActivity = this.f31870a;
        dramaPlayActivity.f19279r = i9;
        y3.f fVar = dramaPlayActivity.f19283v;
        if (fVar != null && fVar.k == 3) {
            fVar.k = 1;
            long j = fVar.f39318h;
            C4545e c4545e = ob.M.f35587a;
            C4465c c4465cB = AbstractC4133C.b(tb.r.f37683a);
            fVar.f39319i = c4465cB;
            AbstractC4133C.w(c4465cB, null, null, new C4671a(fVar, j, null), 3);
        }
        y3.f fVar2 = dramaPlayActivity.f19283v;
        if (fVar2 != null) {
            fVar2.h();
        }
        int i11 = S.f31842b;
        S.h(DramaPlayActivity.t(dramaPlayActivity), i7, i10);
        CustomOverlayChangeListener updateCustomOverlay = (CustomOverlayChangeListener) dramaPlayActivity.f19274m.get(dramaPlayActivity.f19273l);
        if (updateCustomOverlay != null) {
            Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
            updateCustomOverlay.onProgressChanged(i9, i10);
        }
        x0 x0Var = dramaPlayActivity.f19276o;
        if ((x0Var == null || x0Var.K()) && dramaPlayActivity.f19277p) {
            dramaPlayActivity.f19276o = AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(dramaPlayActivity), null, null, new C3456g(dramaPlayActivity, null), 3);
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onShortPlayPlayed(ShortPlay shortPlay, int i7) {
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        DramaPlayActivity dramaPlayActivity = this.f31870a;
        VideoModel videoModel = dramaPlayActivity.l().f31829d;
        if (videoModel != null) {
            l0 l0Var = l0.f2293a;
            long id = videoModel.getId();
            VideoIndexData videoIndexDataD = l0.d(id);
            videoIndexDataD.setIndex(i7);
            videoIndexDataD.getIndexList().add(Integer.valueOf(i7));
            MMKV mmkv = AbstractC0416n.f2299a;
            AbstractC0416n.a(videoIndexDataD, "video_save_inde_prefix" + id);
            ((C0626b) l0.f2294b.getValue()).a(new j0(id, i7, null));
        }
        D2.n nVar = dramaPlayActivity.f19271h;
        ba.z[] zVarArr = DramaPlayActivity.f19264x;
        if (((Number) nVar.b(dramaPlayActivity, zVarArr[3])).intValue() > 0) {
            ShortPlayFragment shortPlayFragment = dramaPlayActivity.j;
            if (shortPlayFragment != null) {
                shortPlayFragment.setCurrentPlayTimeSeconds(((Number) dramaPlayActivity.f19271h.b(dramaPlayActivity, zVarArr[3])).intValue());
            }
            D2.n nVar2 = dramaPlayActivity.f19271h;
            ba.z property = zVarArr[3];
            nVar2.getClass();
            Intrinsics.checkNotNullParameter(property, "property");
            synchronized (nVar2) {
                nVar2.f1336a = 0;
            }
        }
        y2.g.a("onShortPlayPlayed() called with: shortPlay = [" + shortPlay + "], index = [" + i7 + "]");
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onVideoInfoFetched(ShortPlay shortPlay, int i7, PSSDK.VideoPlayInfo videoPlayInfo) {
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        Intrinsics.checkNotNullParameter(videoPlayInfo, "videoPlayInfo");
        DramaPlayActivity this$0 = this.f31870a;
        if (this$0.k == null) {
            this$0.k = videoPlayInfo;
            CustomOverlayChangeListener updateCustomOverlay = (CustomOverlayChangeListener) this$0.f19274m.get(this$0.f19273l);
            if (updateCustomOverlay != null) {
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
                updateCustomOverlay.onResolutionChanged(this$0.f19281t);
            }
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onVideoPlayCompleted(ShortPlay shortPlay, int i7) {
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        y2.g.a("onVideoPlayCompleted: index=" + i7);
        VideoModel videoModel = this.f31871b;
        int total = videoModel.getTotal();
        DramaPlayActivity dramaPlayActivity = this.f31870a;
        if (i7 == total) {
            Z5.e eVar = DramaPlayActivity.f19263w;
            dramaPlayActivity.x();
        } else if (videoModel.getUseAli()) {
            ShortPlayFragment shortPlayFragment = dramaPlayActivity.j;
            if (shortPlayFragment != null) {
                shortPlayFragment.setCurrentPlayTimeSeconds(0);
            }
            ShortPlayFragment shortPlayFragment2 = dramaPlayActivity.j;
            if (shortPlayFragment2 != null) {
                shortPlayFragment2.startPlayIndex(i7 + 1);
            }
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onVideoPlayStateChanged(ShortPlay shortPlay, int i7, int i9) {
        View view;
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(shortPlay, "shortPlay");
        y2.g.a("onVideoPlayStateChanged: playbackState=" + i9 + "-" + i7);
        DramaPlayActivity dramaPlayActivity = this.f31870a;
        ShortPlayFragment shortPlayFragment = dramaPlayActivity.j;
        if (shortPlayFragment != null && (view = shortPlayFragment.getView()) != null && (viewFindViewById = view.findViewById(R.id.pssdk_item_video_play)) != null) {
            viewFindViewById.setVisibility(8);
        }
        if (i9 == 2) {
            int i10 = S.f31842b;
            S.b();
            S.g();
        }
        int i11 = dramaPlayActivity.f19273l;
        if (i7 == i11) {
            SparseArray sparseArray = dramaPlayActivity.f19274m;
            if (i9 == 1) {
                CustomOverlayChangeListener updateCustomOverlay = (CustomOverlayChangeListener) sparseArray.get(i11);
                if (updateCustomOverlay != null) {
                    Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
                    updateCustomOverlay.showOrHideErrorView(false, "");
                }
            } else if (i9 == 2) {
                x0 x0Var = dramaPlayActivity.f19276o;
                if (x0Var != null) {
                    x0Var.a(null);
                }
                y3.f fVar = dramaPlayActivity.f19283v;
                if (fVar != null && fVar.k == 1) {
                    C4465c c4465c = fVar.f39319i;
                    if (c4465c != null) {
                        AbstractC4133C.i(c4465c);
                    }
                    fVar.k = 3;
                    fVar.f39318h = Math.max(fVar.f39312b.toMillis(1L) - (SystemClock.elapsedRealtime() - fVar.f39317g), 0L);
                }
            }
            boolean z3 = i9 == 1;
            ImageView playIc = ((W) dramaPlayActivity.j()).f11033w;
            Intrinsics.checkNotNullExpressionValue(playIc, "playIc");
            playIc.setVisibility(!z3 ? 0 : 8);
            ImageView pauseIc = ((W) dramaPlayActivity.j()).f11032v;
            Intrinsics.checkNotNullExpressionValue(pauseIc, "pauseIc");
            pauseIc.setVisibility(z3 ? 0 : 8);
            CustomOverlayChangeListener updateCustomOverlay2 = (CustomOverlayChangeListener) sparseArray.get(dramaPlayActivity.f19273l);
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
