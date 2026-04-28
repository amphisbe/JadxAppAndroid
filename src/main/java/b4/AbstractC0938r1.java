package b4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import c4.C1037B;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0938r1 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11516r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeTextView f11517s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f11518t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C1037B f11519u;

    public AbstractC0938r1(View view, ImageView imageView, TextView textView, ShapeTextView shapeTextView) {
        super(view, 4, null);
        this.f11516r = imageView;
        this.f11517s = shapeTextView;
        this.f11518t = textView;
    }

    public abstract void B(C1037B c1037b);
}
