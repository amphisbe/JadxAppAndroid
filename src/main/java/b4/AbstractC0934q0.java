package b4;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0934q0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final StateLayout f11481r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinearLayout f11482s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final RecyclerView f11483t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final StateLayout f11484u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TitleBar f11485v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f11486w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public k4.y f11487x;

    public AbstractC0934q0(View view, StateLayout stateLayout, LinearLayout linearLayout, RecyclerView recyclerView, StateLayout stateLayout2, TitleBar titleBar, TextView textView) {
        super(view, 3, null);
        this.f11481r = stateLayout;
        this.f11482s = linearLayout;
        this.f11483t = recyclerView;
        this.f11484u = stateLayout2;
        this.f11485v = titleBar;
        this.f11486w = textView;
    }
}
