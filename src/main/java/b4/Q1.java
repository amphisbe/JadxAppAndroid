package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Q1 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f10932r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeTextView f10933s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f10934t;

    public Q1(View view, ImageView imageView, TextView textView, ShapeTextView shapeTextView) {
        super(view, 0, null);
        this.f10932r = imageView;
        this.f10933s = shapeTextView;
        this.f10934t = textView;
    }
}
