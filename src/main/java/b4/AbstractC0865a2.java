package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0865a2 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11108r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeLinearLayout f11109s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f11110t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public x4.k f11111u;

    public AbstractC0865a2(View view, ImageView imageView, ShapeLinearLayout shapeLinearLayout, TextView textView) {
        super(view, 0, null);
        this.f11108r = imageView;
        this.f11109s = shapeLinearLayout;
        this.f11110t = textView;
    }

    public abstract void B(x4.k kVar);
}
