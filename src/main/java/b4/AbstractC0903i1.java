package b4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.hjq.bar.TitleBar;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0903i1 extends AbstractC3574m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final StateLayout f11305A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f11306B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TitleBar f11307C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public q4.u f11308D;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ShapeLinearLayout f11309r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeLinearLayout f11310s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final FrameLayout f11311t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f11312u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LinearLayout f11313v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ShapeTextView f11314w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinearLayout f11315x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RecyclerView f11316y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RecyclerView f11317z;

    public AbstractC0903i1(View view, ShapeLinearLayout shapeLinearLayout, ShapeLinearLayout shapeLinearLayout2, FrameLayout frameLayout, TextView textView, LinearLayout linearLayout, ShapeTextView shapeTextView, LinearLayout linearLayout2, RecyclerView recyclerView, RecyclerView recyclerView2, StateLayout stateLayout, TextView textView2, TitleBar titleBar) {
        super(view, 18, null);
        this.f11309r = shapeLinearLayout;
        this.f11310s = shapeLinearLayout2;
        this.f11311t = frameLayout;
        this.f11312u = textView;
        this.f11313v = linearLayout;
        this.f11314w = shapeTextView;
        this.f11315x = linearLayout2;
        this.f11316y = recyclerView;
        this.f11317z = recyclerView2;
        this.f11305A = stateLayout;
        this.f11306B = textView2;
        this.f11307C = titleBar;
    }
}
