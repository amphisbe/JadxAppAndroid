package b4;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class V2 extends AbstractC3574m {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f11021u = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextView f11022r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeTextView f11023s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final LinearLayout f11024t;

    public V2(View view, TextView textView, ShapeTextView shapeTextView, LinearLayout linearLayout) {
        super(view, 0, null);
        this.f11022r = textView;
        this.f11023s = shapeTextView;
        this.f11024t = linearLayout;
    }
}
