package b4;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.hjq.bar.TitleBar;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0956w extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ShapeTextView f11630r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f11631s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final RecyclerView f11632t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f11633u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final StateLayout f11634v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TitleBar f11635w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f11636x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11637y;

    public AbstractC0956w(View view, ShapeTextView shapeTextView, TextView textView, RecyclerView recyclerView, TextView textView2, StateLayout stateLayout, TitleBar titleBar, TextView textView3, TextView textView4) {
        super(view, 0, null);
        this.f11630r = shapeTextView;
        this.f11631s = textView;
        this.f11632t = recyclerView;
        this.f11633u = textView2;
        this.f11634v = stateLayout;
        this.f11635w = titleBar;
        this.f11636x = textView3;
        this.f11637y = textView4;
    }
}
