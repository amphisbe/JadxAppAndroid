package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.common.view.SignView;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.zhpan.bannerview.BannerViewPager;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0955v2 extends AbstractC3574m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ShapeLinearLayout f11610A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final StateLayout f11611B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f11612C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f11613D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f11614E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public y4.B f11615F;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final BannerViewPager f11616r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinearLayout f11617s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final RecyclerView f11618t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RecyclerView f11619u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final NestedScrollView f11620v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ShapeLinearLayout f11621w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ImageView f11622x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final LinearLayout f11623y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final SignView f11624z;

    public AbstractC0955v2(View view, BannerViewPager bannerViewPager, LinearLayout linearLayout, RecyclerView recyclerView, RecyclerView recyclerView2, NestedScrollView nestedScrollView, ShapeLinearLayout shapeLinearLayout, ImageView imageView, LinearLayout linearLayout2, SignView signView, ShapeLinearLayout shapeLinearLayout2, StateLayout stateLayout, TextView textView, TextView textView2, TextView textView3) {
        super(view, 11, null);
        this.f11616r = bannerViewPager;
        this.f11617s = linearLayout;
        this.f11618t = recyclerView;
        this.f11619u = recyclerView2;
        this.f11620v = nestedScrollView;
        this.f11621w = shapeLinearLayout;
        this.f11622x = imageView;
        this.f11623y = linearLayout2;
        this.f11624z = signView;
        this.f11610A = shapeLinearLayout2;
        this.f11611B = stateLayout;
        this.f11612C = textView;
        this.f11613D = textView2;
        this.f11614E = textView3;
    }
}
