package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class W1 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11042r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeLinearLayout f11043s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f11044t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public x4.g f11045u;

    public W1(View view, ImageView imageView, ShapeLinearLayout shapeLinearLayout, TextView textView) {
        super(view, 0, null);
        this.f11042r = imageView;
        this.f11043s = shapeLinearLayout;
        this.f11044t = textView;
    }

    public abstract void B(x4.g gVar);
}
