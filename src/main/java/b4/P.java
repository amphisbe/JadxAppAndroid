package b4;

import android.view.View;
import com.example.shortsky.model.VideoRewardModel;
import com.hjq.shape.view.ShapeTextView;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;
import com.yy.mobile.rollingtextview.RollingTextView;
import h0.AbstractC3574m;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class P extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final PAGView f10905r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CircularProgressBar f10906s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ShapeTextView f10907t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RollingTextView f10908u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public VideoRewardModel f10909v;

    public P(View view, PAGView pAGView, CircularProgressBar circularProgressBar, ShapeTextView shapeTextView, RollingTextView rollingTextView) {
        super(view, 2, null);
        this.f10905r = pAGView;
        this.f10906s = circularProgressBar;
        this.f10907t = shapeTextView;
        this.f10908u = rollingTextView;
    }

    public abstract void B(VideoRewardModel videoRewardModel);
}
