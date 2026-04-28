package g4;

import com.aliyun.player.IPlayer;
import com.bytedance.sdk.shortplay.api.PSSDK;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements IPlayer.OnLoadingStatusListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f32270a;

    public i(l lVar) {
        this.f32270a = lVar;
    }

    @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
    public final void onLoadingBegin() {
        l lVar = this.f32270a;
        lVar.v(true);
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = lVar.f32280L;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onVideoPlayStateChanged(l.r(), lVar.s(), 2);
        }
    }

    @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
    public final void onLoadingEnd() {
        l lVar = this.f32270a;
        lVar.v(false);
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = lVar.f32280L;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onVideoPlayStateChanged(l.r(), lVar.s(), 1);
        }
    }

    @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
    public final void onLoadingProgress(int i7, float f5) {
    }
}
