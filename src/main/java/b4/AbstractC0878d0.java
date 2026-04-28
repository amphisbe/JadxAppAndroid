package b4;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0878d0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11173r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f11174s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ShapeTextView f11175t;

    public AbstractC0878d0(View view, ImageView imageView, RecyclerView recyclerView, ShapeTextView shapeTextView) {
        super(view, 0, null);
        this.f11173r = imageView;
        this.f11174s = recyclerView;
        this.f11175t = shapeTextView;
    }
}
