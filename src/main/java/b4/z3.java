package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z3 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11734r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f11735s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final RecyclerView f11736t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final StateLayout f11737u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TitleBar f11738v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinearLayout f11739w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f11740x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public D4.l f11741y;

    public z3(View view, ImageView imageView, RecyclerView recyclerView, RecyclerView recyclerView2, StateLayout stateLayout, TitleBar titleBar, LinearLayout linearLayout, TextView textView) {
        super(view, 8, null);
        this.f11734r = imageView;
        this.f11735s = recyclerView;
        this.f11736t = recyclerView2;
        this.f11737u = stateLayout;
        this.f11738v = titleBar;
        this.f11739w = linearLayout;
        this.f11740x = textView;
    }
}
