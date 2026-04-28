package g4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import b4.AbstractC0897h;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.IPlayer;
import com.example.shortsky.modules.drama.ali.VideoSubtitleView;
import com.formal.shortsky.R;
import com.maggie.stroketextviewlibrary.StrokeTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements IPlayer.OnSubtitleDisplayListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f32264a;

    public e(l lVar) {
        this.f32264a = lVar;
    }

    @Override // com.aliyun.player.IPlayer.OnSubtitleDisplayListener
    public final void onSubtitleExtAdded(int i7, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        y2.g.a("onSubtitleExtAdded: " + url);
        AliPlayer aliPlayer = this.f32264a.f32282N;
        if (aliPlayer != null) {
            aliPlayer.selectExtSubtitle(i7, true);
        }
    }

    @Override // com.aliyun.player.IPlayer.OnSubtitleDisplayListener
    public final void onSubtitleHeader(int i7, String header) {
        Intrinsics.checkNotNullParameter(header, "header");
    }

    @Override // com.aliyun.player.IPlayer.OnSubtitleDisplayListener
    public final void onSubtitleHide(int i7, long j) {
        VideoSubtitleView videoSubtitleView = ((AbstractC0897h) this.f32264a.m()).f11264w;
        View viewFindViewWithTag = videoSubtitleView.findViewWithTag(Long.valueOf(j));
        if (viewFindViewWithTag != null) {
            videoSubtitleView.removeView(viewFindViewWithTag);
        }
    }

    @Override // com.aliyun.player.IPlayer.OnSubtitleDisplayListener
    public final void onSubtitleShow(int i7, long j, String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        VideoSubtitleView videoSubtitleView = ((AbstractC0897h) this.f32264a.m()).f11264w;
        videoSubtitleView.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        View viewInflate = LayoutInflater.from(videoSubtitleView.getContext()).inflate(R.layout.subtitle_textview, (ViewGroup) videoSubtitleView, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.maggie.stroketextviewlibrary.StrokeTextView");
        StrokeTextView strokeTextView = (StrokeTextView) viewInflate;
        strokeTextView.setTag(Long.valueOf(j));
        strokeTextView.setText(data);
        videoSubtitleView.addView(viewInflate);
    }
}
