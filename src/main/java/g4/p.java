package g4;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import b4.C0905j;
import ba.z;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.example.shortsky.model.VideoModel;
import com.formal.shortsky.R;
import com.ss.ttvideoengine.Resolution;
import e4.C3355c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lg4/p;", "Lg4/s;", "Lb4/j;", "<init>", "()V", "g4/m", "g4/n", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAliDramaListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AliDramaListFragment.kt\ncom/example/shortsky/modules/drama/ali/AliDramaListFragment\n+ 2 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n*L\n1#1,192:1\n54#2,12:193\n54#2,12:205\n54#2,12:217\n54#2,12:229\n54#2,12:241\n*S KotlinDebug\n*F\n+ 1 AliDramaListFragment.kt\ncom/example/shortsky/modules/drama/ali/AliDramaListFragment\n*L\n29#1:193,12\n30#1:205,12\n31#1:217,12\n32#1:229,12\n33#1:241,12\n*E\n"})
public final class p extends s<C0905j> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final D2.n f32297G = com.bumptech.glide.e.x(new C3355c(11));
    public final D2.n H = com.bumptech.glide.e.x(new C3355c(12));

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final D2.n f32298I = com.bumptech.glide.e.x(new C3355c(13));

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final D2.n f32299J = com.bumptech.glide.e.x(new C3355c(14));

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final D2.n f32300K = com.bumptech.glide.e.x(new C3355c(15));

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public n f32301L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public PSSDK.ShortPlayDetailPageListener f32302M;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ z[] f32296O = {com.mbridge.msdk.video.bt.component.e.d(p.class, "model", "getModel()Lcom/example/shortsky/model/VideoModel;", 0), com.mbridge.msdk.video.bt.component.e.d(p.class, "startIndex", "getStartIndex()I", 0), com.mbridge.msdk.video.bt.component.e.d(p.class, "playSingleItem", "getPlaySingleItem()Z", 0), com.mbridge.msdk.video.bt.component.e.d(p.class, "showPlayIc", "getShowPlayIc()Z", 0), com.mbridge.msdk.video.bt.component.e.d(p.class, "subtitleBottom", "getSubtitleBottom()I", 0)};

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final m f32295N = new m();

    @Override // g4.s
    public final void l() {
        z[] zVarArr = f32296O;
        z zVar = zVarArr[2];
        boolean zBooleanValue = ((Boolean) this.f32298I.b(this, zVar)).booleanValue();
        D2.n nVar = this.f32297G;
        this.f32301L = new n(this, zBooleanValue ? 1 : ((VideoModel) nVar.b(this, zVarArr[0])).getTotal(), (VideoModel) nVar.b(this, zVarArr[0]), ((Boolean) this.f32299J.b(this, zVarArr[3])).booleanValue(), ((Number) this.f32300K.b(this, zVarArr[4])).intValue(), this.f32302M);
        ViewPager2 viewPager2 = ((C0905j) m()).f11326r;
        viewPager2.setOrientation(1);
        viewPager2.setOffscreenPageLimit(1);
        viewPager2.setUserInputEnabled(!((Boolean) r3.b(this, zVarArr[2])).booleanValue());
        viewPager2.setAdapter(this.f32301L);
        viewPager2.registerOnPageChangeCallback(new o(this));
    }

    @Override // g4.s
    public final void n() {
        ((C0905j) m()).f11326r.setCurrentItem(Math.max(((Number) this.H.b(this, f32296O[1])).intValue() - 1, 0), false);
    }

    @Override // g4.s
    public final P3.e o() {
        return null;
    }

    @Override // g4.s, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        y2.g.a(Z1.a.f(((VideoModel) this.f32297G.b(this, f32296O[0])).getId(), "onDestroyView: "));
        super.onDestroyView();
    }

    @Override // g4.s
    public final int p() {
        return R.layout.ali_drama_list_fragment;
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void pausePlay() {
        ShortPlayFragment shortPlayFragmentR = r();
        if (shortPlayFragmentR != null) {
            shortPlayFragmentR.pausePlay();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void preLoadVideo(PSSDK.ActionResultListener actionResultListener) {
    }

    public final ShortPlayFragment r() {
        int currentItem;
        n nVar = this.f32301L;
        if (nVar == null || (currentItem = ((C0905j) m()).f11326r.getCurrentItem()) < 0 || currentItem >= nVar.f32289s) {
            return null;
        }
        try {
            Fragment fragmentD = nVar.f32288r.getChildFragmentManager().D("f" + currentItem);
            if (fragmentD instanceof ShortPlayFragment) {
                return (ShortPlayFragment) fragmentD;
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void requestStartImmersiveMode() {
        ShortPlayFragment shortPlayFragmentR = r();
        if (shortPlayFragmentR != null) {
            shortPlayFragmentR.requestStartImmersiveMode();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void requestStopImmersiveMode() {
        ShortPlayFragment shortPlayFragmentR = r();
        if (shortPlayFragmentR != null) {
            shortPlayFragmentR.requestStopImmersiveMode();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setBottomExtraViewContent(View view, ShortPlayFragment.BottomViewType bottomViewType) {
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setCurrentPlayTimeSeconds(int i7) {
        ShortPlayFragment shortPlayFragmentR = r();
        if (shortPlayFragmentR != null) {
            shortPlayFragmentR.setCurrentPlayTimeSeconds(i7);
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setMuted(boolean z3) {
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setResolution(Resolution resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        ShortPlayFragment shortPlayFragmentR = r();
        if (shortPlayFragmentR != null) {
            shortPlayFragmentR.setResolution(resolution);
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setVideoSpeed(float f5) {
        ShortPlayFragment shortPlayFragmentR = r();
        if (shortPlayFragmentR != null) {
            shortPlayFragmentR.setVideoSpeed(f5);
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void startPlay() {
        ShortPlayFragment shortPlayFragmentR = r();
        if (shortPlayFragmentR != null) {
            shortPlayFragmentR.startPlay();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void startPlayIndex(int i7) {
        ((C0905j) m()).f11326r.setCurrentItem(Math.max(i7 - 1, 0), false);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void startPlayIndexAndTimeSeconds(int i7, int i9) {
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void stopPlay() {
        ShortPlayFragment shortPlayFragmentR = r();
        if (shortPlayFragmentR != null) {
            shortPlayFragmentR.stopPlay();
        }
    }
}
