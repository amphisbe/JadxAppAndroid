package b4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.drake.brv.PageRefreshLayout;
import h0.AbstractC3574m;
import p4.C4202C;

/* JADX INFO: renamed from: b4.i2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0904i2 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final FrameLayout f11318r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final PageRefreshLayout f11319s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ImageView f11320t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final LinearLayout f11321u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ViewPager2 f11322v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C4202C f11323w;

    public AbstractC0904i2(View view, FrameLayout frameLayout, PageRefreshLayout pageRefreshLayout, ImageView imageView, LinearLayout linearLayout, ViewPager2 viewPager2) {
        super(view, 1, null);
        this.f11318r = frameLayout;
        this.f11319s = pageRefreshLayout;
        this.f11320t = imageView;
        this.f11321u = linearLayout;
        this.f11322v = viewPager2;
    }
}
