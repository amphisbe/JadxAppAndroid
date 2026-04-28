package g4;

import android.widget.ImageView;
import b4.AbstractC0897h;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.bytedance.sdk.shortplay.api.PSSDK;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements IPlayer.OnErrorListener, IPlayer.OnPreparedListener, IPlayer.OnInfoListener, IPlayer.OnStateChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f32262a;

    public /* synthetic */ b(l lVar) {
        this.f32262a = lVar;
    }

    @Override // com.aliyun.player.IPlayer.OnErrorListener
    public void onError(ErrorInfo errorInfo) {
        c cVar = l.f32274T;
        l this$0 = this.f32262a;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ErrorCode code = errorInfo.getCode();
        Intrinsics.checkNotNullExpressionValue(code, "getCode(...)");
        String msg = errorInfo.getMsg();
        String extra = errorInfo.getExtra();
        y2.g.b("setOnErrorListener: " + errorInfo);
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this$0.f32280L;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onPlayFailed(new PSSDK.ErrorInfo(code.getValue(), AbstractC3879d.n(msg, "errorExtra = ", extra)));
        }
        AliPlayer aliPlayer = this$0.f32282N;
        if (aliPlayer != null) {
            aliPlayer.stop();
        }
        this$0.f32287S = true;
    }

    @Override // com.aliyun.player.IPlayer.OnInfoListener
    public void onInfo(InfoBean infoBean) {
        AliPlayer aliPlayer;
        c cVar = l.f32274T;
        l this$0 = this.f32262a;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InfoCode code = infoBean.getCode();
        infoBean.getExtraMsg();
        infoBean.getExtraValue();
        if (code == InfoCode.CurrentPosition && this$0.isResumed()) {
            int i7 = this$0.f32285Q;
            if ((i7 == 3 || i7 == 6) && (aliPlayer = this$0.f32282N) != null) {
                long j = 1000;
                this$0.f32286R = (int) (infoBean.getExtraValue() / j);
                long duration = aliPlayer.getDuration() / j;
                PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this$0.f32280L;
                if (shortPlayDetailPageListener != null) {
                    shortPlayDetailPageListener.onProgressChange(l.r(), this$0.s(), this$0.f32286R, (int) duration);
                }
            }
        }
    }

    @Override // com.aliyun.player.IPlayer.OnPreparedListener
    public void onPrepared() {
        c cVar = l.f32274T;
        l this$0 = this.f32262a;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startPlay();
    }

    @Override // com.aliyun.player.IPlayer.OnStateChangedListener
    public void onStateChanged(int i7) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener;
        c cVar = l.f32274T;
        l this$0 = this.f32262a;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        y2.g.a("setOnStateChangedListener: " + i7);
        this$0.f32285Q = i7;
        if (i7 != 3) {
            if (i7 != 4) {
                if (i7 == 6 && (shortPlayDetailPageListener = this$0.f32280L) != null) {
                    shortPlayDetailPageListener.onVideoPlayCompleted(l.r(), this$0.s());
                    return;
                }
                return;
            }
            PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener2 = this$0.f32280L;
            if (shortPlayDetailPageListener2 != null) {
                shortPlayDetailPageListener2.onVideoPlayStateChanged(l.r(), this$0.s(), 2);
                return;
            }
            return;
        }
        this$0.v(false);
        ImageView cover = ((AbstractC0897h) this$0.m()).f11259r;
        Intrinsics.checkNotNullExpressionValue(cover, "cover");
        cover.setVisibility(8);
        ImageView playIc = ((AbstractC0897h) this$0.m()).f11262u;
        Intrinsics.checkNotNullExpressionValue(playIc, "playIc");
        playIc.setVisibility(8);
        if (this$0.f32283O) {
            String str = this$0.o().f32311g;
            if (str.length() != 0) {
                AliPlayer aliPlayer = this$0.f32282N;
                if (aliPlayer != null) {
                    aliPlayer.setOnSubtitleDisplayListener(new e(this$0));
                }
                AliPlayer aliPlayer2 = this$0.f32282N;
                if (aliPlayer2 != null) {
                    aliPlayer2.addExtSubtitle(str);
                }
            }
            this$0.f32283O = false;
        }
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener3 = this$0.f32280L;
        if (shortPlayDetailPageListener3 != null) {
            shortPlayDetailPageListener3.onShortPlayPlayed(l.r(), this$0.s());
        }
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener4 = this$0.f32280L;
        if (shortPlayDetailPageListener4 != null) {
            shortPlayDetailPageListener4.onVideoPlayStateChanged(l.r(), this$0.s(), 1);
        }
    }
}
