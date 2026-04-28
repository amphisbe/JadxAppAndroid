package b4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.common.view.MarqueeTextView;
import com.example.shortsky.modules.drama.custom.CustomCoinsRewardsView;
import com.example.shortsky.modules.drama.custom.CustomFrameLayout;
import f4.C3444J;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class W extends AbstractC3574m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final MarqueeTextView f11025A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final LinearLayout f11026B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C3444J f11027C;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11028r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final FrameLayout f11029s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final CustomFrameLayout f11030t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f11031u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f11032v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageView f11033w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FrameLayout f11034x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CustomCoinsRewardsView f11035y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final StateLayout f11036z;

    public W(View view, ImageView imageView, FrameLayout frameLayout, CustomFrameLayout customFrameLayout, TextView textView, ImageView imageView2, ImageView imageView3, FrameLayout frameLayout2, CustomCoinsRewardsView customCoinsRewardsView, StateLayout stateLayout, MarqueeTextView marqueeTextView, LinearLayout linearLayout) {
        super(view, 1, null);
        this.f11028r = imageView;
        this.f11029s = frameLayout;
        this.f11030t = customFrameLayout;
        this.f11031u = textView;
        this.f11032v = imageView2;
        this.f11033w = imageView3;
        this.f11034x = frameLayout2;
        this.f11035y = customCoinsRewardsView;
        this.f11036z = stateLayout;
        this.f11025A = marqueeTextView;
        this.f11026B = linearLayout;
    }
}
