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
public abstract class U1 extends AbstractC3574m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public w4.l f10993A;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final LinearLayout f10994r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ImageView f10995s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final StateLayout f10996t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final LinearLayout f10997u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f10998v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RecyclerView f10999w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final StateLayout f11000x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RecyclerView f11001y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TitleBar f11002z;

    public U1(View view, LinearLayout linearLayout, ImageView imageView, StateLayout stateLayout, LinearLayout linearLayout2, TextView textView, RecyclerView recyclerView, StateLayout stateLayout2, RecyclerView recyclerView2, TitleBar titleBar) {
        super(view, 9, null);
        this.f10994r = linearLayout;
        this.f10995s = imageView;
        this.f10996t = stateLayout;
        this.f10997u = linearLayout2;
        this.f10998v = textView;
        this.f10999w = recyclerView;
        this.f11000x = stateLayout2;
        this.f11001y = recyclerView2;
        this.f11002z = titleBar;
    }
}
