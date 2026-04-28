package b4;

import android.view.View;
import android.widget.ImageView;
import com.example.shortsky.model.WithdrawModel;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class F3 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f10712r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeTextView f10713s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ShapeTextView f10714t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public WithdrawModel f10715u;

    public F3(View view, ImageView imageView, ShapeTextView shapeTextView, ShapeTextView shapeTextView2) {
        super(view, 3, null);
        this.f10712r = imageView;
        this.f10713s = shapeTextView;
        this.f10714t = shapeTextView2;
    }

    public abstract void B(WithdrawModel withdrawModel);
}
