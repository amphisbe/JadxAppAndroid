package b4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.drake.statelayout.StateLayout;
import com.hjq.bar.TitleBar;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0945t0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final FrameLayout f11561r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final StateLayout f11562s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ShapeTextView f11563t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TitleBar f11564u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11565v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f11566w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public k4.w f11567x;

    public AbstractC0945t0(View view, FrameLayout frameLayout, StateLayout stateLayout, ShapeTextView shapeTextView, TitleBar titleBar, TextView textView, TextView textView2) {
        super(view, 2, null);
        this.f11561r = frameLayout;
        this.f11562s = stateLayout;
        this.f11563t = shapeTextView;
        this.f11564u = titleBar;
        this.f11565v = textView;
        this.f11566w = textView2;
    }
}
