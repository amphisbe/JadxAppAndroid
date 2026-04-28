package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0961x0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final View f11670r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f11671s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f11672t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f11673u;

    public /* synthetic */ AbstractC0961x0(View view, ImageView imageView, LinearLayout linearLayout, TextView textView) {
        super(view, 1, null);
        this.f11670r = imageView;
        this.f11671s = linearLayout;
        this.f11672t = textView;
    }

    public AbstractC0961x0(View view, ShapeLinearLayout shapeLinearLayout, TextView textView, TextView textView2) {
        super(view, 0, null);
        this.f11670r = shapeLinearLayout;
        this.f11672t = textView;
        this.f11671s = textView2;
    }
}
