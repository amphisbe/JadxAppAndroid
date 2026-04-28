package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Y1 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11075r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeTextView f11076s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f11077t;

    public Y1(View view, ImageView imageView, TextView textView, ShapeTextView shapeTextView) {
        super(view, 0, null);
        this.f11075r = imageView;
        this.f11076s = shapeTextView;
        this.f11077t = textView;
    }
}
