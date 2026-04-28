package b4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.hjq.bar.TitleBar;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0894g1 extends AbstractC3574m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public q4.y f11240A;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final FrameLayout f11241r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f11242s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final LinearLayout f11243t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ShapeTextView f11244u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LinearLayout f11245v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RecyclerView f11246w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final StateLayout f11247x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11248y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TitleBar f11249z;

    public AbstractC0894g1(View view, FrameLayout frameLayout, TextView textView, LinearLayout linearLayout, ShapeTextView shapeTextView, LinearLayout linearLayout2, RecyclerView recyclerView, StateLayout stateLayout, TextView textView2, TitleBar titleBar) {
        super(view, 4, null);
        this.f11241r = frameLayout;
        this.f11242s = textView;
        this.f11243t = linearLayout;
        this.f11244u = shapeTextView;
        this.f11245v = linearLayout2;
        this.f11246w = recyclerView;
        this.f11247x = stateLayout;
        this.f11248y = textView2;
        this.f11249z = titleBar;
    }

    public abstract void B(q4.y yVar);
}
