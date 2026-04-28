package f4;

import E4.l0;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import androidx.view.LifecycleCoroutineScope;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import b4.Y;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.rewards.RewardActivity;
import com.formal.shortsky.R;
import com.hjq.toast.Toaster;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import r6.C4350b;
import y2.AbstractC4667b;

/* JADX INFO: renamed from: f4.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3468t implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3440F f31899b;

    public /* synthetic */ C3468t(C3440F c3440f, int i7) {
        this.f31898a = i7;
        this.f31899b = c3440f;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        LifecycleCoroutineScope lifecycleScope;
        ShortPlayFragment shortPlayFragmentCreateDetailFragment = null;
        J9.A a3 = J9.A.f4453a;
        C3440F this$0 = this.f31899b;
        switch (this.f31898a) {
            case 0:
                C4350b c4350b = C3440F.f31802S;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter((View) obj, "it");
                Context context = this$0.getContext();
                if (context != null) {
                    int i7 = RewardActivity.f19367d;
                    I4.d.n(context, true);
                }
                break;
            case 1:
                VideoModel videoModel = (VideoModel) obj;
                C4350b c4350b2 = C3440F.f31802S;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (videoModel != null) {
                    ((C3444J) this$0.f31804G.getValue()).f31829d = videoModel;
                    l0 l0Var = l0.f2293a;
                    int index = l0.d(this$0.t()).getIndex();
                    PSSDK.DetailPageConfig.Builder builder = new PSSDK.DetailPageConfig.Builder();
                    builder.displayBottomExtraView(false).startPlayIndex(index).playSingleItem(false).setVideoDisplayMode(2).displayProgressBar(false).progressBarMarginToBottom(0).hideLeftTopCloseAndTitle(true, null).displayTextFont(1, null).displayTextVisibility(2, false).displayTextVisibility(3, false);
                    y yVar = new y(this$0, videoModel);
                    if (videoModel.getUseAli()) {
                        g4.m mVar = g4.p.f32295N;
                        int iP = AbstractC4667b.p(125);
                        mVar.getClass();
                        shortPlayFragmentCreateDetailFragment = g4.m.a(videoModel, index, false, true, iP, yVar);
                    } else {
                        ShortPlay shortPlay = videoModel.getShortPlay();
                        if (shortPlay != null) {
                            shortPlayFragmentCreateDetailFragment = PSSDK.createDetailFragment(shortPlay, builder.build(), yVar);
                        }
                    }
                    this$0.f31807K = shortPlayFragmentCreateDetailFragment;
                    if (shortPlayFragmentCreateDetailFragment != null) {
                        AbstractC0766i0 childFragmentManager = this$0.getChildFragmentManager();
                        childFragmentManager.getClass();
                        C0749a c0749a = new C0749a(childFragmentManager);
                        ShortPlayFragment shortPlayFragment = this$0.f31807K;
                        Intrinsics.checkNotNull(shortPlayFragment);
                        c0749a.d(shortPlayFragment, R.id.fragmentContainer);
                        ShortPlayFragment shortPlayFragment2 = this$0.f31807K;
                        Intrinsics.checkNotNull(shortPlayFragment2);
                        c0749a.l(shortPlayFragment2);
                        c0749a.g();
                        ShortPlayFragment shortPlayFragment3 = this$0.f31807K;
                        if (shortPlayFragment3 != null) {
                            shortPlayFragment3.getViewLifecycleOwnerLiveData().observe(shortPlayFragment3, new C3437C(0, new A4.a(shortPlayFragment3, 12)));
                        }
                    } else {
                        StateLayout.i(((Y) this$0.m()).f11071v);
                    }
                }
                break;
            case 2:
                ((Boolean) obj).getClass();
                C4350b c4350b3 = C3440F.f31802S;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                LifecycleOwner lifecycleOwnerS = com.bumptech.glide.c.s(this$0);
                if (lifecycleOwnerS != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerS)) != null) {
                    AbstractC4133C.w(lifecycleScope, null, null, new C3436B(this$0, null), 3);
                }
                break;
            case 3:
                Throwable it = (Throwable) obj;
                C4350b c4350b4 = C3440F.f31802S;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                Toaster.show((CharSequence) W3.d.b(it));
                ((Y) this$0.m()).f11071v.k(D3.f.f1416c, it);
                break;
            case 4:
                int iIntValue = ((Integer) obj).intValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                ShortPlayFragment shortPlayFragment4 = this$0.f31807K;
                if (shortPlayFragment4 != null) {
                    shortPlayFragment4.setCurrentPlayTimeSeconds(iIntValue);
                }
                this$0.startPlay();
                break;
            case 5:
                ((Integer) obj).intValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                VideoModel videoModel2 = this$0.f31805I;
                if (videoModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoModel");
                }
                break;
            case 6:
                ((Boolean) obj).booleanValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                C4350b c4350b5 = C3440F.f31802S;
                this$0.getClass();
                break;
            case 7:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f31814R = true;
                ShortPlayFragment shortPlayFragment5 = this$0.f31807K;
                if (shortPlayFragment5 != null) {
                    shortPlayFragment5.pausePlay();
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f31814R = false;
                this$0.startPlay();
                break;
        }
        return a3;
    }
}
