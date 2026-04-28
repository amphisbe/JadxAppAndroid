package b4;

import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.shortplay.api.view.PSPlayLoadingView;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.modules.drama.ali.VideoSubtitleView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0897h extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11259r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final PSPlayLoadingView f11260s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final FrameLayout f11261t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f11262u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final StateLayout f11263v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final VideoSubtitleView f11264w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextureView f11265x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public g4.r f11266y;

    public AbstractC0897h(View view, ImageView imageView, PSPlayLoadingView pSPlayLoadingView, FrameLayout frameLayout, ImageView imageView2, StateLayout stateLayout, VideoSubtitleView videoSubtitleView, TextureView textureView) {
        super(view, 2, null);
        this.f11259r = imageView;
        this.f11260s = pSPlayLoadingView;
        this.f11261t = frameLayout;
        this.f11262u = imageView2;
        this.f11263v = stateLayout;
        this.f11264w = videoSubtitleView;
        this.f11265x = textureView;
    }
}
