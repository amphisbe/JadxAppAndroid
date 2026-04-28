package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j3 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11368r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f11369s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ShapeTextView f11370t;

    public j3(View view, ImageView imageView, TextView textView, ShapeTextView shapeTextView) {
        super(view, 0, null);
        this.f11368r = imageView;
        this.f11369s = textView;
        this.f11370t = shapeTextView;
    }
}
