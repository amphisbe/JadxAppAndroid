package b4;

import android.view.View;
import android.widget.ImageView;
import c4.C1036A;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0931p1 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11470r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeTextView f11471s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C1036A f11472t;

    public AbstractC0931p1(View view, ImageView imageView, ShapeTextView shapeTextView) {
        super(view, 0, null);
        this.f11470r = imageView;
        this.f11471s = shapeTextView;
    }

    public abstract void B(C1036A c1036a);
}
