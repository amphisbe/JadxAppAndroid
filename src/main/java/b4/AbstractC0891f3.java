package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0891f3 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ShapeTextView f11231r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ImageView f11232s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ShapeTextView f11233t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f11234u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11235v;

    public AbstractC0891f3(View view, ImageView imageView, TextView textView, TextView textView2, ShapeTextView shapeTextView, ShapeTextView shapeTextView2) {
        super(view, 0, null);
        this.f11231r = shapeTextView;
        this.f11232s = imageView;
        this.f11233t = shapeTextView2;
        this.f11234u = textView;
        this.f11235v = textView2;
    }
}
