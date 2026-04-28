package b4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.shortsky.common.view.slider.SliderTouchAreaView;
import com.example.shortsky.modules.drama.custom.CustomCollectView;
import com.example.shortsky.modules.drama.custom.CustomPSErrorView;
import com.hjq.shape.view.ShapeTextView;
import com.litao.slider.NiftySlider;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class K1 extends AbstractC3574m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final SliderTouchAreaView f10828A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f10829B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f10830C;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final CustomCollectView f10831r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final FrameLayout f10832s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final FrameLayout f10833t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CustomPSErrorView f10834u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f10835v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinearLayout f10836w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinearLayout f10837x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final NiftySlider f10838y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ShapeTextView f10839z;

    public K1(View view, CustomCollectView customCollectView, FrameLayout frameLayout, FrameLayout frameLayout2, CustomPSErrorView customPSErrorView, TextView textView, LinearLayout linearLayout, LinearLayout linearLayout2, NiftySlider niftySlider, ShapeTextView shapeTextView, SliderTouchAreaView sliderTouchAreaView, TextView textView2, TextView textView3) {
        super(view, 0, null);
        this.f10831r = customCollectView;
        this.f10832s = frameLayout;
        this.f10833t = frameLayout2;
        this.f10834u = customPSErrorView;
        this.f10835v = textView;
        this.f10836w = linearLayout;
        this.f10837x = linearLayout2;
        this.f10838y = niftySlider;
        this.f10839z = shapeTextView;
        this.f10828A = sliderTouchAreaView;
        this.f10829B = textView2;
        this.f10830C = textView3;
    }
}
