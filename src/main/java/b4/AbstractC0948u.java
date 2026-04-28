package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.shortsky.model.BottomTabModel;
import com.hjq.shape.view.ShapeView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0948u extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11577r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeView f11578s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f11579t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public BottomTabModel f11580u;

    public AbstractC0948u(View view, ImageView imageView, ShapeView shapeView, TextView textView) {
        super(view, 1, null);
        this.f11577r = imageView;
        this.f11578s = shapeView;
        this.f11579t = textView;
    }

    public abstract void B(BottomTabModel bottomTabModel);
}
