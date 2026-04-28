package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0924n2 extends AbstractC3574m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f11438A;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11439r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeTextView f11440s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ShapeTextView f11441t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ShapeTextView f11442u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11443v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RecyclerView f11444w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ShapeTextView f11445x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final StateLayout f11446y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ShapeLinearLayout f11447z;

    public AbstractC0924n2(View view, ImageView imageView, ShapeTextView shapeTextView, ShapeTextView shapeTextView2, ShapeTextView shapeTextView3, TextView textView, RecyclerView recyclerView, ShapeTextView shapeTextView4, StateLayout stateLayout, ShapeLinearLayout shapeLinearLayout, TextView textView2) {
        super(view, 0, null);
        this.f11439r = imageView;
        this.f11440s = shapeTextView;
        this.f11441t = shapeTextView2;
        this.f11442u = shapeTextView3;
        this.f11443v = textView;
        this.f11444w = recyclerView;
        this.f11445x = shapeTextView4;
        this.f11446y = stateLayout;
        this.f11447z = shapeLinearLayout;
        this.f11438A = textView2;
    }
}
